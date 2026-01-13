package com.boot.billingsoftware.service;

import com.boot.billingsoftware.model.Product;
import com.boot.billingsoftware.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository repo;

    public ProductService(ProductRepository repo) {
        this.repo = repo;
    }

    public void addProduct(Product product) {
        repo.save(product);
    }

    public List<Product> getAllProducts() {
        return repo.findAll();
    }

    public Product getProductById(int id) {
        return repo.findById(id);
    }

    public void updateProduct(int id, Product newProduct) {
        Product existing = repo.findById(id);
        if (existing != null) {
            existing.setName(newProduct.getName());
            existing.setPrice(newProduct.getPrice());
            existing.setGstPercentage(newProduct.getGstPercentage());
            existing.setStockQuantity(newProduct.getStockQuantity());
        }
    }

    public void deleteProduct(int id) {
        repo.deleteById(id);
    }
}
