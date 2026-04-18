package com.example.product_service.service;

import com.example.product_service.model.Product;
import com.example.product_service.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.cache.annotation.Cacheable;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepository repo;

    public Product save(Product product) {
        return repo.save(product);
    }

    @Cacheable("products")
    public List<Product> getAll() {
        try {
            return repo.findAll();
        } catch (Exception e) {
            // Return mock data if DB is not available
            List<Product> mockProducts = new ArrayList<>();
            Product p1 = new Product();
            p1.setId("1");
            p1.setName("Mock Product 1");
            p1.setPrice(10.0);
            mockProducts.add(p1);
            Product p2 = new Product();
            p2.setId("2");
            p2.setName("Mock Product 2");
            p2.setPrice(20.0);
            mockProducts.add(p2);
            return mockProducts;
        }
    }

    public Product getById(String id) {
    return repo.findById(id).orElse(null);
}
}