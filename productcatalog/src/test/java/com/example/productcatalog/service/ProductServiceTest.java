package com.example.productcatalog.service;

import com.example.productcatalog.dto.ProductRequestDTO;
import com.example.productcatalog.model.Category;
import com.example.productcatalog.model.Product;
import com.example.productcatalog.repository.CategoryRepository;
import com.example.productcatalog.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;

    @Mock
    private CategoryRepository categoryRepository;

    @InjectMocks
    private ProductService productService;

    @Test
    void shouldCreateProductSuccessfully() {

        // Arrange
        ProductRequestDTO dto = new ProductRequestDTO();
        dto.setName("iPhone");
        dto.setDescription("Apple phone");
        dto.setPrice(new BigDecimal("80000"));
        dto.setCategoryId(1L);

        Category category = new Category(1L, "Electronics");

        when(categoryRepository.findById(1L)).thenReturn(Optional.of(category));
        when(productRepository.save(any(Product.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        // Act
        var result = productService.create(dto);

        // Assert
        assertEquals("iPhone", result.getName());
        assertEquals("Electronics", result.getCategoryName());

        verify(productRepository, times(1)).save(any(Product.class));
    }
}
