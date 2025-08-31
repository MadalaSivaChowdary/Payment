package com.siva.payment.custom.exception;

import java.time.LocalDateTime;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.siva.payment.dto.ErrorResponse;

import io.swagger.v3.oas.annotations.Hidden;

@Hidden
@RestControllerAdvice
public class GlobalExpectionHandeler {

	@ExceptionHandler(PaymentException.class)
	public ResponseEntity<ErrorResponse> productMessages(PaymentException message){
		return ResponseEntity.ok(new ErrorResponse(message.getErrorCode(), message.getMessage(), LocalDateTime.now()));
	
	}
}
