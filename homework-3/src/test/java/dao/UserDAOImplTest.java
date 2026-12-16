
package dao;

import config.HibernateUtil;
import entity.User;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.postgresql.PostgreSQLContainer;

import java.util.List;
import java.util.Optional;
import java.util.Properties;

import static org.junit.jupiter.api.Assertions.*;

@Testcontainers
class UserDAOImplTest {

    @Container
    private static final PostgreSQLContainer postgres =
            new PostgreSQLContainer("postgres:16-alpine");

    private static SessionFactory sessionFactory;
    private UserDAOImpl userDAO;

    @BeforeAll
    static void setUp() {
        Properties properties = new Properties();
        properties.setProperty("hibernate.connection.driver_class",
                "org.postgresql.Driver");
        properties.setProperty("hibernate.connection.url",
                postgres.getJdbcUrl());
        properties.setProperty("hibernate.connection.username",
                postgres.getUsername());
        properties.setProperty("hibernate.connection.password",
                postgres.getPassword());
        properties.setProperty("hibernate.hbm2ddl.auto", "create-drop");

        Configuration configuration = new Configuration();
        configuration.setProperties(properties);
        configuration.addAnnotatedClass(User.class);

        sessionFactory = configuration.buildSessionFactory();
    }

    @AfterAll
    static void tearDown() {
        if (sessionFactory != null) {
            sessionFactory.close();
        }
    }

    @BeforeEach
    void cleanDatabase() {
        try (Session session = sessionFactory.openSession()) {
            session.beginTransaction();
            session.createMutationQuery("DELETE FROM User").executeUpdate();
            session.getTransaction().commit();
        }

        userDAO = new UserDAOImpl(sessionFactory);
    }

    @Test
    void create_shouldSaveUser() {
        User user = new User("Ivan", "ivan@test.com", 25);

        User result = userDAO.create(user);

        assertNotNull(result.getId());
        assertEquals("Ivan", result.getName());
    }

    @Test
    void findById_shouldReturnUser() {
        User user = userDAO.create(
                new User("Ivan", "ivan@test.com", 25));

        Optional<User> result = userDAO.findById(user.getId());

        assertTrue(result.isPresent());
        assertEquals("ivan@test.com", result.get().getEmail());
    }

    @Test
    void findAll_shouldReturnAllUsers() {
        userDAO.create(new User("Ivan", "ivan@test.com", 25));
        userDAO.create(new User("Petr", "petr@test.com", 30));

        List<User> result = userDAO.findAll();

        assertEquals(2, result.size());
    }

    @Test
    void update_shouldUpdateUser() {
        User user = userDAO.create(
                new User("Ivan", "ivan@test.com", 25));

        user.setName("Petr");
        user.setAge(30);

        User result = userDAO.update(user);

        assertEquals("Petr", result.getName());
        assertEquals(30, result.getAge());
    }

    @Test
    void deleteById_shouldDeleteUser() {
        User user = userDAO.create(
                new User("Ivan", "ivan@test.com", 25));

        boolean result = userDAO.deleteById(user.getId());

        assertTrue(result);
        assertTrue(userDAO.findById(user.getId()).isEmpty());
    }
}