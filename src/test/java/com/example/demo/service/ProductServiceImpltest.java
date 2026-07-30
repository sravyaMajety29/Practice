package com.example.demo.service;

import com.example.demo.model.Product;
import com.example.demo.repository.ProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ProductServiceImpltest {
    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private ProductServiceImpl service;

    private Product laptop;

    @BeforeEach
    void setUp() {
        laptop = new Product(1L, "Laptop", 1000);
    }

    @Test
    @DisplayName("getProducts returns all products from repository")
    void getProducts_returnsAll() {
        when(productRepository.findAll()).thenReturn(List.of(laptop, new Product(2L, "Mouse", 25)));

        //when
        var result = service.getProducts();

        //then
        assertThat(result).extracting(Product::prodName).containsExactly("Laptop", "Mouse");
        verify(productRepository).findAll();
    }

    @Test
    @DisplayName("getProdById returns product when repository finds it")
    void getProdById_returnsProduct() {
        when(productRepository.findById(1L)).thenReturn(java.util.Optional.of(laptop));

        //when
        var result = service.getProdById(1L);

        //then
        assertThat(result).isPresent();
        assertThat(result).hasValueSatisfying(product -> {
            assertThat(product.prodId()).isEqualTo(1L);
            assertThat(product.prodName()).isEqualTo("Laptop");
            assertThat(product.price()).isEqualTo(1000);
        });
        verify(productRepository).findById(1L);
    }

    @Test
    @DisplayName("addProduct saves and returns a product when name is unique")
    void addProduct_uniqueName_saveAndReturns(){
        when(productRepository.findByName("Laptop")).thenReturn(Optional.empty());
        when(productRepository.save(any(Product.class))).thenReturn(laptop);
        
        var result=service.addProduct(new Product(null,"Laptop",1500));

        assertThat(result).isNotNull();
        assertThat(result.prodName()).isEqualTo("Laptop");
        verify(productRepository).save(any(Product.class));
    }
}
