package by.gstu;

import by.gstu.model.CubicalPart;
import by.gstu.model.CylindricalPart;
import by.gstu.model.Dimensions;
import by.gstu.model.Part;
import by.gstu.model.SphericalPart;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Главный класс консольного приложения для демонстрации работы иерархии деталей.
 */
public class App {

    /**
     * Точка входа в программу.
     *
     * @param args аргументы командной строки
     */
    public static void main(String[] args) {
        // Создаем 10 объектов различных деталей (5 кубов, 4 цилиндра, 1 сфера)
        List<Part> parts = new ArrayList<>();
        parts.add(new CubicalPart("Корпус блока", "Сталь", 4.50, new Dimensions(120, 100, 80)));
        parts.add(new CubicalPart("Кронштейн", "Алюминий", 1.20, new Dimensions(60, 40, 30)));
        parts.add(new CubicalPart("Пластина опорная", "Сталь", 2.80, new Dimensions(150, 150, 15)));
        parts.add(new CubicalPart("Крышка редуктора", "Чугун", 5.10, new Dimensions(200, 180, 40)));
        parts.add(new CubicalPart("Проставка", "Пластик", 0.35, new Dimensions(50, 50, 20)));

        parts.add(new CylindricalPart("Вал приводной", "Сталь", 6.40, new Dimensions(45, 45, 300)));
        parts.add(new CylindricalPart("Втулка", "Бронза", 0.85, new Dimensions(30, 30, 40)));
        parts.add(new CylindricalPart("Штифт", "Сталь", 0.15, new Dimensions(10, 10, 50)));
        parts.add(new CylindricalPart("Поршень", "Алюминий", 1.90, new Dimensions(80, 80, 95)));

        // Деталь с уникальной формой ("Сфера" встречается только 1 раз)
        parts.add(new SphericalPart("Шарик подшипника", "Сталь", 0.45, new Dimensions(25, 25, 25)));

        System.out.println("1. Список всех деталей");
        for (int i = 0; i < parts.size(); i++) {
            System.out.printf("%2d. %s%n", i + 1, parts.get(i));
        }

        // Выводим общее количество деталей
        System.out.println("\n2. Общее количество деталей");
        System.out.println("Всего деталей: " + parts.size());

        // Считаем общий вес и количество деталей для каждой формы
        Map<String, Double> weightByShape = new LinkedHashMap<>();
        Map<String, Integer> countByShape = new LinkedHashMap<>();

        for (Part part : parts) {
            String shape = part.getShape();
            weightByShape.put(shape, weightByShape.getOrDefault(shape, 0.0) + part.getWeight());
            countByShape.put(shape, countByShape.getOrDefault(shape, 0) + 1);
        }

        System.out.println("\n3. Общий вес деталей одинаковой формы");
        for (Map.Entry<String, Double> entry : weightByShape.entrySet()) {
            String shape = entry.getKey();
            System.out.printf("Форма: %-8s | Кол-во: %d шт. | Общий вес: %.2f кг%n",
                    shape, countByShape.get(shape), entry.getValue());
        }

        // Ищем и выводим деталь, которая отличается своей формой
        System.out.println("\n4. Деталь, отличающаяся своей формой");
        for (Part part : parts) {
            if (countByShape.get(part.getShape()) == 1) {
                System.out.println(part);
            }
        }
    }
}