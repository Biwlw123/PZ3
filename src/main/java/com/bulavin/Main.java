package com.bulavin;

public class Main {
    public static void main(String[] args) {
        try {
            // Задание 5: Массив товаров
            System.out.println("=== ЗАДАНИЕ 5: Массив товаров ===");
            Product[] products = createProducts();
            printProducts(products);

            // Задание 6: Массив автозаправок с ценами на бензин
            System.out.println("\n=== ЗАДАНИЕ 6: Автозаправки с ценами на бензин ===");
            GasStation[] stations = createGasStations(products);
            printGasStationsInfo(stations);

            // Задания 7-8: Интерфейс IDrawable
            System.out.println("\n=== ЗАДАНИЯ 7-8: Интерфейс IDrawable ===");
            testIDrawableInterface(products, stations);

            // Дополнительные задания
            System.out.println("\n=== ДОПОЛНИТЕЛЬНЫЕ ЗАДАНИЯ ===");
            executeAdditionalTasks(products, stations);

        } catch (Exception e) {
            System.out.println("Ошибка выполнения: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // Метод для задания 5: Создание массива товаров
    private static Product[] createProducts() {
        return new Product[] {
                new Product("вода", 50),
                new Product("шоколадка", 70),
                new Product("еда", 150),
                new Product("средства для мытья машины", 200),
                new Product("зарядки в машину", 300)
        };
    }

    // Метод для задания 6: Создание массива автозаправок
    private static GasStation[] createGasStations(Product[] products) {
        return new GasStation[] {
                new GasStation("АЗС 'Нефть-Стандарт'",
                        new Product("92", 45.50),
                        new Product("95", 48.80),
                        new Product("98", 52.30),
                        new Product("100", 55.90),
                        new Product("ДТ", 49.20),
                        products),

                new GasStation("АЗС 'Эко-Топливо'",
                        new Product("92", 46.20),
                        new Product("95", 49.50),
                        new Product("98", 53.10),
                        new Product("100", 56.70),
                        new Product("ДТ", 50.00),
                        products)
        };
    }

    // Метод для задания 5: Вывод товаров
    private static void printProducts(Product[] products) {
        for (Product product : products) {
            System.out.println(product.toString());
        }
    }

    // Метод для задания 6: Вывод информации о заправках
    private static void printGasStationsInfo(GasStation[] stations) {
        System.out.println("Цены на бензин на автозаправках:");
        System.out.println("=================================");

        double totalAverageAllStations = 0;

        for (GasStation station : stations) {
            double stationAverage = station.cost();
            totalAverageAllStations += stationAverage;

            System.out.printf("%s:%n", station.getName());
            System.out.printf("  92: %.1f руб. | 95: %.1f руб. | 98: %.1f руб. | 100: %.1f руб. | ДТ: %.1f руб.%n",
                    station.getPetrol92().getPrice(),
                    station.getPetrol95().getPrice(),
                    station.getPetrol98().getPrice(),
                    station.getPetrol100().getPrice(),
                    station.getDiesel().getPrice());
            System.out.printf("  Средняя цена: %.2f руб.%n%n", stationAverage);
        }

        System.out.printf("ОБЩАЯ СРЕДНЯЯ СТОИМОСТЬ ПО ВСЕМ АЗС: %.2f руб.%n",
                totalAverageAllStations / stations.length);
    }

    // Метод для заданий 7-8: Тестирование интерфейса IDrawable
    private static void testIDrawableInterface(Product[] products, GasStation[] stations) {
        System.out.println("Вызов метода draw() для всех объектов:");
        System.out.println("----------------------------------------");

        IDrawable[] drawables = new IDrawable[products.length + stations.length];

        // Копируем товары
        for (int i = 0; i < products.length; i++) {
            drawables[i] = products[i];
        }

        // Копируем автозаправки
        for (int i = 0; i < stations.length; i++) {
            drawables[products.length + i] = stations[i];
        }

        // Вызываем draw() для всех объектов
        for (IDrawable item : drawables) {
            item.draw();
        }
    }

    // Метод для дополнительных заданий
    private static void executeAdditionalTasks(Product[] products, GasStation[] stations) {
        // Доп. задание 1: Товары на заправках
        System.out.println("\n1. Товары на заправках:");
        for (GasStation station : stations) {
            System.out.println("\nЗаправка: " + station.getName());
            Product[] stationProducts = station.getAllProducts();
            if (stationProducts.length > 0) {
                for (Product product : stationProducts) {
                    System.out.print("  - ");
                    product.draw();
                }
            } else {
                System.out.println("  Нет товаров");
            }
        }

        // Доп. задание 2: Товары до 100 руб.
        System.out.println("\n2. Товары стоимостью до 100 руб.:");
        boolean foundAffordable = false;
        for (Product product : products) {
            if (product.getPrice() <= 100) {
                product.draw();
                foundAffordable = true;
            }
        }
        if (!foundAffordable) {
            System.out.println("  Нет товаров до 100 руб.");
        }

        // Доп. задание 3: Проверка наличия товара
        System.out.println("\n3. Проверка наличия товаров:");
        Product testProduct1 = new Product("вода", 50);
        Product testProduct2 = new Product("несуществующий", 999);

        for (GasStation station : stations) {
            boolean hasWater = station.hasProduct(testProduct1);
            boolean hasFake = station.hasProduct(testProduct2);
            System.out.printf("%s: есть 'вода' - %s, есть 'несуществующий' - %s%n",
                    station.getName(), hasWater, hasFake);
        }
    }
}