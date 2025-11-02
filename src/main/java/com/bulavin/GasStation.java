package com.bulavin;

public class GasStation implements IDrawable {
    private String name;
    private Product petrol92;
    private Product petrol95;
    private Product petrol98;
    private Product petrol100;
    private Product diesel;
    private Product[] products;

    // Конструктор по умолчанию
    public GasStation() {
        this.name = "Unknown Station";
        this.petrol92 = new Product("92", 0.0);
        this.petrol95 = new Product("95", 0.0);
        this.petrol98 = new Product("98", 0.0);
        this.petrol100 = new Product("100", 0.0);
        this.diesel = new Product("ДТ", 0.0);
        this.products = new Product[0];
    }

    // Конструктор с параметрами
    public GasStation(String name, Product petrol92, Product petrol95,
                      Product petrol98, Product petrol100, Product diesel,
                      Product[] products) {
        this.name = name;
        this.petrol92 = petrol92;
        this.petrol95 = petrol95;
        this.petrol98 = petrol98;
        this.petrol100 = petrol100;
        this.diesel = diesel;
        this.products = products;
    }

    // Метод для вычисления средней стоимости бензина
    public double cost() {
        double total = petrol92.getPrice() + petrol95.getPrice() +
                petrol98.getPrice() + petrol100.getPrice() +
                diesel.getPrice();
        return total / 5;
    }

    // Метод для получения всех товаров на заправке
    public Product[] getAllProducts() {
        return products;
    }

    // Метод для проверки наличия товара
    public boolean hasProduct(Product product) {
        for (Product p : products) {
            if (p.equals(product)) {
                return true;
            }
        }
        return false;
    }

    // Метод toString
    @Override
    public String toString() {
        return "GasStation{name='" + name + "', petrol92=" + petrol92.getPrice() +
                ", petrol95=" + petrol95.getPrice() + ", petrol98=" + petrol98.getPrice() +
                ", petrol100=" + petrol100.getPrice() + ", diesel=" + diesel.getPrice() + "}";
    }

    // Метод equals
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        GasStation that = (GasStation) obj;
        return name.equals(that.name) &&
                petrol92.equals(that.petrol92) &&
                petrol95.equals(that.petrol95) &&
                petrol98.equals(that.petrol98) &&
                petrol100.equals(that.petrol100) &&
                diesel.equals(that.diesel);
    }

    // Реализация метода draw из интерфейса IDrawable
    @Override
    public void draw() {
        System.out.println("Автозаправка: " + name +
                ", 92: " + petrol92.getPrice() + " руб." +
                ", 95: " + petrol95.getPrice() + " руб." +
                ", 98: " + petrol98.getPrice() + " руб." +
                ", 100: " + petrol100.getPrice() + " руб." +
                ", ДТ: " + diesel.getPrice() + " руб.");
    }

    // Геттеры
    public String getName() { return name; }
    public Product getPetrol92() { return petrol92; }
    public Product getPetrol95() { return petrol95; }
    public Product getPetrol98() { return petrol98; }
    public Product getPetrol100() { return petrol100; }
    public Product getDiesel() { return diesel; }
    public Product[] getProducts() { return products; }
}