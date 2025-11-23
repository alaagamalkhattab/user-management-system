package com.example.user.management.system.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.user.management.system.dto.UserReq;
import com.example.user.management.system.entities.User;
import com.example.user.management.system.services.UserManagementService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("users")
@Tag(name = "Users", description = "User Management APIs")
@Slf4j
public class UserManagementController {


	private final UserManagementService userManagementService;

	public UserManagementController(UserManagementService userManagementService) {
		this.userManagementService = userManagementService;
	}

	@GetMapping
	@Operation(summary = "Get all users")
	public ResponseEntity<List<User>> getAllUsers() {
		log.info("GET /users API ");
		return ResponseEntity.ok(userManagementService.getAllUsers());
	}

	@GetMapping("/{id}")
	@Operation(summary = "Get user by ID")
	public ResponseEntity<User> getUserById(@PathVariable Long id) {
		log.info("GET /users/{id} API id: {}", id);
		return ResponseEntity.ok(userManagementService.getUserById(id));
	}

	@PostMapping
	@Operation(summary = "Create a new user")
	public ResponseEntity<User> createUser(@Valid @RequestBody UserReq request) {
		log.info("POST /users API reqBody: {}", request);
		User user = userManagementService.createUser(request);
		return new ResponseEntity<>(user, HttpStatus.CREATED);
	}

	@PutMapping("/{id}")
	@Operation(summary = "Update an existing user")
	public ResponseEntity<User> updateUser(@PathVariable Long id, @Valid @RequestBody UserReq request) {
		log.info("PUT /users/{id} API id: {}, reqBody: {}", id, request);
		return ResponseEntity.ok(userManagementService.updateUser(id, request));
	}

	@DeleteMapping("/{id}")
	@Operation(summary = "Delete a user by ID")
	public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
		log.info("DELETE /users/{id} API id: {}", id);
		userManagementService.deleteUser(id);
		return ResponseEntity.noContent().build();
	}
}
