package com.siva.payment.serviceimpl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.siva.payment.dto.PaymentRequestDTO;
import com.siva.payment.dto.PaymentResponseDTO;
import com.siva.payment.dto.PaymentStatusDTO;
import com.siva.payment.entity.Payment;
import com.siva.payment.enumclass.PaymentStatus;
import com.siva.payment.repo.PaymentRepository;

import jakarta.transaction.Transactional;

@Service
public class PaymentService {

	@Autowired
	private  PaymentRepository paymentRepository ;

	
	
	 @Transactional
    public PaymentResponseDTO makePayment(PaymentRequestDTO request) {
        Payment payment = Payment.builder()
                .orderId(request.getOrderId())
                .amount(request.getAmount())
                .method(request.getMethod())
                .status(PaymentStatus.SUCCESS) 
                .createdAt(LocalDateTime.now())// Simulating success
                .updatedAt(LocalDateTime.now())
                .build();

        Payment saved = paymentRepository.save(payment);
        return new PaymentResponseDTO(saved.getTransactionId(), saved.getStatus().name(), saved.getOrderId());
    }

    public PaymentResponseDTO getPaymentById(Long id) {
        Payment payment = paymentRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Payment not found"));

        return new PaymentResponseDTO(payment.getTransactionId(), payment.getStatus().name(), payment.getOrderId());
    }

    public PaymentStatusDTO getStatusByOrderId(String orderId) {
        Payment payment = paymentRepository.findByOrderId(orderId)
                .orElseThrow(() -> new NoSuchElementException("No payment for order"));
        
        return new PaymentStatusDTO(orderId, payment.getStatus().name());
    }

    public void deletePayment(Long id) {
        if (!paymentRepository.existsById(id)) throw new NoSuchElementException("Payment not found");
        paymentRepository.deleteById(id);
    }

    public List<PaymentResponseDTO> getAllPayments() {
        return paymentRepository.findAll().stream()
                .map(p -> new PaymentResponseDTO(p.getTransactionId(), p.getStatus().name(), p.getOrderId()))
                .toList();
    }
}