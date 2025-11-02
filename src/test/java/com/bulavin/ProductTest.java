package com.bulavin;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ProductTest {

    @Test
    public void testDefaultConstructor() {
        Product product = new Product();
        assertEquals("Unknown", product.getName());
        assertEquals(0.0, product.getPrice(), 0.001);
    }

    @Test
    public void testParameterizedConstructor() {
        Product product = new Product("Test", 100.0);
        assertEquals("Test", product.getName());
        assertEquals(100.0, product.getPrice(), 0.001);
    }

    @Test
    public void testToString() {
        Product product = new Product("Test", 100.0);
        String expected = "Product{name='Test', price=100.0}";
        assertEquals(expected, product.toString());
    }

    @Test
    public void testEquals() {
        Product product1 = new Product("Test", 100.0);
        Product product2 = new Product("Test", 100.0);
        Product product3 = new Product("Different", 100.0);
        Product product4 = new Product("Test", 200.0);

        assertTrue(product1.equals(product2));
        assertFalse(product1.equals(product3));
        assertFalse(product1.equals(product4));
        assertFalse(product1.equals(null));
        assertTrue(product1.equals(product1));
    }

    @Test
    public void testDraw() {
        Product product = new Product("Test", 100.0);
        // Этот тест просто проверяет, что метод не выбрасывает исключение
        assertDoesNotThrow(() -> product.draw());
    }
}