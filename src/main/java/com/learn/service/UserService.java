package com.learn.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.learn.dao.UserDao;
import com.learn.model.User;

@Service
public class UserService {

    @Autowired
    private UserDao userDao;

    // returns false if username already exists
    public boolean register(User user) {
        if (userDao.usernameExists(user.getUsername())) {
            return false;
        }
        userDao.saveUser(user);
        return true;
    }

    public boolean login(String username, String password) {
        return userDao.isValidLogin(username, password);
    }
}
