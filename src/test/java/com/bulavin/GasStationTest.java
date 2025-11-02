package com.bulavin;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class GasStationTest {

    @Test
    public void testDefaultConstructor() {
        GasStation station = new GasStation();
        assertEquals("Unknown Station", station.getName());
        assertEquals(0.0, station.getPetrol92().getPrice(), 0.001);
        assertEquals(0, station.getProducts().length);
    }

    @Test
    public void testCost() {
        Product petrol92 = new Product("92", 45);
        Product petrol95 = new Product("95", 48);
        Product petrol98 = new Product("98", 50);
        Product petrol100 = new Product("100", 52);
        Product diesel = new Product("ДТ", 40);
        Product[] products = new Product[0];

        GasStation station = new GasStation("Test", petrol92, petrol95,
                petrol98, petrol100, diesel, products);

        double expectedCost = (45 + 48 + 50 + 52 + 40) / 5.0;
        assertEquals(expectedCost, station.cost(), 0.001);
    }

    @Test
    public void testHasProduct() {
        Product testProduct = new Product("вода", 50);
        Product[] products = {testProduct, new Product("шоколадка", 70)};

        GasStation station = new GasStation();
        // Используем рефлексию для установки продуктов
        try {
            java.lang.reflect.Field productsField = GasStation.class.getDeclaredField("products");
            productsField.setAccessible(true);
            productsField.set(station, products);
        } catch (Exception e) {
            fail("Reflection failed: " + e.getMessage());
        }

        assertTrue(station.hasProduct(testProduct));
        assertFalse(station.hasProduct(new Product("несуществующий", 100)));
    }

    @Test
    public void testEquals() {
        Product petrol92 = new Product("92", 45);
        Product petrol95 = new Product("95", 48);
        Product[] products = new Product[0];

        GasStation station1 = new GasStation("Test", petrol92, petrol95,
                petrol92, petrol92, petrol92, products);
        GasStation station2 = new GasStation("Test", petrol92, petrol95,
                petrol92, petrol92, petrol92, products);
        GasStation station3 = new GasStation("Different", petrol92, petrol95,
                petrol92, petrol92, petrol92, products);

        assertTrue(station1.equals(station2));
        assertFalse(station1.equals(station3));
        assertFalse(station1.equals(null));
        assertTrue(station1.equals(station1));
    }

    @Test
    public void testDraw() {
        GasStation station = new GasStation();
        // Этот тест просто проверяет, что метод не выбрасывает исключение
        assertDoesNotThrow(() -> station.draw());
    }
}