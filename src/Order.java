import java.util.ArrayList;
import java.util.List;

public class Order {
    private int orderId;
    private List<Product> products = new ArrayList<>();

    public Order(int orderId) {
        this.orderId = orderId;
    }

    public int getOrderId() {
        return orderId;
    }

    public void addProduct(Product product) {
        products.add(product);
    }

    public double getTotalPrice() {
        double total = 0;
        for (Product p : products) {
            total += p.getPrice();
        }
        return total;
    }

    public void display() {
        if (products.isEmpty()) {
            System.out.println("Don hang rong.");
            return;
        }
        for (Product p : products) {
            System.out.println(p);
        }
        System.out.println("Tong tien: " + getTotalPrice());
    }
}
