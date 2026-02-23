public class WeightHelper {

    public double calculateBMI(double heightCm, double weightKg) {
        if (heightCm < 0 || weightKg < 0) {
            throw new IllegalArgumentException("Height and weight must be >= 0");
        }
        if (heightCm == 0) {
            throw new IllegalArgumentException("Height must be > 0 to calculate BMI");
        }

        double heightMeters = heightCm / 100.0;
        return weightKg / (heightMeters * heightMeters);
    }

    public String getBMICategory(double heightCm, double weightKg) {
        double bmi = calculateBMI(heightCm, weightKg);

        if (bmi < 18.5) {
            return "Underweight";
        }
        if (bmi < 25.0) {
            return "Normal weight";
        }
        if (bmi < 30.0) {
            return "Overweight";
        }
        return "Obese";
    }

    // Backward-compatible alias if older code/tests use the shorter name.
    public String getCategory(double heightCm, double weightKg) {
        return getBMICategory(heightCm, weightKg);
    }
}
