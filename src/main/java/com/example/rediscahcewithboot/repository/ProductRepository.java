package com.example.rediscahcewithboot.repository;

import com.example.rediscahcewithboot.model.Product;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;


@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
}

/*
@Repository
public class ProductRepository {
    private final Map<String, Product> store = new HashMap<>();

    public Product save(Product product) {
        store.put(product.getId(), product);
        return product;
    }

    public Product findById(String id) {
        return store.get(id);
    }

    public List<Product> findAll() {
        return new ArrayList<>(store.values());
    }

    public Product update(String id, Product product) {
        store.put(id, product);
        return product;
    }

    public void delete(String id) {
        store.remove(id);
    }

    public boolean exists(String id) {
        return store.containsKey(id);
    }
} */