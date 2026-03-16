package com.payment.payment_service.service;

import com.payment.payment_service.entity.*;
import com.payment.payment_service.repository.PaymentTransactionRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class PaymentService {

    private final PaymentTransactionRepository repository;

    public PaymentService(PaymentTransactionRepository repository) {
        this.repository = repository;
    }

    public PaymentTransaction initiatePayment(
            String tenantId,
            UUID dealerId,
            String requestId,
            java.math.BigDecimal amount,
            PaymentMethod method) {

        // Idempotency check
        var existing = repository.findByRequestId(requestId);

        if (existing.isPresent()) {
            return existing.get();
        }

        PaymentTransaction tx = new PaymentTransaction();

        tx.setTenantId(tenantId);
        tx.setDealerId(dealerId);
        tx.setAmount(amount);
        tx.setMethod(method);
        tx.setStatus(PaymentStatus.PENDING);
        tx.setRequestId(requestId);
        tx.setCreatedAt(LocalDateTime.now());
        tx.setUpdatedAt(LocalDateTime.now());

        return repository.save(tx);
    }

    public PaymentTransaction getPayment(String tenantId, UUID id) {

        PaymentTransaction tx = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Transaction not found"));

        if (!tx.getTenantId().equals(tenantId)) {
            throw new RuntimeException("Forbidden: cross tenant access");
        }

        return tx;
    }
}