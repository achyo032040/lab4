package by.gstu.model;

/**
 * Класс, описывающий деталь сферической формы.
 */
public class SphericalPart extends Part {

    /**
     * Конструктор сферической детали.
     *
     * @param name       название детали
     * @param material   материал изготовления
     * @param weight     вес детали (кг)
     * @param dimensions габаритные размеры детали
     */
    public SphericalPart(String name, String material, double weight, Dimensions dimensions) {
        super(name, material, weight, dimensions);
    }

    @Override
    public String getShape() {
        return "Сфера";
    }
}