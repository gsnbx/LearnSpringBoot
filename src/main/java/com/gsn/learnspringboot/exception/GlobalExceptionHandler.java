package com.gsn.learnspringboot.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;

public class GlobalExceptionHandler {
	
	@ExceptionHandler(UserNotFoundException.class)
	public ResponseEntity<String> handleUserNotFound(UserNotFoundException unfe){
		return new ResponseEntity<>(unfe.getMessage(), HttpStatus.NOT_FOUND);
	}
}
