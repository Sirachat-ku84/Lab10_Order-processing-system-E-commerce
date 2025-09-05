package DataModels;
import java.util.List;

public record Order(String orderID, List<Product> Product, String customerEmail) {
    public double getTotalPrice(){
        double total = 0;
        for (Product product : Product) {
            total += product.price();
        }
        return total;
    }
}
