package com.example.event_driven_app.Models;

import java.math.BigDecimal;
import java.util.UUID;

public class Order {
    private final String id;
    private final String customerId;
    private final BigDecimal amount;

    public Order(String  orderId,String customerId, BigDecimal amount) {
        this.id = UUID.randomUUID().toString();
        this.customerId = customerId;
        this.amount = amount;
    }
    public String getId() { return id; }
    public String getCustomerId() { return customerId; }
    public BigDecimal getAmount() { return amount; }
}