import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class RegressionTest0 {

    public static boolean debug = false;

    public void assertBooleanArrayEquals(boolean[] expectedArray, boolean[] actualArray) {
        if (expectedArray.length != actualArray.length) {
            throw new AssertionError("Array lengths differ: " + expectedArray.length + " != " + actualArray.length);
        }
        for (int i = 0; i < expectedArray.length; i++) {
            if (expectedArray[i] != actualArray[i]) {
                throw new AssertionError("Arrays differ at index " + i + ": " + expectedArray[i] + " != " + actualArray[i]);
            }
        }
    }

    @Test
    public void test0001() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0001");
        WeightHelper weightHelper0 = new WeightHelper();
        // The following exception was thrown during execution in test generation
        try {
            double double3 = weightHelper0.calculateBMI((double) 100L, (double) (byte) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0002() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0002");
        WeightHelper weightHelper0 = new WeightHelper();
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str3 = weightHelper0.getBMICategory((-1.0d), 0.0d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0003() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0003");
        WeightHelper weightHelper0 = new WeightHelper();
        // The following exception was thrown during execution in test generation
        try {
            double double3 = weightHelper0.calculateBMI((double) '#', (double) (-1.0f));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0004() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0004");
        WeightHelper weightHelper0 = new WeightHelper();
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str3 = weightHelper0.getCategory((double) 0.0f, 0.0d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0005() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0005");
        WeightHelper weightHelper0 = new WeightHelper();
        // The following exception was thrown during execution in test generation
        try {
            double double3 = weightHelper0.calculateBMI((double) (-1L), (double) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0006() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0006");
        java.lang.Object obj0 = new java.lang.Object();
        java.lang.Class<?> wildcardClass1 = obj0.getClass();
        org.junit.Assert.assertNotNull(wildcardClass1);
    }

    @Test
    public void test0007() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0007");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.Class<?> wildcardClass1 = weightHelper0.getClass();
        org.junit.Assert.assertNotNull(wildcardClass1);
    }

    @Test
    public void test0008() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0008");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str6 = weightHelper0.getCategory((double) (byte) -1, (double) 1L);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
    }

    @Test
    public void test0009() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0009");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        java.lang.Class<?> wildcardClass4 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test0010() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0010");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str6 = weightHelper0.getCategory(100.0d, (double) (-1.0f));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
    }

    @Test
    public void test0011() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0011");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.Class<?> wildcardClass7 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test0012() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0012");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str6 = weightHelper0.getBMICategory((double) (-1), (-1.0d));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
    }

    @Test
    public void test0013() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0013");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory((double) 1L, (double) 10L);
        // The following exception was thrown during execution in test generation
        try {
            double double6 = weightHelper0.calculateBMI(0.0d, (double) 1.0f);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
    }

    @Test
    public void test0014() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0014");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory((double) 1L, (double) 10L);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str6 = weightHelper0.getBMICategory((double) (byte) 0, (double) 10.0f);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
    }

    @Test
    public void test0015() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0015");
        WeightHelper weightHelper0 = new WeightHelper();
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str3 = weightHelper0.getBMICategory(0.0d, 0.0d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0016() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0016");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory(999.9999999999998d, (double) (short) 100);
        java.lang.Class<?> wildcardClass10 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test0017() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0017");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str6 = weightHelper0.getCategory((double) 0, (double) (short) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
    }

    @Test
    public void test0018() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0018");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            double double6 = weightHelper0.calculateBMI((double) (short) -1, (double) (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
    }

    @Test
    public void test0019() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0019");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        // The following exception was thrown during execution in test generation
        try {
            double double6 = weightHelper0.calculateBMI((double) (short) 0, (double) ' ');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
    }

    @Test
    public void test0020() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0020");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str12 = weightHelper0.getBMICategory((-1.0d), (double) (byte) 0);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
    }

    @Test
    public void test0021() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0021");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        // The following exception was thrown during execution in test generation
        try {
            double double12 = weightHelper0.calculateBMI((-1.0d), (double) (-1));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
    }

    @Test
    public void test0022() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0022");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str12 = weightHelper0.getBMICategory((double) (byte) -1, (double) 10L);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
    }

    @Test
    public void test0023() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0023");
        WeightHelper weightHelper0 = new WeightHelper();
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str3 = weightHelper0.getBMICategory((double) (byte) 10, (double) (byte) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0024() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0024");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.Class<?> wildcardClass7 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test0025() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0025");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.Class<?> wildcardClass13 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test0026() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0026");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str9 = weightHelper0.getCategory((double) 0.0f, (double) (byte) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
    }

    @Test
    public void test0027() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0027");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        java.lang.String str6 = weightHelper0.getCategory((double) '#', (double) 1L);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str9 = weightHelper0.getCategory((double) (short) -1, (double) 0.0f);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
    }

    @Test
    public void test0028() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0028");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory((double) ' ', (double) 10);
        java.lang.Class<?> wildcardClass4 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test0029() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0029");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        java.lang.Class<?> wildcardClass4 = weightHelper0.getClass();
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test0030() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0030");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(369.82248520710056d, (double) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            double double6 = weightHelper0.calculateBMI(100.0d, (-1.0d));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 0.0d + "'", double3 == 0.0d);
    }

    @Test
    public void test0031() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0031");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        java.lang.String str6 = weightHelper0.getBMICategory((double) 10L, (double) 100.0f);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str9 = weightHelper0.getCategory((double) 100.0f, (double) (-1L));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Obese" + "'", str6, "Obese");
    }

    @Test
    public void test0032() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0032");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory((double) 1L, (double) 10L);
        // The following exception was thrown during execution in test generation
        try {
            double double6 = weightHelper0.calculateBMI((double) (byte) -1, (double) '4');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
    }

    @Test
    public void test0033() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0033");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        double double9 = weightHelper0.calculateBMI((double) '4', (double) 100);
        java.lang.String str12 = weightHelper0.getCategory((double) '4', 320000.0d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str15 = weightHelper0.getCategory((double) (-1.0f), (double) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 369.82248520710056d + "'", double9 == 369.82248520710056d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
    }

    @Test
    public void test0034() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0034");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory((double) 1L, (double) 10L);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str6 = weightHelper0.getCategory(0.0d, 10.0d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
    }

    @Test
    public void test0035() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0035");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(10.0d, (double) (byte) 100);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str15 = weightHelper0.getBMICategory((double) (-1.0f), (double) 10.0f);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
    }

    @Test
    public void test0036() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0036");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory((double) 1L, (double) 10L);
        java.lang.Class<?> wildcardClass4 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test0037() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0037");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            double double15 = weightHelper0.calculateBMI((double) (-1), (-1.0d));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
    }

    @Test
    public void test0038() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0038");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        // The following exception was thrown during execution in test generation
        try {
            double double6 = weightHelper0.calculateBMI(0.0d, (double) 10.0f);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
    }

    @Test
    public void test0039() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0039");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 1.0f, 0.0d);
        java.lang.String str18 = weightHelper0.getCategory(999.9999999999998d, (double) 0);
        java.lang.Class<?> wildcardClass19 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass19);
    }

    @Test
    public void test0040() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0040");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getCategory((double) ' ', (double) 100);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str18 = weightHelper0.getCategory((double) (-1.0f), (double) '#');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
    }

    @Test
    public void test0041() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0041");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 1.0f, 0.0d);
        java.lang.String str18 = weightHelper0.getCategory(999.9999999999998d, (double) 0);
        double double21 = weightHelper0.calculateBMI((double) 'a', (double) 0L);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str24 = weightHelper0.getCategory(0.0d, (double) '4');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.0d + "'", double21 == 0.0d);
    }

    @Test
    public void test0042() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0042");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        double double9 = weightHelper0.calculateBMI((double) '4', (double) 100);
        java.lang.Class<?> wildcardClass10 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 369.82248520710056d + "'", double9 == 369.82248520710056d);
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test0043() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0043");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(10.0d, (double) (byte) 100);
        // The following exception was thrown during execution in test generation
        try {
            double double15 = weightHelper0.calculateBMI((-1.0d), (double) (-1L));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
    }

    @Test
    public void test0044() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0044");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 1.0f, 0.0d);
        // The following exception was thrown during execution in test generation
        try {
            double double18 = weightHelper0.calculateBMI((double) 0.0f, (double) (-1));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
    }

    @Test
    public void test0045() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0045");
        WeightHelper weightHelper0 = new WeightHelper();
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str3 = weightHelper0.getBMICategory((double) (byte) 10, (-1.0d));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0046() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0046");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 1.0f, 0.0d);
        java.lang.Class<?> wildcardClass16 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass16);
    }

    @Test
    public void test0047() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0047");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.Class<?> wildcardClass4 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test0048() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0048");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str9 = weightHelper0.getBMICategory((double) (-1.0f), (double) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
    }

    @Test
    public void test0049() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0049");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str6 = weightHelper0.getCategory((double) (-1), (double) '#');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
    }

    @Test
    public void test0050() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0050");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        java.lang.String str6 = weightHelper0.getBMICategory((double) 10L, (double) 100.0f);
        java.lang.Class<?> wildcardClass7 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Obese" + "'", str6, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test0051() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0051");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        double double9 = weightHelper0.calculateBMI((double) '4', (double) 100);
        java.lang.String str12 = weightHelper0.getCategory((double) '4', 320000.0d);
        java.lang.Class<?> wildcardClass13 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 369.82248520710056d + "'", double9 == 369.82248520710056d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test0052() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0052");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI((double) (short) 100, (double) 10L);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str9 = weightHelper0.getCategory((double) (short) -1, (double) (short) 0);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
    }

    @Test
    public void test0053() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0053");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory((double) ' ', (double) 10);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str6 = weightHelper0.getBMICategory((double) (-1.0f), 1.0d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
    }

    @Test
    public void test0054() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0054");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory((double) '4', (double) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            double double9 = weightHelper0.calculateBMI((double) (-1L), (double) 0);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
    }

    @Test
    public void test0055() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0055");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.Class<?> wildcardClass10 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test0056() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0056");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        java.lang.String str6 = weightHelper0.getCategory((double) '#', (double) 1L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 10.0f, (double) 10.0f);
        // The following exception was thrown during execution in test generation
        try {
            double double12 = weightHelper0.calculateBMI(0.0d, (double) (byte) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
    }

    @Test
    public void test0057() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0057");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI((double) (short) 100, (double) 10L);
        // The following exception was thrown during execution in test generation
        try {
            double double9 = weightHelper0.calculateBMI((double) 0L, (double) 1L);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
    }

    @Test
    public void test0058() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0058");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        java.lang.String str6 = weightHelper0.getCategory((double) '#', (double) 1L);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str9 = weightHelper0.getBMICategory((double) (-1), (double) 10L);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
    }

    @Test
    public void test0059() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0059");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getCategory((double) ' ', (double) 100);
        // The following exception was thrown during execution in test generation
        try {
            double double18 = weightHelper0.calculateBMI(100.0d, (double) (-1.0f));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
    }

    @Test
    public void test0060() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0060");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 1, (double) 10);
        // The following exception was thrown during execution in test generation
        try {
            double double15 = weightHelper0.calculateBMI(0.0d, 816.326530612245d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
    }

    @Test
    public void test0061() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0061");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str6 = weightHelper0.getBMICategory(0.0d, (double) '#');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
    }

    @Test
    public void test0062() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0062");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        java.lang.String str6 = weightHelper0.getBMICategory((double) 10L, (double) 100.0f);
        // The following exception was thrown during execution in test generation
        try {
            double double9 = weightHelper0.calculateBMI((double) (short) 1, (double) (short) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Obese" + "'", str6, "Obese");
    }

    @Test
    public void test0063() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0063");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getCategory((double) ' ', (double) 100);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str18 = weightHelper0.getCategory(0.0d, (double) (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
    }

    @Test
    public void test0064() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0064");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory(999.9999999999998d, (double) (short) 100);
        // The following exception was thrown during execution in test generation
        try {
            double double12 = weightHelper0.calculateBMI((double) (short) 0, (double) 0);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
    }

    @Test
    public void test0065() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0065");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        double double12 = weightHelper0.calculateBMI(100.0d, (double) 1L);
        // The following exception was thrown during execution in test generation
        try {
            double double15 = weightHelper0.calculateBMI(0.0d, (double) (short) 0);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.0d + "'", double12 == 1.0d);
    }

    @Test
    public void test0066() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0066");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(369.82248520710056d, (double) (short) 0);
        java.lang.Class<?> wildcardClass4 = weightHelper0.getClass();
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 0.0d + "'", double3 == 0.0d);
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test0067() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0067");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(10.0d, (double) (byte) 100);
        java.lang.Class<?> wildcardClass13 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test0068() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0068");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str12 = weightHelper0.getCategory((double) (-1), (double) (short) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
    }

    @Test
    public void test0069() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0069");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 1.0f, 0.0d);
        java.lang.String str18 = weightHelper0.getCategory(999.9999999999998d, (double) 0);
        double double21 = weightHelper0.calculateBMI((double) 'a', (double) 0L);
        java.lang.String str24 = weightHelper0.getCategory(320000.0d, (double) (byte) 10);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str27 = weightHelper0.getCategory((-1.0d), (double) (byte) 0);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.0d + "'", double21 == 0.0d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Underweight" + "'", str24, "Underweight");
    }

    @Test
    public void test0070() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0070");
        WeightHelper weightHelper0 = new WeightHelper();
        // The following exception was thrown during execution in test generation
        try {
            double double3 = weightHelper0.calculateBMI((double) 0, 999.9999999999998d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0071() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0071");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getCategory((double) 1, (double) '4');
        java.lang.Class<?> wildcardClass10 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test0072() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0072");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI((double) (short) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) (byte) 100, (double) (short) 10);
        java.lang.Class<?> wildcardClass10 = weightHelper0.getClass();
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test0073() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0073");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        java.lang.String str6 = weightHelper0.getCategory((double) '#', (double) 1L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 10.0f, (double) 10.0f);
        java.lang.Class<?> wildcardClass10 = weightHelper0.getClass();
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test0074() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0074");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory(320000.0d, (double) (short) 0);
        java.lang.Class<?> wildcardClass10 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test0075() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0075");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str6 = weightHelper0.getCategory((double) (byte) -1, (double) 0L);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
    }

    @Test
    public void test0076() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0076");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI(369.82248520710056d, (double) (short) 1);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str9 = weightHelper0.getBMICategory((double) (byte) 10, (double) (-1));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.07311616000000003d + "'", double6 == 0.07311616000000003d);
    }

    @Test
    public void test0077() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0077");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory((double) '4', (double) (short) 0);
        java.lang.String str9 = weightHelper0.getCategory((double) 100L, (double) 10);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str12 = weightHelper0.getBMICategory((double) 'a', (double) (byte) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
    }

    @Test
    public void test0078() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0078");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        java.lang.String str6 = weightHelper0.getCategory((double) '#', (double) 1L);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str9 = weightHelper0.getCategory((double) (-1L), (-1.0d));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
    }

    @Test
    public void test0079() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0079");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        double double9 = weightHelper0.calculateBMI((double) '4', (double) 100);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str12 = weightHelper0.getBMICategory((double) (byte) -1, (double) 10L);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 369.82248520710056d + "'", double9 == 369.82248520710056d);
    }

    @Test
    public void test0080() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0080");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 'a', (double) (byte) 1);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str18 = weightHelper0.getBMICategory(0.0d, 0.0d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
    }

    @Test
    public void test0081() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0081");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(369.82248520710056d, (double) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str6 = weightHelper0.getCategory((double) 10L, (double) (byte) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 0.0d + "'", double3 == 0.0d);
    }

    @Test
    public void test0082() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0082");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getCategory((double) 1, (double) '4');
        java.lang.String str12 = weightHelper0.getCategory((double) 1, (double) 100);
        java.lang.String str15 = weightHelper0.getBMICategory(100.0d, 0.0d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str18 = weightHelper0.getCategory(0.0d, (double) 0L);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
    }

    @Test
    public void test0083() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0083");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        java.lang.String str6 = weightHelper0.getBMICategory(1.0d, (double) (short) 10);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str9 = weightHelper0.getCategory((double) (short) 0, (double) 100L);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Obese" + "'", str6, "Obese");
    }

    @Test
    public void test0084() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0084");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        java.lang.String str6 = weightHelper0.getCategory((double) '#', (double) 1L);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str9 = weightHelper0.getCategory((double) 0.0f, 350000.0d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
    }

    @Test
    public void test0085() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0085");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        double double9 = weightHelper0.calculateBMI((double) '4', (double) 100);
        java.lang.String str12 = weightHelper0.getCategory((double) '4', 320000.0d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str15 = weightHelper0.getCategory((double) (byte) 0, (double) 1.0f);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 369.82248520710056d + "'", double9 == 369.82248520710056d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
    }

    @Test
    public void test0086() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0086");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str6 = weightHelper0.getCategory((-1.0d), (double) (short) 0);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
    }

    @Test
    public void test0087() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0087");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str6 = weightHelper0.getBMICategory((double) 100.0f, (double) (-1L));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
    }

    @Test
    public void test0088() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0088");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI((double) (short) 100, (double) 10L);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str9 = weightHelper0.getCategory((double) (byte) -1, (double) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
    }

    @Test
    public void test0089() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0089");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory(320000.0d, (double) (short) 0);
        java.lang.String str12 = weightHelper0.getCategory((double) 1, (double) '4');
        java.lang.Class<?> wildcardClass13 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test0090() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0090");
        WeightHelper weightHelper0 = new WeightHelper();
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str3 = weightHelper0.getCategory((double) (-1), (double) (byte) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0091() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0091");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        double double15 = weightHelper0.calculateBMI((double) '#', (double) (byte) 100);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str18 = weightHelper0.getCategory((double) 0, 0.0d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 816.326530612245d + "'", double15 == 816.326530612245d);
    }

    @Test
    public void test0092() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0092");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getCategory((double) 1, (double) '4');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str12 = weightHelper0.getBMICategory((double) (-1.0f), 0.7311616000000002d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
    }

    @Test
    public void test0093() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0093");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 100L, (double) 0);
        java.lang.Class<?> wildcardClass16 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass16);
    }

    @Test
    public void test0094() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0094");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(10.0d, (double) (byte) 100);
        java.lang.String str15 = weightHelper0.getCategory(10.0d, (double) (byte) 10);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str18 = weightHelper0.getCategory((double) (-1L), 0.5200000000000001d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
    }

    @Test
    public void test0095() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0095");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI((double) (short) 100, (double) 10L);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str9 = weightHelper0.getCategory((double) (byte) 100, (double) (-1L));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
    }

    @Test
    public void test0096() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0096");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        double double9 = weightHelper0.calculateBMI((double) '4', (double) 100);
        java.lang.String str12 = weightHelper0.getCategory((double) '4', 320000.0d);
        // The following exception was thrown during execution in test generation
        try {
            double double15 = weightHelper0.calculateBMI(0.07311616000000003d, (double) (-1L));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 369.82248520710056d + "'", double9 == 369.82248520710056d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
    }

    @Test
    public void test0097() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0097");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory(320000.0d, (double) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            double double12 = weightHelper0.calculateBMI((double) 0L, (double) (byte) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
    }

    @Test
    public void test0098() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0098");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        java.lang.String str6 = weightHelper0.getCategory((double) ' ', (double) 10L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) '#', (double) '4');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str12 = weightHelper0.getCategory((double) 0, (double) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Obese" + "'", str6, "Obese");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
    }

    @Test
    public void test0099() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0099");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI((double) (short) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) (byte) 100, (double) (short) 10);
        // The following exception was thrown during execution in test generation
        try {
            double double12 = weightHelper0.calculateBMI((double) 0, (double) 0L);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
    }

    @Test
    public void test0100() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0100");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 'a', (double) (byte) 1);
        java.lang.Class<?> wildcardClass16 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass16);
    }

    @Test
    public void test0101() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0101");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 1.0f, 0.0d);
        java.lang.String str18 = weightHelper0.getCategory(999.9999999999998d, (double) 0);
        double double21 = weightHelper0.calculateBMI((double) (byte) 100, (double) 10);
        // The following exception was thrown during execution in test generation
        try {
            double double24 = weightHelper0.calculateBMI((double) (-1L), (double) 0.0f);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 10.0d + "'", double21 == 10.0d);
    }

    @Test
    public void test0102() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0102");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        double double15 = weightHelper0.calculateBMI((double) '#', (double) (byte) 100);
        java.lang.String str18 = weightHelper0.getCategory((double) (byte) 1, 0.7311616000000002d);
        java.lang.Class<?> wildcardClass19 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 816.326530612245d + "'", double15 == 816.326530612245d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass19);
    }

    @Test
    public void test0103() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0103");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        double double12 = weightHelper0.calculateBMI(100.0d, (double) 1L);
        java.lang.Class<?> wildcardClass13 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.0d + "'", double12 == 1.0d);
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test0104() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0104");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 'a', (double) (byte) 1);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str18 = weightHelper0.getBMICategory(1.0d, (double) (short) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
    }

    @Test
    public void test0105() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0105");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        double double9 = weightHelper0.calculateBMI((double) '4', (double) 100);
        java.lang.String str12 = weightHelper0.getBMICategory(100000.0d, (double) 0L);
        java.lang.Class<?> wildcardClass13 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 369.82248520710056d + "'", double9 == 369.82248520710056d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test0106() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0106");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        java.lang.String str6 = weightHelper0.getBMICategory(1.0d, (double) (short) 10);
        java.lang.String str9 = weightHelper0.getCategory(0.07311616000000003d, (double) ' ');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str12 = weightHelper0.getBMICategory((double) (short) 0, 0.0d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Obese" + "'", str6, "Obese");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
    }

    @Test
    public void test0107() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0107");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(10.0d, (double) (byte) 100);
        double double15 = weightHelper0.calculateBMI(0.07311616000000003d, (double) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str18 = weightHelper0.getCategory(0.0d, (double) 10L);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.0d + "'", double15 == 0.0d);
    }

    @Test
    public void test0108() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0108");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getCategory((double) 1, (double) '4');
        java.lang.String str12 = weightHelper0.getCategory((double) 1, (double) 100);
        java.lang.String str15 = weightHelper0.getBMICategory(100.0d, 0.0d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str18 = weightHelper0.getCategory((double) 0, 8163265.30612245d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
    }

    @Test
    public void test0109() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0109");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 1.0f, 0.0d);
        java.lang.String str18 = weightHelper0.getCategory(999.9999999999998d, (double) 0);
        double double21 = weightHelper0.calculateBMI((double) 'a', (double) 0L);
        // The following exception was thrown during execution in test generation
        try {
            double double24 = weightHelper0.calculateBMI(0.0d, 369.82248520710056d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.0d + "'", double21 == 0.0d);
    }

    @Test
    public void test0110() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0110");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        java.lang.String str6 = weightHelper0.getCategory((double) '#', (double) 1L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 10.0f, (double) 10.0f);
        // The following exception was thrown during execution in test generation
        try {
            double double12 = weightHelper0.calculateBMI(100.0d, (double) (short) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
    }

    @Test
    public void test0111() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0111");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(10.0d, (double) (byte) 100);
        java.lang.String str15 = weightHelper0.getCategory(10.0d, (double) (byte) 10);
        java.lang.Class<?> wildcardClass16 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass16);
    }

    @Test
    public void test0112() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0112");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        double double15 = weightHelper0.calculateBMI((double) '#', (double) (byte) 100);
        java.lang.String str18 = weightHelper0.getCategory((double) 1, (double) 100L);
        java.lang.String str21 = weightHelper0.getBMICategory((double) '#', 100000.0d);
        java.lang.Class<?> wildcardClass22 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 816.326530612245d + "'", double15 == 816.326530612245d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass22);
    }

    @Test
    public void test0113() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0113");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 1.0f, 0.0d);
        java.lang.String str18 = weightHelper0.getCategory(999.9999999999998d, (double) 0);
        double double21 = weightHelper0.calculateBMI((double) 'a', (double) 0L);
        java.lang.String str24 = weightHelper0.getCategory(320000.0d, (double) (byte) 10);
        java.lang.Class<?> wildcardClass25 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.0d + "'", double21 == 0.0d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Underweight" + "'", str24, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass25);
    }

    @Test
    public void test0114() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0114");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(320000.0d, (double) (byte) 1);
        java.lang.Class<?> wildcardClass13 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test0115() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0115");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 100, (double) '#');
        java.lang.Class<?> wildcardClass16 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass16);
    }

    @Test
    public void test0116() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0116");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        double double9 = weightHelper0.calculateBMI((double) (short) 100, (double) 0.0f);
        // The following exception was thrown during execution in test generation
        try {
            double double12 = weightHelper0.calculateBMI((double) 0L, 100.0d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 0.0d + "'", double9 == 0.0d);
    }

    @Test
    public void test0117() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0117");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory(999.9999999999998d, (double) (short) 100);
        java.lang.String str12 = weightHelper0.getCategory((double) (byte) 10, 1.0d);
        java.lang.Class<?> wildcardClass13 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test0118() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0118");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI((double) (short) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) (byte) 100, (double) (short) 10);
        java.lang.String str12 = weightHelper0.getCategory(369.82248520710056d, (double) 10L);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str15 = weightHelper0.getCategory((double) (byte) -1, 8163265.30612245d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
    }

    @Test
    public void test0119() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0119");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        double double15 = weightHelper0.calculateBMI((double) '#', (double) (byte) 100);
        java.lang.String str18 = weightHelper0.getCategory((double) (byte) 1, 0.7311616000000002d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str21 = weightHelper0.getBMICategory((double) (-1.0f), (double) ' ');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 816.326530612245d + "'", double15 == 816.326530612245d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
    }

    @Test
    public void test0120() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0120");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory(100.0d, 369.82248520710056d);
        java.lang.Class<?> wildcardClass4 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test0121() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0121");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getCategory((double) ' ', (double) 100);
        java.lang.String str18 = weightHelper0.getCategory(1.5006249999999997E-9d, 999.9999999999998d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str21 = weightHelper0.getCategory(0.0d, 999.9999999999998d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
    }

    @Test
    public void test0122() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0122");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getCategory((double) 1, (double) '4');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str12 = weightHelper0.getBMICategory(100.0d, (double) (short) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
    }

    @Test
    public void test0123() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0123");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI((double) (short) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100L, 0.07311616000000003d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str12 = weightHelper0.getCategory((double) (short) -1, 0.0d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
    }

    @Test
    public void test0124() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0124");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory(999.9999999999998d, (double) (short) 100);
        double double12 = weightHelper0.calculateBMI(369.82248520710056d, 0.0d);
        java.lang.Class<?> wildcardClass13 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 0.0d + "'", double12 == 0.0d);
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test0125() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0125");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory(999.9999999999998d, (double) (short) 100);
        java.lang.String str12 = weightHelper0.getCategory((double) (byte) 10, 1.0d);
        // The following exception was thrown during execution in test generation
        try {
            double double15 = weightHelper0.calculateBMI((double) (byte) -1, (double) (short) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
    }

    @Test
    public void test0126() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0126");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        java.lang.String str6 = weightHelper0.getBMICategory(1.0d, (double) (short) 10);
        java.lang.String str9 = weightHelper0.getCategory(0.9700000000000003d, (double) 100);
        // The following exception was thrown during execution in test generation
        try {
            double double12 = weightHelper0.calculateBMI(0.0d, 0.7311616000000002d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Obese" + "'", str6, "Obese");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
    }

    @Test
    public void test0127() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0127");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI((double) (short) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getBMICategory(999.9999999999998d, (double) (byte) 100);
        java.lang.Class<?> wildcardClass10 = weightHelper0.getClass();
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test0128() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0128");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI((double) (short) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100L, 0.07311616000000003d);
        java.lang.String str12 = weightHelper0.getBMICategory((double) 10L, (double) (byte) 100);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str15 = weightHelper0.getBMICategory((-1.0d), (double) (short) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
    }

    @Test
    public void test0129() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0129");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getCategory((double) 1, (double) '4');
        java.lang.String str12 = weightHelper0.getCategory((double) 1, (double) 100);
        java.lang.String str15 = weightHelper0.getBMICategory(100.0d, 0.0d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str18 = weightHelper0.getBMICategory((double) 0, (double) (short) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
    }

    @Test
    public void test0130() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0130");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        java.lang.String str6 = weightHelper0.getBMICategory(1.0d, (double) (short) 10);
        // The following exception was thrown during execution in test generation
        try {
            double double9 = weightHelper0.calculateBMI(999.9999999999998d, (double) (-1L));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Obese" + "'", str6, "Obese");
    }

    @Test
    public void test0131() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0131");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        java.lang.String str6 = weightHelper0.getBMICategory(1.0d, (double) (short) 10);
        java.lang.String str9 = weightHelper0.getCategory(0.07311616000000003d, (double) ' ');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str12 = weightHelper0.getCategory((double) (-1L), 0.0d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Obese" + "'", str6, "Obese");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
    }

    @Test
    public void test0132() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0132");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI((double) (short) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100L, 0.07311616000000003d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str12 = weightHelper0.getCategory(0.0d, 0.0d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
    }

    @Test
    public void test0133() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0133");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory(999.9999999999998d, (double) (short) 100);
        java.lang.String str12 = weightHelper0.getCategory((double) (byte) 10, 1.0d);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 10, 0.07311616000000003d);
        // The following exception was thrown during execution in test generation
        try {
            double double18 = weightHelper0.calculateBMI(0.0d, (double) (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
    }

    @Test
    public void test0134() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0134");
        WeightHelper weightHelper0 = new WeightHelper();
        // The following exception was thrown during execution in test generation
        try {
            double double3 = weightHelper0.calculateBMI((double) (byte) -1, 0.5200000000000001d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0135() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0135");
        WeightHelper weightHelper0 = new WeightHelper();
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str3 = weightHelper0.getCategory(0.07311616000000003d, (double) (byte) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0136() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0136");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI((double) (short) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100L, 0.07311616000000003d);
        java.lang.Class<?> wildcardClass10 = weightHelper0.getClass();
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test0137() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0137");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        double double9 = weightHelper0.calculateBMI((double) '4', (double) 100);
        double double12 = weightHelper0.calculateBMI((double) 10, (double) 0L);
        // The following exception was thrown during execution in test generation
        try {
            double double15 = weightHelper0.calculateBMI((double) (byte) 0, (double) (short) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 369.82248520710056d + "'", double9 == 369.82248520710056d);
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 0.0d + "'", double12 == 0.0d);
    }

    @Test
    public void test0138() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0138");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        double double9 = weightHelper0.calculateBMI((double) (short) 100, (double) 0.0f);
        java.lang.String str12 = weightHelper0.getCategory(100.0d, 100000.0d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 0.0d + "'", double9 == 0.0d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
    }

    @Test
    public void test0139() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0139");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI((double) (short) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) (byte) 100, (double) (short) 10);
        java.lang.String str12 = weightHelper0.getCategory(369.82248520710056d, (double) 10L);
        double double15 = weightHelper0.calculateBMI(976.5625d, (double) (byte) 10);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str18 = weightHelper0.getCategory((double) (byte) 100, (double) (-1L));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.1048576d + "'", double15 == 0.1048576d);
    }

    @Test
    public void test0140() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0140");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        double double12 = weightHelper0.calculateBMI(100.0d, (double) 1L);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 'a', 0.0d);
        // The following exception was thrown during execution in test generation
        try {
            double double18 = weightHelper0.calculateBMI(9999.999999999998d, (double) (-1));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.0d + "'", double12 == 1.0d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
    }

    @Test
    public void test0141() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0141");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getBMICategory(8.163265306122451d, 999.9999999999998d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str15 = weightHelper0.getBMICategory(0.0d, (double) (byte) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
    }

    @Test
    public void test0142() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0142");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str15 = weightHelper0.getCategory(0.0d, (double) ' ');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
    }

    @Test
    public void test0143() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0143");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        java.lang.String str6 = weightHelper0.getBMICategory(1.0d, (double) (short) 10);
        java.lang.String str9 = weightHelper0.getCategory(0.07311616000000003d, (double) ' ');
        java.lang.Class<?> wildcardClass10 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Obese" + "'", str6, "Obese");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test0144() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0144");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(10.0d, (double) (byte) 100);
        double double15 = weightHelper0.calculateBMI(0.07311616000000003d, (double) (byte) 0);
        java.lang.Class<?> wildcardClass16 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.0d + "'", double15 == 0.0d);
        org.junit.Assert.assertNotNull(wildcardClass16);
    }

    @Test
    public void test0145() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0145");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI((double) (short) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) (byte) 100, (double) (short) 10);
        java.lang.String str12 = weightHelper0.getCategory(369.82248520710056d, (double) 10L);
        java.lang.Class<?> wildcardClass13 = weightHelper0.getClass();
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test0146() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0146");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(10.0d, (double) (byte) 100);
        double double15 = weightHelper0.calculateBMI(0.07311616000000003d, (double) (byte) 0);
        double double18 = weightHelper0.calculateBMI((double) (byte) 1, 816.326530612245d);
        // The following exception was thrown during execution in test generation
        try {
            double double21 = weightHelper0.calculateBMI((double) 0.0f, 0.7311616000000002d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.0d + "'", double15 == 0.0d);
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 8163265.30612245d + "'", double18 == 8163265.30612245d);
    }

    @Test
    public void test0147() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0147");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        double double9 = weightHelper0.calculateBMI((double) '4', (double) 100);
        double double12 = weightHelper0.calculateBMI((double) 10, (double) 0L);
        java.lang.String str15 = weightHelper0.getBMICategory((double) (byte) 10, (double) 100L);
        java.lang.Class<?> wildcardClass16 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 369.82248520710056d + "'", double9 == 369.82248520710056d);
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 0.0d + "'", double12 == 0.0d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass16);
    }

    @Test
    public void test0148() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0148");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        double double6 = weightHelper0.calculateBMI(999.9999999999998d, (double) '4');
        // The following exception was thrown during execution in test generation
        try {
            double double9 = weightHelper0.calculateBMI((double) 0, 52.0d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.5200000000000001d + "'", double6 == 0.5200000000000001d);
    }

    @Test
    public void test0149() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0149");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(10.0d, (double) (byte) 100);
        double double15 = weightHelper0.calculateBMI(0.07311616000000003d, (double) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str18 = weightHelper0.getCategory((double) 1, (double) (short) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.0d + "'", double15 == 0.0d);
    }

    @Test
    public void test0150() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0150");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        java.lang.String str6 = weightHelper0.getCategory((double) '#', (double) 1L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 10.0f, (double) 10.0f);
        double double12 = weightHelper0.calculateBMI(8163265.30612245d, (double) 10.0f);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str15 = weightHelper0.getBMICategory((double) (byte) 0, 100000.0d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.5006249999999997E-9d + "'", double12 == 1.5006249999999997E-9d);
    }

    @Test
    public void test0151() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0151");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getCategory((double) 1, (double) '4');
        java.lang.String str12 = weightHelper0.getCategory((double) (byte) 100, 0.07311616000000003d);
        double double15 = weightHelper0.calculateBMI((double) ' ', (double) 100L);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str18 = weightHelper0.getCategory((double) 10, (double) (-1));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 976.5625d + "'", double15 == 976.5625d);
    }

    @Test
    public void test0152() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0152");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        java.lang.String str6 = weightHelper0.getCategory((double) '4', (double) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str9 = weightHelper0.getBMICategory((double) (short) -1, 0.0d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
    }

    @Test
    public void test0153() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0153");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        double double12 = weightHelper0.calculateBMI(100.0d, (double) 1L);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str15 = weightHelper0.getCategory((double) (byte) 0, (double) 100L);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.0d + "'", double12 == 1.0d);
    }

    @Test
    public void test0154() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0154");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 100, (double) '#');
        java.lang.String str18 = weightHelper0.getCategory(350000.0d, 0.07311616000000003d);
        // The following exception was thrown during execution in test generation
        try {
            double double21 = weightHelper0.calculateBMI(0.0d, (-1.0d));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
    }

    @Test
    public void test0155() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0155");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 1.0f, 0.0d);
        java.lang.String str18 = weightHelper0.getCategory(999.9999999999998d, (double) 0);
        // The following exception was thrown during execution in test generation
        try {
            double double21 = weightHelper0.calculateBMI(0.7311616000000002d, (double) (-1));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
    }

    @Test
    public void test0156() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0156");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI(369.82248520710056d, (double) (short) 1);
        java.lang.Class<?> wildcardClass7 = weightHelper0.getClass();
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.07311616000000003d + "'", double6 == 0.07311616000000003d);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test0157() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0157");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 1.0f, 0.0d);
        java.lang.String str18 = weightHelper0.getCategory(999.9999999999998d, (double) 0);
        // The following exception was thrown during execution in test generation
        try {
            double double21 = weightHelper0.calculateBMI((double) (-1), (double) '4');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
    }

    @Test
    public void test0158() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0158");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        java.lang.String str6 = weightHelper0.getBMICategory((double) (byte) 10, 100000.0d);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 1, (double) 'a');
        java.lang.String str12 = weightHelper0.getBMICategory((double) 100.0f, 1.0000000000000003E-4d);
        // The following exception was thrown during execution in test generation
        try {
            double double15 = weightHelper0.calculateBMI((double) (byte) -1, (double) 1.0f);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Obese" + "'", str6, "Obese");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
    }

    @Test
    public void test0159() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0159");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory(320000.0d, (double) (short) 0);
        java.lang.String str12 = weightHelper0.getCategory((double) 1, (double) '4');
        java.lang.String str15 = weightHelper0.getBMICategory(350000.0d, (double) 0L);
        double double18 = weightHelper0.calculateBMI(0.07311616000000003d, 1.0000000000000003E-4d);
        // The following exception was thrown during execution in test generation
        try {
            double double21 = weightHelper0.calculateBMI(1.0000000000000003E-4d, (double) (byte) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 187.05669248050785d + "'", double18 == 187.05669248050785d);
    }

    @Test
    public void test0160() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0160");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        double double9 = weightHelper0.calculateBMI((double) '4', (double) 100);
        java.lang.String str12 = weightHelper0.getCategory((double) '4', 320000.0d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str15 = weightHelper0.getBMICategory(0.0d, (double) 0);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 369.82248520710056d + "'", double9 == 369.82248520710056d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
    }

    @Test
    public void test0161() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0161");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 1.0f, 0.0d);
        java.lang.String str18 = weightHelper0.getCategory(999.9999999999998d, (double) 0);
        double double21 = weightHelper0.calculateBMI(369.82248520710056d, 10.0d);
        java.lang.String str24 = weightHelper0.getBMICategory((double) 1, (double) 100);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str27 = weightHelper0.getCategory(1.0000000000000003E-4d, (-1.0d));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.7311616000000002d + "'", double21 == 0.7311616000000002d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
    }

    @Test
    public void test0162() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0162");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getCategory((double) 1, (double) '4');
        java.lang.String str12 = weightHelper0.getCategory((double) 1, (double) 100);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 100, 187.05669248050785d);
        java.lang.Class<?> wildcardClass16 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass16);
    }

    @Test
    public void test0163() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0163");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory(320000.0d, (double) (short) 0);
        java.lang.String str12 = weightHelper0.getCategory((double) 1, (double) '4');
        java.lang.String str15 = weightHelper0.getBMICategory(350000.0d, (double) 0L);
        double double18 = weightHelper0.calculateBMI(0.07311616000000003d, 1.0000000000000003E-4d);
        java.lang.Class<?> wildcardClass19 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 187.05669248050785d + "'", double18 == 187.05669248050785d);
        org.junit.Assert.assertNotNull(wildcardClass19);
    }

    @Test
    public void test0164() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0164");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(10.0d, (double) (byte) 100);
        java.lang.String str15 = weightHelper0.getCategory((double) 'a', (double) (short) 100);
        double double18 = weightHelper0.calculateBMI(1.5006249999999997E-9d, 0.07311616000000003d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str21 = weightHelper0.getCategory(0.0d, (double) (-1L));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 3.246900796749102E20d + "'", double18 == 3.246900796749102E20d);
    }

    @Test
    public void test0165() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0165");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        double double12 = weightHelper0.calculateBMI((double) 10, 100.0d);
        java.lang.Class<?> wildcardClass13 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 9999.999999999998d + "'", double12 == 9999.999999999998d);
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test0166() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0166");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getCategory((double) 1, (double) '4');
        java.lang.String str12 = weightHelper0.getCategory((double) 1, (double) 100);
        java.lang.String str15 = weightHelper0.getCategory((double) 10, 1.0d);
        java.lang.Class<?> wildcardClass16 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass16);
    }

    @Test
    public void test0167() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0167");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        double double9 = weightHelper0.calculateBMI((double) '4', (double) 100);
        java.lang.String str12 = weightHelper0.getBMICategory(100000.0d, (double) 0L);
        double double15 = weightHelper0.calculateBMI((double) 10, 187.05669248050785d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str18 = weightHelper0.getCategory((-1.0d), 2.7040000000000006d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 369.82248520710056d + "'", double9 == 369.82248520710056d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 18705.66924805078d + "'", double15 == 18705.66924805078d);
    }

    @Test
    public void test0168() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0168");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory(320000.0d, (double) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str12 = weightHelper0.getBMICategory((double) 0.0f, (double) (byte) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
    }

    @Test
    public void test0169() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0169");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        double double15 = weightHelper0.calculateBMI((double) '#', (double) (byte) 100);
        java.lang.String str18 = weightHelper0.getCategory((double) 1, (double) 100L);
        java.lang.Class<?> wildcardClass19 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 816.326530612245d + "'", double15 == 816.326530612245d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass19);
    }

    @Test
    public void test0170() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0170");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 1.0f, 0.0d);
        java.lang.String str18 = weightHelper0.getCategory(999.9999999999998d, (double) 0);
        double double21 = weightHelper0.calculateBMI((double) 'a', (double) 0L);
        java.lang.String str24 = weightHelper0.getCategory(52.0d, (double) ' ');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str27 = weightHelper0.getCategory(1.0E-4d, (double) (byte) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.0d + "'", double21 == 0.0d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
    }

    @Test
    public void test0171() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0171");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 1.0f, 0.0d);
        java.lang.String str18 = weightHelper0.getCategory(999.9999999999998d, (double) 0);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str21 = weightHelper0.getCategory((double) 0L, (double) 1L);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
    }

    @Test
    public void test0172() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0172");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI((double) (short) 100, (double) 10L);
        java.lang.Class<?> wildcardClass7 = weightHelper0.getClass();
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test0173() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0173");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(10.0d, (double) (byte) 100);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str15 = weightHelper0.getCategory(8163265.30612245d, (-1.0d));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
    }

    @Test
    public void test0174() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0174");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(10.0d, (double) (byte) 100);
        double double15 = weightHelper0.calculateBMI(0.07311616000000003d, (double) (byte) 0);
        java.lang.String str18 = weightHelper0.getCategory(8163265.30612245d, (double) 100);
        java.lang.String str21 = weightHelper0.getCategory((double) 10.0f, 1.0000000000000003E-4d);
        java.lang.String str24 = weightHelper0.getBMICategory((double) 1, 369.82248520710056d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str27 = weightHelper0.getCategory((double) (short) 0, (double) (byte) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.0d + "'", double15 == 0.0d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
    }

    @Test
    public void test0175() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0175");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(10.0d, (double) (byte) 100);
        java.lang.String str15 = weightHelper0.getCategory((double) 'a', (double) (short) 100);
        double double18 = weightHelper0.calculateBMI(1.5006249999999997E-9d, 0.07311616000000003d);
        java.lang.Class<?> wildcardClass19 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 3.246900796749102E20d + "'", double18 == 3.246900796749102E20d);
        org.junit.Assert.assertNotNull(wildcardClass19);
    }

    @Test
    public void test0176() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0176");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        java.lang.String str6 = weightHelper0.getCategory((double) '4', (double) (short) 0);
        java.lang.Class<?> wildcardClass7 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test0177() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0177");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI((double) (short) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getBMICategory(999.9999999999998d, (double) (byte) 100);
        java.lang.String str12 = weightHelper0.getCategory(9.765625E-6d, (double) ' ');
        java.lang.Class<?> wildcardClass13 = weightHelper0.getClass();
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test0178() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0178");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        double double15 = weightHelper0.calculateBMI((double) '#', (double) (byte) 100);
        java.lang.String str18 = weightHelper0.getBMICategory((double) (byte) 1, (double) 0L);
        java.lang.Class<?> wildcardClass19 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 816.326530612245d + "'", double15 == 816.326530612245d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass19);
    }

    @Test
    public void test0179() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0179");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI((double) (short) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory((double) 1L, 0.5200000000000001d);
        java.lang.String str12 = weightHelper0.getBMICategory((double) 10, (double) 1.0f);
        // The following exception was thrown during execution in test generation
        try {
            double double15 = weightHelper0.calculateBMI(976.5625d, (double) (-1L));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
    }

    @Test
    public void test0180() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0180");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        double double12 = weightHelper0.calculateBMI((double) 10L, (double) (short) 10);
        java.lang.String str15 = weightHelper0.getBMICategory(9999.999999999998d, 0.0d);
        java.lang.Class<?> wildcardClass16 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 999.9999999999998d + "'", double12 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass16);
    }

    @Test
    public void test0181() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0181");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        java.lang.String str6 = weightHelper0.getBMICategory((double) (byte) 10, 100000.0d);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 1, (double) 'a');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str12 = weightHelper0.getBMICategory((double) (-1), 52.0d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Obese" + "'", str6, "Obese");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
    }

    @Test
    public void test0182() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0182");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory((double) '4', (double) (short) 0);
        java.lang.String str9 = weightHelper0.getCategory((double) 100L, (double) 10);
        java.lang.Class<?> wildcardClass10 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test0183() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0183");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory((double) '4', (double) (short) 0);
        java.lang.String str9 = weightHelper0.getCategory((double) 100L, (double) 10);
        java.lang.String str12 = weightHelper0.getCategory((double) 10L, 0.0d);
        java.lang.Class<?> wildcardClass13 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test0184() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0184");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        // The following exception was thrown during execution in test generation
        try {
            double double6 = weightHelper0.calculateBMI((double) 0, 52.0d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
    }

    @Test
    public void test0185() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0185");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory((double) (byte) 100, (double) 'a');
        java.lang.Class<?> wildcardClass13 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test0186() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0186");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        java.lang.String str9 = weightHelper0.getCategory((double) (byte) 1, (double) 0L);
        java.lang.Class<?> wildcardClass10 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test0187() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0187");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory((double) 1L, (double) 10L);
        double double6 = weightHelper0.calculateBMI(100.0d, (double) 10L);
        java.lang.Class<?> wildcardClass7 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test0188() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0188");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory((double) '4', (double) (short) 0);
        double double9 = weightHelper0.calculateBMI((double) 1.0f, (double) '#');
        java.lang.String str12 = weightHelper0.getBMICategory((double) 100, (double) 100.0f);
        java.lang.String str15 = weightHelper0.getBMICategory(52.0d, 976.5625d);
        java.lang.String str18 = weightHelper0.getCategory(0.5200000000000001d, 0.7311616000000002d);
        java.lang.Class<?> wildcardClass19 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 350000.0d + "'", double9 == 350000.0d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass19);
    }

    @Test
    public void test0189() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0189");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getCategory((double) 1, (double) '4');
        java.lang.String str12 = weightHelper0.getCategory((double) (byte) 100, 0.07311616000000003d);
        java.lang.String str15 = weightHelper0.getBMICategory(1.0d, (double) 'a');
        java.lang.Class<?> wildcardClass16 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass16);
    }

    @Test
    public void test0190() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0190");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        // The following exception was thrown during execution in test generation
        try {
            double double12 = weightHelper0.calculateBMI((double) 1.0f, (double) (short) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
    }

    @Test
    public void test0191() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0191");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        double double6 = weightHelper0.calculateBMI((double) 1.0f, 18705.66924805078d);
        java.lang.Class<?> wildcardClass7 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 1.870566924805078E8d + "'", double6 == 1.870566924805078E8d);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test0192() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0192");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        double double12 = weightHelper0.calculateBMI((double) 10L, (double) (short) 10);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str15 = weightHelper0.getBMICategory(0.0d, (double) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 999.9999999999998d + "'", double12 == 999.9999999999998d);
    }

    @Test
    public void test0193() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0193");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        java.lang.Class<?> wildcardClass7 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test0194() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0194");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI(320000.0d, 100.0d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str9 = weightHelper0.getCategory((double) (byte) -1, (double) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 9.765625E-6d + "'", double6 == 9.765625E-6d);
    }

    @Test
    public void test0195() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0195");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(10.0d, (double) (byte) 100);
        double double15 = weightHelper0.calculateBMI(0.07311616000000003d, (double) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            double double18 = weightHelper0.calculateBMI(0.0d, (double) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.0d + "'", double15 == 0.0d);
    }

    @Test
    public void test0196() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0196");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        java.lang.String str6 = weightHelper0.getBMICategory((double) 10L, (double) 100.0f);
        double double9 = weightHelper0.calculateBMI(1.0d, (double) 10.0f);
        java.lang.String str12 = weightHelper0.getCategory(10.0d, (double) (short) 10);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Obese" + "'", str6, "Obese");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 100000.0d + "'", double9 == 100000.0d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
    }

    @Test
    public void test0197() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0197");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getCategory((double) 1, (double) '4');
        java.lang.String str12 = weightHelper0.getCategory((double) 1, (double) 100);
        java.lang.String str15 = weightHelper0.getCategory((double) 10, 1.0d);
        java.lang.String str18 = weightHelper0.getCategory((double) 'a', (double) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            double double21 = weightHelper0.calculateBMI((double) (short) -1, (double) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
    }

    @Test
    public void test0198() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0198");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        double double12 = weightHelper0.calculateBMI(100.0d, (double) 1L);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 'a', 0.0d);
        java.lang.String str18 = weightHelper0.getCategory(100000.0d, 18705.66924805078d);
        // The following exception was thrown during execution in test generation
        try {
            double double21 = weightHelper0.calculateBMI((double) (short) -1, 0.07311616000000003d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.0d + "'", double12 == 1.0d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
    }

    @Test
    public void test0199() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0199");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        double double12 = weightHelper0.calculateBMI(100.0d, (double) 1L);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 'a', 0.0d);
        java.lang.String str18 = weightHelper0.getCategory(100000.0d, 18705.66924805078d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str21 = weightHelper0.getCategory((double) (byte) 0, 3.6982248520710055d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.0d + "'", double12 == 1.0d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
    }

    @Test
    public void test0200() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0200");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 1.0f, 0.0d);
        java.lang.String str18 = weightHelper0.getCategory(999.9999999999998d, (double) 0);
        double double21 = weightHelper0.calculateBMI(369.82248520710056d, 10.0d);
        java.lang.String str24 = weightHelper0.getBMICategory((double) 10L, 369.82248520710056d);
        java.lang.String str27 = weightHelper0.getBMICategory(976.5625d, (double) 100.0f);
        // The following exception was thrown during execution in test generation
        try {
            double double30 = weightHelper0.calculateBMI((double) (byte) 10, (double) (-1.0f));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.7311616000000002d + "'", double21 == 0.7311616000000002d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Underweight" + "'", str27, "Underweight");
    }

    @Test
    public void test0201() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0201");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        java.lang.String str9 = weightHelper0.getCategory(1.5006249999999997E-9d, (double) (byte) 1);
        java.lang.Class<?> wildcardClass10 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test0202() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0202");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI((double) (short) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100L, 0.07311616000000003d);
        java.lang.String str12 = weightHelper0.getBMICategory((double) 1, (double) 100.0f);
        java.lang.String str15 = weightHelper0.getCategory(8.163265306122451d, (double) 10L);
        double double18 = weightHelper0.calculateBMI((double) '#', 18705.66924805078d);
        java.lang.Class<?> wildcardClass19 = weightHelper0.getClass();
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 152699.34080041456d + "'", double18 == 152699.34080041456d);
        org.junit.Assert.assertNotNull(wildcardClass19);
    }

    @Test
    public void test0203() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0203");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory((double) '4', (double) (short) 0);
        double double9 = weightHelper0.calculateBMI((double) 1.0f, (double) '#');
        java.lang.Class<?> wildcardClass10 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 350000.0d + "'", double9 == 350000.0d);
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test0204() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0204");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        double double12 = weightHelper0.calculateBMI(100.0d, (double) 1L);
        double double15 = weightHelper0.calculateBMI(0.5200000000000001d, (double) (short) 10);
        java.lang.String str18 = weightHelper0.getBMICategory(0.7311616000000002d, 816.326530612245d);
        // The following exception was thrown during execution in test generation
        try {
            double double21 = weightHelper0.calculateBMI((double) (short) 0, (double) '4');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.0d + "'", double12 == 1.0d);
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 369822.4852071004d + "'", double15 == 369822.4852071004d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
    }

    @Test
    public void test0205() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0205");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 1.0f, 0.0d);
        java.lang.String str18 = weightHelper0.getCategory(999.9999999999998d, (double) 0);
        double double21 = weightHelper0.calculateBMI((double) (byte) 100, (double) 10);
        java.lang.String str24 = weightHelper0.getBMICategory(999.9999999999998d, (double) (byte) 0);
        java.lang.String str27 = weightHelper0.getCategory(1.0000000000000003E-4d, 350000.0d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 10.0d + "'", double21 == 10.0d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Underweight" + "'", str24, "Underweight");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Obese" + "'", str27, "Obese");
    }

    @Test
    public void test0206() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0206");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getCategory((double) 1, (double) '4');
        java.lang.String str12 = weightHelper0.getCategory((double) 1, (double) 100);
        // The following exception was thrown during execution in test generation
        try {
            double double15 = weightHelper0.calculateBMI((double) (byte) 0, (double) (short) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
    }

    @Test
    public void test0207() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0207");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        double double12 = weightHelper0.calculateBMI(100.0d, (double) 1L);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 'a', 0.0d);
        java.lang.String str18 = weightHelper0.getBMICategory((double) 10L, 0.7311616000000002d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str21 = weightHelper0.getCategory(1367.686705647561d, (-1.0d));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.0d + "'", double12 == 1.0d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
    }

    @Test
    public void test0208() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0208");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        java.lang.String str6 = weightHelper0.getBMICategory(1.0d, (double) (short) 10);
        java.lang.String str9 = weightHelper0.getBMICategory((double) (short) 1, 0.0d);
        double double12 = weightHelper0.calculateBMI((double) (short) 10, 18705.66924805078d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str15 = weightHelper0.getCategory(0.0d, (double) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Obese" + "'", str6, "Obese");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1870566.9248050777d + "'", double12 == 1870566.9248050777d);
    }

    @Test
    public void test0209() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0209");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory((double) 1L, (double) 10L);
        java.lang.String str6 = weightHelper0.getCategory(100000.0d, 0.1048576d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
    }

    @Test
    public void test0210() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0210");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(10.0d, (double) (byte) 100);
        double double15 = weightHelper0.calculateBMI(0.07311616000000003d, (double) (byte) 0);
        java.lang.String str18 = weightHelper0.getCategory(8163265.30612245d, (double) 100);
        java.lang.String str21 = weightHelper0.getCategory((double) 10.0f, 1.0000000000000003E-4d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str24 = weightHelper0.getBMICategory(2.857942574656973E-9d, (-1.0d));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.0d + "'", double15 == 0.0d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
    }

    @Test
    public void test0211() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0211");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 100L, (double) 0);
        // The following exception was thrown during execution in test generation
        try {
            double double18 = weightHelper0.calculateBMI((double) (short) 0, 0.0d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
    }

    @Test
    public void test0212() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0212");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        double double15 = weightHelper0.calculateBMI((double) '#', (double) (byte) 100);
        java.lang.String str18 = weightHelper0.getCategory((double) 1, (double) 100L);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str21 = weightHelper0.getBMICategory((double) 0.0f, (double) (short) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 816.326530612245d + "'", double15 == 816.326530612245d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
    }

    @Test
    public void test0213() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0213");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 100L, (double) 0);
        java.lang.String str18 = weightHelper0.getCategory((double) (byte) 100, 0.0d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str21 = weightHelper0.getBMICategory((double) (short) 100, (double) (-1));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
    }

    @Test
    public void test0214() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0214");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(10.0d, (double) (byte) 100);
        java.lang.String str15 = weightHelper0.getCategory((double) 'a', (double) (short) 100);
        double double18 = weightHelper0.calculateBMI(1.5006249999999997E-9d, 0.07311616000000003d);
        java.lang.String str21 = weightHelper0.getCategory(10.0d, 816.326530612245d);
        java.lang.Class<?> wildcardClass22 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 3.246900796749102E20d + "'", double18 == 3.246900796749102E20d);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass22);
    }

    @Test
    public void test0215() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0215");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        double double12 = weightHelper0.calculateBMI(100.0d, (double) 1L);
        double double15 = weightHelper0.calculateBMI(0.5200000000000001d, (double) (short) 10);
        java.lang.String str18 = weightHelper0.getBMICategory(0.7311616000000002d, 816.326530612245d);
        java.lang.String str21 = weightHelper0.getBMICategory(52.0d, 100000.0d);
        java.lang.Class<?> wildcardClass22 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.0d + "'", double12 == 1.0d);
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 369822.4852071004d + "'", double15 == 369822.4852071004d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass22);
    }

    @Test
    public void test0216() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0216");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        double double15 = weightHelper0.calculateBMI((double) '#', (double) (byte) 100);
        double double18 = weightHelper0.calculateBMI((double) (byte) 100, 0.1048576d);
        java.lang.Class<?> wildcardClass19 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 816.326530612245d + "'", double15 == 816.326530612245d);
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 0.1048576d + "'", double18 == 0.1048576d);
        org.junit.Assert.assertNotNull(wildcardClass19);
    }

    @Test
    public void test0217() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0217");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        java.lang.String str9 = weightHelper0.getCategory(1.5006249999999997E-9d, (double) (byte) 1);
        java.lang.String str12 = weightHelper0.getCategory((double) 10L, (double) 0L);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 10.0f, 8.163265306122451d);
        java.lang.Class<?> wildcardClass16 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass16);
    }

    @Test
    public void test0218() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0218");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(320000.0d, (double) (byte) 1);
        java.lang.String str15 = weightHelper0.getCategory(3.4990206201747274E8d, (double) 100);
        java.lang.String str18 = weightHelper0.getCategory(1870566.9248050777d, 0.7311616000000002d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
    }

    @Test
    public void test0219() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0219");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(10.0d, (double) (byte) 100);
        double double15 = weightHelper0.calculateBMI(0.07311616000000003d, (double) (byte) 0);
        double double18 = weightHelper0.calculateBMI((double) (byte) 1, 816.326530612245d);
        double double21 = weightHelper0.calculateBMI(9999.999999999998d, (double) ' ');
        // The following exception was thrown during execution in test generation
        try {
            double double24 = weightHelper0.calculateBMI((double) (-1), 816.326530612245d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.0d + "'", double15 == 0.0d);
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 8163265.30612245d + "'", double18 == 8163265.30612245d);
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.003200000000000001d + "'", double21 == 0.003200000000000001d);
    }

    @Test
    public void test0220() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0220");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(320000.0d, (double) (byte) 1);
        java.lang.String str15 = weightHelper0.getCategory(3.4990206201747274E8d, (double) 100);
        double double18 = weightHelper0.calculateBMI(8.163265306122451d, 2.857942574656973E-9d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 4.288700076094618E-7d + "'", double18 == 4.288700076094618E-7d);
    }

    @Test
    public void test0221() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0221");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        double double9 = weightHelper0.calculateBMI((double) (short) 100, (double) 0.0f);
        // The following exception was thrown during execution in test generation
        try {
            double double12 = weightHelper0.calculateBMI(0.0d, 1.0E-4d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 0.0d + "'", double9 == 0.0d);
    }

    @Test
    public void test0222() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0222");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(10.0d, (double) (byte) 100);
        java.lang.String str15 = weightHelper0.getCategory(10.0d, (double) (byte) 10);
        java.lang.String str18 = weightHelper0.getCategory(3.246900796749102E20d, 8.163265306122451d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str21 = weightHelper0.getBMICategory((double) 0, (double) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
    }

    @Test
    public void test0223() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0223");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory((double) '4', (double) (short) 0);
        double double9 = weightHelper0.calculateBMI((double) 1.0f, (double) '#');
        java.lang.String str12 = weightHelper0.getBMICategory((double) 100, (double) 100.0f);
        java.lang.Class<?> wildcardClass13 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 350000.0d + "'", double9 == 350000.0d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test0224() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0224");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        double double12 = weightHelper0.calculateBMI((double) 10L, (double) (short) 10);
        // The following exception was thrown during execution in test generation
        try {
            double double15 = weightHelper0.calculateBMI(0.0d, 18705.66924805078d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 999.9999999999998d + "'", double12 == 999.9999999999998d);
    }

    @Test
    public void test0225() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0225");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(10.0d, (double) (byte) 100);
        double double15 = weightHelper0.calculateBMI(0.07311616000000003d, (double) (byte) 0);
        java.lang.String str18 = weightHelper0.getCategory(8163265.30612245d, (double) 100);
        java.lang.String str21 = weightHelper0.getCategory((double) 10.0f, 1.0000000000000003E-4d);
        java.lang.String str24 = weightHelper0.getBMICategory((double) 1, 369.82248520710056d);
        java.lang.Class<?> wildcardClass25 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.0d + "'", double15 == 0.0d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass25);
    }

    @Test
    public void test0226() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0226");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI(320000.0d, 100.0d);
        // The following exception was thrown during execution in test generation
        try {
            double double9 = weightHelper0.calculateBMI((-1.0d), 1.5006249999999997E-9d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 9.765625E-6d + "'", double6 == 9.765625E-6d);
    }

    @Test
    public void test0227() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0227");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory((double) '4', (double) (short) 0);
        double double9 = weightHelper0.calculateBMI((double) 1.0f, (double) '#');
        double double12 = weightHelper0.calculateBMI((double) '#', 0.9700000000000003d);
        double double15 = weightHelper0.calculateBMI(1870566.9248050777d, 1367.686705647561d);
        java.lang.Class<?> wildcardClass16 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 350000.0d + "'", double9 == 350000.0d);
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 7.918367346938779d + "'", double12 == 7.918367346938779d);
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 3.908770064862507E-6d + "'", double15 == 3.908770064862507E-6d);
        org.junit.Assert.assertNotNull(wildcardClass16);
    }

    @Test
    public void test0228() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0228");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory((double) '4', (double) (short) 0);
        double double9 = weightHelper0.calculateBMI((double) 1.0f, (double) '#');
        double double12 = weightHelper0.calculateBMI((double) '#', 0.9700000000000003d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str15 = weightHelper0.getBMICategory((double) (byte) -1, 152699.34080041456d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 350000.0d + "'", double9 == 350000.0d);
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 7.918367346938779d + "'", double12 == 7.918367346938779d);
    }

    @Test
    public void test0229() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0229");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        java.lang.String str6 = weightHelper0.getBMICategory(1.0d, (double) (short) 10);
        java.lang.String str9 = weightHelper0.getCategory(0.07311616000000003d, (double) ' ');
        double double12 = weightHelper0.calculateBMI(100000.0d, 8163265.30612245d);
        // The following exception was thrown during execution in test generation
        try {
            double double15 = weightHelper0.calculateBMI((double) (byte) -1, 9999.999999999998d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Obese" + "'", str6, "Obese");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 8.163265306122451d + "'", double12 == 8.163265306122451d);
    }

    @Test
    public void test0230() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0230");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        double double12 = weightHelper0.calculateBMI(100.0d, (double) 1L);
        double double15 = weightHelper0.calculateBMI(0.5200000000000001d, (double) (short) 10);
        java.lang.String str18 = weightHelper0.getBMICategory(0.7311616000000002d, 816.326530612245d);
        java.lang.String str21 = weightHelper0.getBMICategory((double) 10.0f, 350000.0d);
        double double24 = weightHelper0.calculateBMI(187.05669248050785d, 0.0d);
        java.lang.String str27 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.Class<?> wildcardClass28 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.0d + "'", double12 == 1.0d);
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 369822.4852071004d + "'", double15 == 369822.4852071004d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 0.0d + "'", double24 == 0.0d);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Underweight" + "'", str27, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass28);
    }

    @Test
    public void test0231() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0231");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        java.lang.String str6 = weightHelper0.getCategory((double) '#', (double) 1L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 10.0f, (double) 10.0f);
        double double12 = weightHelper0.calculateBMI(0.7311616000000002d, (double) 100);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str15 = weightHelper0.getCategory((double) (byte) -1, (-1.0d));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1870566.9248050782d + "'", double12 == 1870566.9248050782d);
    }

    @Test
    public void test0232() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0232");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        double double9 = weightHelper0.calculateBMI((double) '4', (double) 100);
        double double12 = weightHelper0.calculateBMI((double) 10, (double) 0L);
        java.lang.String str15 = weightHelper0.getBMICategory((double) (byte) 10, (double) 100L);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str18 = weightHelper0.getCategory((double) (short) 0, 3.4990206201747237E24d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 369.82248520710056d + "'", double9 == 369.82248520710056d);
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 0.0d + "'", double12 == 0.0d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
    }

    @Test
    public void test0233() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0233");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getCategory((double) 1, (double) '4');
        double double12 = weightHelper0.calculateBMI(9999.999999999998d, (double) 1);
        java.lang.String str15 = weightHelper0.getCategory(8163265.30612245d, 3.246900796749102E20d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str18 = weightHelper0.getCategory((double) (-1.0f), 1.0d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.0000000000000003E-4d + "'", double12 == 1.0000000000000003E-4d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
    }

    @Test
    public void test0234() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0234");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        double double9 = weightHelper0.calculateBMI((double) '4', (double) 100);
        double double12 = weightHelper0.calculateBMI((double) 10, (double) 0L);
        double double15 = weightHelper0.calculateBMI(0.7311616000000002d, 1367.686705647561d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 369.82248520710056d + "'", double9 == 369.82248520710056d);
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 0.0d + "'", double12 == 0.0d);
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 2.5583495150799464E7d + "'", double15 == 2.5583495150799464E7d);
    }

    @Test
    public void test0235() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0235");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 1.0f, 3.6982248520710055d);
        // The following exception was thrown during execution in test generation
        try {
            double double9 = weightHelper0.calculateBMI(9.765625E-6d, (double) (byte) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 36982.248520710054d + "'", double6 == 36982.248520710054d);
    }

    @Test
    public void test0236() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0236");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI(1870566.9248050784d, 1.0d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str9 = weightHelper0.getBMICategory((double) (-1.0f), 1.2243145300407938E21d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 2.857942574656973E-9d + "'", double6 == 2.857942574656973E-9d);
    }

    @Test
    public void test0237() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0237");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        java.lang.String str6 = weightHelper0.getCategory((double) '#', (double) 1L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 10.0f, (double) 10.0f);
        double double12 = weightHelper0.calculateBMI(8163265.30612245d, (double) 10.0f);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str15 = weightHelper0.getBMICategory((double) 0.0f, 8.163265306122451d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.5006249999999997E-9d + "'", double12 == 1.5006249999999997E-9d);
    }

    @Test
    public void test0238() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0238");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI((double) (short) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getBMICategory(999.9999999999998d, (double) (byte) 100);
        java.lang.String str12 = weightHelper0.getBMICategory((double) 10L, 0.7311616000000002d);
        java.lang.Class<?> wildcardClass13 = weightHelper0.getClass();
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test0239() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0239");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory((double) 1L, (double) 10L);
        double double6 = weightHelper0.calculateBMI(100.0d, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory((double) (byte) 10, 1.0d);
        java.lang.Class<?> wildcardClass10 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test0240() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0240");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        double double9 = weightHelper0.calculateBMI((double) '4', (double) 100);
        java.lang.String str12 = weightHelper0.getCategory((double) (byte) 100, 0.7311616000000002d);
        java.lang.Class<?> wildcardClass13 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 369.82248520710056d + "'", double9 == 369.82248520710056d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test0241() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0241");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getCategory((double) 1, (double) '4');
        double double12 = weightHelper0.calculateBMI(9999.999999999998d, (double) 1);
        java.lang.Class<?> wildcardClass13 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.0000000000000003E-4d + "'", double12 == 1.0000000000000003E-4d);
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test0242() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0242");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 100L, (double) 0);
        java.lang.String str18 = weightHelper0.getCategory((double) (byte) 100, 0.0d);
        java.lang.String str21 = weightHelper0.getBMICategory(0.005345972853145603d, 8.163265306122451d);
        java.lang.Class<?> wildcardClass22 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass22);
    }

    @Test
    public void test0243() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0243");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI((double) (short) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100L, 0.07311616000000003d);
        java.lang.String str12 = weightHelper0.getBMICategory((double) 10L, (double) (byte) 100);
        // The following exception was thrown during execution in test generation
        try {
            double double15 = weightHelper0.calculateBMI((double) (byte) -1, (double) 10L);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
    }

    @Test
    public void test0244() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0244");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(10.0d, 18705.66924805078d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str12 = weightHelper0.getCategory(0.005058012964672932d, (double) (short) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
    }

    @Test
    public void test0245() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0245");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI((double) (short) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100L, 0.07311616000000003d);
        java.lang.String str12 = weightHelper0.getBMICategory((double) 1, (double) 100.0f);
        java.lang.String str15 = weightHelper0.getCategory(8.163265306122451d, (double) 10L);
        double double18 = weightHelper0.calculateBMI((double) 1, 1.2243145300407938E21d);
        java.lang.Class<?> wildcardClass19 = weightHelper0.getClass();
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 1.2243145300407937E25d + "'", double18 == 1.2243145300407937E25d);
        org.junit.Assert.assertNotNull(wildcardClass19);
    }

    @Test
    public void test0246() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0246");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        double double15 = weightHelper0.calculateBMI((double) '#', (double) (byte) 100);
        java.lang.String str18 = weightHelper0.getCategory((double) 1, (double) 100L);
        java.lang.String str21 = weightHelper0.getBMICategory((double) (byte) 10, (double) 10.0f);
        double double24 = weightHelper0.calculateBMI((double) 10, (double) 0L);
        java.lang.String str27 = weightHelper0.getBMICategory(369822.4852071004d, (double) 10);
        double double30 = weightHelper0.calculateBMI(1.0379025401211599E7d, 0.5968666122448982d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 816.326530612245d + "'", double15 == 816.326530612245d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 0.0d + "'", double24 == 0.0d);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Underweight" + "'", str27, "Underweight");
        org.junit.Assert.assertTrue("'" + double30 + "' != '" + 5.540693623171629E-11d + "'", double30 == 5.540693623171629E-11d);
    }

    @Test
    public void test0247() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0247");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        double double12 = weightHelper0.calculateBMI(100.0d, (double) 1L);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 'a', 0.0d);
        java.lang.String str18 = weightHelper0.getBMICategory((double) 10L, 0.7311616000000002d);
        java.lang.Class<?> wildcardClass19 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.0d + "'", double12 == 1.0d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass19);
    }

    @Test
    public void test0248() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0248");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        java.lang.String str9 = weightHelper0.getCategory((double) (byte) 1, (double) 0L);
        java.lang.String str12 = weightHelper0.getCategory((double) 1.0f, 1870566.9248050782d);
        java.lang.Class<?> wildcardClass13 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test0249() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0249");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(10.0d, (double) (byte) 100);
        double double15 = weightHelper0.calculateBMI(0.07311616000000003d, (double) (byte) 0);
        double double18 = weightHelper0.calculateBMI((double) (byte) 1, 816.326530612245d);
        double double21 = weightHelper0.calculateBMI(9999.999999999998d, (double) ' ');
        double double24 = weightHelper0.calculateBMI(0.07311616000000003d, 187.05669248050785d);
        double double27 = weightHelper0.calculateBMI(3.4990206201747274E8d, 2.2073469387755106E-7d);
        java.lang.String str30 = weightHelper0.getCategory(10.0d, 1.0E-4d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.0d + "'", double15 == 0.0d);
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 8163265.30612245d + "'", double18 == 8163265.30612245d);
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.003200000000000001d + "'", double21 == 0.003200000000000001d);
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 3.4990206201747274E8d + "'", double24 == 3.4990206201747274E8d);
        org.junit.Assert.assertTrue("'" + double27 + "' != '" + 1.8029247261338664E-20d + "'", double27 == 1.8029247261338664E-20d);
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "Underweight" + "'", str30, "Underweight");
    }

    @Test
    public void test0250() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0250");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 1.0f, 0.0d);
        java.lang.String str18 = weightHelper0.getCategory(999.9999999999998d, (double) 0);
        double double21 = weightHelper0.calculateBMI(369.82248520710056d, 10.0d);
        java.lang.String str24 = weightHelper0.getBMICategory((double) 10L, 369.82248520710056d);
        java.lang.Class<?> wildcardClass25 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.7311616000000002d + "'", double21 == 0.7311616000000002d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass25);
    }

    @Test
    public void test0251() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0251");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI(1870566.9248050784d, 1.0d);
        java.lang.Class<?> wildcardClass7 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 2.857942574656973E-9d + "'", double6 == 2.857942574656973E-9d);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test0252() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0252");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        double double12 = weightHelper0.calculateBMI(100.0d, (double) 1L);
        double double15 = weightHelper0.calculateBMI(0.5200000000000001d, (double) (short) 10);
        java.lang.String str18 = weightHelper0.getBMICategory(0.7311616000000002d, 816.326530612245d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str21 = weightHelper0.getCategory((double) (byte) 0, (double) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.0d + "'", double12 == 1.0d);
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 369822.4852071004d + "'", double15 == 369822.4852071004d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
    }

    @Test
    public void test0253() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0253");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getCategory((double) 1, (double) '4');
        java.lang.String str12 = weightHelper0.getCategory((double) (byte) 100, 0.07311616000000003d);
        double double15 = weightHelper0.calculateBMI((double) ' ', (double) 100L);
        java.lang.String str18 = weightHelper0.getBMICategory(52.0d, (double) 100L);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str21 = weightHelper0.getBMICategory((double) (short) 0, (double) 0L);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 976.5625d + "'", double15 == 976.5625d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
    }

    @Test
    public void test0254() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0254");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory((double) ' ', (double) 10);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str6 = weightHelper0.getCategory(100.0d, (-1.0d));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
    }

    @Test
    public void test0255() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0255");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        double double9 = weightHelper0.calculateBMI((double) '4', 0.7311616000000002d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str12 = weightHelper0.getCategory((double) 0L, 0.0d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 2.7040000000000006d + "'", double9 == 2.7040000000000006d);
    }

    @Test
    public void test0256() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0256");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        double double12 = weightHelper0.calculateBMI(100.0d, (double) 1L);
        double double15 = weightHelper0.calculateBMI(0.5200000000000001d, (double) (short) 10);
        java.lang.String str18 = weightHelper0.getBMICategory(0.7311616000000002d, 816.326530612245d);
        java.lang.Class<?> wildcardClass19 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.0d + "'", double12 == 1.0d);
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 369822.4852071004d + "'", double15 == 369822.4852071004d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass19);
    }

    @Test
    public void test0257() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0257");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        double double12 = weightHelper0.calculateBMI((double) 100, (double) '4');
        // The following exception was thrown during execution in test generation
        try {
            double double15 = weightHelper0.calculateBMI((double) 0.0f, 0.005345972853145603d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 52.0d + "'", double12 == 52.0d);
    }

    @Test
    public void test0258() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0258");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 1.0f, 0.0d);
        java.lang.String str18 = weightHelper0.getCategory(999.9999999999998d, (double) 0);
        double double21 = weightHelper0.calculateBMI(369.82248520710056d, 10.0d);
        java.lang.String str24 = weightHelper0.getBMICategory((double) 10L, 369.82248520710056d);
        java.lang.String str27 = weightHelper0.getCategory((double) 100, (double) (short) 10);
        java.lang.Class<?> wildcardClass28 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.7311616000000002d + "'", double21 == 0.7311616000000002d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Underweight" + "'", str27, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass28);
    }

    @Test
    public void test0259() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0259");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(10.0d, (double) (byte) 100);
        double double15 = weightHelper0.calculateBMI(0.07311616000000003d, (double) (byte) 0);
        double double18 = weightHelper0.calculateBMI((double) (byte) 1, 816.326530612245d);
        double double21 = weightHelper0.calculateBMI(9999.999999999998d, (double) ' ');
        double double24 = weightHelper0.calculateBMI(0.07311616000000003d, 187.05669248050785d);
        java.lang.String str27 = weightHelper0.getCategory(2.5583495150799464E7d, (double) 0L);
        java.lang.Class<?> wildcardClass28 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.0d + "'", double15 == 0.0d);
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 8163265.30612245d + "'", double18 == 8163265.30612245d);
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.003200000000000001d + "'", double21 == 0.003200000000000001d);
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 3.4990206201747274E8d + "'", double24 == 3.4990206201747274E8d);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Underweight" + "'", str27, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass28);
    }

    @Test
    public void test0260() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0260");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        java.lang.String str6 = weightHelper0.getBMICategory(1.0d, (double) (short) 10);
        java.lang.String str9 = weightHelper0.getCategory(0.07311616000000003d, (double) ' ');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str12 = weightHelper0.getCategory(0.6343571179135915d, (double) (short) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Obese" + "'", str6, "Obese");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
    }

    @Test
    public void test0261() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0261");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        double double12 = weightHelper0.calculateBMI(100.0d, (double) 1L);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 'a', 0.0d);
        java.lang.String str18 = weightHelper0.getCategory(3.4990206201747237E24d, 0.003200000000000001d);
        java.lang.Class<?> wildcardClass19 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.0d + "'", double12 == 1.0d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass19);
    }

    @Test
    public void test0262() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0262");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 1.0f, 0.0d);
        java.lang.String str18 = weightHelper0.getCategory(999.9999999999998d, (double) 0);
        double double21 = weightHelper0.calculateBMI((double) (byte) 100, (double) 10);
        double double24 = weightHelper0.calculateBMI(5.540693623171629E-11d, 3.4990206201747237E24d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 10.0d + "'", double21 == 10.0d);
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 1.1397726448827905E49d + "'", double24 == 1.1397726448827905E49d);
    }

    @Test
    public void test0263() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0263");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI((double) (short) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) (byte) 100, (double) (short) 10);
        double double12 = weightHelper0.calculateBMI((double) (byte) 100, 3.4990206201747274E8d);
        java.lang.String str15 = weightHelper0.getBMICategory((double) (short) 1, 3.4990206201747266E12d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 3.4990206201747274E8d + "'", double12 == 3.4990206201747274E8d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
    }

    @Test
    public void test0264() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0264");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory(999.9999999999998d, (double) (short) 100);
        double double12 = weightHelper0.calculateBMI(369.82248520710056d, 0.0d);
        // The following exception was thrown during execution in test generation
        try {
            double double15 = weightHelper0.calculateBMI(2.5583495150799464E7d, (double) (-1L));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 0.0d + "'", double12 == 0.0d);
    }

    @Test
    public void test0265() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0265");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        double double12 = weightHelper0.calculateBMI((double) 10L, (double) (short) 10);
        java.lang.String str15 = weightHelper0.getBMICategory(9999.999999999998d, 0.0d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str18 = weightHelper0.getCategory((double) 0, 7.311616000000002d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 999.9999999999998d + "'", double12 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
    }

    @Test
    public void test0266() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0266");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getCategory((double) 1, (double) '4');
        java.lang.String str12 = weightHelper0.getCategory((double) (byte) 100, 0.07311616000000003d);
        double double15 = weightHelper0.calculateBMI((double) ' ', (double) 100L);
        java.lang.Class<?> wildcardClass16 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 976.5625d + "'", double15 == 976.5625d);
        org.junit.Assert.assertNotNull(wildcardClass16);
    }

    @Test
    public void test0267() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0267");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI(369.82248520710056d, (double) (short) 1);
        java.lang.String str9 = weightHelper0.getBMICategory(8163265.30612245d, 0.6343571179135915d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.07311616000000003d + "'", double6 == 0.07311616000000003d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
    }

    @Test
    public void test0268() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0268");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory((double) 1L, (double) 10L);
        double double6 = weightHelper0.calculateBMI(100.0d, (double) 10L);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str9 = weightHelper0.getCategory((double) (-1L), 0.0d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
    }

    @Test
    public void test0269() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0269");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI((double) (short) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory((double) 1L, 0.5200000000000001d);
        java.lang.String str12 = weightHelper0.getBMICategory((double) 10, (double) 1.0f);
        // The following exception was thrown during execution in test generation
        try {
            double double15 = weightHelper0.calculateBMI((double) (byte) 0, (double) (-1.0f));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
    }

    @Test
    public void test0270() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0270");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory((double) '4', (double) (short) 0);
        double double9 = weightHelper0.calculateBMI((double) 1.0f, (double) '#');
        double double12 = weightHelper0.calculateBMI((double) '#', 0.9700000000000003d);
        java.lang.String str15 = weightHelper0.getBMICategory(1.0E-4d, (double) 0L);
        java.lang.Class<?> wildcardClass16 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 350000.0d + "'", double9 == 350000.0d);
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 7.918367346938779d + "'", double12 == 7.918367346938779d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass16);
    }

    @Test
    public void test0271() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0271");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(10.0d, (double) (byte) 100);
        double double15 = weightHelper0.calculateBMI(0.07311616000000003d, (double) (byte) 0);
        double double18 = weightHelper0.calculateBMI((double) (byte) 1, 816.326530612245d);
        double double21 = weightHelper0.calculateBMI(9999.999999999998d, (double) ' ');
        java.lang.String str24 = weightHelper0.getCategory(1.0E-4d, 3.4990206201747237E24d);
        double double27 = weightHelper0.calculateBMI(1.0000000000000003E-4d, 2.2073469387755106E-7d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.0d + "'", double15 == 0.0d);
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 8163265.30612245d + "'", double18 == 8163265.30612245d);
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.003200000000000001d + "'", double21 == 0.003200000000000001d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertTrue("'" + double27 + "' != '" + 220734.6938775509d + "'", double27 == 220734.6938775509d);
    }

    @Test
    public void test0272() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0272");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        java.lang.String str6 = weightHelper0.getCategory((double) ' ', (double) 10L);
        java.lang.Class<?> wildcardClass7 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Obese" + "'", str6, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test0273() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0273");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        double double12 = weightHelper0.calculateBMI(100.0d, (double) 1L);
        double double15 = weightHelper0.calculateBMI(0.5200000000000001d, (double) (short) 10);
        java.lang.String str18 = weightHelper0.getBMICategory(0.7311616000000002d, 816.326530612245d);
        java.lang.String str21 = weightHelper0.getBMICategory((double) 10.0f, 350000.0d);
        double double24 = weightHelper0.calculateBMI(187.05669248050785d, 0.0d);
        java.lang.String str27 = weightHelper0.getBMICategory((double) 100, 0.0d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str30 = weightHelper0.getCategory(0.0d, 27040.000000000004d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.0d + "'", double12 == 1.0d);
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 369822.4852071004d + "'", double15 == 369822.4852071004d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 0.0d + "'", double24 == 0.0d);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Underweight" + "'", str27, "Underweight");
    }

    @Test
    public void test0274() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0274");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 1, (double) 10);
        double double15 = weightHelper0.calculateBMI(27040.000000000004d, 369.82248520710056d);
        java.lang.Class<?> wildcardClass16 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.005058012964672932d + "'", double15 == 0.005058012964672932d);
        org.junit.Assert.assertNotNull(wildcardClass16);
    }

    @Test
    public void test0275() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0275");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        double double9 = weightHelper0.calculateBMI((double) '4', 0.7311616000000002d);
        java.lang.String str12 = weightHelper0.getBMICategory(1.0E12d, 1.0E-4d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str15 = weightHelper0.getCategory((double) (-1.0f), 52.0d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 2.7040000000000006d + "'", double9 == 2.7040000000000006d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
    }

    @Test
    public void test0276() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0276");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory((double) '4', (double) (short) 0);
        java.lang.String str9 = weightHelper0.getCategory(0.5200000000000001d, 350000.0d);
        java.lang.Class<?> wildcardClass10 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test0277() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0277");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        double double15 = weightHelper0.calculateBMI((double) '#', (double) (byte) 100);
        java.lang.String str18 = weightHelper0.getCategory((double) (byte) 1, 0.7311616000000002d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str21 = weightHelper0.getBMICategory((double) (-1), 0.003200000000000001d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 816.326530612245d + "'", double15 == 816.326530612245d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
    }

    @Test
    public void test0278() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0278");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getCategory((double) 1, (double) '4');
        java.lang.String str12 = weightHelper0.getCategory((double) 1, (double) 100);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 100, 187.05669248050785d);
        double double18 = weightHelper0.calculateBMI(1.0379025401211599E7d, (double) 0.0f);
        // The following exception was thrown during execution in test generation
        try {
            double double21 = weightHelper0.calculateBMI(0.0d, 1.0379025401211599E7d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 0.0d + "'", double18 == 0.0d);
    }

    @Test
    public void test0279() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0279");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        java.lang.String str9 = weightHelper0.getCategory((double) (byte) 1, (double) 0L);
        java.lang.String str12 = weightHelper0.getCategory((double) 100, (double) 10);
        // The following exception was thrown during execution in test generation
        try {
            double double15 = weightHelper0.calculateBMI((double) (short) -1, (double) (-1.0f));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
    }

    @Test
    public void test0280() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0280");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        java.lang.String str6 = weightHelper0.getCategory((double) '#', (double) 1L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 10.0f, (double) 10.0f);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str12 = weightHelper0.getBMICategory(1367.686705647561d, (-1.0d));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
    }

    @Test
    public void test0281() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0281");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        java.lang.String str9 = weightHelper0.getCategory((double) (byte) 1, (double) 0L);
        java.lang.String str12 = weightHelper0.getCategory((double) 100, (double) 10);
        java.lang.String str15 = weightHelper0.getBMICategory((double) '#', (double) (short) 10);
        double double18 = weightHelper0.calculateBMI(320000.0d, 1.1397726448827905E49d);
        java.lang.String str21 = weightHelper0.getCategory(220734.6938775509d, 2.2073469387755106E-7d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 1.1130592235183502E42d + "'", double18 == 1.1130592235183502E42d);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
    }

    @Test
    public void test0282() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0282");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getBMICategory(8.163265306122451d, 999.9999999999998d);
        double double15 = weightHelper0.calculateBMI(27040.000000000004d, (double) 0);
        java.lang.Class<?> wildcardClass16 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.0d + "'", double15 == 0.0d);
        org.junit.Assert.assertNotNull(wildcardClass16);
    }

    @Test
    public void test0283() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0283");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getCategory((double) 1, (double) '4');
        java.lang.String str12 = weightHelper0.getCategory((double) 1, (double) 100);
        java.lang.String str15 = weightHelper0.getBMICategory(100.0d, 0.0d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str18 = weightHelper0.getCategory((double) 0L, 1.2243145300407937E25d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
    }

    @Test
    public void test0284() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0284");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory(320000.0d, (double) (short) 0);
        java.lang.String str12 = weightHelper0.getCategory((double) 1, (double) '4');
        java.lang.String str15 = weightHelper0.getCategory(0.5200000000000001d, (double) 1.0f);
        // The following exception was thrown during execution in test generation
        try {
            double double18 = weightHelper0.calculateBMI((double) (-1), 0.0d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
    }

    @Test
    public void test0285() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0285");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        double double15 = weightHelper0.calculateBMI((double) '#', (double) (byte) 100);
        java.lang.String str18 = weightHelper0.getCategory((double) 1, (double) 100L);
        java.lang.String str21 = weightHelper0.getBMICategory((double) (byte) 10, (double) 10.0f);
        double double24 = weightHelper0.calculateBMI((double) 10, (double) 0L);
        java.lang.String str27 = weightHelper0.getBMICategory(3.246900796749102E20d, (double) (short) 1);
        double double30 = weightHelper0.calculateBMI(350000.0d, (double) 1);
        java.lang.Class<?> wildcardClass31 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 816.326530612245d + "'", double15 == 816.326530612245d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 0.0d + "'", double24 == 0.0d);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Underweight" + "'", str27, "Underweight");
        org.junit.Assert.assertTrue("'" + double30 + "' != '" + 8.16326530612245E-8d + "'", double30 == 8.16326530612245E-8d);
        org.junit.Assert.assertNotNull(wildcardClass31);
    }

    @Test
    public void test0286() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0286");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 1.0f, 0.0d);
        java.lang.String str18 = weightHelper0.getCategory(999.9999999999998d, (double) 0);
        double double21 = weightHelper0.calculateBMI(369.82248520710056d, 10.0d);
        java.lang.String str24 = weightHelper0.getBMICategory((double) 10L, 369.82248520710056d);
        double double27 = weightHelper0.calculateBMI(0.10000000000000003d, 816.326530612245d);
        java.lang.Class<?> wildcardClass28 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.7311616000000002d + "'", double21 == 0.7311616000000002d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertTrue("'" + double27 + "' != '" + 8.163265306122447E8d + "'", double27 == 8.163265306122447E8d);
        org.junit.Assert.assertNotNull(wildcardClass28);
    }

    @Test
    public void test0287() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0287");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(10.0d, (double) (byte) 100);
        double double15 = weightHelper0.calculateBMI(0.07311616000000003d, (double) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            double double18 = weightHelper0.calculateBMI(3.6982248520710055d, (double) (-1));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.0d + "'", double15 == 0.0d);
    }

    @Test
    public void test0288() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0288");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        double double15 = weightHelper0.calculateBMI((double) '#', (double) (byte) 100);
        java.lang.String str18 = weightHelper0.getCategory((double) 1, (double) 100L);
        java.lang.String str21 = weightHelper0.getBMICategory(0.003200000000000001d, 1.0E12d);
        double double24 = weightHelper0.calculateBMI(220734.6938775509d, 100.0d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 816.326530612245d + "'", double15 == 816.326530612245d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 2.052384862662374E-5d + "'", double24 == 2.052384862662374E-5d);
    }

    @Test
    public void test0289() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0289");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 'a', (double) (byte) 1);
        double double18 = weightHelper0.calculateBMI((double) 10L, (double) 100L);
        double double21 = weightHelper0.calculateBMI((double) 1.0f, 2.7040000000000006d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str24 = weightHelper0.getBMICategory(220734.6938775509d, (double) (-1.0f));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 9999.999999999998d + "'", double18 == 9999.999999999998d);
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 27040.000000000004d + "'", double21 == 27040.000000000004d);
    }

    @Test
    public void test0290() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0290");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(10.0d, (double) (byte) 100);
        double double15 = weightHelper0.calculateBMI(0.07311616000000003d, (double) (byte) 0);
        java.lang.String str18 = weightHelper0.getCategory(8163265.30612245d, (double) 100);
        java.lang.String str21 = weightHelper0.getCategory(100000.0d, (double) (short) 0);
        java.lang.String str24 = weightHelper0.getCategory(3.4990206201747274E8d, 1.0000000000000003E-4d);
        java.lang.String str27 = weightHelper0.getCategory((double) 'a', 10.0d);
        java.lang.Class<?> wildcardClass28 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.0d + "'", double15 == 0.0d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Underweight" + "'", str24, "Underweight");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Underweight" + "'", str27, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass28);
    }

    @Test
    public void test0291() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0291");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory(999.9999999999998d, (double) (short) 100);
        java.lang.String str12 = weightHelper0.getCategory((double) (byte) 10, 1.0d);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 10, 0.07311616000000003d);
        double double18 = weightHelper0.calculateBMI((double) 10L, (double) 10.0f);
        java.lang.String str21 = weightHelper0.getCategory(4.801999999999999E-9d, 0.0027722042974172643d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str24 = weightHelper0.getBMICategory((double) (-1L), 1.0E-4d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 999.9999999999998d + "'", double18 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
    }

    @Test
    public void test0292() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0292");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(10.0d, (double) (byte) 100);
        double double15 = weightHelper0.calculateBMI(0.07311616000000003d, (double) (byte) 0);
        double double18 = weightHelper0.calculateBMI((double) (byte) 1, 816.326530612245d);
        java.lang.Class<?> wildcardClass19 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.0d + "'", double15 == 0.0d);
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 8163265.30612245d + "'", double18 == 8163265.30612245d);
        org.junit.Assert.assertNotNull(wildcardClass19);
    }

    @Test
    public void test0293() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0293");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory((double) '4', (double) (short) 0);
        double double9 = weightHelper0.calculateBMI((double) 1.0f, (double) '#');
        java.lang.String str12 = weightHelper0.getBMICategory((double) 100, (double) 100.0f);
        java.lang.String str15 = weightHelper0.getBMICategory(52.0d, 976.5625d);
        double double18 = weightHelper0.calculateBMI((double) 1.0f, 187.05669248050785d);
        double double21 = weightHelper0.calculateBMI(1.2243145300407938E21d, 0.0d);
        java.lang.Class<?> wildcardClass22 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 350000.0d + "'", double9 == 350000.0d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 1870566.9248050784d + "'", double18 == 1870566.9248050784d);
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.0d + "'", double21 == 0.0d);
        org.junit.Assert.assertNotNull(wildcardClass22);
    }

    @Test
    public void test0294() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0294");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(10.0d, (double) (byte) 100);
        double double15 = weightHelper0.calculateBMI(0.07311616000000003d, (double) (byte) 0);
        java.lang.String str18 = weightHelper0.getCategory(8163265.30612245d, (double) 100);
        java.lang.Class<?> wildcardClass19 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.0d + "'", double15 == 0.0d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass19);
    }

    @Test
    public void test0295() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0295");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory(320000.0d, (double) (short) 0);
        java.lang.String str12 = weightHelper0.getCategory((double) 1, (double) '4');
        java.lang.String str15 = weightHelper0.getBMICategory(350000.0d, (double) 0L);
        double double18 = weightHelper0.calculateBMI(0.07311616000000003d, 1.0000000000000003E-4d);
        java.lang.String str21 = weightHelper0.getCategory(1.0E-4d, 3.6982248520710055d);
        java.lang.Class<?> wildcardClass22 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 187.05669248050785d + "'", double18 == 187.05669248050785d);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass22);
    }

    @Test
    public void test0296() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0296");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        double double9 = weightHelper0.calculateBMI((double) '4', (double) 100);
        java.lang.String str12 = weightHelper0.getBMICategory((double) 10L, 1500.624999999999d);
        java.lang.Class<?> wildcardClass13 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 369.82248520710056d + "'", double9 == 369.82248520710056d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test0297() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0297");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(10.0d, (double) (byte) 100);
        java.lang.String str15 = weightHelper0.getCategory((double) 'a', (double) (short) 100);
        double double18 = weightHelper0.calculateBMI(1.5006249999999997E-9d, 0.07311616000000003d);
        double double21 = weightHelper0.calculateBMI(1367.686705647561d, 1367.686705647561d);
        java.lang.String str24 = weightHelper0.getCategory(4.288700076094618E-7d, 350000.0d);
        java.lang.Class<?> wildcardClass25 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 3.246900796749102E20d + "'", double18 == 3.246900796749102E20d);
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 7.311616000000002d + "'", double21 == 7.311616000000002d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass25);
    }

    @Test
    public void test0298() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0298");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        java.lang.String str6 = weightHelper0.getCategory((double) '4', (double) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str9 = weightHelper0.getCategory((double) (byte) 0, 0.0d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
    }

    @Test
    public void test0299() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0299");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        double double9 = weightHelper0.calculateBMI((double) '4', (double) 100);
        java.lang.String str12 = weightHelper0.getBMICategory(100000.0d, (double) 0L);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 1, (double) 10);
        java.lang.String str18 = weightHelper0.getBMICategory(1500.624999999999d, 0.0d);
        double double21 = weightHelper0.calculateBMI(816.326530612245d, 1870566.9248050777d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 369.82248520710056d + "'", double9 == 369.82248520710056d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 28070.194915356184d + "'", double21 == 28070.194915356184d);
    }

    @Test
    public void test0300() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0300");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 1.0f, 0.0d);
        java.lang.String str18 = weightHelper0.getCategory(999.9999999999998d, (double) 0);
        double double21 = weightHelper0.calculateBMI((double) (byte) 100, (double) 10);
        java.lang.String str24 = weightHelper0.getBMICategory(999.9999999999998d, (double) (byte) 0);
        java.lang.Class<?> wildcardClass25 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 10.0d + "'", double21 == 10.0d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Underweight" + "'", str24, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass25);
    }

    @Test
    public void test0301() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0301");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        double double15 = weightHelper0.calculateBMI((double) '#', (double) (byte) 100);
        java.lang.String str18 = weightHelper0.getBMICategory(0.5200000000000001d, (double) 0);
        java.lang.String str21 = weightHelper0.getCategory(1367.686705647561d, (double) 1);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 816.326530612245d + "'", double15 == 816.326530612245d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
    }

    @Test
    public void test0302() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0302");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        double double9 = weightHelper0.calculateBMI((double) '4', (double) 100);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str12 = weightHelper0.getCategory((double) 0.0f, 0.1048576d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 369.82248520710056d + "'", double9 == 369.82248520710056d);
    }

    @Test
    public void test0303() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0303");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        double double9 = weightHelper0.calculateBMI((double) '4', 0.7311616000000002d);
        java.lang.String str12 = weightHelper0.getBMICategory(1.0E12d, 1.0E-4d);
        java.lang.String str15 = weightHelper0.getCategory(369822.4852071004d, (double) 'a');
        // The following exception was thrown during execution in test generation
        try {
            double double18 = weightHelper0.calculateBMI((double) (short) 0, 7.588744818790516E7d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 2.7040000000000006d + "'", double9 == 2.7040000000000006d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
    }

    @Test
    public void test0304() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0304");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        java.lang.String str9 = weightHelper0.getCategory(1.5006249999999997E-9d, (double) (byte) 1);
        java.lang.String str12 = weightHelper0.getCategory((double) 10L, (double) 0L);
        java.lang.String str15 = weightHelper0.getBMICategory((double) ' ', (double) 10);
        double double18 = weightHelper0.calculateBMI(0.1048576d, 3.670016E19d);
        java.lang.Class<?> wildcardClass19 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 3.337860107421876E25d + "'", double18 == 3.337860107421876E25d);
        org.junit.Assert.assertNotNull(wildcardClass19);
    }

    @Test
    public void test0305() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0305");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 1.0f, 0.0d);
        java.lang.String str18 = weightHelper0.getCategory(999.9999999999998d, (double) 0);
        double double21 = weightHelper0.calculateBMI(369.82248520710056d, 10.0d);
        java.lang.String str24 = weightHelper0.getBMICategory((double) 10L, 369.82248520710056d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str27 = weightHelper0.getCategory((-1.0d), 4.801999999999999E-9d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.7311616000000002d + "'", double21 == 0.7311616000000002d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
    }

    @Test
    public void test0306() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0306");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(10.0d, (double) (byte) 100);
        java.lang.String str15 = weightHelper0.getCategory((double) 'a', (double) (short) 100);
        double double18 = weightHelper0.calculateBMI(1.5006249999999997E-9d, 0.07311616000000003d);
        double double21 = weightHelper0.calculateBMI(1367.686705647561d, 1367.686705647561d);
        java.lang.Class<?> wildcardClass22 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 3.246900796749102E20d + "'", double18 == 3.246900796749102E20d);
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 7.311616000000002d + "'", double21 == 7.311616000000002d);
        org.junit.Assert.assertNotNull(wildcardClass22);
    }

    @Test
    public void test0307() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0307");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory(320000.0d, (double) (short) 0);
        java.lang.String str12 = weightHelper0.getCategory((double) 1, (double) '4');
        java.lang.String str15 = weightHelper0.getBMICategory(350000.0d, (double) 0L);
        java.lang.String str18 = weightHelper0.getCategory(0.9700000000000003d, 1367.686705647561d);
        java.lang.Class<?> wildcardClass19 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass19);
    }

    @Test
    public void test0308() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0308");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        java.lang.String str9 = weightHelper0.getCategory((double) (byte) 1, (double) 0L);
        java.lang.String str12 = weightHelper0.getCategory((double) 100, (double) 10);
        java.lang.String str15 = weightHelper0.getBMICategory((double) '#', (double) (short) 10);
        double double18 = weightHelper0.calculateBMI(320000.0d, 1.1397726448827905E49d);
        java.lang.Class<?> wildcardClass19 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 1.1130592235183502E42d + "'", double18 == 1.1130592235183502E42d);
        org.junit.Assert.assertNotNull(wildcardClass19);
    }

    @Test
    public void test0309() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0309");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        double double9 = weightHelper0.calculateBMI((double) '4', (double) 100);
        java.lang.String str12 = weightHelper0.getCategory((double) (byte) 100, 0.7311616000000002d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str15 = weightHelper0.getCategory(3.246900796749102E20d, (double) (byte) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 369.82248520710056d + "'", double9 == 369.82248520710056d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
    }

    @Test
    public void test0310() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0310");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory((double) '4', (double) (short) 0);
        double double9 = weightHelper0.calculateBMI((double) 1.0f, (double) '#');
        java.lang.String str12 = weightHelper0.getBMICategory((double) 1, 8.163265306122451d);
        java.lang.Class<?> wildcardClass13 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 350000.0d + "'", double9 == 350000.0d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test0311() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0311");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 'a', (double) (byte) 1);
        double double18 = weightHelper0.calculateBMI((double) 10L, (double) 100L);
        java.lang.String str21 = weightHelper0.getBMICategory(55485.98803698586d, 2.2073469387755106E-7d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 9999.999999999998d + "'", double18 == 9999.999999999998d);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
    }

    @Test
    public void test0312() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0312");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        java.lang.String str6 = weightHelper0.getCategory((double) '4', (double) (short) 0);
        java.lang.String str9 = weightHelper0.getBMICategory(9.765625E-6d, 7.918367346938779d);
        // The following exception was thrown during execution in test generation
        try {
            double double12 = weightHelper0.calculateBMI(3.4990206201747266E12d, (double) (-1L));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
    }

    @Test
    public void test0313() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0313");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 1, (double) 10);
        double double15 = weightHelper0.calculateBMI(27040.000000000004d, 369.82248520710056d);
        double double18 = weightHelper0.calculateBMI(8.163265306122447E8d, 0.10000000000000003d);
        java.lang.Class<?> wildcardClass19 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.005058012964672932d + "'", double15 == 0.005058012964672932d);
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 1.5006250000000012E-15d + "'", double18 == 1.5006250000000012E-15d);
        org.junit.Assert.assertNotNull(wildcardClass19);
    }

    @Test
    public void test0314() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0314");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str6 = weightHelper0.getBMICategory((double) (-1), (double) (short) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
    }

    @Test
    public void test0315() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0315");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(320000.0d, (double) (byte) 1);
        java.lang.String str15 = weightHelper0.getBMICategory(320000.0d, (double) (short) 10);
        java.lang.Class<?> wildcardClass16 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass16);
    }

    @Test
    public void test0316() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0316");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 1.0f, 3.6982248520710055d);
        java.lang.String str9 = weightHelper0.getCategory(1.5006249999999997E-9d, 0.5200000000000001d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 36982.248520710054d + "'", double6 == 36982.248520710054d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
    }

    @Test
    public void test0317() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0317");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory(320000.0d, (double) '4');
        java.lang.Class<?> wildcardClass13 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test0318() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0318");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        java.lang.String str9 = weightHelper0.getCategory((double) (byte) 1, (double) 0L);
        double double12 = weightHelper0.calculateBMI(999.9999999999998d, (double) (byte) 10);
        java.lang.String str15 = weightHelper0.getCategory(1.2243145300407937E25d, 9.765625E-6d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 0.10000000000000003d + "'", double12 == 0.10000000000000003d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
    }

    @Test
    public void test0319() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0319");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        java.lang.String str9 = weightHelper0.getCategory(1.5006249999999997E-9d, (double) (byte) 1);
        java.lang.String str12 = weightHelper0.getCategory((double) 10L, (double) 0L);
        java.lang.String str15 = weightHelper0.getBMICategory((double) ' ', (double) 10);
        java.lang.Class<?> wildcardClass16 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass16);
    }

    @Test
    public void test0320() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0320");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(369.82248520710056d, (double) (short) 0);
        java.lang.String str6 = weightHelper0.getBMICategory(1.0E-4d, (double) 100.0f);
        java.lang.Class<?> wildcardClass7 = weightHelper0.getClass();
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 0.0d + "'", double3 == 0.0d);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Obese" + "'", str6, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test0321() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0321");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        java.lang.String str6 = weightHelper0.getBMICategory((double) 10L, (double) 100.0f);
        java.lang.String str9 = weightHelper0.getCategory((double) (short) 10, (double) 0);
        java.lang.String str12 = weightHelper0.getCategory(187.05669248050785d, (double) (byte) 0);
        java.lang.String str15 = weightHelper0.getBMICategory(0.9700000000000003d, 100000.0d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Obese" + "'", str6, "Obese");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
    }

    @Test
    public void test0322() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0322");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        double double9 = weightHelper0.calculateBMI((double) '4', 0.7311616000000002d);
        java.lang.String str12 = weightHelper0.getBMICategory(0.5200000000000001d, (double) 100.0f);
        java.lang.Class<?> wildcardClass13 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 2.7040000000000006d + "'", double9 == 2.7040000000000006d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test0323() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0323");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.Class<?> wildcardClass10 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test0324() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0324");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        double double15 = weightHelper0.calculateBMI((double) '#', (double) (byte) 100);
        java.lang.String str18 = weightHelper0.getCategory((double) 1, (double) 100L);
        java.lang.String str21 = weightHelper0.getBMICategory((double) (byte) 10, (double) 10.0f);
        double double24 = weightHelper0.calculateBMI((double) 10, (double) 0L);
        java.lang.Class<?> wildcardClass25 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 816.326530612245d + "'", double15 == 816.326530612245d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 0.0d + "'", double24 == 0.0d);
        org.junit.Assert.assertNotNull(wildcardClass25);
    }

    @Test
    public void test0325() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0325");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory(320000.0d, (double) (short) 0);
        java.lang.String str12 = weightHelper0.getCategory((double) 1, (double) '4');
        double double15 = weightHelper0.calculateBMI((double) 100.0f, (double) 1L);
        java.lang.String str18 = weightHelper0.getCategory(976.5625d, 791.8367346938777d);
        java.lang.Class<?> wildcardClass19 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 1.0d + "'", double15 == 1.0d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass19);
    }

    @Test
    public void test0326() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0326");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        java.lang.Class<?> wildcardClass4 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test0327() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0327");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        java.lang.String str6 = weightHelper0.getCategory((double) '4', (double) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str9 = weightHelper0.getCategory((-1.0d), (double) (short) 0);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
    }

    @Test
    public void test0328() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0328");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 1.0f, 0.0d);
        java.lang.String str18 = weightHelper0.getBMICategory((double) 100L, (double) 100);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str21 = weightHelper0.getBMICategory(0.0d, 100000.0d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
    }

    @Test
    public void test0329() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0329");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(10.0d, (double) (byte) 100);
        java.lang.String str15 = weightHelper0.getCategory((double) 'a', (double) (short) 100);
        double double18 = weightHelper0.calculateBMI(1.5006249999999997E-9d, 0.07311616000000003d);
        java.lang.String str21 = weightHelper0.getCategory(10.0d, 816.326530612245d);
        double double24 = weightHelper0.calculateBMI(3.4990206201747237E24d, 1.1397726448827905E49d);
        java.lang.String str27 = weightHelper0.getBMICategory(1.2243145300407937E25d, 976.5625d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str30 = weightHelper0.getBMICategory((double) (short) 0, (double) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 3.246900796749102E20d + "'", double18 == 3.246900796749102E20d);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 9309.47576718555d + "'", double24 == 9309.47576718555d);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Underweight" + "'", str27, "Underweight");
    }

    @Test
    public void test0330() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0330");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        double double12 = weightHelper0.calculateBMI(100.0d, (double) 1L);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 'a', 0.0d);
        java.lang.String str18 = weightHelper0.getCategory(3.6982248520710055d, 369.82248520710056d);
        java.lang.Class<?> wildcardClass19 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.0d + "'", double12 == 1.0d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass19);
    }

    @Test
    public void test0331() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0331");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(320000.0d, (double) (byte) 1);
        java.lang.String str15 = weightHelper0.getCategory(3.4990206201747274E8d, (double) 100);
        java.lang.String str18 = weightHelper0.getCategory(1.0E-4d, 10.0d);
        double double21 = weightHelper0.calculateBMI(7.918367346938779d, 3.246900796749102E20d);
        java.lang.Class<?> wildcardClass22 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 5.1784254523558475E22d + "'", double21 == 5.1784254523558475E22d);
        org.junit.Assert.assertNotNull(wildcardClass22);
    }

    @Test
    public void test0332() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0332");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI((double) (short) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) (byte) 100, (double) (short) 10);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str12 = weightHelper0.getBMICategory((double) 10, (-1.0d));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
    }

    @Test
    public void test0333() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0333");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        java.lang.String str6 = weightHelper0.getCategory((double) '#', (double) 1L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 10.0f, (double) 10.0f);
        double double12 = weightHelper0.calculateBMI(8163265.30612245d, (double) 10.0f);
        java.lang.String str15 = weightHelper0.getBMICategory(0.7311616000000002d, 3.6982248520710055d);
        java.lang.Class<?> wildcardClass16 = weightHelper0.getClass();
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.5006249999999997E-9d + "'", double12 == 1.5006249999999997E-9d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass16);
    }

    @Test
    public void test0334() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0334");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        java.lang.String str6 = weightHelper0.getBMICategory((double) 10L, (double) 100.0f);
        double double9 = weightHelper0.calculateBMI(0.9700000000000003d, 976.5625d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str12 = weightHelper0.getBMICategory((double) (short) -1, 0.005345972853145603d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Obese" + "'", str6, "Obese");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 1.0379025401211599E7d + "'", double9 == 1.0379025401211599E7d);
    }

    @Test
    public void test0335() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0335");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 1.0f, 3.6982248520710055d);
        java.lang.String str9 = weightHelper0.getCategory(55485.98803698586d, 791.8367346938777d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 36982.248520710054d + "'", double6 == 36982.248520710054d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
    }

    @Test
    public void test0336() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0336");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        double double15 = weightHelper0.calculateBMI((double) '#', (double) (byte) 100);
        java.lang.String str18 = weightHelper0.getBMICategory((double) (byte) 1, (double) 0L);
        // The following exception was thrown during execution in test generation
        try {
            double double21 = weightHelper0.calculateBMI((double) (-1), 9536.743164062493d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 816.326530612245d + "'", double15 == 816.326530612245d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
    }

    @Test
    public void test0337() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0337");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory(320000.0d, (double) '4');
        java.lang.String str15 = weightHelper0.getBMICategory(976.5625d, 0.0d);
        java.lang.String str18 = weightHelper0.getBMICategory(350000.0d, 0.003200000000000001d);
        java.lang.String str21 = weightHelper0.getCategory(1.8029247261338664E-20d, (double) (byte) 1);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str24 = weightHelper0.getCategory(0.0d, (double) (byte) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
    }

    @Test
    public void test0338() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0338");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI(320000.0d, 100.0d);
        double double9 = weightHelper0.calculateBMI(8163265.30612245d, (double) 10L);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 9.765625E-6d + "'", double6 == 9.765625E-6d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 1.5006249999999997E-9d + "'", double9 == 1.5006249999999997E-9d);
    }

    @Test
    public void test0339() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0339");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        double double9 = weightHelper0.calculateBMI((double) '4', (double) 100);
        java.lang.String str12 = weightHelper0.getBMICategory(100000.0d, (double) 0L);
        double double15 = weightHelper0.calculateBMI(0.005058012964672932d, (double) (short) 100);
        java.lang.String str18 = weightHelper0.getCategory(220734.6938775509d, 3.246900796749102E20d);
        java.lang.Class<?> wildcardClass19 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 369.82248520710056d + "'", double9 == 369.82248520710056d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 3.908770064862504E10d + "'", double15 == 3.908770064862504E10d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass19);
    }

    @Test
    public void test0340() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0340");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(10.0d, (double) (byte) 100);
        java.lang.String str15 = weightHelper0.getBMICategory(1.8029247261338664E-20d, 1.1130592235183502E42d);
        java.lang.Class<?> wildcardClass16 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass16);
    }

    @Test
    public void test0341() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0341");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory(100.0d, 369.82248520710056d);
        java.lang.String str6 = weightHelper0.getCategory(1.0379025401211599E7d, 0.10000000000000003d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
    }

    @Test
    public void test0342() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0342");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        java.lang.String str9 = weightHelper0.getCategory((double) (byte) 1, (double) 0L);
        java.lang.String str12 = weightHelper0.getBMICategory(1870566.9248050784d, (double) 0.0f);
        java.lang.String str15 = weightHelper0.getBMICategory((double) (short) 1, (double) '#');
        java.lang.String str18 = weightHelper0.getBMICategory(1870566.9248050777d, 999999.9999999997d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
    }

    @Test
    public void test0343() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0343");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        java.lang.String str6 = weightHelper0.getCategory((double) ' ', (double) 10L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) '#', (double) '4');
        java.lang.Class<?> wildcardClass10 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Obese" + "'", str6, "Obese");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test0344() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0344");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI(320000.0d, 100.0d);
        double double9 = weightHelper0.calculateBMI(1367.686705647561d, 1.0379025401211599E7d);
        double double12 = weightHelper0.calculateBMI(2.7040000000000006d, 55485.98803698586d);
        double double15 = weightHelper0.calculateBMI(1.2243145300407938E21d, 2.7040000000000006d);
        java.lang.Class<?> wildcardClass16 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 9.765625E-6d + "'", double6 == 9.765625E-6d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 55485.98803698586d + "'", double9 == 55485.98803698586d);
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 7.588744818790516E7d + "'", double12 == 7.588744818790516E7d);
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 1.8039341487194443E-38d + "'", double15 == 1.8039341487194443E-38d);
        org.junit.Assert.assertNotNull(wildcardClass16);
    }

    @Test
    public void test0345() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0345");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory(320000.0d, (double) (short) 0);
        java.lang.String str12 = weightHelper0.getCategory((double) 1, (double) '4');
        java.lang.String str15 = weightHelper0.getCategory(0.5200000000000001d, (double) 1.0f);
        java.lang.String str18 = weightHelper0.getBMICategory(9999.999999999998d, 27040.000000000004d);
        java.lang.Class<?> wildcardClass19 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass19);
    }

    @Test
    public void test0346() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0346");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory((double) '4', (double) (short) 0);
        double double9 = weightHelper0.calculateBMI((double) 1.0f, (double) '#');
        java.lang.String str12 = weightHelper0.getBMICategory((double) 1, 8.163265306122451d);
        java.lang.String str15 = weightHelper0.getCategory(3.670016E19d, (double) 0);
        java.lang.String str18 = weightHelper0.getCategory(0.07577933008478051d, 3.1708015593252895E21d);
        java.lang.Class<?> wildcardClass19 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 350000.0d + "'", double9 == 350000.0d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass19);
    }

    @Test
    public void test0347() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0347");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(10.0d, (double) (byte) 100);
        double double15 = weightHelper0.calculateBMI(0.07311616000000003d, (double) (byte) 0);
        java.lang.String str18 = weightHelper0.getBMICategory(816.326530612245d, 0.0d);
        java.lang.Class<?> wildcardClass19 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.0d + "'", double15 == 0.0d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass19);
    }

    @Test
    public void test0348() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0348");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory((double) '4', (double) (short) 0);
        double double9 = weightHelper0.calculateBMI((double) 1.0f, (double) '#');
        java.lang.String str12 = weightHelper0.getBMICategory((double) 100, (double) 100.0f);
        java.lang.String str15 = weightHelper0.getBMICategory(52.0d, 976.5625d);
        double double18 = weightHelper0.calculateBMI(2.7040000000000006d, 1.0d);
        java.lang.Class<?> wildcardClass19 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 350000.0d + "'", double9 == 350000.0d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 1367.686705647561d + "'", double18 == 1367.686705647561d);
        org.junit.Assert.assertNotNull(wildcardClass19);
    }

    @Test
    public void test0349() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0349");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        java.lang.String str9 = weightHelper0.getCategory(1.5006249999999997E-9d, (double) (byte) 1);
        java.lang.String str12 = weightHelper0.getCategory((double) 10L, (double) 0L);
        java.lang.String str15 = weightHelper0.getBMICategory((double) ' ', (double) 10);
        double double18 = weightHelper0.calculateBMI(0.1048576d, 3.670016E19d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str21 = weightHelper0.getBMICategory(0.0d, 1.5006250000000007E-14d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 3.337860107421876E25d + "'", double18 == 3.337860107421876E25d);
    }

    @Test
    public void test0350() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0350");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI((double) (short) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100L, 0.07311616000000003d);
        java.lang.String str12 = weightHelper0.getBMICategory((double) 1, (double) 100.0f);
        // The following exception was thrown during execution in test generation
        try {
            double double15 = weightHelper0.calculateBMI(0.0d, 187.05669248050785d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
    }

    @Test
    public void test0351() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0351");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        java.lang.String str6 = weightHelper0.getBMICategory(1.0d, (double) (short) 10);
        double double9 = weightHelper0.calculateBMI(8.16326530612245E-8d, 0.0d);
        double double12 = weightHelper0.calculateBMI(7.311616000000001E-6d, 10.0d);
        java.lang.Class<?> wildcardClass13 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Obese" + "'", str6, "Obese");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 0.0d + "'", double9 == 0.0d);
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.8705669248050792E15d + "'", double12 == 1.8705669248050792E15d);
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test0352() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0352");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(10.0d, (double) (byte) 100);
        double double15 = weightHelper0.calculateBMI(0.07311616000000003d, (double) (byte) 0);
        double double18 = weightHelper0.calculateBMI((double) (byte) 1, 816.326530612245d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str21 = weightHelper0.getBMICategory(100000.0d, (double) (-1L));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.0d + "'", double15 == 0.0d);
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 8163265.30612245d + "'", double18 == 8163265.30612245d);
    }

    @Test
    public void test0353() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0353");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        double double15 = weightHelper0.calculateBMI(36982.248520710054d, (double) (byte) 1);
        java.lang.Class<?> wildcardClass16 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 7.311616000000001E-6d + "'", double15 == 7.311616000000001E-6d);
        org.junit.Assert.assertNotNull(wildcardClass16);
    }

    @Test
    public void test0354() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0354");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 100L, (double) 0);
        java.lang.String str18 = weightHelper0.getCategory((double) (byte) 100, 0.0d);
        double double21 = weightHelper0.calculateBMI(0.10000000000000003d, 9309.47576718555d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str24 = weightHelper0.getCategory((double) 0L, (double) 0.0f);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 9.309475767185547E9d + "'", double21 == 9.309475767185547E9d);
    }

    @Test
    public void test0355() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0355");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory(320000.0d, (double) (short) 0);
        java.lang.String str12 = weightHelper0.getCategory((double) 1, (double) '4');
        java.lang.String str15 = weightHelper0.getCategory(0.5200000000000001d, (double) 1.0f);
        java.lang.Class<?> wildcardClass16 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass16);
    }

    @Test
    public void test0356() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0356");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getCategory((double) 1, (double) '4');
        java.lang.String str12 = weightHelper0.getCategory((double) 1, (double) 100);
        java.lang.String str15 = weightHelper0.getCategory((double) 10, 1.0d);
        java.lang.String str18 = weightHelper0.getBMICategory((double) (short) 100, 7.918367346938779d);
        java.lang.Class<?> wildcardClass19 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass19);
    }

    @Test
    public void test0357() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0357");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getCategory((double) 1, (double) '4');
        java.lang.String str12 = weightHelper0.getCategory((double) (byte) 100, 0.07311616000000003d);
        double double15 = weightHelper0.calculateBMI((double) ' ', (double) 100L);
        java.lang.String str18 = weightHelper0.getBMICategory(187.05669248050785d, 9999.999999999998d);
        java.lang.Class<?> wildcardClass19 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 976.5625d + "'", double15 == 976.5625d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass19);
    }

    @Test
    public void test0358() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0358");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        double double12 = weightHelper0.calculateBMI(100.0d, (double) 1L);
        double double15 = weightHelper0.calculateBMI(0.5200000000000001d, (double) (short) 10);
        java.lang.String str18 = weightHelper0.getBMICategory(0.7311616000000002d, 816.326530612245d);
        java.lang.String str21 = weightHelper0.getBMICategory(52.0d, 100000.0d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str24 = weightHelper0.getBMICategory((double) (-1), 0.7311616000000002d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.0d + "'", double12 == 1.0d);
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 369822.4852071004d + "'", double15 == 369822.4852071004d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
    }

    @Test
    public void test0359() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0359");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        double double15 = weightHelper0.calculateBMI((double) '#', (double) (byte) 100);
        java.lang.String str18 = weightHelper0.getCategory((double) 1, (double) 100L);
        java.lang.String str21 = weightHelper0.getBMICategory((double) (byte) 10, (double) 10.0f);
        double double24 = weightHelper0.calculateBMI((double) 10, (double) 0L);
        java.lang.String str27 = weightHelper0.getBMICategory(369822.4852071004d, (double) 10);
        java.lang.Class<?> wildcardClass28 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 816.326530612245d + "'", double15 == 816.326530612245d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 0.0d + "'", double24 == 0.0d);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Underweight" + "'", str27, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass28);
    }

    @Test
    public void test0360() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0360");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        java.lang.String str6 = weightHelper0.getCategory((double) '4', (double) (short) 0);
        double double9 = weightHelper0.calculateBMI((double) '4', 1.0d);
        java.lang.Class<?> wildcardClass10 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 3.6982248520710055d + "'", double9 == 3.6982248520710055d);
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test0361() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0361");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(10.0d, (double) (byte) 100);
        double double15 = weightHelper0.calculateBMI(0.07311616000000003d, (double) (byte) 0);
        java.lang.String str18 = weightHelper0.getCategory(8163265.30612245d, (double) 100);
        java.lang.String str21 = weightHelper0.getCategory((double) 10.0f, 1.0000000000000003E-4d);
        java.lang.String str24 = weightHelper0.getBMICategory((double) 1, 369.82248520710056d);
        java.lang.String str27 = weightHelper0.getBMICategory(3.908770064862507E-6d, 9.765625E-6d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.0d + "'", double15 == 0.0d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Obese" + "'", str27, "Obese");
    }

    @Test
    public void test0362() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0362");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        double double15 = weightHelper0.calculateBMI((double) '#', (double) (byte) 100);
        java.lang.String str18 = weightHelper0.getBMICategory((double) (byte) 1, (double) 0L);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str21 = weightHelper0.getBMICategory((double) 0.0f, (double) 10L);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 816.326530612245d + "'", double15 == 816.326530612245d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
    }

    @Test
    public void test0363() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0363");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        java.lang.String str6 = weightHelper0.getCategory((double) '#', (double) 1L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 10.0f, (double) 10.0f);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str12 = weightHelper0.getCategory(0.0d, 0.7311616000000002d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
    }

    @Test
    public void test0364() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0364");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        java.lang.String str6 = weightHelper0.getCategory((double) '4', (double) (short) 0);
        java.lang.String str9 = weightHelper0.getBMICategory(9.765625E-6d, 7.918367346938779d);
        java.lang.String str12 = weightHelper0.getCategory((double) (short) 100, 1.8029247261338664E-20d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
    }

    @Test
    public void test0365() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0365");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(320000.0d, (double) (byte) 1);
        java.lang.String str15 = weightHelper0.getBMICategory(320000.0d, (double) (short) 10);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str18 = weightHelper0.getCategory((double) (byte) 100, (-1.0d));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
    }

    @Test
    public void test0366() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0366");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 1.0f, 0.0d);
        java.lang.String str18 = weightHelper0.getCategory(999.9999999999998d, (double) 0);
        double double21 = weightHelper0.calculateBMI(369.82248520710056d, 10.0d);
        java.lang.String str24 = weightHelper0.getBMICategory((double) 1, (double) 100);
        java.lang.String str27 = weightHelper0.getBMICategory(0.1048576d, (double) (short) 1);
        java.lang.String str30 = weightHelper0.getCategory((double) ' ', 369.82248520710056d);
        double double33 = weightHelper0.calculateBMI(1.5538251515789195E34d, 1.0380989243844737E19d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.7311616000000002d + "'", double21 == 0.7311616000000002d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Obese" + "'", str27, "Obese");
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "Obese" + "'", str30, "Obese");
        org.junit.Assert.assertTrue("'" + double33 + "' != '" + 4.299663290009387E-46d + "'", double33 == 4.299663290009387E-46d);
    }

    @Test
    public void test0367() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0367");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(10.0d, (double) (byte) 100);
        double double15 = weightHelper0.calculateBMI(0.07311616000000003d, (double) (byte) 0);
        double double18 = weightHelper0.calculateBMI((double) (byte) 1, 816.326530612245d);
        double double21 = weightHelper0.calculateBMI(9999.999999999998d, (double) ' ');
        java.lang.String str24 = weightHelper0.getCategory(1.0E-4d, 3.4990206201747237E24d);
        double double27 = weightHelper0.calculateBMI((double) '#', 9999.999999999998d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.0d + "'", double15 == 0.0d);
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 8163265.30612245d + "'", double18 == 8163265.30612245d);
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.003200000000000001d + "'", double21 == 0.003200000000000001d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertTrue("'" + double27 + "' != '" + 81632.65306122448d + "'", double27 == 81632.65306122448d);
    }

    @Test
    public void test0368() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0368");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 1.0f, 0.0d);
        java.lang.String str18 = weightHelper0.getCategory(999.9999999999998d, (double) 0);
        double double21 = weightHelper0.calculateBMI((double) 'a', (double) 0L);
        java.lang.String str24 = weightHelper0.getCategory(52.0d, (double) ' ');
        java.lang.Class<?> wildcardClass25 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.0d + "'", double21 == 0.0d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass25);
    }

    @Test
    public void test0369() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0369");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        double double6 = weightHelper0.calculateBMI(999.9999999999998d, (double) '4');
        java.lang.String str9 = weightHelper0.getCategory((double) 1, (double) 0);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str12 = weightHelper0.getBMICategory(0.0d, 0.0d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.5200000000000001d + "'", double6 == 0.5200000000000001d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
    }

    @Test
    public void test0370() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0370");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        double double12 = weightHelper0.calculateBMI((double) 100, (double) '4');
        java.lang.String str15 = weightHelper0.getCategory(9.765625E-6d, 0.003200000000000001d);
        java.lang.String str18 = weightHelper0.getBMICategory(1.5006250000000007E-14d, 3.1999999999999993E7d);
        double double21 = weightHelper0.calculateBMI(3.6982248520710025E14d, 3.246900796749102E20d);
        java.lang.Class<?> wildcardClass22 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 52.0d + "'", double12 == 52.0d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 2.3740091815923526E-5d + "'", double21 == 2.3740091815923526E-5d);
        org.junit.Assert.assertNotNull(wildcardClass22);
    }

    @Test
    public void test0371() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0371");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI((double) (short) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory((double) 1L, 0.5200000000000001d);
        java.lang.String str12 = weightHelper0.getBMICategory((double) 10, (double) 1.0f);
        java.lang.String str15 = weightHelper0.getCategory(0.5200000000000001d, (double) 0.0f);
        java.lang.Class<?> wildcardClass16 = weightHelper0.getClass();
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass16);
    }

    @Test
    public void test0372() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0372");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 'a', (double) (byte) 1);
        double double18 = weightHelper0.calculateBMI((double) 10L, (double) 100L);
        double double21 = weightHelper0.calculateBMI((double) 1.0f, 2.7040000000000006d);
        java.lang.String str24 = weightHelper0.getCategory(8.163265306122451d, 2.857942574656973E-9d);
        java.lang.Class<?> wildcardClass25 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 9999.999999999998d + "'", double18 == 9999.999999999998d);
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 27040.000000000004d + "'", double21 == 27040.000000000004d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Underweight" + "'", str24, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass25);
    }

    @Test
    public void test0373() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0373");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        double double12 = weightHelper0.calculateBMI(100.0d, (double) 1L);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 'a', 0.0d);
        java.lang.String str18 = weightHelper0.getCategory(3.4990206201747237E24d, 0.003200000000000001d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str21 = weightHelper0.getCategory(369.82248520710056d, (double) (-1L));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.0d + "'", double12 == 1.0d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
    }

    @Test
    public void test0374() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0374");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(320000.0d, (double) (byte) 1);
        java.lang.String str15 = weightHelper0.getCategory(3.4990206201747274E8d, (double) 100);
        java.lang.String str18 = weightHelper0.getCategory(0.0027722042974172643d, 0.6343571179135915d);
        java.lang.Class<?> wildcardClass19 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass19);
    }

    @Test
    public void test0375() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0375");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        java.lang.String str9 = weightHelper0.getCategory((double) 100, 0.0d);
        java.lang.Class<?> wildcardClass10 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test0376() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0376");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(10.0d, (double) (byte) 100);
        double double15 = weightHelper0.calculateBMI(0.07311616000000003d, (double) (byte) 0);
        double double18 = weightHelper0.calculateBMI((double) (byte) 1, 816.326530612245d);
        double double21 = weightHelper0.calculateBMI(9999.999999999998d, (double) ' ');
        java.lang.String str24 = weightHelper0.getCategory(1.0E-4d, 3.4990206201747237E24d);
        java.lang.String str27 = weightHelper0.getCategory((double) (byte) 100, 4.801999999999999E-9d);
        java.lang.Class<?> wildcardClass28 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.0d + "'", double15 == 0.0d);
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 8163265.30612245d + "'", double18 == 8163265.30612245d);
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.003200000000000001d + "'", double21 == 0.003200000000000001d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Underweight" + "'", str27, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass28);
    }

    @Test
    public void test0377() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0377");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 1.0f, 0.0d);
        java.lang.String str18 = weightHelper0.getCategory(999.9999999999998d, (double) 0);
        double double21 = weightHelper0.calculateBMI(369.82248520710056d, 10.0d);
        java.lang.String str24 = weightHelper0.getBMICategory((double) 10L, 369.82248520710056d);
        java.lang.String str27 = weightHelper0.getCategory((double) 100, (double) (short) 10);
        java.lang.String str30 = weightHelper0.getCategory((double) (byte) 10, 1.0000000000000003E-4d);
        java.lang.Class<?> wildcardClass31 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.7311616000000002d + "'", double21 == 0.7311616000000002d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Underweight" + "'", str27, "Underweight");
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "Underweight" + "'", str30, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass31);
    }

    @Test
    public void test0378() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0378");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getCategory((double) 1, (double) '4');
        java.lang.String str12 = weightHelper0.getCategory((double) (byte) 100, 0.07311616000000003d);
        double double15 = weightHelper0.calculateBMI((double) ' ', (double) 100L);
        java.lang.String str18 = weightHelper0.getCategory(100000.0d, 100.0d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str21 = weightHelper0.getBMICategory((double) 10L, (-1.0d));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 976.5625d + "'", double15 == 976.5625d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
    }

    @Test
    public void test0379() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0379");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory((double) ' ', (double) 10);
        java.lang.String str6 = weightHelper0.getCategory((double) 1.0f, (double) 100L);
        java.lang.String str9 = weightHelper0.getBMICategory(6.545152241309803E-19d, 3.337860107421876E25d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Obese" + "'", str6, "Obese");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
    }

    @Test
    public void test0380() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0380");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(10.0d, (double) (byte) 100);
        java.lang.String str15 = weightHelper0.getCategory(10.0d, (double) (byte) 10);
        java.lang.String str18 = weightHelper0.getBMICategory((double) 1L, 5.1784254523558475E22d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
    }

    @Test
    public void test0381() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0381");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        double double9 = weightHelper0.calculateBMI((double) '4', (double) 100);
        java.lang.String str12 = weightHelper0.getBMICategory(100000.0d, (double) 0L);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 1, (double) 10);
        java.lang.String str18 = weightHelper0.getBMICategory(1500.624999999999d, 0.0d);
        java.lang.Class<?> wildcardClass19 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 369.82248520710056d + "'", double9 == 369.82248520710056d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass19);
    }

    @Test
    public void test0382() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0382");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 100L, (double) 0);
        java.lang.String str18 = weightHelper0.getCategory((double) 100.0f, 0.5200000000000001d);
        java.lang.Class<?> wildcardClass19 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass19);
    }

    @Test
    public void test0383() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0383");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI((double) (short) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100L, 0.07311616000000003d);
        java.lang.String str12 = weightHelper0.getBMICategory((double) 1, (double) 100.0f);
        java.lang.String str15 = weightHelper0.getCategory(369.82248520710056d, 1.0000000000000003E-4d);
        java.lang.String str18 = weightHelper0.getBMICategory(187.05669248050785d, (double) 100.0f);
        java.lang.Class<?> wildcardClass19 = weightHelper0.getClass();
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Overweight" + "'", str18, "Overweight");
        org.junit.Assert.assertNotNull(wildcardClass19);
    }

    @Test
    public void test0384() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0384");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory((double) '4', (double) (short) 0);
        double double9 = weightHelper0.calculateBMI((double) 1.0f, (double) '#');
        java.lang.String str12 = weightHelper0.getBMICategory((double) 1, 8.163265306122451d);
        java.lang.String str15 = weightHelper0.getCategory(3.670016E19d, (double) 0);
        java.lang.Class<?> wildcardClass16 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 350000.0d + "'", double9 == 350000.0d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass16);
    }

    @Test
    public void test0385() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0385");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getCategory((double) 1, (double) '4');
        java.lang.String str12 = weightHelper0.getCategory((double) (byte) 100, 0.07311616000000003d);
        double double15 = weightHelper0.calculateBMI((double) ' ', (double) 100L);
        java.lang.String str18 = weightHelper0.getCategory(100000.0d, 100.0d);
        java.lang.Class<?> wildcardClass19 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 976.5625d + "'", double15 == 976.5625d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass19);
    }

    @Test
    public void test0386() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0386");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory(320000.0d, (double) (short) 0);
        java.lang.String str12 = weightHelper0.getCategory((double) 1, (double) '4');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str15 = weightHelper0.getBMICategory((double) 0.0f, 0.0d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
    }

    @Test
    public void test0387() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0387");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        java.lang.String str6 = weightHelper0.getCategory((double) '4', (double) (short) 0);
        double double9 = weightHelper0.calculateBMI((double) '4', 1.0d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str12 = weightHelper0.getCategory(0.0d, (double) 10.0f);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 3.6982248520710055d + "'", double9 == 3.6982248520710055d);
    }

    @Test
    public void test0388() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0388");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        java.lang.String str9 = weightHelper0.getCategory((double) (byte) 1, (double) 0L);
        java.lang.String str12 = weightHelper0.getCategory((double) 1.0f, 1870566.9248050782d);
        java.lang.String str15 = weightHelper0.getBMICategory(0.7311616000000002d, 7.588744818790516E7d);
        java.lang.Class<?> wildcardClass16 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass16);
    }

    @Test
    public void test0389() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0389");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 1, (double) 10);
        double double15 = weightHelper0.calculateBMI(27040.000000000004d, 369.82248520710056d);
        double double18 = weightHelper0.calculateBMI(350000.0d, 2.7040000000000006d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.005058012964672932d + "'", double15 == 0.005058012964672932d);
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 2.2073469387755106E-7d + "'", double18 == 2.2073469387755106E-7d);
    }

    @Test
    public void test0390() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0390");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory(320000.0d, (double) (short) 0);
        java.lang.String str12 = weightHelper0.getCategory((double) 1, (double) '4');
        java.lang.String str15 = weightHelper0.getBMICategory(350000.0d, (double) 0L);
        double double18 = weightHelper0.calculateBMI(0.07311616000000003d, 1.0000000000000003E-4d);
        java.lang.String str21 = weightHelper0.getCategory(1.0E-4d, 3.6982248520710055d);
        java.lang.String str24 = weightHelper0.getBMICategory(2.2073469387755106E-7d, (double) (byte) 10);
        double double27 = weightHelper0.calculateBMI(1.8019158683881721E-6d, 0.0d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 187.05669248050785d + "'", double18 == 187.05669248050785d);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertTrue("'" + double27 + "' != '" + 0.0d + "'", double27 == 0.0d);
    }

    @Test
    public void test0391() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0391");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getCategory((double) 1, (double) '4');
        java.lang.String str12 = weightHelper0.getCategory((double) 1, (double) 100);
        java.lang.String str15 = weightHelper0.getBMICategory(100.0d, 0.0d);
        double double18 = weightHelper0.calculateBMI(2.7040000000000006d, 2.857942574656973E-9d);
        java.lang.Class<?> wildcardClass19 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 3.9087700648625036E-6d + "'", double18 == 3.9087700648625036E-6d);
        org.junit.Assert.assertNotNull(wildcardClass19);
    }

    @Test
    public void test0392() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0392");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 1, (double) 10);
        double double15 = weightHelper0.calculateBMI(27040.000000000004d, 369.82248520710056d);
        double double18 = weightHelper0.calculateBMI(8.163265306122447E8d, 0.10000000000000003d);
        double double21 = weightHelper0.calculateBMI(1.0000000000000003E-4d, (double) 100L);
        java.lang.Class<?> wildcardClass22 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.005058012964672932d + "'", double15 == 0.005058012964672932d);
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 1.5006250000000012E-15d + "'", double18 == 1.5006250000000012E-15d);
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 9.999999999999992E13d + "'", double21 == 9.999999999999992E13d);
        org.junit.Assert.assertNotNull(wildcardClass22);
    }

    @Test
    public void test0393() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0393");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 1.0f, 0.0d);
        java.lang.String str18 = weightHelper0.getBMICategory((double) 100L, (double) 100);
        java.lang.Class<?> wildcardClass19 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass19);
    }

    @Test
    public void test0394() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0394");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory((double) ' ', (double) 10);
        java.lang.String str6 = weightHelper0.getCategory((double) 1.0f, (double) 100L);
        java.lang.String str9 = weightHelper0.getBMICategory(1.8029247261338664E-20d, 1.8019158683881721E-6d);
        java.lang.Class<?> wildcardClass10 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Obese" + "'", str6, "Obese");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test0395() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0395");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(320000.0d, (double) (byte) 1);
        java.lang.String str15 = weightHelper0.getCategory(3.4990206201747274E8d, (double) 100);
        java.lang.String str18 = weightHelper0.getCategory(0.0027722042974172643d, 0.6343571179135915d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str21 = weightHelper0.getCategory(0.0d, 1.8029247261338664E-20d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
    }

    @Test
    public void test0396() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0396");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getCategory((double) 1, (double) '4');
        java.lang.String str12 = weightHelper0.getCategory((double) (byte) 100, 0.07311616000000003d);
        java.lang.String str15 = weightHelper0.getBMICategory(1.0d, (double) 'a');
        java.lang.String str18 = weightHelper0.getCategory(3.4990206201747274E8d, 1870566.9248050777d);
        double double21 = weightHelper0.calculateBMI((double) '4', 9.999999999999992E13d);
        java.lang.Class<?> wildcardClass22 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 3.6982248520710025E14d + "'", double21 == 3.6982248520710025E14d);
        org.junit.Assert.assertNotNull(wildcardClass22);
    }

    @Test
    public void test0397() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0397");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI((double) (short) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory((double) 1L, 0.5200000000000001d);
        java.lang.String str12 = weightHelper0.getBMICategory((double) 10, (double) 1.0f);
        java.lang.String str15 = weightHelper0.getBMICategory(3.4990206201747237E24d, 3.6982248520710055d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str18 = weightHelper0.getBMICategory(0.0d, 0.0d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
    }

    @Test
    public void test0398() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0398");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 100L, (double) 0);
        java.lang.String str18 = weightHelper0.getCategory((double) 'a', 320000.0d);
        java.lang.Class<?> wildcardClass19 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass19);
    }

    @Test
    public void test0399() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0399");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getCategory((double) 1, (double) '4');
        java.lang.String str12 = weightHelper0.getCategory((double) 1, (double) 100);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 100, 187.05669248050785d);
        double double18 = weightHelper0.calculateBMI(1.0379025401211599E7d, (double) 0.0f);
        java.lang.Class<?> wildcardClass19 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 0.0d + "'", double18 == 0.0d);
        org.junit.Assert.assertNotNull(wildcardClass19);
    }

    @Test
    public void test0400() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0400");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 100L, (double) 0);
        java.lang.String str18 = weightHelper0.getCategory((double) (byte) 100, 0.0d);
        java.lang.String str21 = weightHelper0.getBMICategory(0.005345972853145603d, 8.163265306122451d);
        java.lang.String str24 = weightHelper0.getBMICategory(1.5006250000000012E-15d, 1.5006250000000012E-15d);
        double double27 = weightHelper0.calculateBMI(1.1130592235183502E42d, 7.311616000000001E-6d);
        java.lang.Class<?> wildcardClass28 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertTrue("'" + double27 + "' != '" + 5.9016959171314085E-86d + "'", double27 == 5.9016959171314085E-86d);
        org.junit.Assert.assertNotNull(wildcardClass28);
    }

    @Test
    public void test0401() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0401");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        double double9 = weightHelper0.calculateBMI((double) '4', (double) 100);
        java.lang.String str12 = weightHelper0.getBMICategory((double) 10L, 1500.624999999999d);
        java.lang.String str15 = weightHelper0.getBMICategory(7.311616000000002d, 3.6982248520710025E14d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 369.82248520710056d + "'", double9 == 369.82248520710056d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
    }

    @Test
    public void test0402() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0402");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        java.lang.String str9 = weightHelper0.getCategory(1.5006249999999997E-9d, (double) (byte) 1);
        java.lang.String str12 = weightHelper0.getCategory((double) 10L, (double) 0L);
        java.lang.String str15 = weightHelper0.getCategory(2.3740091815923526E-5d, 1.8029247261338664E-20d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
    }

    @Test
    public void test0403() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0403");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory((double) (byte) 100, (double) 'a');
        java.lang.String str15 = weightHelper0.getCategory(8.163265306122451d, (double) (byte) 1);
        java.lang.String str18 = weightHelper0.getCategory(3.1999999999999993E7d, (double) 1.0f);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
    }

    @Test
    public void test0404() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0404");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        double double9 = weightHelper0.calculateBMI((double) '4', (double) 100);
        java.lang.String str12 = weightHelper0.getBMICategory(100000.0d, (double) 0L);
        double double15 = weightHelper0.calculateBMI(0.005058012964672932d, (double) (short) 100);
        java.lang.String str18 = weightHelper0.getCategory(220734.6938775509d, 3.246900796749102E20d);
        double double21 = weightHelper0.calculateBMI((double) 10.0f, 999999.9999999997d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 369.82248520710056d + "'", double9 == 369.82248520710056d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 3.908770064862504E10d + "'", double15 == 3.908770064862504E10d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 9.999999999999994E7d + "'", double21 == 9.999999999999994E7d);
    }

    @Test
    public void test0405() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0405");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        double double12 = weightHelper0.calculateBMI(100.0d, (double) 1L);
        double double15 = weightHelper0.calculateBMI(0.5200000000000001d, (double) (short) 10);
        java.lang.String str18 = weightHelper0.getBMICategory(0.7311616000000002d, 816.326530612245d);
        java.lang.String str21 = weightHelper0.getBMICategory((double) ' ', (double) (byte) 10);
        double double24 = weightHelper0.calculateBMI((double) 1.0f, (double) (short) 0);
        java.lang.String str27 = weightHelper0.getCategory(1.5006249999999997E-9d, 0.5200000000000001d);
        java.lang.String str30 = weightHelper0.getBMICategory(1870566.9248050782d, 100000.0d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.0d + "'", double12 == 1.0d);
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 369822.4852071004d + "'", double15 == 369822.4852071004d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 0.0d + "'", double24 == 0.0d);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Obese" + "'", str27, "Obese");
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "Underweight" + "'", str30, "Underweight");
    }

    @Test
    public void test0406() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0406");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI((double) (short) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory((double) 1L, 0.5200000000000001d);
        java.lang.String str12 = weightHelper0.getBMICategory((double) 10, (double) 1.0f);
        java.lang.String str15 = weightHelper0.getCategory(0.5200000000000001d, (double) 0.0f);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str18 = weightHelper0.getBMICategory(6.545152241309803E-19d, (double) (short) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
    }

    @Test
    public void test0407() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0407");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        double double9 = weightHelper0.calculateBMI((double) '4', 0.7311616000000002d);
        java.lang.String str12 = weightHelper0.getBMICategory(1.0E12d, 1.0E-4d);
        double double15 = weightHelper0.calculateBMI(3.4990206201747274E8d, 2.2073469387755106E-7d);
        java.lang.String str18 = weightHelper0.getCategory(1.736441278395842E-8d, 350000.0d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 2.7040000000000006d + "'", double9 == 2.7040000000000006d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 1.8029247261338664E-20d + "'", double15 == 1.8029247261338664E-20d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
    }

    @Test
    public void test0408() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0408");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 1.0f, 0.0d);
        java.lang.String str18 = weightHelper0.getCategory((double) 100, (double) 10);
        java.lang.String str21 = weightHelper0.getCategory(9.765625E-6d, (double) 0);
        java.lang.Class<?> wildcardClass22 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass22);
    }

    @Test
    public void test0409() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0409");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getCategory((double) 1, (double) '4');
        java.lang.String str12 = weightHelper0.getCategory((double) 1, (double) 100);
        java.lang.String str15 = weightHelper0.getBMICategory(100.0d, 0.0d);
        double double18 = weightHelper0.calculateBMI(999.9999999999998d, (double) 'a');
        java.lang.Class<?> wildcardClass19 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 0.9700000000000003d + "'", double18 == 0.9700000000000003d);
        org.junit.Assert.assertNotNull(wildcardClass19);
    }

    @Test
    public void test0410() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0410");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        java.lang.String str6 = weightHelper0.getCategory((double) ' ', (double) 10L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) '#', (double) '4');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str12 = weightHelper0.getBMICategory(0.0d, 7.311616000000001E-6d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Obese" + "'", str6, "Obese");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
    }

    @Test
    public void test0411() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0411");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 1.0f, 0.0d);
        java.lang.String str18 = weightHelper0.getCategory(999.9999999999998d, (double) 0);
        double double21 = weightHelper0.calculateBMI(369.82248520710056d, 10.0d);
        java.lang.String str24 = weightHelper0.getBMICategory((double) 1, (double) 100);
        java.lang.String str27 = weightHelper0.getBMICategory(0.1048576d, (double) (short) 1);
        java.lang.String str30 = weightHelper0.getCategory((double) ' ', 369.82248520710056d);
        java.lang.Class<?> wildcardClass31 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.7311616000000002d + "'", double21 == 0.7311616000000002d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Obese" + "'", str27, "Obese");
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "Obese" + "'", str30, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass31);
    }

    @Test
    public void test0412() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0412");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        double double9 = weightHelper0.calculateBMI((double) '4', 0.7311616000000002d);
        java.lang.String str12 = weightHelper0.getBMICategory(8666.633905981493d, 1.1397726448827905E49d);
        java.lang.Class<?> wildcardClass13 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 2.7040000000000006d + "'", double9 == 2.7040000000000006d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test0413() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0413");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI((double) (short) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory((double) 1L, 0.5200000000000001d);
        java.lang.String str12 = weightHelper0.getBMICategory((double) 10, (double) 1.0f);
        java.lang.String str15 = weightHelper0.getBMICategory(3.4990206201747237E24d, 3.6982248520710055d);
        java.lang.Class<?> wildcardClass16 = weightHelper0.getClass();
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass16);
    }

    @Test
    public void test0414() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0414");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        double double9 = weightHelper0.calculateBMI((double) '4', (double) 100);
        java.lang.String str12 = weightHelper0.getBMICategory(100000.0d, (double) 0L);
        double double15 = weightHelper0.calculateBMI((double) 10, 187.05669248050785d);
        java.lang.Class<?> wildcardClass16 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 369.82248520710056d + "'", double9 == 369.82248520710056d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 18705.66924805078d + "'", double15 == 18705.66924805078d);
        org.junit.Assert.assertNotNull(wildcardClass16);
    }

    @Test
    public void test0415() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0415");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getCategory((double) 1, (double) '4');
        java.lang.String str12 = weightHelper0.getCategory((double) (byte) 100, 0.07311616000000003d);
        double double15 = weightHelper0.calculateBMI((double) ' ', (double) 100L);
        java.lang.String str18 = weightHelper0.getBMICategory(187.05669248050785d, 9999.999999999998d);
        java.lang.String str21 = weightHelper0.getCategory(2.857942574656973E-9d, 0.07311616000000003d);
        java.lang.String str24 = weightHelper0.getBMICategory(7.588744818790516E7d, 0.0d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 976.5625d + "'", double15 == 976.5625d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Underweight" + "'", str24, "Underweight");
    }

    @Test
    public void test0416() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0416");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory(320000.0d, (double) (short) 0);
        java.lang.String str12 = weightHelper0.getCategory((double) 1, (double) '4');
        java.lang.String str15 = weightHelper0.getBMICategory(350000.0d, (double) 0L);
        java.lang.String str18 = weightHelper0.getCategory(0.9700000000000003d, 1367.686705647561d);
        java.lang.String str21 = weightHelper0.getCategory((double) '4', 1.5006249999999997E-9d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str24 = weightHelper0.getBMICategory(0.0d, 1.8039341487194443E-38d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
    }

    @Test
    public void test0417() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0417");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        double double9 = weightHelper0.calculateBMI((double) '4', 0.7311616000000002d);
        java.lang.String str12 = weightHelper0.getBMICategory(1.0E12d, 1.0E-4d);
        java.lang.String str15 = weightHelper0.getBMICategory(10.0d, 3.246900796749102E20d);
        java.lang.String str18 = weightHelper0.getCategory((double) 100.0f, 791.8367346938777d);
        java.lang.String str21 = weightHelper0.getCategory(0.0027722042974172643d, 3.1708015593252895E21d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 2.7040000000000006d + "'", double9 == 2.7040000000000006d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
    }

    @Test
    public void test0418() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0418");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory(999.9999999999998d, (double) (short) 100);
        java.lang.String str12 = weightHelper0.getCategory((double) (byte) 10, 1.0d);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 10, 0.07311616000000003d);
        java.lang.String str18 = weightHelper0.getBMICategory(1.870566924805078E8d, (double) (byte) 1);
        java.lang.String str21 = weightHelper0.getBMICategory(1.5006250000000012E-15d, 0.5200000000000001d);
        double double24 = weightHelper0.calculateBMI(9309.47576718555d, 9309.47576718555d);
        java.lang.String str27 = weightHelper0.getCategory(0.1048576d, 1.0741743412930342d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 1.0741743412930342d + "'", double24 == 1.0741743412930342d);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Obese" + "'", str27, "Obese");
    }

    @Test
    public void test0419() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0419");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory(320000.0d, (double) (short) 0);
        java.lang.String str12 = weightHelper0.getCategory((double) 1, (double) '4');
        java.lang.String str15 = weightHelper0.getBMICategory(350000.0d, (double) 0L);
        double double18 = weightHelper0.calculateBMI(0.07311616000000003d, 1.0000000000000003E-4d);
        java.lang.String str21 = weightHelper0.getBMICategory(976.5625d, (double) (short) 100);
        java.lang.Class<?> wildcardClass22 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 187.05669248050785d + "'", double18 == 187.05669248050785d);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass22);
    }

    @Test
    public void test0420() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0420");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        java.lang.String str6 = weightHelper0.getBMICategory((double) 10L, (double) 100.0f);
        java.lang.String str9 = weightHelper0.getCategory((double) (short) 10, (double) 0);
        java.lang.String str12 = weightHelper0.getBMICategory(5.1784254523558475E22d, 2.5583495150799464E7d);
        java.lang.String str15 = weightHelper0.getCategory(3.670016E19d, 3.6982248520710025E14d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str18 = weightHelper0.getBMICategory((double) (byte) 0, 3.4990206201747237E24d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Obese" + "'", str6, "Obese");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
    }

    @Test
    public void test0421() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0421");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        java.lang.String str9 = weightHelper0.getCategory((double) (byte) 1, (double) 0L);
        java.lang.String str12 = weightHelper0.getCategory((double) 100, (double) 10);
        java.lang.String str15 = weightHelper0.getBMICategory(841.5737428992218d, 3.6982248520710025E-6d);
        java.lang.Class<?> wildcardClass16 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass16);
    }

    @Test
    public void test0422() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0422");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        java.lang.String str9 = weightHelper0.getCategory(1.5006249999999997E-9d, (double) (byte) 1);
        java.lang.String str12 = weightHelper0.getCategory((double) 10L, (double) 0L);
        java.lang.String str15 = weightHelper0.getBMICategory(1.2243145300407937E25d, (double) 1);
        java.lang.String str18 = weightHelper0.getCategory((double) (byte) 100, 0.0d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
    }

    @Test
    public void test0423() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0423");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 1.0f, 0.0d);
        java.lang.String str18 = weightHelper0.getCategory(999.9999999999998d, (double) 0);
        double double21 = weightHelper0.calculateBMI(369.82248520710056d, 10.0d);
        java.lang.String str24 = weightHelper0.getBMICategory((double) 10L, 369.82248520710056d);
        java.lang.String str27 = weightHelper0.getBMICategory(976.5625d, (double) 100.0f);
        double double30 = weightHelper0.calculateBMI(0.10000000000000003d, (double) 1.0f);
        double double33 = weightHelper0.calculateBMI(1.0379025401211599E7d, 8.163265306122447E8d);
        java.lang.String str36 = weightHelper0.getCategory(0.010000000000000004d, 909494.7017729285d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.7311616000000002d + "'", double21 == 0.7311616000000002d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Underweight" + "'", str27, "Underweight");
        org.junit.Assert.assertTrue("'" + double30 + "' != '" + 999999.9999999997d + "'", double30 == 999999.9999999997d);
        org.junit.Assert.assertTrue("'" + double33 + "' != '" + 0.07577933008478051d + "'", double33 == 0.07577933008478051d);
        org.junit.Assert.assertEquals("'" + str36 + "' != '" + "Obese" + "'", str36, "Obese");
    }

    @Test
    public void test0424() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0424");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        double double12 = weightHelper0.calculateBMI(100.0d, (double) 1L);
        java.lang.String str15 = weightHelper0.getBMICategory(8.163265306122451d, (double) (short) 1);
        java.lang.String str18 = weightHelper0.getCategory(9999.999999999998d, 100000.0d);
        // The following exception was thrown during execution in test generation
        try {
            double double21 = weightHelper0.calculateBMI(0.0d, 2.5583495150799443E23d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.0d + "'", double12 == 1.0d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
    }

    @Test
    public void test0425() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0425");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory((double) '4', (double) (short) 0);
        java.lang.String str9 = weightHelper0.getCategory((double) 100L, (double) 10);
        java.lang.String str12 = weightHelper0.getCategory((double) 10L, 0.0d);
        java.lang.String str15 = weightHelper0.getCategory((double) (short) 1, (double) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str18 = weightHelper0.getBMICategory((double) (byte) 0, 1.870566924805078E8d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
    }

    @Test
    public void test0426() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0426");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        double double15 = weightHelper0.calculateBMI((double) '#', (double) (byte) 100);
        java.lang.String str18 = weightHelper0.getCategory((double) 1, (double) 100L);
        java.lang.String str21 = weightHelper0.getBMICategory((double) (byte) 10, (double) 10.0f);
        double double24 = weightHelper0.calculateBMI((double) 10, (double) 0L);
        java.lang.String str27 = weightHelper0.getBMICategory(999.9999999999998d, 3.1999999999999993E7d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 816.326530612245d + "'", double15 == 816.326530612245d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 0.0d + "'", double24 == 0.0d);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Obese" + "'", str27, "Obese");
    }

    @Test
    public void test0427() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0427");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory((double) '4', (double) (short) 0);
        double double9 = weightHelper0.calculateBMI((double) 1.0f, (double) '#');
        double double12 = weightHelper0.calculateBMI((double) '#', 0.9700000000000003d);
        java.lang.String str15 = weightHelper0.getBMICategory(1.0E-4d, (double) 0L);
        double double18 = weightHelper0.calculateBMI(369.82248520710056d, 3.6982248520710025E14d);
        java.lang.String str21 = weightHelper0.getBMICategory(1.8039341487194443E-38d, (double) 1);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 350000.0d + "'", double9 == 350000.0d);
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 7.918367346938779d + "'", double12 == 7.918367346938779d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 2.7039999999999984E13d + "'", double18 == 2.7039999999999984E13d);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
    }

    @Test
    public void test0428() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0428");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        double double9 = weightHelper0.calculateBMI((double) '4', 0.7311616000000002d);
        java.lang.String str12 = weightHelper0.getBMICategory(1.0E12d, 1.0E-4d);
        java.lang.String str15 = weightHelper0.getBMICategory(10.0d, 3.246900796749102E20d);
        java.lang.String str18 = weightHelper0.getCategory((double) 100.0f, 791.8367346938777d);
        java.lang.String str21 = weightHelper0.getCategory(350000.0d, 3.1708015593252895E21d);
        double double24 = weightHelper0.calculateBMI(1.1377271526897437E48d, 0.0d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 2.7040000000000006d + "'", double9 == 2.7040000000000006d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 0.0d + "'", double24 == 0.0d);
    }

    @Test
    public void test0429() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0429");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory((double) '4', (double) (short) 0);
        java.lang.String str9 = weightHelper0.getCategory((double) 100L, (double) 10);
        java.lang.String str12 = weightHelper0.getCategory((double) 10L, 0.0d);
        java.lang.String str15 = weightHelper0.getCategory((double) (short) 1, (double) (byte) 0);
        double double18 = weightHelper0.calculateBMI(9.765625E-6d, 350000.0d);
        double double21 = weightHelper0.calculateBMI(1870566.9248050784d, 187.05669248050785d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 3.670016E19d + "'", double18 == 3.670016E19d);
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 5.345972853145602E-7d + "'", double21 == 5.345972853145602E-7d);
    }

    @Test
    public void test0430() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0430");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory(999.9999999999998d, (double) (short) 100);
        java.lang.String str12 = weightHelper0.getCategory((double) (byte) 10, 1.0d);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 10, 0.07311616000000003d);
        java.lang.Class<?> wildcardClass16 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass16);
    }

    @Test
    public void test0431() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0431");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        java.lang.String str9 = weightHelper0.getCategory((double) (byte) 1, (double) 0L);
        java.lang.String str12 = weightHelper0.getCategory((double) 1.0f, 1870566.9248050782d);
        java.lang.String str15 = weightHelper0.getBMICategory(0.7311616000000002d, 7.588744818790516E7d);
        double double18 = weightHelper0.calculateBMI(1.0741743412930342d, (double) (short) 1);
        java.lang.Class<?> wildcardClass19 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 8666.633905981493d + "'", double18 == 8666.633905981493d);
        org.junit.Assert.assertNotNull(wildcardClass19);
    }

    @Test
    public void test0432() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0432");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 100L, (double) 0);
        java.lang.String str18 = weightHelper0.getCategory((double) (byte) 100, 0.0d);
        java.lang.String str21 = weightHelper0.getBMICategory(0.005345972853145603d, 8.163265306122451d);
        double double24 = weightHelper0.calculateBMI(28070.194915356184d, 5.9016959171314085E-86d);
        java.lang.String str27 = weightHelper0.getCategory(0.3200000000000002d, 3.6982248520710025E-6d);
        java.lang.String str30 = weightHelper0.getBMICategory(5.540693623171629E-11d, (double) 1L);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 7.490071650708798E-91d + "'", double24 == 7.490071650708798E-91d);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Underweight" + "'", str27, "Underweight");
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "Obese" + "'", str30, "Obese");
    }

    @Test
    public void test0433() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0433");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory(320000.0d, (double) '4');
        java.lang.String str15 = weightHelper0.getBMICategory(976.5625d, 0.0d);
        java.lang.String str18 = weightHelper0.getBMICategory(350000.0d, 0.003200000000000001d);
        java.lang.String str21 = weightHelper0.getCategory(1.8029247261338664E-20d, (double) (byte) 1);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str24 = weightHelper0.getCategory((double) 100.0f, (-1.0d));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
    }

    @Test
    public void test0434() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0434");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        java.lang.String str9 = weightHelper0.getCategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getBMICategory((double) '#', 3.6982248520710055d);
        double double15 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        java.lang.Class<?> wildcardClass16 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.0d + "'", double15 == 0.0d);
        org.junit.Assert.assertNotNull(wildcardClass16);
    }

    @Test
    public void test0435() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0435");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        double double15 = weightHelper0.calculateBMI((double) '#', (double) (byte) 100);
        java.lang.String str18 = weightHelper0.getCategory((double) 1, (double) 100L);
        java.lang.String str21 = weightHelper0.getBMICategory((double) (byte) 10, (double) 10.0f);
        double double24 = weightHelper0.calculateBMI((double) 10, (double) 0L);
        java.lang.String str27 = weightHelper0.getBMICategory(3.246900796749102E20d, (double) (short) 1);
        double double30 = weightHelper0.calculateBMI(350000.0d, (double) 1);
        java.lang.String str33 = weightHelper0.getBMICategory(1.8705669248050792E15d, 0.005058012964672932d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 816.326530612245d + "'", double15 == 816.326530612245d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 0.0d + "'", double24 == 0.0d);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Underweight" + "'", str27, "Underweight");
        org.junit.Assert.assertTrue("'" + double30 + "' != '" + 8.16326530612245E-8d + "'", double30 == 8.16326530612245E-8d);
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "Underweight" + "'", str33, "Underweight");
    }

    @Test
    public void test0436() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0436");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        java.lang.String str6 = weightHelper0.getBMICategory(1.0d, (double) (short) 10);
        java.lang.String str9 = weightHelper0.getCategory(0.9700000000000003d, (double) 100);
        java.lang.String str12 = weightHelper0.getCategory(3.4990206201747266E12d, 3.4990206201747266E12d);
        java.lang.Class<?> wildcardClass13 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Obese" + "'", str6, "Obese");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test0437() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0437");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        java.lang.String str6 = weightHelper0.getBMICategory((double) 10L, (double) 100.0f);
        double double9 = weightHelper0.calculateBMI(0.9700000000000003d, 976.5625d);
        java.lang.String str12 = weightHelper0.getCategory(0.0015278483419965225d, 187.05669248050785d);
        java.lang.String str15 = weightHelper0.getBMICategory(5.540693623171629E-11d, 3.9087700648625036E-6d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Obese" + "'", str6, "Obese");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 1.0379025401211599E7d + "'", double9 == 1.0379025401211599E7d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
    }

    @Test
    public void test0438() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0438");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        java.lang.String str6 = weightHelper0.getCategory((double) '4', (double) (short) 0);
        java.lang.String str9 = weightHelper0.getCategory(152699.34080041456d, 350000.0d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
    }

    @Test
    public void test0439() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0439");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory((double) '4', (double) (short) 0);
        java.lang.String str9 = weightHelper0.getCategory((double) 100L, (double) 10);
        java.lang.String str12 = weightHelper0.getCategory((double) 10L, 0.0d);
        java.lang.String str15 = weightHelper0.getCategory((double) (short) 1, (double) (byte) 0);
        double double18 = weightHelper0.calculateBMI(9.765625E-6d, 350000.0d);
        double double21 = weightHelper0.calculateBMI(36982.248520710054d, 9.765625E-6d);
        java.lang.Class<?> wildcardClass22 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 3.670016E19d + "'", double18 == 3.670016E19d);
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 7.140250000000002E-11d + "'", double21 == 7.140250000000002E-11d);
        org.junit.Assert.assertNotNull(wildcardClass22);
    }

    @Test
    public void test0440() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0440");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(10.0d, (double) (byte) 100);
        java.lang.String str15 = weightHelper0.getCategory(999999.9999999997d, 2.7040000000000006d);
        java.lang.String str18 = weightHelper0.getCategory(2.7039999999999984E13d, 1.5006250000000012E-15d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
    }

    @Test
    public void test0441() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0441");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getCategory((double) 1, (double) '4');
        java.lang.String str12 = weightHelper0.getCategory((double) (byte) 100, 0.07311616000000003d);
        java.lang.String str15 = weightHelper0.getBMICategory(1.0d, (double) 'a');
        java.lang.String str18 = weightHelper0.getCategory(3.4990206201747274E8d, 1870566.9248050777d);
        double double21 = weightHelper0.calculateBMI((double) '4', 9.999999999999992E13d);
        double double24 = weightHelper0.calculateBMI(0.9700000000000003d, 10.0d);
        java.lang.String str27 = weightHelper0.getCategory(0.3200000000000002d, 8.163265306122447E8d);
        java.lang.String str30 = weightHelper0.getCategory(3.9087700648625036E-6d, 1.5538251515789195E34d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 3.6982248520710025E14d + "'", double21 == 3.6982248520710025E14d);
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 106281.22010840676d + "'", double24 == 106281.22010840676d);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Obese" + "'", str27, "Obese");
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "Obese" + "'", str30, "Obese");
    }

    @Test
    public void test0442() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0442");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        double double9 = weightHelper0.calculateBMI((double) '4', 0.7311616000000002d);
        java.lang.String str12 = weightHelper0.getBMICategory(1.0E12d, 1.0E-4d);
        double double15 = weightHelper0.calculateBMI(3.4990206201747274E8d, 2.2073469387755106E-7d);
        java.lang.String str18 = weightHelper0.getBMICategory(1.0380989243844746E15d, 36982.248520710054d);
        java.lang.Class<?> wildcardClass19 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 2.7040000000000006d + "'", double9 == 2.7040000000000006d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 1.8029247261338664E-20d + "'", double15 == 1.8029247261338664E-20d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass19);
    }

    @Test
    public void test0443() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0443");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 1.0f, 0.0d);
        java.lang.String str18 = weightHelper0.getCategory(999.9999999999998d, (double) 0);
        double double21 = weightHelper0.calculateBMI(369.82248520710056d, 10.0d);
        java.lang.String str24 = weightHelper0.getBMICategory((double) 1, (double) 100);
        java.lang.String str27 = weightHelper0.getBMICategory(8.163265306122451d, 3.246900796749102E20d);
        java.lang.Class<?> wildcardClass28 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.7311616000000002d + "'", double21 == 0.7311616000000002d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Obese" + "'", str27, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass28);
    }

    @Test
    public void test0444() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0444");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getCategory((double) ' ', (double) 100);
        java.lang.String str18 = weightHelper0.getCategory(1.5006249999999997E-9d, 999.9999999999998d);
        java.lang.String str21 = weightHelper0.getBMICategory(10.0d, 1.2243145300407938E21d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
    }

    @Test
    public void test0445() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0445");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        java.lang.String str6 = weightHelper0.getBMICategory(9536.743164062493d, 1.0E-4d);
        java.lang.String str9 = weightHelper0.getBMICategory(4.288700076094618E-7d, 1.8029247261338664E-20d);
        java.lang.Class<?> wildcardClass10 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test0446() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0446");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 1, (double) 10);
        double double15 = weightHelper0.calculateBMI(27040.000000000004d, 369.82248520710056d);
        double double18 = weightHelper0.calculateBMI(6.308470793365274E-20d, 52.0d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.005058012964672932d + "'", double15 == 0.005058012964672932d);
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 1.3066375964685249E44d + "'", double18 == 1.3066375964685249E44d);
    }

    @Test
    public void test0447() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0447");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        java.lang.String str6 = weightHelper0.getBMICategory(1.0d, (double) (short) 10);
        java.lang.String str9 = weightHelper0.getCategory(0.07311616000000003d, (double) ' ');
        double double12 = weightHelper0.calculateBMI(100000.0d, 8163265.30612245d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str15 = weightHelper0.getBMICategory((double) 1L, (-1.0d));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Obese" + "'", str6, "Obese");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 8.163265306122451d + "'", double12 == 8.163265306122451d);
    }

    @Test
    public void test0448() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0448");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        java.lang.String str6 = weightHelper0.getCategory((double) '#', (double) 1L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 10.0f, (double) 10.0f);
        double double12 = weightHelper0.calculateBMI(0.7311616000000002d, (double) 100);
        java.lang.String str15 = weightHelper0.getBMICategory((double) '#', 1.5006249999999997E-9d);
        java.lang.String str18 = weightHelper0.getCategory((double) 100, 1870566.9248050782d);
        java.lang.Class<?> wildcardClass19 = weightHelper0.getClass();
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1870566.9248050782d + "'", double12 == 1870566.9248050782d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass19);
    }

    @Test
    public void test0449() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0449");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory((double) '4', (double) (short) 0);
        double double9 = weightHelper0.calculateBMI((double) 1.0f, (double) '#');
        double double12 = weightHelper0.calculateBMI((double) '#', 0.9700000000000003d);
        double double15 = weightHelper0.calculateBMI(369.82248520710056d, 8.163265306122451d);
        java.lang.String str18 = weightHelper0.getBMICategory((double) (short) 100, 2.5583495150799464E7d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str21 = weightHelper0.getCategory(369.82248520710056d, (double) (-1.0f));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 350000.0d + "'", double9 == 350000.0d);
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 7.918367346938779d + "'", double12 == 7.918367346938779d);
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.5968666122448982d + "'", double15 == 0.5968666122448982d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
    }

    @Test
    public void test0450() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0450");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(10.0d, (double) (byte) 100);
        double double15 = weightHelper0.calculateBMI(0.07311616000000003d, (double) (byte) 0);
        double double18 = weightHelper0.calculateBMI((double) (byte) 1, 816.326530612245d);
        double double21 = weightHelper0.calculateBMI(9999.999999999998d, (double) ' ');
        java.lang.String str24 = weightHelper0.getCategory(1.0E-4d, 3.4990206201747237E24d);
        java.lang.String str27 = weightHelper0.getCategory(1.5006250000000012E-15d, 220734.6938775509d);
        java.lang.Class<?> wildcardClass28 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.0d + "'", double15 == 0.0d);
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 8163265.30612245d + "'", double18 == 8163265.30612245d);
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.003200000000000001d + "'", double21 == 0.003200000000000001d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Obese" + "'", str27, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass28);
    }

    @Test
    public void test0451() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0451");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(10.0d, 18705.66924805078d);
        java.lang.String str12 = weightHelper0.getBMICategory((double) 1L, 350000.0d);
        java.lang.String str15 = weightHelper0.getCategory(10.0d, 1.0000000000000003E-4d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str18 = weightHelper0.getBMICategory((double) (byte) 0, 1500.624999999999d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
    }

    @Test
    public void test0452() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0452");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        double double12 = weightHelper0.calculateBMI(100.0d, (double) 1L);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 'a', 0.0d);
        java.lang.String str18 = weightHelper0.getBMICategory((double) 10L, 0.7311616000000002d);
        java.lang.String str21 = weightHelper0.getBMICategory((double) '4', 2.7040000000000006d);
        java.lang.String str24 = weightHelper0.getBMICategory(3.9087700648625036E-6d, 0.005058012964672932d);
        java.lang.Class<?> wildcardClass25 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.0d + "'", double12 == 1.0d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass25);
    }

    @Test
    public void test0453() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0453");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI((double) (short) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getBMICategory(999.9999999999998d, (double) (byte) 100);
        java.lang.String str12 = weightHelper0.getCategory(1.0d, 1.1397726448827905E49d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
    }

    @Test
    public void test0454() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0454");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        double double12 = weightHelper0.calculateBMI(100.0d, (double) 1L);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 'a', 0.0d);
        java.lang.String str18 = weightHelper0.getBMICategory((double) 10L, 0.7311616000000002d);
        java.lang.String str21 = weightHelper0.getCategory((double) 1, (double) '4');
        java.lang.String str24 = weightHelper0.getBMICategory(106281.22010840676d, 1.1377271526897437E48d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.0d + "'", double12 == 1.0d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
    }

    @Test
    public void test0455() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0455");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(10.0d, 18705.66924805078d);
        java.lang.String str12 = weightHelper0.getBMICategory((double) 1L, 350000.0d);
        java.lang.String str15 = weightHelper0.getCategory(0.7311616000000002d, 8.16326530612245E-8d);
        double double18 = weightHelper0.calculateBMI(55485.98803698586d, 1.9418335126293247E21d);
        java.lang.Class<?> wildcardClass19 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 6.307326953817051E15d + "'", double18 == 6.307326953817051E15d);
        org.junit.Assert.assertNotNull(wildcardClass19);
    }

    @Test
    public void test0456() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0456");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getCategory((double) 1, (double) '4');
        java.lang.String str12 = weightHelper0.getCategory((double) (byte) 100, 0.07311616000000003d);
        double double15 = weightHelper0.calculateBMI((double) ' ', (double) 100L);
        java.lang.String str18 = weightHelper0.getBMICategory(52.0d, (double) 100L);
        java.lang.String str21 = weightHelper0.getCategory(3.908770064862507E-6d, 27040.000000000004d);
        java.lang.String str24 = weightHelper0.getBMICategory(0.5968666122448982d, 1.0E-4d);
        java.lang.String str27 = weightHelper0.getBMICategory(4.801999999999999E-9d, 1.5538251515789195E34d);
        double double30 = weightHelper0.calculateBMI((double) 10L, (double) ' ');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 976.5625d + "'", double15 == 976.5625d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Underweight" + "'", str24, "Underweight");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Obese" + "'", str27, "Obese");
        org.junit.Assert.assertTrue("'" + double30 + "' != '" + 3199.9999999999995d + "'", double30 == 3199.9999999999995d);
    }

    @Test
    public void test0457() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0457");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        java.lang.String str9 = weightHelper0.getCategory((double) (byte) 1, (double) 0L);
        java.lang.String str12 = weightHelper0.getCategory((double) 1.0f, 1870566.9248050782d);
        java.lang.String str15 = weightHelper0.getBMICategory(0.7311616000000002d, 7.588744818790516E7d);
        java.lang.String str18 = weightHelper0.getCategory(3.908770064862504E10d, 8.163265306122451d);
        java.lang.Class<?> wildcardClass19 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass19);
    }

    @Test
    public void test0458() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0458");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI((double) (short) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) (byte) 100, (double) (short) 10);
        java.lang.String str12 = weightHelper0.getCategory(3.6982248520710025E14d, 2.7683721890332596E24d);
        double double15 = weightHelper0.calculateBMI(8666.633905981493d, 2.857942574656973E-9d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 3.8049818981501697E-13d + "'", double15 == 3.8049818981501697E-13d);
    }

    @Test
    public void test0459() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0459");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 'a', (double) (byte) 1);
        double double18 = weightHelper0.calculateBMI((double) 'a', 0.5968666122448982d);
        java.lang.Class<?> wildcardClass19 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 0.6343571179135915d + "'", double18 == 0.6343571179135915d);
        org.junit.Assert.assertNotNull(wildcardClass19);
    }

    @Test
    public void test0460() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0460");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory((double) '4', (double) (short) 0);
        double double9 = weightHelper0.calculateBMI((double) 1.0f, (double) '#');
        double double12 = weightHelper0.calculateBMI((double) '#', 0.9700000000000003d);
        double double15 = weightHelper0.calculateBMI(369.82248520710056d, 8.163265306122451d);
        java.lang.String str18 = weightHelper0.getBMICategory(8163265.30612245d, 2.857942574656973E-9d);
        double double21 = weightHelper0.calculateBMI(999999.9999999997d, 3.1999999999999993E7d);
        java.lang.Class<?> wildcardClass22 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 350000.0d + "'", double9 == 350000.0d);
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 7.918367346938779d + "'", double12 == 7.918367346938779d);
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.5968666122448982d + "'", double15 == 0.5968666122448982d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.3200000000000002d + "'", double21 == 0.3200000000000002d);
        org.junit.Assert.assertNotNull(wildcardClass22);
    }

    @Test
    public void test0461() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0461");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(5.540693623171629E-11d, 9.309475767185547E9d);
        java.lang.Class<?> wildcardClass4 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test0462() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0462");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory((double) '4', (double) (short) 0);
        double double9 = weightHelper0.calculateBMI((double) 1.0f, (double) '#');
        java.lang.String str12 = weightHelper0.getBMICategory((double) 100, (double) 100.0f);
        java.lang.String str15 = weightHelper0.getBMICategory(52.0d, 976.5625d);
        double double18 = weightHelper0.calculateBMI((double) 1.0f, 187.05669248050785d);
        double double21 = weightHelper0.calculateBMI(1.2243145300407938E21d, 0.0d);
        java.lang.String str24 = weightHelper0.getBMICategory(7.311616000000001E-6d, 0.0d);
        java.lang.Class<?> wildcardClass25 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 350000.0d + "'", double9 == 350000.0d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 1870566.9248050784d + "'", double18 == 1870566.9248050784d);
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.0d + "'", double21 == 0.0d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Underweight" + "'", str24, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass25);
    }

    @Test
    public void test0463() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0463");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(10.0d, (double) (byte) 100);
        java.lang.String str15 = weightHelper0.getCategory(10.0d, (double) (byte) 10);
        java.lang.String str18 = weightHelper0.getCategory(3.246900796749102E20d, 8.163265306122451d);
        java.lang.Class<?> wildcardClass19 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass19);
    }

    @Test
    public void test0464() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0464");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        java.lang.String str6 = weightHelper0.getBMICategory((double) 10L, (double) 100.0f);
        double double9 = weightHelper0.calculateBMI(0.9700000000000003d, 976.5625d);
        java.lang.String str12 = weightHelper0.getCategory(0.0015278483419965225d, 187.05669248050785d);
        java.lang.String str15 = weightHelper0.getCategory(1.3012164204918623E9d, 3.8049818981501697E-13d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Obese" + "'", str6, "Obese");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 1.0379025401211599E7d + "'", double9 == 1.0379025401211599E7d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
    }

    @Test
    public void test0465() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0465");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        double double12 = weightHelper0.calculateBMI(100.0d, (double) 1L);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str15 = weightHelper0.getBMICategory((double) (-1.0f), (double) 1L);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.0d + "'", double12 == 1.0d);
    }

    @Test
    public void test0466() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0466");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        double double12 = weightHelper0.calculateBMI(100.0d, (double) 1L);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 'a', 0.0d);
        java.lang.String str18 = weightHelper0.getBMICategory((double) 10L, 0.7311616000000002d);
        java.lang.String str21 = weightHelper0.getBMICategory((double) '4', 2.7040000000000006d);
        java.lang.String str24 = weightHelper0.getBMICategory(3.9087700648625036E-6d, 0.005058012964672932d);
        double double27 = weightHelper0.calculateBMI(3.4990206201747266E12d, (double) 1.0f);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.0d + "'", double12 == 1.0d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertTrue("'" + double27 + "' != '" + 8.167835760036932E-22d + "'", double27 == 8.167835760036932E-22d);
    }

    @Test
    public void test0467() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0467");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI(320000.0d, 100.0d);
        java.lang.Class<?> wildcardClass7 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 9.765625E-6d + "'", double6 == 9.765625E-6d);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test0468() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0468");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        java.lang.String str9 = weightHelper0.getCategory((double) (byte) 1, (double) 0L);
        java.lang.String str12 = weightHelper0.getBMICategory(1870566.9248050784d, (double) 0.0f);
        java.lang.String str15 = weightHelper0.getBMICategory(369.82248520710056d, 27040.000000000004d);
        double double18 = weightHelper0.calculateBMI(9999.999999999998d, 3.6982248520710055d);
        java.lang.Class<?> wildcardClass19 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 3.698224852071007E-4d + "'", double18 == 3.698224852071007E-4d);
        org.junit.Assert.assertNotNull(wildcardClass19);
    }

    @Test
    public void test0469() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0469");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        double double9 = weightHelper0.calculateBMI((double) '4', 0.7311616000000002d);
        java.lang.String str12 = weightHelper0.getBMICategory(1.0E12d, 1.0E-4d);
        java.lang.String str15 = weightHelper0.getBMICategory(10.0d, 3.246900796749102E20d);
        java.lang.String str18 = weightHelper0.getCategory((double) 100.0f, 791.8367346938777d);
        // The following exception was thrown during execution in test generation
        try {
            double double21 = weightHelper0.calculateBMI(0.0d, 2.2073469387755106E-7d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 2.7040000000000006d + "'", double9 == 2.7040000000000006d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
    }

    @Test
    public void test0470() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0470");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory(999.9999999999998d, (double) (short) 100);
        double double12 = weightHelper0.calculateBMI(369.82248520710056d, 0.0d);
        java.lang.String str15 = weightHelper0.getCategory((double) 10, 0.5200000000000001d);
        double double18 = weightHelper0.calculateBMI((double) (byte) 100, (double) (byte) 0);
        java.lang.String str21 = weightHelper0.getBMICategory(9.765625E-6d, 152699.34080041456d);
        double double24 = weightHelper0.calculateBMI((double) (byte) 100, 1367.686705647561d);
        java.lang.String str27 = weightHelper0.getBMICategory((double) ' ', 0.0d);
        java.lang.String str30 = weightHelper0.getBMICategory(220734.6938775509d, 1.0d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 0.0d + "'", double12 == 0.0d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 0.0d + "'", double18 == 0.0d);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 1367.686705647561d + "'", double24 == 1367.686705647561d);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Underweight" + "'", str27, "Underweight");
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "Underweight" + "'", str30, "Underweight");
    }

    @Test
    public void test0471() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0471");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        double double9 = weightHelper0.calculateBMI((double) '4', 0.7311616000000002d);
        java.lang.String str12 = weightHelper0.getBMICategory(0.5200000000000001d, (double) 100.0f);
        java.lang.String str15 = weightHelper0.getBMICategory((double) (byte) 1, 1.5538251515789195E34d);
        java.lang.Class<?> wildcardClass16 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 2.7040000000000006d + "'", double9 == 2.7040000000000006d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass16);
    }

    @Test
    public void test0472() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0472");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        java.lang.String str9 = weightHelper0.getCategory(1.5006249999999997E-9d, (double) (byte) 1);
        java.lang.String str12 = weightHelper0.getCategory((double) 10L, (double) 0L);
        java.lang.String str15 = weightHelper0.getBMICategory(1.2243145300407937E25d, (double) 1);
        // The following exception was thrown during execution in test generation
        try {
            double double18 = weightHelper0.calculateBMI((double) 10L, (double) (-1L));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
    }

    @Test
    public void test0473() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0473");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        double double15 = weightHelper0.calculateBMI((double) '#', (double) (byte) 100);
        java.lang.String str18 = weightHelper0.getCategory((double) 1, (double) 100L);
        java.lang.String str21 = weightHelper0.getBMICategory((double) (byte) 10, (double) 10.0f);
        java.lang.Class<?> wildcardClass22 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 816.326530612245d + "'", double15 == 816.326530612245d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass22);
    }

    @Test
    public void test0474() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0474");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        double double9 = weightHelper0.calculateBMI(1.0000000000000003E-4d, 1.8029247261338664E-20d);
        java.lang.String str12 = weightHelper0.getCategory(100.0d, 7.918367346938779d);
        java.lang.Class<?> wildcardClass13 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 1.802924726133865E-8d + "'", double9 == 1.802924726133865E-8d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test0475() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0475");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory(999.9999999999998d, (double) (short) 100);
        java.lang.String str12 = weightHelper0.getCategory((double) (byte) 10, 1.0d);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 10, 0.07311616000000003d);
        double double18 = weightHelper0.calculateBMI((double) 10L, (double) 10.0f);
        java.lang.Class<?> wildcardClass19 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 999.9999999999998d + "'", double18 == 999.9999999999998d);
        org.junit.Assert.assertNotNull(wildcardClass19);
    }

    @Test
    public void test0476() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0476");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        double double15 = weightHelper0.calculateBMI((double) '#', (double) (byte) 100);
        java.lang.String str18 = weightHelper0.getCategory((double) (byte) 1, 0.7311616000000002d);
        java.lang.String str21 = weightHelper0.getCategory((double) 10, (double) 10.0f);
        // The following exception was thrown during execution in test generation
        try {
            double double24 = weightHelper0.calculateBMI((double) (-1.0f), 6.307326953817051E15d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 816.326530612245d + "'", double15 == 816.326530612245d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
    }

    @Test
    public void test0477() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0477");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 100L, (double) 0);
        java.lang.String str18 = weightHelper0.getCategory((double) (byte) 100, 0.0d);
        java.lang.String str21 = weightHelper0.getBMICategory(0.005345972853145603d, 8.163265306122451d);
        double double24 = weightHelper0.calculateBMI(28070.194915356184d, 5.9016959171314085E-86d);
        java.lang.String str27 = weightHelper0.getCategory(0.3200000000000002d, 3.6982248520710025E-6d);
        java.lang.Class<?> wildcardClass28 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 7.490071650708798E-91d + "'", double24 == 7.490071650708798E-91d);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Underweight" + "'", str27, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass28);
    }

    @Test
    public void test0478() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0478");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        double double15 = weightHelper0.calculateBMI((double) '#', (double) (byte) 100);
        java.lang.String str18 = weightHelper0.getCategory((double) 1, (double) 100L);
        java.lang.String str21 = weightHelper0.getBMICategory((double) (byte) 10, (double) 10.0f);
        java.lang.String str24 = weightHelper0.getBMICategory(18705.66924805078d, 1.0E12d);
        double double27 = weightHelper0.calculateBMI((double) '4', 0.7311616000000002d);
        // The following exception was thrown during execution in test generation
        try {
            double double30 = weightHelper0.calculateBMI((double) 0.0f, 791.8367346938777d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 816.326530612245d + "'", double15 == 816.326530612245d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertTrue("'" + double27 + "' != '" + 2.7040000000000006d + "'", double27 == 2.7040000000000006d);
    }

    @Test
    public void test0479() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0479");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        double double6 = weightHelper0.calculateBMI(999.9999999999998d, (double) '4');
        java.lang.String str9 = weightHelper0.getCategory((double) 1, (double) 0);
        java.lang.Class<?> wildcardClass10 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.5200000000000001d + "'", double6 == 0.5200000000000001d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test0480() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0480");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI((double) (short) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory((double) 1L, 0.5200000000000001d);
        java.lang.String str12 = weightHelper0.getBMICategory((double) 10, (double) 1.0f);
        java.lang.String str15 = weightHelper0.getBMICategory(3.4990206201747237E24d, 3.6982248520710055d);
        java.lang.String str18 = weightHelper0.getBMICategory(0.7311616000000002d, 1.5006250000000012E-15d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
    }

    @Test
    public void test0481() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0481");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 100L, (double) 0);
        java.lang.String str18 = weightHelper0.getCategory(3.246900796749102E20d, (double) 10L);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
    }

    @Test
    public void test0482() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0482");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(320000.0d, (double) (byte) 1);
        java.lang.String str15 = weightHelper0.getBMICategory(320000.0d, (double) (short) 10);
        java.lang.String str18 = weightHelper0.getCategory(1.2243145300407937E25d, (double) (byte) 10);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str21 = weightHelper0.getBMICategory(0.0d, 1.5006249999999997E-9d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
    }

    @Test
    public void test0483() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0483");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 1.0f, 0.0d);
        java.lang.String str18 = weightHelper0.getCategory(999.9999999999998d, (double) 0);
        double double21 = weightHelper0.calculateBMI(369.82248520710056d, 10.0d);
        java.lang.String str24 = weightHelper0.getBMICategory(0.5968666122448982d, 0.9700000000000003d);
        java.lang.Class<?> wildcardClass25 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.7311616000000002d + "'", double21 == 0.7311616000000002d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass25);
    }

    @Test
    public void test0484() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0484");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        java.lang.String str6 = weightHelper0.getCategory((double) '4', (double) (short) 0);
        java.lang.String str9 = weightHelper0.getBMICategory(9.765625E-6d, 7.918367346938779d);
        java.lang.String str12 = weightHelper0.getBMICategory(7.918367346938779d, 8.163265306122447E8d);
        java.lang.Class<?> wildcardClass13 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test0485() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0485");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory((double) '4', (double) (short) 0);
        java.lang.String str9 = weightHelper0.getCategory(0.5200000000000001d, 350000.0d);
        java.lang.String str12 = weightHelper0.getCategory(0.7311616000000002d, 0.0d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
    }

    @Test
    public void test0486() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0486");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        java.lang.String str6 = weightHelper0.getBMICategory((double) (byte) 10, 100000.0d);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 1, (double) 'a');
        java.lang.Class<?> wildcardClass10 = weightHelper0.getClass();
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Obese" + "'", str6, "Obese");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test0487() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0487");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        java.lang.String str6 = weightHelper0.getCategory((double) '#', (double) 1L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 10.0f, (double) 10.0f);
        double double12 = weightHelper0.calculateBMI(18705.66924805078d, (double) 'a');
        java.lang.String str15 = weightHelper0.getCategory(2.7040000000000006d, (double) (short) 0);
        java.lang.String str18 = weightHelper0.getCategory(9999999.999999998d, 9999.999999999998d);
        java.lang.Class<?> wildcardClass19 = weightHelper0.getClass();
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 0.0027722042974172643d + "'", double12 == 0.0027722042974172643d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass19);
    }

    @Test
    public void test0488() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0488");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory(320000.0d, (double) (short) 0);
        java.lang.String str12 = weightHelper0.getCategory((double) 1, (double) '4');
        java.lang.String str15 = weightHelper0.getBMICategory(0.1048576d, 369.82248520710056d);
        java.lang.Class<?> wildcardClass16 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass16);
    }

    @Test
    public void test0489() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0489");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getCategory((double) 1, (double) '4');
        java.lang.String str12 = weightHelper0.getCategory((double) 1, (double) 100);
        java.lang.String str15 = weightHelper0.getBMICategory(100.0d, 0.0d);
        java.lang.Class<?> wildcardClass16 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass16);
    }

    @Test
    public void test0490() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0490");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        java.lang.String str6 = weightHelper0.getBMICategory(1.0d, (double) (short) 10);
        java.lang.String str9 = weightHelper0.getBMICategory(2.7040000000000006d, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory(6.308470793365274E-20d, 1.2243145300407937E25d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Obese" + "'", str6, "Obese");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
    }

    @Test
    public void test0491() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0491");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        double double15 = weightHelper0.calculateBMI((double) '#', (double) (byte) 100);
        java.lang.String str18 = weightHelper0.getCategory((double) 1, (double) 100L);
        java.lang.String str21 = weightHelper0.getBMICategory((double) (byte) 10, (double) 10.0f);
        double double24 = weightHelper0.calculateBMI((double) 10, (double) 0L);
        java.lang.String str27 = weightHelper0.getBMICategory(3.246900796749102E20d, (double) (short) 1);
        java.lang.String str30 = weightHelper0.getCategory(1.1377271526897437E48d, 9309.47576718555d);
        java.lang.String str33 = weightHelper0.getBMICategory(8666.633905981493d, 1.9418335126293247E21d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 816.326530612245d + "'", double15 == 816.326530612245d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 0.0d + "'", double24 == 0.0d);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Underweight" + "'", str27, "Underweight");
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "Underweight" + "'", str30, "Underweight");
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "Obese" + "'", str33, "Obese");
    }

    @Test
    public void test0492() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0492");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory(999.9999999999998d, (double) (short) 100);
        java.lang.String str12 = weightHelper0.getCategory((double) (byte) 10, 1.0d);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 10, 0.07311616000000003d);
        double double18 = weightHelper0.calculateBMI((double) 10L, (double) 10.0f);
        java.lang.String str21 = weightHelper0.getCategory(4.801999999999999E-9d, 0.0027722042974172643d);
        java.lang.String str24 = weightHelper0.getCategory(0.3200000000000002d, 2.7683721890332596E24d);
        java.lang.String str27 = weightHelper0.getBMICategory(3.337860107421876E29d, 1.0379025401211599E7d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 999.9999999999998d + "'", double18 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Underweight" + "'", str27, "Underweight");
    }

    @Test
    public void test0493() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0493");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory(999.9999999999998d, (double) (short) 100);
        double double12 = weightHelper0.calculateBMI(369.82248520710056d, 0.0d);
        java.lang.String str15 = weightHelper0.getCategory((double) 10, 0.5200000000000001d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str18 = weightHelper0.getCategory((double) (short) 0, (double) ' ');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 0.0d + "'", double12 == 0.0d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
    }

    @Test
    public void test0494() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0494");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        java.lang.String str9 = weightHelper0.getCategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory(8.163265306122447E8d, 7.918367346938779d);
        java.lang.String str15 = weightHelper0.getBMICategory(5.1784254523558475E22d, 8163265.30612245d);
        java.lang.Class<?> wildcardClass16 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass16);
    }

    @Test
    public void test0495() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0495");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        java.lang.String str6 = weightHelper0.getBMICategory((double) (byte) 10, 100000.0d);
        java.lang.Class<?> wildcardClass7 = weightHelper0.getClass();
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Obese" + "'", str6, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test0496() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0496");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 1.0f, 0.0d);
        java.lang.String str18 = weightHelper0.getCategory(999.9999999999998d, (double) 0);
        double double21 = weightHelper0.calculateBMI(369.82248520710056d, 10.0d);
        java.lang.String str24 = weightHelper0.getBMICategory(0.5968666122448982d, 0.9700000000000003d);
        java.lang.String str27 = weightHelper0.getBMICategory((double) 1, 0.9700000000000003d);
        double double30 = weightHelper0.calculateBMI(3.49902062017473d, 0.0027722042974172643d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.7311616000000002d + "'", double21 == 0.7311616000000002d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Obese" + "'", str27, "Obese");
        org.junit.Assert.assertTrue("'" + double30 + "' != '" + 2.264290939457275d + "'", double30 == 2.264290939457275d);
    }

    @Test
    public void test0497() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0497");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI(1870566.9248050784d, 1.0d);
        java.lang.String str9 = weightHelper0.getCategory(816.326530612245d, 3.4990206201747266E12d);
        java.lang.Class<?> wildcardClass10 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 2.857942574656973E-9d + "'", double6 == 2.857942574656973E-9d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test0498() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0498");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(10.0d, (double) (byte) 100);
        double double15 = weightHelper0.calculateBMI(0.07311616000000003d, (double) (byte) 0);
        double double18 = weightHelper0.calculateBMI((double) (byte) 1, 816.326530612245d);
        double double21 = weightHelper0.calculateBMI(2.5583495150799443E23d, 7.311616000000001E-6d);
        java.lang.String str24 = weightHelper0.getCategory((double) '4', 1.2153549126237057E173d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.0d + "'", double15 == 0.0d);
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 8163265.30612245d + "'", double18 == 8163265.30612245d);
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 1.117104038291527E-48d + "'", double21 == 1.117104038291527E-48d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
    }

    @Test
    public void test0499() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0499");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory((double) ' ', (double) 10);
        java.lang.String str6 = weightHelper0.getCategory(36982.248520710054d, 2.5583495150799443E23d);
        java.lang.Class<?> wildcardClass7 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Obese" + "'", str6, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test0500() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0500");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI((double) (short) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) (byte) 100, (double) (short) 10);
        java.lang.String str12 = weightHelper0.getCategory(3.6982248520710025E14d, 2.7683721890332596E24d);
        java.lang.Class<?> wildcardClass13 = weightHelper0.getClass();
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass13);
    }
}

