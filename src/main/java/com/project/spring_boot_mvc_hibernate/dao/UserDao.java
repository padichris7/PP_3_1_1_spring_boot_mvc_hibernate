package com.project.spring_boot_mvc_hibernate.dao;

import com.project.spring_boot_mvc_hibernate.model.User;

import java.util.List;

public interface UserDao {
    List<User> getAllUsers();
    void save(User user);
    void delete(Long id);
    User getById(Long id);
}
