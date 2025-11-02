package com.bulavin;

public class Main {
    public static void main(String[] args) {
        // Задание 5: Создание массива товаров
        Product[] products = {
                new Product("вода", 50),
                new Product("шоколадка", 70),
                new Product("еда", 150),
                new Product("средства для мытья машины", 200),
                new Product("зарядки в машину", 300)
        };

        System.out.println("=== Задание 5: Массив товаров ===");
        for (Product product : products) {
            System.out.println(product.toString());
        }

        // Задание 6: Создание массива автозаправок
        GasStation[] stations = {
                new GasStation("Station 1",
                        new Product("92", 45), new Product("95", 48),
                        new Product("98", 50), new Product("100", 52),
                        new Product("ДТ", 40), products),

                new GasStation("Station 2",
                        new Product("92", 46), new Product("95", 49),
                        new Product("98", 51), new Product("100", 53),
                        new Product("ДТ", 41), products),

                new GasStation("Station 3",
                        new Product("92", 44), new Product("95", 47),
                        new Product("98", 49), new Product("100", 51),
                        new Product("ДТ", 39), products)
        };

        System.out.println("\n=== Задание 6: Средняя стоимость бензина ===");
        double totalAverage = 0;
        for (GasStation station : stations) {
            double stationAverage = station.cost();
            totalAverage += stationAverage;
            System.out.println(station.getName() + ": " + stationAverage + " руб.");
        }
        System.out.println("Общая средняя стоимость: " + (totalAverage / stations.length) + " руб.");

        // Задание 7-8: Массив IDrawable и вызов метода draw()
        System.out.println("\n=== Задание 7-8: Рисование объектов ===");
        IDrawable[] drawables = new IDrawable[products.length + stations.length];

        // Копируем товары
        for (int i = 0; i < products.length; i++) {
            drawables[i] = products[i];
        }

        // Копируем автозаправки
        for (int i = 0; i < stations.length; i++) {
            drawables[products.length + i] = stations[i];
        }

        // Вызываем метод draw() для всех объектов
        for (IDrawable drawable : drawables) {
            drawable.draw();
        }

        // Дополнительные задания
        System.out.println("\n=== Дополнительное задание 1: Товары на заправках ===");
        for (GasStation station : stations) {
            System.out.println("Товары на заправке " + station.getName() + ":");
            for (Product product : station.getAllProducts()) {
                product.draw();
            }
        }

        System.out.println("\n=== Дополнительное задание 2: Товары до 100 руб. ===");
        // Фильтрация товаров по цене <= 100
        int affordableCount = 0;
        for (Product product : products) {
            if (product.getPrice() <= 100) {
                affordableCount++;
            }
        }

        Product[] affordableProducts = new Product[affordableCount];
        int index = 0;
        for (Product product : products) {
            if (product.getPrice() <= 100) {
                affordableProducts[index++] = product;
            }
        }

        for (Product product : affordableProducts) {
            product.draw();
        }

        System.out.println("\n=== Дополнительное задание 3: Проверка наличия товара ===");
        Product testProduct = new Product("вода", 50);
        for (GasStation station : stations) {
            boolean hasProduct = station.hasProduct(testProduct);
            System.out.println("Заправка " + station.getName() +
                    " имеет товар 'вода': " + hasProduct);
        }
    }
}