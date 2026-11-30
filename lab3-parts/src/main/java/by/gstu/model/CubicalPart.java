package by.gstu.model;

/**
 * Класс, описывающий деталь кубической (прямоугольной) формы.
 */
public class CubicalPart extends Part {

    /**
     * Конструктор кубической детали.
     *
     * @param name       название детали
     * @param material   материал изготовления
     * @param weight     вес детали (кг)
     * @param dimensions габаритные размеры детали
     */
    public CubicalPart(String name, String material, double weight, Dimensions dimensions) {
        super(name, material, weight, dimensions);
    }

    @Override
    public String getShape() {
        return "Куб";
    }
}