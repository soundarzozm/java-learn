package VendingMachine.Models;

import java.util.concurrent.atomic.AtomicInteger;

public class Item {
    private static final AtomicInteger ID_GENERATOR = new AtomicInteger(0);

    private final int id;
    private String name;
    private double price;

    public Item(String name, double price) {
        if (price < 0) throw new IllegalArgumentException("Price cannot be negative");
        if (name == null || name.isEmpty()) throw new IllegalArgumentException("Name required");

        this.id = ID_GENERATOR.getAndIncrement();
        this.name = name;
        this.price = price;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}
