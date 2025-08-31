package com.siva.payment.dto;

import lombok.Data;

@Data
public class PaymentRequestDTO {
    private String orderId;
    private Double amount;
    private String method;
}

