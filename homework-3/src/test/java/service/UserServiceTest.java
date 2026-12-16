package service;

import dao.UserDAO;
import entity.User;
import validation.UserValidator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserDAO userDAO;

    @Mock
    private UserValidator userValidator;

    @InjectMocks
    private UserService userService;

    @Test
    void create_shouldValidateAndSaveUser() {
        User user = new User();
        when(userDAO.create(user)).thenReturn(user);

        User result = userService.create(user);

        assertSame(user, result);
        verify(userValidator).validate(user);
        verify(userDAO).create(user);
    }

    @Test
    void create_shouldNotSaveUserWhenValidationFails() {
        User user = new User();

        doThrow(new IllegalArgumentException("Некорректный пользователь"))
                .when(userValidator).validate(user);

        assertThrows(
                IllegalArgumentException.class,
                () -> userService.create(user)
        );

        verify(userValidator).validate(user);
        verify(userDAO, never()).create(user);
    }

    @Test
    void create_shouldReturnUserFromDAO() {
        // Arrange
        User user = new User();
        User savedUser = new User();

        when(userDAO.create(user)).thenReturn(savedUser);

        User result = userService.create(user);

        assertSame(savedUser, result);
        verify(userValidator).validate(user);
        verify(userDAO).create(user);
    }

    @Test
    void update_shouldValidateAndUpdateUser() {
        User user = new User();
        User updatedUser = new User();

        when(userDAO.update(user)).thenReturn(updatedUser);

        User result = userService.update(user);

        assertSame(updatedUser, result);
        verify(userValidator).validate(user);
        verify(userDAO).update(user);
    }

    @Test
    void update_shouldNotUpdateUserWhenValidationFails() {
        User user = new User();

        doThrow(new IllegalArgumentException("Некорректный пользователь"))
                .when(userValidator).validate(user);

        assertThrows(
                IllegalArgumentException.class,
                () -> userService.update(user)
        );

        verify(userValidator).validate(user);
        verify(userDAO, never()).update(user);
    }

    @Test
    void findById_shouldReturnUserFromDAO() {
        User user = new User();
        when(userDAO.findById(1L)).thenReturn(Optional.of(user));

        Optional<User> result = userService.findById(1L);

        assertEquals(Optional.of(user), result);
        verify(userDAO).findById(1L);
    }

    @Test
    void findAll_shouldReturnUsersFromDAO() {
        List<User> users = List.of(new User(), new User());
        when(userDAO.findAll()).thenReturn(users);

        List<User> result = userService.findAll();

        assertSame(users, result);
        verify(userDAO).findAll();
    }

    @Test
    void deleteById_shouldReturnDAOResult() {
        when(userDAO.deleteById(1L)).thenReturn(true);

        boolean result = userService.deleteById(1L);

        assertTrue(result);
        verify(userDAO).deleteById(1L);
    }
}