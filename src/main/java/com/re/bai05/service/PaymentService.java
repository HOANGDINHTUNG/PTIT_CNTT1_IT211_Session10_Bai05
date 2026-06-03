package com.re.bai05.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class PaymentService {
    public void pay(String orderCode, Double amount) {
        log.info("Processing payment for order: {} with amount: {}", orderCode, amount);
        // Simulate payment logic
        log.info("Payment successful for order: {}", orderCode);
    }
}
