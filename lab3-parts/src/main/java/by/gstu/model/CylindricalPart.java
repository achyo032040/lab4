package by.gstu.model;

/**
 * Класс, описывающий деталь цилиндрической формы.
 */
public class CylindricalPart extends Part {

    /**
     * Конструктор цилиндрической детали.
     *
     * @param name       название детали
     * @param material   материал изготовления
     * @param weight     вес детали (кг)
     * @param dimensions габаритные размеры детали
     */
    public CylindricalPart(String name, String material, double weight, Dimensions dimensions) {
        super(name, material, weight, dimensions);
    }

    @Override
    public String getShape() {
        return "Цилиндр";
    }
}