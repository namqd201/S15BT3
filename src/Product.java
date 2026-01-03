public class Product {
    private int id;
    private String name;
    private double price;

    public Product(int id, String name, double price) {
        if (price <= 0) {
            throw new IllegalArgumentException("Gia san pham phai > 0");
        }
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }

    public void setName(String name) { this.name = name; }

    public void setPrice(double price) {
        if (price <= 0) {
            throw new IllegalArgumentException("Gia san pham phai > 0");
        }
        this.price = price;
    }

    @Override
    public String toString() {
        return "ID: " + id + " | Ten: " + name + " | Gia: " + price;
    }
}
