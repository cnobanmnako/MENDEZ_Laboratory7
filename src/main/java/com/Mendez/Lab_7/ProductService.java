package com.Mendez.Lab_7;

import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import jakarta.annotation.PostConstruct; // Use jakarta.annotation for modern Spring Boot
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class ProductService {

    private final List<Product> productRepository = new ArrayList<>();
    private final AtomicLong nextId = new AtomicLong(4);

    @PostConstruct
    public void init() {
        // Initialize with at least three mock products [cite: 37]
        productRepository.add(new Product(1L, "Laptop Pro", 1299.99));
        productRepository.add(new Product(2L, "Wireless Mouse", 25.50));
        productRepository.add(new Product(3L, "Monitor 4K", 450.00));
    }

    // --- READ ALL (Used by GET /api/products) ---
    public List<Product> findAll() {
        return productRepository;
    }

    // --- READ ONE (Used by GET /api/products/{id}) ---
    public Optional<Product> findById(Long id) {
        return productRepository.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst();
    }

    // --- CREATE (Used by POST /api/products) ---
    public Product save(Product newProduct) {
        // Simulate assigning a new, unique ID
        newProduct.setId(nextId.getAndIncrement());
        productRepository.add(newProduct);
        return newProduct;
    }

    // --- UPDATE (Used by PUT /api/products/{id}) ---
    public Product update(Long id, Product updatedProduct) {
        Optional<Product> existingProductOpt = findById(id);

        if (existingProductOpt.isPresent()) {
            Product existingProduct = existingProductOpt.get();
            // Update fields
            existingProduct.setName(updatedProduct.getName());
            existingProduct.setPrice(updatedProduct.getPrice());
            return existingProduct; // Returns the updated object [cite: 70]
        }
        return null; // Signals Not Found [cite: 71]
    }

    // --- DELETE (Used by DELETE /api/products/{id}) ---
    public boolean delete(Long id) {
        return productRepository.removeIf(p -> p.getId().equals(id));
    }
}