package com.siva.payment.custom.exception;

public class PaymentException extends Exception {

	private static final long serialVersionUID = 1L;

	private String errorCode;
	
	public PaymentException(String exception ,String errorCode) {
		super(exception);
		this.errorCode = errorCode;
	}
	
	
	public String getErrorCode() {
		return errorCode;
	}
}
