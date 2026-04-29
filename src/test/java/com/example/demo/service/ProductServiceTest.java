package com.example.demo.service;

import com.example.demo.model.Product;
import com.example.demo.repository.ProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;

    private ProductService productService;

    @BeforeEach
    void setUp() {
        productService = new ProductService(productRepository);
    }

    @Test
    void create_and_list_shouldWork() {
        Product p = new Product("P", "desc", 10.0);
        Product saved = new Product("P", "desc", 10.0);
        saved.setId(5L);
        when(productRepository.save(p)).thenReturn(saved);
        when(productRepository.findAll()).thenReturn(List.of(saved));

        Product res = productService.create(p);
        assertThat(res.getId()).isEqualTo(5L);

        var all = productService.list();
        assertThat(all).hasSize(1);
        assertThat(all.get(0).getId()).isEqualTo(5L);

        verify(productRepository).save(p);
        verify(productRepository, times(1)).findAll();
    }
}

