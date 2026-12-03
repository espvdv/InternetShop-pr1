package shop;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import lombok.Getter;
import lombok.Setter;

/**
 * Замовлення: список товарів з кошика, загальна сума, дата та статус.
 * Lombok генерує гетери для всіх полів і сетер лише для статусу
 * (склад і сума замовлення після оформлення не змінюються).
 */
@Getter
public class Order {
    private static final DateTimeFormatter FORMAT = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm");

    private final List<Product> products;
    private final double totalPrice;
    private final LocalDateTime createdAt;
    @Setter
    private String status;

    public Order(Cart cart) {
        this.products = new ArrayList<>(cart.getProducts());
        this.totalPrice = cart.getTotalPrice();
        this.createdAt = LocalDateTime.now();
        this.status = "Нове";
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Дата: ").append(createdAt.format(FORMAT)).append("\n");
        for (Product product : products) {
            sb.append(product).append("\n\n");
        }
        sb.append("-----------------------\n");
        sb.append("Сума: ").append(totalPrice).append(" грн | Статус: ").append(status);
        return sb.toString();
    }
}
