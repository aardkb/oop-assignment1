public class Smartphone {
    private static int nextId = 1;
    private final int id;
    private String model;
    private double price;
    private boolean available;

    public Smartphone(String model, double price) {
        setModel(model);
        setPrice(price);
        this.id = nextId++;
        this.available = true;
    }

    public Smartphone(String model) {
        this(model, 100000);
    }

    public int getId() {
        return id;
    }

    public String getModel() {
        return model;
    }

    public double getPrice() {
        return price;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setModel(String model) {
        if (model == null || model.isEmpty()) {
            throw new IllegalArgumentException("Model must not be empty");
        }
        this.model = model;
    }

    public void setPrice(double price) {
        if (price <= 0) {
            throw new IllegalArgumentException("Price must be positive");
        }
        this.price = price;
    }

    public boolean sell() {
        if (!available) return false;
        available = false;
        return true;
    }

    public void restock() {
        available = true;
    }

    public void applyDiscount(int percent) {
        if (percent < 0 || percent > 90) {
            throw new IllegalArgumentException("Discount must be from 0 to 90");
        }
        price = price - price * percent / 100;
    }

    @Override
    public String toString() {
        return id + ". " + model + ", price: " + price + ", available: " + available;
    }
}