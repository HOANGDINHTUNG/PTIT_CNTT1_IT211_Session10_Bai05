package com.re.bai05.service;

import com.re.bai05.entity.Order;
import com.re.bai05.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Slf4j
@RequiredArgsConstructor
public class OrderService {
    private final OrderRepository orderRepository;
    private final PaymentService paymentService;
    private final InventoryService inventoryService;

    @Transactional
    public void checkout(String orderCode, Double amount) {
        log.info("Starting checkout process for order: {}", orderCode);
        
        // 1. Initializing order status to PENDING
        initOrder(orderCode, amount);
        
        // 2. Processing payment
        paymentService.pay(orderCode, amount);
        
        // 3. Updating inventory (This will throw an exception)
        inventoryService.updateStock(orderCode);
        
        log.info("Checkout process completed successfully for order: {}", orderCode);
    }

    private void initOrder(String orderCode, Double amount) {
        log.info("Initializing order: {} with amount: {}", orderCode, amount);
        Order order = new Order();
        order.setOrderCode(orderCode);
        order.setTotalAmount(amount);
        order.setStatus("PENDING");
        orderRepository.save(order);
        log.info("Order initialized with status PENDING: {}", orderCode);
    }
}
