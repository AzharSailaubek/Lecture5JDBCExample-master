package com.company.models;

public class Medicine {
    private int id;
    private String name;
    private double price;
    private String manufacturer;

    public Medicine() {}

    public Medicine(String name, double price, String manufacturer) {
        this.name = name;
        this.price = price;
        this.manufacturer = manufacturer;
    }

    public Medicine(int id, String name, double price, String manufacturer) {
        this(name, price, manufacturer);
        this.id = id;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public String getManufacturer() { return manufacturer; }

    @Override
    public String toString() {
        return id + " | " + name + " | " + price + " | " + manufacturer;
    }
}
