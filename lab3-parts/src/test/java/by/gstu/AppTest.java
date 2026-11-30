package by.gstu;

import by.gstu.model.CubicalPart;
import by.gstu.model.CylindricalPart;
import by.gstu.model.Dimensions;
import by.gstu.model.Part;
import by.gstu.model.SphericalPart;
import org.junit.Test;
import static org.junit.Assert.assertEquals;

/**
 * Модульные тесты для проверки иерархии деталей.
 */
public class AppTest {

    /**
     * Проверка создания деталей разных форм и корректности возвращаемых параметров.
     */
    @Test
    public void testPartShapesAndWeight() {
        Part cube = new CubicalPart("Корпус", "Сталь", 3.5, new Dimensions(10, 10, 10));
        Part cylinder = new CylindricalPart("Вал", "Сталь", 2.0, new Dimensions(5, 5, 20));
        Part sphere = new SphericalPart("Шарик", "Сталь", 0.5, new Dimensions(2, 2, 2));

        assertEquals("Куб", cube.getShape());
        assertEquals("Цилиндр", cylinder.getShape());
        assertEquals("Сфера", sphere.getShape());
        assertEquals(3.5, cube.getWeight(), 0.001);
    }
}