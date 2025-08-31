package com.siva.payment.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
@Data
@AllArgsConstructor
public class PaymentResponseDTO {
    private Long transactionId;
    private String status;
    private String orderId;
}

