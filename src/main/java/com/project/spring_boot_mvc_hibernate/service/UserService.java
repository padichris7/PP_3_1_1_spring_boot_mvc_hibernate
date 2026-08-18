package com.project.spring_boot_mvc_hibernate.service;

import com.project.spring_boot_mvc_hibernate.model.User;

import java.util.List;

public interface UserService {
    List<User> getUsers();
    void saveUser(User user);
    void deleteUser(Long id);
    User getUserById(Long id);
}
