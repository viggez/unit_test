import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

public class TestWeightHelper {

    private final WeightHelper helper = new WeightHelper();

    @Test
    void calculateBMITypicalValidInput() {
        double bmi = helper.calculateBMI(170.0, 65.0);
        assertEquals(22.49134948096886, bmi, 0.000001);
    }

    @Test
    void calculateBMIWeightZeroBoundary() {
        double bmi = helper.calculateBMI(170.0, 0.0);
        assertEquals(0.0, bmi, 0.000001);
    }

    @Test
    void calculateBMIHeightZeroBoundaryThrows() {
        assertThrows(IllegalArgumentException.class, () -> helper.calculateBMI(0.0, 70.0));
    }

    @Test
    void calculateBMINegativeHeightInvalidPartitionThrows() {
        assertThrows(IllegalArgumentException.class, () -> helper.calculateBMI(-1.0, 70.0));
    }

    @Test
    void calculateBMINegativeWeightInvalidPartitionThrows() {
        assertThrows(IllegalArgumentException.class, () -> helper.calculateBMI(170.0, -1.0));
    }

    @Test
    void categoryUnderweightBelow185Boundary() {
        assertEquals("Underweight", helper.getBMICategory(100.0, 18.49));
    }

    @Test
    void categoryNormalAt185Boundary() {
        assertEquals("Normal weight", helper.getBMICategory(100.0, 18.5));
    }

    @Test
    void categoryNormalBelow25Boundary() {
        assertEquals("Normal weight", helper.getBMICategory(100.0, 24.99));
    }

    @Test
    void categoryOverweightAt25Boundary() {
        assertEquals("Overweight", helper.getBMICategory(100.0, 25.0));
    }

    @Test
    void categoryOverweightBelow30Boundary() {
        assertEquals("Overweight", helper.getBMICategory(100.0, 29.99));
    }

    @Test
    void categoryObeseAt30Boundary() {
        assertEquals("Obese", helper.getBMICategory(100.0, 30.0));
    }
}
