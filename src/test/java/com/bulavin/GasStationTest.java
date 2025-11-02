package com.bulavin;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

class GasStationTest {

    private GasStation defaultStation;
    private GasStation customStation;
    private Product[] testProducts;

    @BeforeEach
    void setUp() {
        defaultStation = new GasStation();

        testProducts = new Product[]{
                new Product("Water", 50.0),
                new Product("Chocolate", 70.0)
        };

        customStation = new GasStation(
                "TestStation",
                new Product("92", 45.0),
                new Product("95", 48.0),
                new Product("98", 50.0),
                new Product("100", 52.0),
                new Product("Diesel", 40.0),
                testProducts
        );
    }

    @Test
    void testDefaultConstructor() {
        assertEquals("Unknown Station", defaultStation.getName());
        assertNotNull(defaultStation.getPetrol92());
        assertNotNull(defaultStation.getPetrol95());
        assertNotNull(defaultStation.getPetrol98());
        assertNotNull(defaultStation.getPetrol100());
        assertNotNull(defaultStation.getDiesel());
        assertNotNull(defaultStation.getAllProducts());
        assertEquals(0, defaultStation.getAllProducts().length);
    }

    @Test
    void testParameterizedConstructor() {
        assertEquals("TestStation", customStation.getName());
        assertEquals(45.0, customStation.getPetrol92().getPrice(), 0.001);
        assertEquals(48.0, customStation.getPetrol95().getPrice(), 0.001);
        assertEquals(50.0, customStation.getPetrol98().getPrice(), 0.001);
        assertEquals(52.0, customStation.getPetrol100().getPrice(), 0.001);
        assertEquals(40.0, customStation.getDiesel().getPrice(), 0.001);
        assertEquals(2, customStation.getAllProducts().length);
    }

    @Test
    void testCostCalculation() {
        double expectedCost = (45.0 + 48.0 + 50.0 + 52.0 + 40.0) / 5.0;
        assertEquals(expectedCost, customStation.cost(), 0.001);
    }

    @Test
    void testHasProductWithExistingProduct() {
        Product existingProduct = new Product("Water", 50.0);
        assertTrue(customStation.hasProduct(existingProduct));
    }

    @Test
    void testHasProductWithNonExistingProduct() {
        Product nonExistingProduct = new Product("NonExisting", 100.0);
        assertFalse(customStation.hasProduct(nonExistingProduct));
    }

    @Test
    void testGetAllProducts() {
        Product[] products = customStation.getAllProducts();
        assertNotNull(products);
        assertEquals(2, products.length);
        assertEquals("Water", products[0].getName());
        assertEquals("Chocolate", products[1].getName());
    }

    @Test
    void testEqualsWithSameValues() {
        GasStation sameStation = new GasStation(
                "TestStation",
                new Product("92", 45.0),
                new Product("95", 48.0),
                new Product("98", 50.0),
                new Product("100", 52.0),
                new Product("Diesel", 40.0),
                testProducts
        );

        assertEquals(customStation, sameStation);
    }

    @Test
    void testEqualsWithDifferentName() {
        GasStation differentStation = new GasStation(
                "DifferentStation",
                new Product("92", 45.0),
                new Product("95", 48.0),
                new Product("98", 50.0),
                new Product("100", 52.0),
                new Product("Diesel", 40.0),
                testProducts
        );

        assertNotEquals(customStation, differentStation);
    }

    @Test
    void testEqualsWithNull() {
        assertNotEquals(null, customStation);
    }

    @Test
    void testToString() {
        String result = customStation.toString();
        assertTrue(result.contains("GasStation"));
        assertTrue(result.contains("TestStation"));
    }

    @Test
    void testDrawMethodDoesNotThrowException() {
        assertDoesNotThrow(() -> customStation.draw());
    }
}