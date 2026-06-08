package com.learn.employeemanagement.exceptions;


import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<Map<String, String>> processingErrors(MethodArgumentNotValidException e){
		Map<String, String> details = new HashMap<>();
		e.getBindingResult().getAllErrors().forEach((err)->
		{
			String element = ((FieldError) err).getField();
			String clarification = err.getDefaultMessage();
			details.put(element, clarification);
		});
		return new ResponseEntity<>(Map.of("error", e.getMessage()), HttpStatus.BAD_REQUEST);
		
		
	}

}
