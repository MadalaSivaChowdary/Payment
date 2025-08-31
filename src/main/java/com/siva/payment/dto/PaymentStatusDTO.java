package com.siva.payment.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class PaymentStatusDTO {
    private String orderId;
    private String status;
}

