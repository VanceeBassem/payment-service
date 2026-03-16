package com.payment.payment_service.scheduler;

import com.payment.payment_service.entity.PaymentStatus;
import com.payment.payment_service.repository.PaymentTransactionRepository;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class PaymentScheduler {

    private final PaymentTransactionRepository repository;

    public PaymentScheduler(PaymentTransactionRepository repository) {
        this.repository = repository;
    }

    @Scheduled(fixedRate = 5000)
    public void completePayments() {

        var pending = repository.findAll()
                .stream()
                .filter(p -> p.getStatus() == PaymentStatus.PENDING)
                .toList();

        pending.forEach(p -> {
            p.setStatus(PaymentStatus.SUCCESS);
            repository.save(p);
        });
    }
}