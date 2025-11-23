package com.example.user.management.system.exceptions;

import java.util.NoSuchElementException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.ServletWebRequest;
import org.springframework.web.context.request.WebRequest;

import com.example.user.management.system.dto.ExceptionDetailBuilder;
import com.example.user.management.system.dto.ExceptionDetails;
import com.fasterxml.jackson.databind.exc.InvalidFormatException;

import jakarta.validation.ConstraintViolationException;

@ControllerAdvice
public class CustomExceptionHandler {
	Logger logger = LoggerFactory.getLogger(this.getClass());

	@ExceptionHandler(ConstraintViolationException.class)
	public ResponseEntity<Object> handleConstraintViolationException(ConstraintViolationException exception,
			ServletWebRequest webRequest) {

		final ExceptionDetails details = new ExceptionDetailBuilder().exceptionMsg(exception.getMessage())
				.httpStatus(HttpStatus.BAD_REQUEST).webRequest(webRequest).build();
		return new ResponseEntity<>(details, HttpStatus.BAD_REQUEST);

	}

	@ExceptionHandler(InvalidFormatException.class)
	public ResponseEntity<Object> handleInvalidFormatException(InvalidFormatException exception,
			ServletWebRequest webRequest) {

		final ExceptionDetails detail = new ExceptionDetailBuilder().exceptionMsg(exception.getMessage())
				.httpStatus(HttpStatus.BAD_REQUEST).webRequest(webRequest).build();

		return new ResponseEntity<>(detail, HttpStatus.BAD_REQUEST);

	}

	@ExceptionHandler(NoSuchElementException.class)
	public ResponseEntity<Object> handleNoSuchElementException(final NoSuchElementException ex,
			final WebRequest request) {
		final ExceptionDetails detail = new ExceptionDetailBuilder().exception(ex).httpStatus(HttpStatus.NOT_FOUND)
				.webRequest(request).build();
		return new ResponseEntity<>(detail, HttpStatus.NOT_FOUND);

	}

	@ExceptionHandler(IllegalArgumentException.class)
	public ResponseEntity<Object> handleIllegalArgumentException(final IllegalArgumentException ex,
			final WebRequest request) {

		final ExceptionDetails detail = new ExceptionDetailBuilder().exception(ex).httpStatus(HttpStatus.BAD_REQUEST)
				.webRequest(request).build();

		return new ResponseEntity<>(detail, HttpStatus.BAD_REQUEST);
	}

	@ExceptionHandler(NullPointerException.class)
	public ResponseEntity<Object> handleNullPointerException(final NullPointerException ex, final WebRequest request) {

		final ExceptionDetails detail = new ExceptionDetailBuilder().exception(ex).httpStatus(HttpStatus.BAD_REQUEST)
				.webRequest(request).build();

		return new ResponseEntity<>(detail, HttpStatus.BAD_REQUEST);
	}

	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<Object> handleMethodArgumentNotValidException(final MethodArgumentNotValidException ex,
			final WebRequest request) {

		final ExceptionDetails detail = new ExceptionDetailBuilder()
				.exceptionMsg(ex.getFieldError().getDefaultMessage()).httpStatus(HttpStatus.BAD_REQUEST)
				.webRequest(request).build();

		return new ResponseEntity<>(detail, HttpStatus.BAD_REQUEST);
	}

	@ExceptionHandler(HttpMessageNotReadableException.class)
	public ResponseEntity<Object> handleHttpMessageNotReadableException(final HttpMessageNotReadableException ex,
			final WebRequest request) {

		final ExceptionDetails detail = new ExceptionDetailBuilder().exception(ex).httpStatus(HttpStatus.BAD_REQUEST)
				.webRequest(request).build();

		return new ResponseEntity<>(detail, HttpStatus.BAD_REQUEST);
	}

	@ExceptionHandler(UserMangmentException.class)
	public ResponseEntity<Object> handleIUserMangmentException(final UserMangmentException ex,
			final WebRequest request) {
         
		final ExceptionDetails detail = new ExceptionDetailBuilder().exception(ex)
				.httpStatus(ex.getStatus()).webRequest(request).build();
		return new ResponseEntity<>(detail, ex.getStatus());
	}

}
