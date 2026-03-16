package com.payment.payment_service.dto;

import com.payment.payment_service.entity.PaymentMethod;
import lombok.Data;

import java.math.BigDecimal;
import java.util.UUID;

@Data
public class PaymentRequestDTO {

    private UUID dealerId;

    private BigDecimal amount;

    private PaymentMethod method;
}