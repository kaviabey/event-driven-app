package com.example.event_driven_app.Service;

import com.example.event_driven_app.Models.OrderEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    private static final Logger logger = LoggerFactory.getLogger(EmailService.class);
    @KafkaListener(
            topics = "orders.created",
            groupId = "email-service",
            containerFactory = "kafkaListenerContainerFactory"
    )
    public void sendOrderConfirmation(OrderEvent event) {
        logger.info("📧 [EMAIL SERVICE] Received order event: {}", event.getOrderId());

        try {
            Thread.sleep(1000); // Simulate email sending delay
            logger.info("📬 Email sent to customer: {} for order: {}",
                    event.getCustomerId(), event.getOrderId());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}