package shop;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Категорія товарів (наприклад, "Електроніка", "Аксесуари").
 * Lombok генерує гетери, сетери, equals/hashCode та конструктори.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Category {
    private int id;
    private String name;

    /** Для виводу в меню достатньо назви категорії. */
    @Override
    public String toString() {
        return name;
    }
}
