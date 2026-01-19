package com.srvka.exception;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;

import com.srvka.dto.ResponseWrapper;

@ControllerAdvice
public class GlobalExceptionHandler {

//    @ExceptionHandler(ResourceNotFoundException.class)
//    @ResponseStatus(HttpStatus.NOT_FOUND)
//    public ResponseEntity<ResponseWrapper<String>> handleNotFound(ResourceNotFoundException ex) {
//    	ResponseWrapper<String> response = new ResponseWrapper<String>(HttpStatus.NOT_IMPLEMENTED, ex.getMessage(), null);
//    	return ResponseEntity.ofNullable(response);
//    }

    @ExceptionHandler(ProductNotExistException.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public ResponseEntity<ResponseWrapper<String>> handleSrvka(ProductNotExistException ex) {
    	ResponseWrapper<String> response = new ResponseWrapper<String>(HttpStatus.INTERNAL_SERVER_ERROR, ex.getMessage(), null);
    	return ResponseEntity.internalServerError().body(response);
    }
    
    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ResponseEntity<ResponseWrapper<String>> handleValidation(MethodArgumentNotValidException ex) {
    	
		String errorMessage = ex.getBindingResult().getFieldErrors().stream()
				.map(fieldError -> fieldError.getDefaultMessage()).findFirst().orElse("Validation error");
    	 
    	ResponseWrapper<String> response = new ResponseWrapper<String>(HttpStatus.BAD_REQUEST, errorMessage, null);
    	return ResponseEntity.badRequest().body(response);
    }
}