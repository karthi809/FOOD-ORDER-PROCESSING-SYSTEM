package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Product;
import com.examly.springapp.repository.ProductRepo;

@Service
public class ProductService {

    @Autowired
    private ProductRepo repo;

    public Product saveProduct(Product product) {
        return repo.save(product);
    }

    public List<Product> getAllProducts() {
        return repo.findAll();
    }

    public Optional<Product> getProductById(Long productId) {
        return repo.findById(productId);
    }

    public Optional<Product> updateProduct(Long productId, Product updatedProduct) {
        Optional<Product> existingOpt = repo.findById(productId);

        if (existingOpt.isPresent()) {
            Product existing = existingOpt.get();
            existing.setProductName(updatedProduct.getProductName());
            existing.setDescription(updatedProduct.getDescription());
            existing.setPrice(updatedProduct.getPrice());
            existing.setStockQuantity(updatedProduct.getStockQuantity());

            return Optional.of(repo.save(existing));
        }
        return Optional.empty();
    }

    public boolean deleteProduct(Long productId) {
        if (repo.existsById(productId)) {
            repo.deleteById(productId);
            return true;
        }
        return false;
    }
}

