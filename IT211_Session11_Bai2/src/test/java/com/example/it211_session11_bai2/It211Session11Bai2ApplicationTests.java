package com.example.it211_session11_bai2;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

public class It211Session11Bai2ApplicationTests {

    @Mock
    private It211Session11Bai2Application.ProductRepository productRepository;
    private It211Session11Bai2Application productService;
    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        productService = new It211Session11Bai2Application(productRepository);
    }
    @Test
    void shouldAddStockSuccessfully() {
        It211Session11Bai2Application.Product product =
                new It211Session11Bai2Application.Product("P001", 10);
        when(productRepository.findById("P001"))
                .thenReturn(Optional.of(product));
        int result = productService.updateStock("P001", 5);
        assertThat(result).isEqualTo(15);
        verify(productRepository).save(product);
    }
    @Test
    void shouldSubtractStockSuccessfully() {
        It211Session11Bai2Application.Product product =
                new It211Session11Bai2Application.Product("P001", 20);
        when(productRepository.findById("P001"))
                .thenReturn(Optional.of(product));
        int result = productService.updateStock("P001", -5);
        assertThat(result).isEqualTo(15);
        verify(productRepository).save(product);
    }

    @Test
    void shouldThrowExceptionWhenStockBecomesNegative() {
        It211Session11Bai2Application.Product product =
                new It211Session11Bai2Application.Product("P001", 5);
        when(productRepository.findById("P001"))
                .thenReturn(Optional.of(product));
        assertThatThrownBy(() ->
                productService.updateStock("P001", -10))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Resulting stock would be negative");
        verify(productRepository, never()).save(any());
    }

    @Test
    void shouldThrowExceptionWhenProductNotFound() {
        when(productRepository.findById("P999")).thenReturn(Optional.empty());
        assertThatThrownBy(() ->
                productService.updateStock("P999", 5))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Product not found with ID: P999");
        verify(productRepository, never()).save(any());
    }

    @Test
    void shouldCallSaveAfterUpdatingStock() {
        It211Session11Bai2Application.Product product =
                new It211Session11Bai2Application.Product("P001", 10);
        when(productRepository.findById("P001")).thenReturn(Optional.of(product));
        productService.updateStock("P001", 5);
        verify(productRepository, times(1)).save(product);
    }
}