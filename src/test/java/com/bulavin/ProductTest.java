package com.bulavin;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

class ProductTest {

    private Product defaultProduct;
    private Product customProduct;

    @BeforeEach
    void setUp() {
        defaultProduct = new Product();
        customProduct = new Product("TestProduct", 100.0);
    }

    @Test
    void testDefaultConstructor() {
        assertEquals("Unknown", defaultProduct.getName());
        assertEquals(0.0, defaultProduct.getPrice(), 0.001);
    }

    @Test
    void testParameterizedConstructor() {
        assertEquals("TestProduct", customProduct.getName());
        assertEquals(100.0, customProduct.getPrice(), 0.001);
    }

    @Test
    void testSetters() {
        Product product = new Product();
        product.setName("NewName");
        product.setPrice(150.0);

        assertEquals("NewName", product.getName());
        assertEquals(150.0, product.getPrice(), 0.001);
    }

    @Test
    void testToString() {
        String result = customProduct.toString();
        assertTrue(result.contains("TestProduct"));
        assertTrue(result.contains("100.0"));
    }

    @Test
    void testEqualsWithSameValues() {
        Product sameProduct = new Product("TestProduct", 100.0);
        assertEquals(customProduct, sameProduct);
    }

    @Test
    void testEqualsWithDifferentName() {
        Product differentProduct = new Product("Different", 100.0);
        assertNotEquals(customProduct, differentProduct);
    }

    @Test
    void testEqualsWithDifferentPrice() {
        Product differentProduct = new Product("TestProduct", 200.0);
        assertNotEquals(customProduct, differentProduct);
    }

    @Test
    void testEqualsWithNull() {
        assertNotEquals(null, customProduct);
    }

    @Test
    void testEqualsWithSelf() {
        assertEquals(customProduct, customProduct);
    }

    @Test
    void testDrawMethodDoesNotThrowException() {
        assertDoesNotThrow(() -> customProduct.draw());
    }
}