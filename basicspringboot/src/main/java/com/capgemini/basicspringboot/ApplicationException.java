package com.capgemini.basicspringboot;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

//Handle exception flobally for REST API
@RestControllerAdvice
public class ApplicationException {
	
	@ExceptionHandler(Exception.class)
	public String handleException(Exception ex) {
		return ex.getMessage();
	}
	
	@ExceptionHandler(EmployeeNotFoundException.class)
	public String handleException(EmployeeNotFoundException ex) {
		return ex.getMessage();
	}
}
