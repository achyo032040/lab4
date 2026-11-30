package by.gstu.model;

/**
 * Класс, описывающий габаритные размеры детали (композиция для класса Part).
 */
public class Dimensions {
    private final double length;
    private final double width;
    private final double height;

    /**
     * Конструктор создания объекта размеров.
     *
     * @param length длина детали (мм)
     * @param width  ширина детали (мм)
     * @param height высота детали (мм)
     */
    public Dimensions(double length, double width, double height) {
        this.length = length;
        this.width = width;
        this.height = height;
    }

    /** @return длина детали (мм) */
    public double getLength() {
        return length;
    }

    /** @return ширина детали (мм) */
    public double getWidth() {
        return width;
    }

    /** @return высота детали (мм) */
    public double getHeight() {
        return height;
    }

    @Override
    public String toString() {
        return String.format("%.1f x %.1f x %.1f мм", length, width, height);
    }
}