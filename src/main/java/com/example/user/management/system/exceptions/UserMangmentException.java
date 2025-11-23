package com.example.user.management.system.exceptions;

import org.springframework.http.HttpStatus;


public class UserMangmentException extends RuntimeException {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private HttpStatus status;
	
	public UserMangmentException(String message, HttpStatus status) {
		super(message);
		this.status = status;
		
	}
	
	public HttpStatus getStatus() {
		return this.status;
	}
	
}
