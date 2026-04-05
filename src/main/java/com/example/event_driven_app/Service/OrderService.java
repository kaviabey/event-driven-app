package com.example.event_driven_app.Service;

import com.example.event_driven_app.Models.Order;
import com.example.event_driven_app.Models.OrderEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.UUID;

@Service
public class OrderService {


    private static final Logger logger = LoggerFactory.getLogger(OrderService.class);

    private final KafkaTemplate<String, OrderEvent> kafkaTemplate;

    public OrderService(KafkaTemplate kafkaTemplate){
        this.kafkaTemplate = kafkaTemplate;
    }
    public Order createOrder(String customerId, BigDecimal amount){
        logger.info("Creating order for customerId={} amount={}", customerId, amount);
        String orderId = UUID.randomUUID().toString();
        Order order = new Order(orderId, customerId, amount);
        OrderEvent orderEvent = new OrderEvent(orderId, customerId, amount);
        kafkaTemplate.send("order.created", orderId, orderEvent);
        logger.info("Published order.created event for orderId={}", orderId);
        return order;
    }


}
