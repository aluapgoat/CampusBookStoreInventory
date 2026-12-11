package model;

public class Product {

    private String sku;
    private String name;
    private double price;
    private int quantity;

    public Product(String sku, String name, double price, int quantity) {
        this.sku = sku;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public Product(Product other) {
        this.sku = other.sku;
        this.name = other.name;
        this.price = other.price;
        this.quantity = other.quantity;
    }

    public String getSku() {
        return sku;
    }

    public void setSku(String sku) {
        this.sku = sku;
    }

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

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return String.format("SKU: %s | Name: %s | Price: $%.2f | Quantity: %d",
                sku, name, price, quantity);
    }
}