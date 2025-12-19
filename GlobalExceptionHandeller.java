package com.backend;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice//scans for all restcontrollers gives advice to it 
//global class it is not used elwere internal shit
public class GlobalExceptionHandeller {
		//implementtion methd
		@ExceptionHandler()
		//                      
		public String handleAll(Exception e) {
			//retruns a string simple for just working
			return "This exception occoured at this class"+e.getClass()+" Caused by this"+e.getMessage();
		}
}
