package pharmacy;

import java.time.LocalDate;

public class Medicine {
    private int id;
    private String name;
    private String category;
    private int quantity;
    private double price;
    private LocalDate expiryDate;
    private String supplier;

    public Medicine() {}

    public Medicine(int id, String name, String category, int quantity,
                    double price, LocalDate expiryDate, String supplier) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.quantity = quantity;
        this.price = price;
        this.expiryDate = expiryDate;
        this.supplier = supplier;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getCategory() { return category; }
    public int getQuantity() { return quantity; }
    public double getPrice() { return price; }
    public LocalDate getExpiryDate() { return expiryDate; }
    public String getSupplier() { return supplier; }

    public void setId(int id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setCategory(String category) { this.category = category; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public void setPrice(double price) { this.price = price; }
    public void setExpiryDate(LocalDate expiryDate) { this.expiryDate = expiryDate; }
    public void setSupplier(String supplier) { this.supplier = supplier; }

    public boolean isExpired() {
        return expiryDate.isBefore(LocalDate.now());
    }

    public boolean isExpiringSoon(int days) {
        return !isExpired() && expiryDate.isBefore(LocalDate.now().plusDays(days));
    }

    public boolean isLowStock(int threshold) {
        return quantity <= threshold;
    }
}