package com.example.user.management.system.services.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.example.user.management.system.dto.UserReq;
import com.example.user.management.system.entities.User;
import com.example.user.management.system.enums.UserRole;
import com.example.user.management.system.exceptions.UserMangmentException;
import com.example.user.management.system.services.UserManagementService;

@Service
public class UserManagementServiceImpl implements UserManagementService{
	 private static final List<User> users = new ArrayList<>();

	    static {
	        users.add(new User(1L, "John Doe", "john@example.com", UserRole.admin));
	        users.add(new User(2L, "Jane Smith", "jane@example.com", UserRole.admin));
	        users.add(new User(3L, "Bob Johnson", "bob@example.com", UserRole.user));
	    }

	    @Override
	    public List<User> getAllUsers() {
	        return users;
	    }

	    @Override
	    public User getUserById(Long id) {
	    	Optional<User> userOpt = users.stream()
	                .filter(u -> u.getId().equals(id))
	                .findFirst();
	    	if(userOpt.isPresent())
	    		return userOpt.get();
	    	
	    	throw new UserMangmentException("No user found for id : " + id, HttpStatus.NOT_FOUND);
	    }

	    @Override
	    public User createUser(UserReq user) {
	        // Check for duplicate email
	        Optional<User> existingUser = users.stream()
	                .filter(u -> u.getEmail().equalsIgnoreCase(user.getEmail()))
	                .findFirst();

	        if (existingUser.isPresent()) {
	            throw new UserMangmentException("Email already exists", HttpStatus.BAD_REQUEST);
	        }
	        User newUser = new User();
	        long newId = users.stream()
	                .mapToLong(User::getId)
	                .max()
	                .orElse(0L) + 1;

	        newUser.setId(newId);
	        newUser.setEmail(user.getEmail().toLowerCase());
	        newUser.setRole(user.getRole());
	        newUser.setName(user.getName());
	        
	        users.add(newUser);
	        return newUser;
	    }

	    @Override
	    public User updateUser(Long id, UserReq user) {
	        User existingUser = getUserById(id);

	        if (user.getName() != null) existingUser.setName(user.getName());
	        if (user.getEmail() != null) existingUser.setEmail(user.getEmail().toLowerCase());
	        if (user.getRole() != null) existingUser.setRole(user.getRole());

	        return existingUser;
	    }

	    @Override
	    public void deleteUser(Long id) {
	    	User existingUser = getUserById(id);
	        users.remove(existingUser);
	    }
}
