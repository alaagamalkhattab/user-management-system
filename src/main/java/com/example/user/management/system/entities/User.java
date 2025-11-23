package com.example.user.management.system.entities;

import com.example.user.management.system.enums.UserRole;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@AllArgsConstructor
@NoArgsConstructor
@Data
public class User {
	private Long id;
	private String name;
	private String email;
	private UserRole Role;
}
