package shop;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Товар інтернет-магазину.
 * Lombok: @Data — гетери/сетери, equals/hashCode; @Builder — створення товару через білдер;
 * @NoArgsConstructor/@AllArgsConstructor — конструктори.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Product {
    private int id;
    private String name;
    private double price;
    private String description;
    private Category category;

    /** Зручний для користувача вивід товару в консоль. */
    @Override
    public String toString() {
        return "[" + id + "] " + name + " — " + price + " грн\n" +
               "    Категорія: " + (category != null ? category.getName() : "Без категорії") + "\n" +
               "    Опис: " + description;
    }
}
