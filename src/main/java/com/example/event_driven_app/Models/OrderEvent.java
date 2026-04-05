package com.example.event_driven_app.Models;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class OrderEvent {
    private String orderId;
    private String customerId;
    private BigDecimal amount;
    private LocalDateTime timestamp;

    // Convenience constructor
    public OrderEvent(String orderId, String customerId, BigDecimal amount) {
        this.orderId = orderId;
        this.customerId = customerId;
        this.amount = amount;
        this.timestamp = LocalDateTime.now();
    }

    public Object getOrderId() {

        return orderId;
    }

    public String getCustomerId() {
        return customerId;
    }
}