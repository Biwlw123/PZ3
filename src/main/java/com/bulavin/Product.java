package com.bulavin;

public class Product implements IDrawable {
    private String name;
    private double price;

    // Конструктор по умолчанию
    public Product() {
        this.name = "Unknown";
        this.price = 0.0;
    }

    // Конструктор с параметрами
    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    // Геттеры и сеттеры
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    // Метод toString
    @Override
    public String toString() {
        return "Product{name='" + name + "', price=" + price + "}";
    }

    // Метод equals
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        Product product = (Product) obj;
        return Double.compare(product.price, price) == 0 &&
                name.equals(product.name);
    }

    // Реализация метода draw из интерфейса IDrawable
    @Override
    public void draw() {
        System.out.println("Товар: " + name + ", цена: " + price + " руб.");
    }
}