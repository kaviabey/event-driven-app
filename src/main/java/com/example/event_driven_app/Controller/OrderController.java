package com.example.event_driven_app.Controller;

import com.example.event_driven_app.Models.Order;
import com.example.event_driven_app.Service.OrderService;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public Order createOrder(
            @RequestParam String customerId,
            @RequestParam BigDecimal amount) {

        return orderService.createOrder(customerId, amount);
    }

    @GetMapping("/health")
    public String health() {
        return "✅ Order Service is running!";
    }
}