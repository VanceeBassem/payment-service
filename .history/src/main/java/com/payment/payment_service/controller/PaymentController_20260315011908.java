package com.payment.payment_service.controller;

import com.payment.payment_service.dto.PaymentRequestDTO;
import com.payment.payment_service.entity.PaymentTransaction;
import com.payment.payment_service.service.PaymentService;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/payment")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping("/initiate")
    public PaymentTransaction initiate(
            @RequestBody PaymentRequestDTO dto,
            @RequestHeader("Idempotency-Key") String requestId,
            @RequestAttribute("X-Tenant-Id") String tenantId) {

        return paymentService.initiatePayment(
                tenantId,
                dto.getDealerId(),
                requestId,
                dto.getAmount(),
                dto.getMethod()
        );
    }

    @GetMapping("/{id}")
    public PaymentTransaction getStatus(
            @PathVariable UUID id,
            @RequestAttribute("X-Tenant-Id") String tenantId) {

        return paymentService.getPayment(tenantId, id);
    }
}