package com.example.demo.service;

import com.example.demo.model.Product;
import com.example.demo.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public Product create(Product product) { return productRepository.save(product); }

    public List<Product> list() { return productRepository.findAll(); }

    public Product get(Long id) { return productRepository.findById(id).orElse(null); }

    public void delete(Long id) { productRepository.deleteById(id); }
}

