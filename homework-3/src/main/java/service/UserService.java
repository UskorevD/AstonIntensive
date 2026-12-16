package service;

import dao.UserDAO;
import entity.User;
import validation.UserValidator;

import java.util.List;
import java.util.Optional;

public class UserService {

    private final UserDAO userDAO;
    private final UserValidator userValidator;

    public UserService(UserDAO userDAO, UserValidator userValidator) {
        this.userDAO = userDAO;
        this.userValidator = userValidator;
    }

    public User create(User user) {
        userValidator.validate(user);
        return userDAO.create(user);
    }

    public Optional<User> findById(Long id) {
        return userDAO.findById(id);
    }

    public List<User> findAll() {
        return userDAO.findAll();
    }

    public User update(User user) {
        userValidator.validate(user);
        return userDAO.update(user);
    }

    public boolean deleteById(Long id) {
        return userDAO.deleteById(id);
    }
}