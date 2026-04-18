package com.example.order_service.controller;

import com.example.order_service.model.Order;
import com.example.order_service.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
@CrossOrigin
public class OrderController {

    @Autowired
    private OrderService service;

    @GetMapping
public List<Order> getAllOrders() {
    return service.getAll();
}

    @PostMapping
    public Order create(@RequestBody Order order) {
        return service.placeOrder(order);
    }
}