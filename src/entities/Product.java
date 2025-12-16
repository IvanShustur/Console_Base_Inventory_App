package entities;

import java.util.PrimitiveIterator;

public class Product {
    private String name;
    private double price;
    private int id;
    private String description;
    public Supplier supplier;

    public Product(String name, double price, int id, String description, Supplier supplier) {
        this.name = name;
        this.price = price;
        this.id = id;
        this.description = description;
        this.supplier = supplier;
    }

    public Product() {
    }
    ;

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

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Supplier getSupplier() {
        return supplier;
    }

    public void setSupplier(Supplier supplier) {
        this.supplier = supplier;
    }

    @Override
    public String toString() {
        return "Product{" +
                "name='" + name + '\'' +
                ", price=" + price +
                ", id=" + id +
                ", description='" + description + '\'' +
                ", supplier=" + supplier +
                '}';
    }
}
