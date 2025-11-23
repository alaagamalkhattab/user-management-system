package com.example.user.management.system.dto;

import com.example.user.management.system.enums.UserRole;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserRes {
	private Long id;
	private String name;
	private String email;
	private UserRole Role;
}
