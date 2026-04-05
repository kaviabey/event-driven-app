package com.example.event_driven_app.Service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.example.event_driven_app.Models.OrderEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;


@Service
public class InventoryService {

    private static final Logger logger = LoggerFactory.getLogger(InventoryService.class);
    @KafkaListener(
            topics = "orders.created",
            groupId = "inventory-service",
            containerFactory = "kafkaListenerContainerFactory"
    )
    public void reserveInventory(OrderEvent event) {

        logger.info("Received event: {}", event);
        // Simulate inventory reservation
        try {
            logger.info("Starting inventory check for order: {}", event.getOrderId());
            Thread.sleep(1500); // Simulate inventory check delay
            logger.info("Inventory reserved successfully for order: {}", event.getOrderId());


        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}