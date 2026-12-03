package shop;

import java.util.ArrayList;
import java.util.List;

import lombok.NoArgsConstructor;

/**
 * Кошик покупця. Містить бізнес-логіку (додавання, видалення, підрахунок суми),
 * тому методи написані вручну; конструктор генерує Lombok.
 */
@NoArgsConstructor
public class Cart {
    private final List<Product> products = new ArrayList<>();

    public void addProduct(Product product) {
        products.add(product);
    }

    public void removeProduct(Product product) {
        products.remove(product);
    }

    public double getTotalPrice() {
        double total = 0;
        for (Product product : products) {
            total += product.getPrice();
        }
        return total;
    }

    /** Повертає копію списку, щоб зовнішній код не міг змінити кошик напряму. */
    public List<Product> getProducts() {
        return new ArrayList<>(products);
    }

    public void clear() {
        products.clear();
    }

    public boolean isEmpty() {
        return products.isEmpty();
    }

    @Override
    public String toString() {
        if (products.isEmpty()) {
            return "Кошик порожній.";
        }
        StringBuilder sb = new StringBuilder("=== ВАШ КОШИК ===\n");
        for (Product product : products) {
            sb.append(product).append("\n\n");
        }
        sb.append("-----------------------\n");
        sb.append("Загальна вартість: ").append(getTotalPrice()).append(" грн");
        return sb.toString();
    }
}
