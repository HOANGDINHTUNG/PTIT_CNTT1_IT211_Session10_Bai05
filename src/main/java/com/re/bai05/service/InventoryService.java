package com.re.bai05.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class InventoryService {
    public void updateStock(String orderCode) {
        log.info("Updating inventory for order: {}", orderCode);
        // Simulate an error as requested
        throw new RuntimeException("Inventory Update Failed");
    }
}
