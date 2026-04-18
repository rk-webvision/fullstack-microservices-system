package com.example.order_service.service;

import com.example.order_service.model.Order;
import com.example.order_service.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
public class OrderService {

    @Autowired
    private OrderRepository repo;

    @Autowired
    private RestTemplate restTemplate;

    public List<Order> getAll() {
    return repo.findAll();
}

    public Order placeOrder(Order order) {

        // 🔥 CALL PRODUCT SERVICE
        String url = "http://localhost:8081/products/" + order.getProductId();

        Object products = restTemplate.getForObject(url, Object.class);

        System.out.println("Products fetched: " + products);

        return repo.save(order);
    }

    
}