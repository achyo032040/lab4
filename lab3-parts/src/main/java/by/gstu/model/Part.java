package by.gstu.model;

/**
 * Абстрактный базовый класс для описания детали.
 * Хранит общие свойства: наименование, материал, вес и размеры.
 */
public abstract class Part {
    private final String name;
    private final String material;
    private final double weight;
    private final Dimensions dimensions; // Композиция

    /**
     * Базовый конструктор детали.
     *
     * @param name       название детали
     * @param material   материал изготовления
     * @param weight     вес детали (кг)
     * @param dimensions габаритные размеры детали
     */
    public Part(String name, String material, double weight, Dimensions dimensions) {
        this.name = name;
        this.material = material;
        this.weight = weight;
        this.dimensions = dimensions;
    }

    /**
     * Возвращает форму детали.
     * Реализуется конкретными классами-наследниками.
     *
     * @return название формы детали
     */
    public abstract String getShape();

    /** @return название детали */
    public String getName() {
        return name;
    }

    /** @return материал детали */
    public String getMaterial() {
        return material;
    }

    /** @return вес детали (кг) */
    public double getWeight() {
        return weight;
    }

    /** @return объект размеров детали */
    public Dimensions getDimensions() {
        return dimensions;
    }

    @Override
    public String toString() {
        return String.format("%-18s | Форма: %-8s | Материал: %-9s | Вес: %5.2f кг | Размер: %s",
                name, getShape(), material, weight, dimensions);
    }
}