package com.example.question4_product_api.controller;

import com.example.question4_product_api.model.Product;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = "*")
public class ProductController {

    private final Map<Long, Product> productStore = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public ProductController() {
        // Initialize with sample data
        productStore.put(1L, new Product(1L, "Laptop", "High-performance laptop", 999.99, "Electronics", 50, "Dell"));
        productStore.put(2L, new Product(2L, "Smartphone", "Latest smartphone with great camera", 699.99, "Electronics", 100, "Samsung"));
        productStore.put(3L, new Product(3L, "Headphones", "Wireless noise-canceling headphones", 199.99, "Electronics", 75, "Sony"));
        idGenerator.set(4L);
    }

    @GetMapping
    public List<Product> getAllProducts() {
        return new ArrayList<>(productStore.values());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Long id) {
        Product product = productStore.get(id);
        if (product == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(product);
    }

    @PostMapping
    public Product createProduct(@RequestBody Product product) {
        Long newId = idGenerator.getAndIncrement();
        product.setProductId(newId);
        productStore.put(newId, product);
        return product;
    }

    @PutMapping("/{id}")
    public ResponseEntity<Product> updateProduct(@PathVariable Long id, @RequestBody Product product) {
        if (!productStore.containsKey(id)) {
            return ResponseEntity.notFound().build();
        }
        product.setProductId(id);
        productStore.put(id, product);
        return ResponseEntity.ok(product);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        if (!productStore.containsKey(id)) {
            return ResponseEntity.notFound().build();
        }
        productStore.remove(id);
        return ResponseEntity.noContent().build();
    }
}
