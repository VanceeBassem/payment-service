package com.payment.payment_service.entity;


import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Data

public class PaymentTransaction {

    @Id
    @GeneratedValue
    private UUID id;

    private String tenantId;

    private UUID dealerId;

    private BigDecimal amount;

    @Enumerated(EnumType.STRING)
    private PaymentMethod method;

    @Enumerated(EnumType.STRING)
    private PaymentStatus status;

    private String requestId; // Idempotency key

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}
