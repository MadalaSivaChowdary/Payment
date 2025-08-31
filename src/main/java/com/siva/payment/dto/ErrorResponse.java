package com.siva.payment.dto;

import java.time.LocalDateTime;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ErrorResponse {
private String errorCode;
private String errorMessage;
private LocalDateTime localDateTime;
}
