package com.example.rediscahcewithboot.service;

import com.example.rediscahcewithboot.model.Product;
import com.example.rediscahcewithboot.repository.ProductRepository;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    private final ProductRepository repository;
    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public Product createProduct(Product product) {
        return repository.save(product);
    }

    @Cacheable(value = "productCache", key = "#id")
    public Product getProductById(Long id) {
        System.out.println("Fetching from MySQL for ID: " + id);
        return repository.findById(id).orElse(null);
    }

    public List<Product> getAllProducts() {
        return repository.findAll();
    }

    @CachePut(value = "productCache", key = "#id")
    public Product updateProduct(Long id, Product product) {
        Optional<Product> existing = repository.findById(id);
        if (existing.isPresent()) {
            Product updated = existing.get();
            updated.setName(product.getName());
            updated.setPrice(product.getPrice());
            updated.setQuantity(product.getQuantity());
            return repository.save(updated);
        }
        return null;
    }

    @CacheEvict(value = "productCache", key = "#id")
    public void deleteProduct(Long id) {
        repository.deleteById(id);
    }
}