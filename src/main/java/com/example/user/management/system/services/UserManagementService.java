package com.example.user.management.system.services;

import java.util.List;

import com.example.user.management.system.dto.UserReq;
import com.example.user.management.system.entities.User;

public interface UserManagementService {
	
    List<User> getAllUsers();
    User getUserById(Long id);
    User createUser(UserReq user);
    User updateUser(Long id, UserReq user);
    void deleteUser(Long id);
}
