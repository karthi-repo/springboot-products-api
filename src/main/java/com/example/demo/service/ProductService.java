package com.example.demo.service;

import com.example.demo.model.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    private final List<Product> products = new ArrayList<>(
        List.of(
            new Product(1, "Laptop", 65000),
            new Product(2, "Keyboard", 1500),
            new Product(3, "Mouse", 800)
        )
    );
    private int nextId = 4;

    public List<Product> findAll() {
        return products;
    }

    public Optional<Product> findById(int id) {
        return products.stream()
                .filter(p -> p.getId() == id)
                .findFirst();
    }

    public Product create(Product product) {
        product.setId(nextId++);
        products.add(product);
        return product;
    }

    public Optional<Product> update(int id, Product updated) {
        Optional<Product> existing = findById(id);
        existing.ifPresent(product -> {
            if (updated.getName() != null && !updated.getName().isBlank()) {
                product.setName(updated.getName());
            }
            if (updated.getPrice() > 0) {
                product.setPrice(updated.getPrice());
            }
        });
        return existing;
    }

    public boolean delete(int id) {
        return products.removeIf(p -> p.getId() == id);
    }
}
