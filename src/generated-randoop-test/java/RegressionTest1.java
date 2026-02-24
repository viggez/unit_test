import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class RegressionTest1 {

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
    public void test0501() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0501");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getBMICategory(8.163265306122451d, 999.9999999999998d);
        double double15 = weightHelper0.calculateBMI(27040.000000000004d, (double) 0);
        java.lang.String str18 = weightHelper0.getBMICategory(1526.993408004146d, 0.5200000000000001d);
        java.lang.String str21 = weightHelper0.getCategory(0.3200000000000002d, 841.5737428992218d);
        java.lang.Class<?> wildcardClass22 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.0d + "'", double15 == 0.0d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass22);
    }

    @Test
    public void test0502() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0502");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory((double) (byte) 100, (double) 'a');
        java.lang.String str15 = weightHelper0.getCategory(8.163265306122451d, (double) (byte) 1);
        java.lang.String str18 = weightHelper0.getCategory((double) 10, 4.299663290009387E-46d);
        double double21 = weightHelper0.calculateBMI(2.868457631968686E-84d, 0.9700000000000003d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 1.178894265244995E171d + "'", double21 == 1.178894265244995E171d);
    }

    @Test
    public void test0503() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0503");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        double double15 = weightHelper0.calculateBMI((double) '#', (double) (byte) 100);
        java.lang.String str18 = weightHelper0.getCategory((double) 1, (double) 100L);
        java.lang.String str21 = weightHelper0.getBMICategory(0.003200000000000001d, 1.0E12d);
        double double24 = weightHelper0.calculateBMI((double) '#', 2.2073469387755106E-7d);
        java.lang.Class<?> wildcardClass25 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 816.326530612245d + "'", double15 == 816.326530612245d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 1.8019158683881721E-6d + "'", double24 == 1.8019158683881721E-6d);
        org.junit.Assert.assertNotNull(wildcardClass25);
    }

    @Test
    public void test0504() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0504");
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
            java.lang.String str30 = weightHelper0.getBMICategory(0.0d, 0.09765625d);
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
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.7311616000000002d + "'", double21 == 0.7311616000000002d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Underweight" + "'", str27, "Underweight");
    }

    @Test
    public void test0505() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0505");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        java.lang.String str9 = weightHelper0.getBMICategory(9.765625E-6d, 7.588744818790516E7d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
    }

    @Test
    public void test0506() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0506");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        java.lang.String str9 = weightHelper0.getCategory(1.5006249999999997E-9d, (double) (byte) 1);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str12 = weightHelper0.getCategory((double) (-1.0f), 2.052384862662374E-5d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
    }

    @Test
    public void test0507() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0507");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        double double12 = weightHelper0.calculateBMI(100.0d, (double) 1L);
        double double15 = weightHelper0.calculateBMI(0.5200000000000001d, (double) (short) 10);
        java.lang.String str18 = weightHelper0.getBMICategory(0.7311616000000002d, 816.326530612245d);
        java.lang.String str21 = weightHelper0.getBMICategory(52.0d, 100000.0d);
        java.lang.String str24 = weightHelper0.getCategory((double) 1L, (double) (short) 1);
        java.lang.Class<?> wildcardClass25 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.0d + "'", double12 == 1.0d);
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 369822.4852071004d + "'", double15 == 369822.4852071004d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass25);
    }

    @Test
    public void test0508() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0508");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getBMICategory(10.0d, (double) 100.0f);
        java.lang.String str15 = weightHelper0.getCategory(1.802924726133865E-8d, 0.09765625d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str18 = weightHelper0.getCategory((double) 1, (double) (short) -1);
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
    public void test0509() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0509");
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
        java.lang.String str33 = weightHelper0.getBMICategory(2.770653062505704E9d, (double) 10L);
        java.lang.Class<?> wildcardClass34 = weightHelper0.getClass();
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
        org.junit.Assert.assertNotNull(wildcardClass34);
    }

    @Test
    public void test0510() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0510");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 1.0f, 0.0d);
        java.lang.String str18 = weightHelper0.getCategory(999.9999999999998d, (double) 0);
        java.lang.String str21 = weightHelper0.getBMICategory(220734.6938775509d, 1.0E-4d);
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
    public void test0511() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0511");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory((double) 1L, (double) 10L);
        double double6 = weightHelper0.calculateBMI((double) (byte) 100, 369822.4852071004d);
        java.lang.String str9 = weightHelper0.getCategory(5.345972853145602E-7d, 0.0d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 369822.4852071004d + "'", double6 == 369822.4852071004d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
    }

    @Test
    public void test0512() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0512");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(10.0d, (double) (byte) 100);
        java.lang.String str15 = weightHelper0.getCategory(10.0d, (double) (byte) 10);
        double double18 = weightHelper0.calculateBMI((double) (byte) 10, 320000.0d);
        double double21 = weightHelper0.calculateBMI(4.801999999999999E-9d, 0.0027722042974172643d);
        java.lang.Class<?> wildcardClass22 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 3.1999999999999993E7d + "'", double18 == 3.1999999999999993E7d);
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 1.2022116190208758E18d + "'", double21 == 1.2022116190208758E18d);
        org.junit.Assert.assertNotNull(wildcardClass22);
    }

    @Test
    public void test0513() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0513");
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
        double double33 = weightHelper0.calculateBMI(100.0d, 4.49702797099099E-9d);
        java.lang.Class<?> wildcardClass34 = weightHelper0.getClass();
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
        org.junit.Assert.assertTrue("'" + double33 + "' != '" + 4.49702797099099E-9d + "'", double33 == 4.49702797099099E-9d);
        org.junit.Assert.assertNotNull(wildcardClass34);
    }

    @Test
    public void test0514() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0514");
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
    public void test0515() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0515");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory((double) '4', (double) (short) 0);
        java.lang.String str9 = weightHelper0.getCategory((double) 100L, (double) 10);
        java.lang.String str12 = weightHelper0.getCategory((double) 10L, 0.0d);
        java.lang.String str15 = weightHelper0.getCategory((double) (short) 1, (double) (byte) 0);
        double double18 = weightHelper0.calculateBMI(9.765625E-6d, 350000.0d);
        java.lang.Class<?> wildcardClass19 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 3.670016E19d + "'", double18 == 3.670016E19d);
        org.junit.Assert.assertNotNull(wildcardClass19);
    }

    @Test
    public void test0516() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0516");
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
        double double30 = weightHelper0.calculateBMI((double) 1L, 1.2153549126237057E173d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.0d + "'", double15 == 0.0d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Underweight" + "'", str24, "Underweight");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Underweight" + "'", str27, "Underweight");
        org.junit.Assert.assertTrue("'" + double30 + "' != '" + 1.2153549126237056E177d + "'", double30 == 1.2153549126237056E177d);
    }

    @Test
    public void test0517() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0517");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        java.lang.String str6 = weightHelper0.getCategory((double) '4', (double) (short) 0);
        double double9 = weightHelper0.calculateBMI((double) '4', 1.0d);
        java.lang.String str12 = weightHelper0.getCategory(100000.0d, 18705.66924805078d);
        double double15 = weightHelper0.calculateBMI(0.005345972853145603d, 7.918367346938779d);
        java.lang.String str18 = weightHelper0.getBMICategory(2.2073469387755106E-7d, 1.3066375964685249E44d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 3.6982248520710055d + "'", double9 == 3.6982248520710055d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 2.770653062505704E9d + "'", double15 == 2.770653062505704E9d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
    }

    @Test
    public void test0518() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0518");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI((double) (short) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) (byte) 100, (double) (short) 10);
        java.lang.String str12 = weightHelper0.getCategory(3.6982248520710025E14d, 2.7683721890332596E24d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str15 = weightHelper0.getBMICategory((double) (byte) -1, 7.140250000000002E-11d);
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
    public void test0519() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0519");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI(1870566.9248050784d, 1.0d);
        java.lang.String str9 = weightHelper0.getCategory(2.5583495150799464E7d, (double) 100);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 2.857942574656973E-9d + "'", double6 == 2.857942574656973E-9d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
    }

    @Test
    public void test0520() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0520");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI((double) (short) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory((double) 1L, 0.5200000000000001d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100, (double) (byte) 0);
        java.lang.String str15 = weightHelper0.getBMICategory(1.5237821702778677E-40d, 4.299663290009387E-46d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
    }

    @Test
    public void test0521() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0521");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory((double) '4', (double) (short) 0);
        double double9 = weightHelper0.calculateBMI((double) 1.0f, (double) '#');
        double double12 = weightHelper0.calculateBMI((double) '#', 0.9700000000000003d);
        double double15 = weightHelper0.calculateBMI(369.82248520710056d, 8.163265306122451d);
        java.lang.String str18 = weightHelper0.getBMICategory(0.07577933008478051d, 8.163265306122451d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 350000.0d + "'", double9 == 350000.0d);
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 7.918367346938779d + "'", double12 == 7.918367346938779d);
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.5968666122448982d + "'", double15 == 0.5968666122448982d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
    }

    @Test
    public void test0522() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0522");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        java.lang.String str9 = weightHelper0.getCategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory(7.918367346938779d, (double) (byte) 0);
        java.lang.String str15 = weightHelper0.getCategory(1.5006249999999997E-9d, (double) 10.0f);
        java.lang.String str18 = weightHelper0.getCategory(1870566.9248050784d, 0.0d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
    }

    @Test
    public void test0523() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0523");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI((double) (short) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getBMICategory(999.9999999999998d, (double) (byte) 100);
        java.lang.String str12 = weightHelper0.getCategory(9.765625E-6d, (double) ' ');
        java.lang.String str15 = weightHelper0.getCategory(1.5006249999999997E-9d, 106281.22010840676d);
        double double18 = weightHelper0.calculateBMI(1.0379025401211599E7d, 187.05669248050785d);
        java.lang.Class<?> wildcardClass19 = weightHelper0.getClass();
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 1.736441278395842E-8d + "'", double18 == 1.736441278395842E-8d);
        org.junit.Assert.assertNotNull(wildcardClass19);
    }

    @Test
    public void test0524() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0524");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        double double15 = weightHelper0.calculateBMI((double) '#', (double) (byte) 100);
        java.lang.String str18 = weightHelper0.getCategory((double) 1, (double) 100L);
        double double21 = weightHelper0.calculateBMI(1367.686705647561d, (double) 1);
        java.lang.String str24 = weightHelper0.getCategory(28070.194915356184d, 7.588744818790516E7d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 816.326530612245d + "'", double15 == 816.326530612245d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.005345972853145603d + "'", double21 == 0.005345972853145603d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
    }

    @Test
    public void test0525() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0525");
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
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str30 = weightHelper0.getCategory((double) (byte) -1, 0.0d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 3.6982248520710025E14d + "'", double21 == 3.6982248520710025E14d);
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 106281.22010840676d + "'", double24 == 106281.22010840676d);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Obese" + "'", str27, "Obese");
    }

    @Test
    public void test0526() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0526");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 100L, (double) 0);
        java.lang.String str18 = weightHelper0.getCategory((double) 100.0f, 0.5200000000000001d);
        java.lang.String str21 = weightHelper0.getCategory((double) (short) 10, 1.5006250000000012E-15d);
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
    public void test0527() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0527");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory(320000.0d, (double) (short) 0);
        java.lang.String str12 = weightHelper0.getCategory((double) 1, (double) '4');
        double double15 = weightHelper0.calculateBMI((double) 100.0f, (double) 1L);
        double double18 = weightHelper0.calculateBMI(2.052384862662371E-6d, 10.0d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 1.0d + "'", double15 == 1.0d);
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 2.3740091815923476E16d + "'", double18 == 2.3740091815923476E16d);
    }

    @Test
    public void test0528() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0528");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        java.lang.String str6 = weightHelper0.getBMICategory((double) 10L, (double) 100.0f);
        double double9 = weightHelper0.calculateBMI(0.9700000000000003d, 976.5625d);
        java.lang.String str12 = weightHelper0.getCategory(1.8705669248050792E15d, 1.2243145300407937E25d);
        java.lang.Class<?> wildcardClass13 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Obese" + "'", str6, "Obese");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 1.0379025401211599E7d + "'", double9 == 1.0379025401211599E7d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test0529() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0529");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        java.lang.String str6 = weightHelper0.getBMICategory(9536.743164062493d, 1.0E-4d);
        java.lang.Class<?> wildcardClass7 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test0530() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0530");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory((double) '4', (double) (short) 0);
        java.lang.String str9 = weightHelper0.getCategory((double) 100L, (double) 10);
        java.lang.String str12 = weightHelper0.getCategory((double) 10L, 0.0d);
        java.lang.String str15 = weightHelper0.getCategory((double) (short) 1, (double) (byte) 0);
        java.lang.String str18 = weightHelper0.getBMICategory(0.003200000000000001d, (double) 10);
        double double21 = weightHelper0.calculateBMI(0.0015278483419965225d, 1870566.9248050777d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 8.01332499036465E15d + "'", double21 == 8.01332499036465E15d);
    }

    @Test
    public void test0531() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0531");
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
        java.lang.String str30 = weightHelper0.getBMICategory(81632.65306122448d, 3.8049818981501697E-13d);
        double double33 = weightHelper0.calculateBMI((double) (short) 10, 3199.9999999999995d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertTrue("'" + double27 + "' != '" + 5.9016959171314085E-86d + "'", double27 == 5.9016959171314085E-86d);
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "Underweight" + "'", str30, "Underweight");
        org.junit.Assert.assertTrue("'" + double33 + "' != '" + 319999.9999999999d + "'", double33 == 319999.9999999999d);
    }

    @Test
    public void test0532() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0532");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        double double9 = weightHelper0.calculateBMI((double) '4', (double) 100);
        java.lang.String str12 = weightHelper0.getBMICategory(100000.0d, (double) 0L);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 1, (double) 10);
        java.lang.String str18 = weightHelper0.getBMICategory(1500.624999999999d, 0.0d);
        java.lang.String str21 = weightHelper0.getCategory(1.5237821702778677E-40d, 9.999999999999994E7d);
        double double24 = weightHelper0.calculateBMI(1367.686705647561d, 5.1784254523558475E26d);
        // The following exception was thrown during execution in test generation
        try {
            double double27 = weightHelper0.calculateBMI(0.0d, 100000.0d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 369.82248520710056d + "'", double9 == 369.82248520710056d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 2.7683721890332596E24d + "'", double24 == 2.7683721890332596E24d);
    }

    @Test
    public void test0533() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0533");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory((double) (byte) 100, (double) 'a');
        java.lang.String str15 = weightHelper0.getCategory(8.163265306122451d, (double) (byte) 1);
        java.lang.String str18 = weightHelper0.getCategory((double) 10, 4.299663290009387E-46d);
        java.lang.String str21 = weightHelper0.getBMICategory(1.8039341487194443E-38d, 1.8048281821935056E14d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
    }

    @Test
    public void test0534() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0534");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 100L, (double) 0);
        java.lang.String str18 = weightHelper0.getCategory((double) (byte) 100, 0.0d);
        java.lang.String str21 = weightHelper0.getBMICategory(0.005345972853145603d, 8.163265306122451d);
        java.lang.String str24 = weightHelper0.getCategory((double) (byte) 100, 3.6982248520710025E14d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
    }

    @Test
    public void test0535() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0535");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(10.0d, (double) (byte) 100);
        double double15 = weightHelper0.calculateBMI(0.07311616000000003d, (double) (byte) 0);
        double double18 = weightHelper0.calculateBMI((double) (byte) 1, 816.326530612245d);
        double double21 = weightHelper0.calculateBMI(2.5583495150799443E23d, 7.311616000000001E-6d);
        double double24 = weightHelper0.calculateBMI(2.868457631968686E-84d, 100.0d);
        java.lang.String str27 = weightHelper0.getCategory(4.288700076094618E-7d, 100000.0d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.0d + "'", double15 == 0.0d);
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 8163265.30612245d + "'", double18 == 8163265.30612245d);
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 1.117104038291527E-48d + "'", double21 == 1.117104038291527E-48d);
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 1.2153549126237057E173d + "'", double24 == 1.2153549126237057E173d);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Obese" + "'", str27, "Obese");
    }

    @Test
    public void test0536() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0536");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        double double15 = weightHelper0.calculateBMI((double) '#', (double) (byte) 100);
        java.lang.String str18 = weightHelper0.getCategory((double) 1, (double) 100L);
        java.lang.String str21 = weightHelper0.getBMICategory(0.003200000000000001d, 1.0E12d);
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
    public void test0537() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0537");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        double double9 = weightHelper0.calculateBMI((double) '4', 0.7311616000000002d);
        java.lang.String str12 = weightHelper0.getBMICategory(1.0E12d, 1.0E-4d);
        java.lang.String str15 = weightHelper0.getCategory(369822.4852071004d, (double) 'a');
        java.lang.String str18 = weightHelper0.getCategory(100.0d, 1.5006249999999997E-9d);
        java.lang.String str21 = weightHelper0.getCategory(7.490071650708798E-91d, (double) (short) 10);
        java.lang.String str24 = weightHelper0.getBMICategory(1.178894265244995E171d, 0.07311616000000003d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 2.7040000000000006d + "'", double9 == 2.7040000000000006d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Underweight" + "'", str24, "Underweight");
    }

    @Test
    public void test0538() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0538");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        double double12 = weightHelper0.calculateBMI((double) 10L, (double) (short) 10);
        java.lang.String str15 = weightHelper0.getBMICategory(9999.999999999998d, 0.0d);
        double double18 = weightHelper0.calculateBMI(350000.0d, 2.7040000000000006d);
        double double21 = weightHelper0.calculateBMI(187.05669248050785d, 0.005345972853145603d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str24 = weightHelper0.getBMICategory(0.0d, 8.163265306122451d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 999.9999999999998d + "'", double12 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 2.2073469387755106E-7d + "'", double18 == 2.2073469387755106E-7d);
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.0015278483419965225d + "'", double21 == 0.0015278483419965225d);
    }

    @Test
    public void test0539() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0539");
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
            java.lang.String str27 = weightHelper0.getCategory((double) (short) -1, 0.1048576d);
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
    public void test0540() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0540");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        double double12 = weightHelper0.calculateBMI(100.0d, (double) 1L);
        double double15 = weightHelper0.calculateBMI(0.5200000000000001d, (double) (short) 10);
        java.lang.String str18 = weightHelper0.getBMICategory(0.7311616000000002d, 816.326530612245d);
        java.lang.String str21 = weightHelper0.getBMICategory(52.0d, 100000.0d);
        java.lang.String str24 = weightHelper0.getCategory((double) 1L, (double) (short) 1);
        java.lang.String str27 = weightHelper0.getCategory((double) '4', (double) 10.0f);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.0d + "'", double12 == 1.0d);
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 369822.4852071004d + "'", double15 == 369822.4852071004d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Obese" + "'", str27, "Obese");
    }

    @Test
    public void test0541() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0541");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        java.lang.String str6 = weightHelper0.getBMICategory(0.1048576d, 0.0d);
        java.lang.Class<?> wildcardClass7 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test0542() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0542");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        double double12 = weightHelper0.calculateBMI((double) 10L, (double) (short) 10);
        java.lang.String str15 = weightHelper0.getBMICategory(9999.999999999998d, 0.0d);
        double double18 = weightHelper0.calculateBMI(350000.0d, 2.7040000000000006d);
        double double21 = weightHelper0.calculateBMI(187.05669248050785d, 0.005345972853145603d);
        java.lang.Class<?> wildcardClass22 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 999.9999999999998d + "'", double12 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 2.2073469387755106E-7d + "'", double18 == 2.2073469387755106E-7d);
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.0015278483419965225d + "'", double21 == 0.0015278483419965225d);
        org.junit.Assert.assertNotNull(wildcardClass22);
    }

    @Test
    public void test0543() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0543");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        java.lang.String str6 = weightHelper0.getBMICategory(1.0d, (double) (short) 10);
        java.lang.String str9 = weightHelper0.getCategory(0.07311616000000003d, (double) ' ');
        java.lang.String str12 = weightHelper0.getBMICategory(187.05669248050785d, 2.2073469387755106E-7d);
        java.lang.Class<?> wildcardClass13 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Obese" + "'", str6, "Obese");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test0544() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0544");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        double double9 = weightHelper0.calculateBMI((double) '4', 0.7311616000000002d);
        java.lang.String str12 = weightHelper0.getBMICategory(1.0E12d, 1.0E-4d);
        java.lang.String str15 = weightHelper0.getBMICategory(10.0d, 3.246900796749102E20d);
        java.lang.String str18 = weightHelper0.getCategory((double) 100.0f, 791.8367346938777d);
        java.lang.Class<?> wildcardClass19 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 2.7040000000000006d + "'", double9 == 2.7040000000000006d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass19);
    }

    @Test
    public void test0545() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0545");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(10.0d, (double) (byte) 100);
        double double15 = weightHelper0.calculateBMI(0.07311616000000003d, (double) (byte) 0);
        java.lang.String str18 = weightHelper0.getBMICategory(1870566.9248050784d, 3.908770064862504E10d);
        java.lang.Class<?> wildcardClass19 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.0d + "'", double15 == 0.0d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass19);
    }

    @Test
    public void test0546() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0546");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getCategory((double) ' ', (double) 100);
        java.lang.String str18 = weightHelper0.getCategory(1.5006249999999997E-9d, 999.9999999999998d);
        java.lang.Class<?> wildcardClass19 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass19);
    }

    @Test
    public void test0547() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0547");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        java.lang.String str6 = weightHelper0.getCategory((double) '#', (double) 1L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 10.0f, (double) 10.0f);
        double double12 = weightHelper0.calculateBMI(18705.66924805078d, (double) 'a');
        java.lang.String str15 = weightHelper0.getBMICategory((double) 1.0f, 791.8367346938777d);
        java.lang.String str18 = weightHelper0.getBMICategory(1.1397726448827905E49d, 9999999.999999998d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 0.0027722042974172643d + "'", double12 == 0.0027722042974172643d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
    }

    @Test
    public void test0548() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0548");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(10.0d, (double) (byte) 100);
        double double15 = weightHelper0.calculateBMI(0.07311616000000003d, (double) (byte) 0);
        java.lang.String str18 = weightHelper0.getBMICategory(0.10000000000000003d, 5.1784254523558475E22d);
        // The following exception was thrown during execution in test generation
        try {
            double double21 = weightHelper0.calculateBMI((double) (-1.0f), 55485.98803698586d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.0d + "'", double15 == 0.0d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
    }

    @Test
    public void test0549() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0549");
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
        java.lang.String str30 = weightHelper0.getCategory(999999.9999999997d, 5.540693623171629E-11d);
        java.lang.String str33 = weightHelper0.getBMICategory(3.6982248520710025E14d, 369.82248520710056d);
        java.lang.String str36 = weightHelper0.getBMICategory(2.2073469387755106E-7d, 9.999999999999992E13d);
        // The following exception was thrown during execution in test generation
        try {
            double double39 = weightHelper0.calculateBMI((double) (byte) -1, 3.1999999999999993E7d);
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
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 3.4990206201747274E8d + "'", double24 == 3.4990206201747274E8d);
        org.junit.Assert.assertTrue("'" + double27 + "' != '" + 1.8029247261338664E-20d + "'", double27 == 1.8029247261338664E-20d);
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "Underweight" + "'", str30, "Underweight");
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "Underweight" + "'", str33, "Underweight");
        org.junit.Assert.assertEquals("'" + str36 + "' != '" + "Obese" + "'", str36, "Obese");
    }

    @Test
    public void test0550() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0550");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory((double) '4', (double) (short) 0);
        double double9 = weightHelper0.calculateBMI((double) 1.0f, (double) '#');
        java.lang.String str12 = weightHelper0.getBMICategory((double) 100, (double) 100.0f);
        java.lang.String str15 = weightHelper0.getBMICategory(52.0d, 976.5625d);
        double double18 = weightHelper0.calculateBMI((double) 1.0f, 187.05669248050785d);
        double double21 = weightHelper0.calculateBMI(1.2243145300407938E21d, 0.0d);
        double double24 = weightHelper0.calculateBMI(1.3066375964685249E44d, 3.908770064862504E10d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 350000.0d + "'", double9 == 350000.0d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 1870566.9248050784d + "'", double18 == 1870566.9248050784d);
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.0d + "'", double21 == 0.0d);
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 2.2894429358597828E-74d + "'", double24 == 2.2894429358597828E-74d);
    }

    @Test
    public void test0551() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0551");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        double double9 = weightHelper0.calculateBMI((double) '4', (double) 100);
        java.lang.String str12 = weightHelper0.getBMICategory((double) 10L, 1500.624999999999d);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 10, 1.0E12d);
        java.lang.Class<?> wildcardClass16 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 369.82248520710056d + "'", double9 == 369.82248520710056d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass16);
    }

    @Test
    public void test0552() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0552");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        double double9 = weightHelper0.calculateBMI(1.0000000000000003E-4d, 1.8029247261338664E-20d);
        double double12 = weightHelper0.calculateBMI(7.311616000000001E-6d, 1.0741743412930342d);
        java.lang.Class<?> wildcardClass13 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 1.802924726133865E-8d + "'", double9 == 1.802924726133865E-8d);
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 2.0093149942970325E14d + "'", double12 == 2.0093149942970325E14d);
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test0553() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0553");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(369.82248520710056d, (double) (short) 0);
        java.lang.String str6 = weightHelper0.getBMICategory(2.7683721890332596E24d, 1.802924726133865E-8d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 0.0d + "'", double3 == 0.0d);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
    }

    @Test
    public void test0554() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0554");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory((double) '4', (double) (short) 0);
        double double9 = weightHelper0.calculateBMI((double) 1.0f, (double) '#');
        java.lang.String str12 = weightHelper0.getBMICategory((double) 100, (double) 100.0f);
        java.lang.String str15 = weightHelper0.getBMICategory(52.0d, 976.5625d);
        java.lang.String str18 = weightHelper0.getCategory(0.5200000000000001d, 0.7311616000000002d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str21 = weightHelper0.getBMICategory(1500.624999999999d, (-1.0d));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 350000.0d + "'", double9 == 350000.0d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
    }

    @Test
    public void test0555() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0555");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        java.lang.String str6 = weightHelper0.getBMICategory(1.0d, (double) (short) 10);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str9 = weightHelper0.getBMICategory(0.0d, 1870566.9248050784d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Obese" + "'", str6, "Obese");
    }

    @Test
    public void test0556() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0556");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory((double) '4', (double) (short) 0);
        double double9 = weightHelper0.calculateBMI((double) 1.0f, (double) '#');
        double double12 = weightHelper0.calculateBMI((double) '#', 0.9700000000000003d);
        double double15 = weightHelper0.calculateBMI(369.82248520710056d, 8.163265306122451d);
        double double18 = weightHelper0.calculateBMI((double) 10L, 8.163265306122455E-16d);
        java.lang.Class<?> wildcardClass19 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 350000.0d + "'", double9 == 350000.0d);
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 7.918367346938779d + "'", double12 == 7.918367346938779d);
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.5968666122448982d + "'", double15 == 0.5968666122448982d);
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 8.163265306122454E-14d + "'", double18 == 8.163265306122454E-14d);
        org.junit.Assert.assertNotNull(wildcardClass19);
    }

    @Test
    public void test0557() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0557");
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
        java.lang.Class<?> wildcardClass28 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 976.5625d + "'", double15 == 976.5625d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Underweight" + "'", str24, "Underweight");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Obese" + "'", str27, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass28);
    }

    @Test
    public void test0558() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0558");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory((double) ' ', (double) 10);
        java.lang.String str6 = weightHelper0.getCategory((double) 1.0f, (double) 100L);
        java.lang.Class<?> wildcardClass7 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Obese" + "'", str6, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test0559() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0559");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getCategory((double) 1, (double) '4');
        java.lang.String str12 = weightHelper0.getCategory((double) (byte) 100, 0.07311616000000003d);
        double double15 = weightHelper0.calculateBMI((double) ' ', (double) 100L);
        java.lang.String str18 = weightHelper0.getBMICategory(52.0d, (double) 100L);
        // The following exception was thrown during execution in test generation
        try {
            double double21 = weightHelper0.calculateBMI((double) 0.0f, 9.765625E-6d);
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
    public void test0560() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0560");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory((double) '4', (double) (short) 0);
        double double9 = weightHelper0.calculateBMI((double) 1.0f, (double) '#');
        java.lang.String str12 = weightHelper0.getBMICategory((double) 100, (double) 100.0f);
        java.lang.String str15 = weightHelper0.getBMICategory(52.0d, 976.5625d);
        double double18 = weightHelper0.calculateBMI((double) 1.0f, 187.05669248050785d);
        double double21 = weightHelper0.calculateBMI(1.2243145300407938E21d, 0.0d);
        java.lang.String str24 = weightHelper0.getBMICategory(7.311616000000001E-6d, 0.0d);
        double double27 = weightHelper0.calculateBMI(5.1784254523558475E26d, 909494.7017729285d);
        java.lang.String str30 = weightHelper0.getCategory(106281.22010840676d, 369822.4852071004d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 350000.0d + "'", double9 == 350000.0d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 1870566.9248050784d + "'", double18 == 1870566.9248050784d);
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.0d + "'", double21 == 0.0d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Underweight" + "'", str24, "Underweight");
        org.junit.Assert.assertTrue("'" + double27 + "' != '" + 3.391600700013331E-44d + "'", double27 == 3.391600700013331E-44d);
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "Underweight" + "'", str30, "Underweight");
    }

    @Test
    public void test0561() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0561");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory((double) ' ', (double) 10);
        java.lang.String str6 = weightHelper0.getCategory(1.2243145300407937E25d, 9536.743164062493d);
        java.lang.String str9 = weightHelper0.getBMICategory(1.802924726133865E-8d, 3.4734145481057967E164d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
    }

    @Test
    public void test0562() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0562");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(10.0d, (double) (byte) 100);
        java.lang.String str15 = weightHelper0.getCategory(999999.9999999997d, 2.7040000000000006d);
        double double18 = weightHelper0.calculateBMI(106281.22010840676d, 6.307326953817051E15d);
        java.lang.Class<?> wildcardClass19 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 5.583831202533444E9d + "'", double18 == 5.583831202533444E9d);
        org.junit.Assert.assertNotNull(wildcardClass19);
    }

    @Test
    public void test0563() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0563");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        java.lang.String str9 = weightHelper0.getCategory((double) (byte) 1, (double) 0L);
        java.lang.String str12 = weightHelper0.getBMICategory(1870566.9248050784d, (double) 0.0f);
        java.lang.String str15 = weightHelper0.getBMICategory(369.82248520710056d, 27040.000000000004d);
        java.lang.String str18 = weightHelper0.getCategory(3.908770064862504E10d, 152699.34080041456d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
    }

    @Test
    public void test0564() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0564");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory(999.9999999999998d, (double) (short) 100);
        java.lang.String str12 = weightHelper0.getCategory((double) (byte) 10, 1.0d);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 10, 0.07311616000000003d);
        java.lang.String str18 = weightHelper0.getBMICategory(1.870566924805078E8d, (double) (byte) 1);
        java.lang.Class<?> wildcardClass19 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass19);
    }

    @Test
    public void test0565() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0565");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        java.lang.String str6 = weightHelper0.getCategory((double) '#', (double) 1L);
        java.lang.String str9 = weightHelper0.getCategory(5.537949004255821E-63d, 0.006000022680560083d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
    }

    @Test
    public void test0566() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0566");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        double double15 = weightHelper0.calculateBMI((double) '#', (double) (byte) 100);
        java.lang.String str18 = weightHelper0.getCategory((double) (byte) 1, 0.7311616000000002d);
        java.lang.String str21 = weightHelper0.getCategory((double) 10, (double) 10.0f);
        java.lang.String str24 = weightHelper0.getCategory(9.999999999999994E7d, 350000.0d);
        java.lang.Class<?> wildcardClass25 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 816.326530612245d + "'", double15 == 816.326530612245d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Underweight" + "'", str24, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass25);
    }

    @Test
    public void test0567() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0567");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory((double) ' ', (double) 10);
        java.lang.String str6 = weightHelper0.getCategory(1.2243145300407937E25d, 9536.743164062493d);
        double double9 = weightHelper0.calculateBMI(8.163265306122451d, 0.0d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str12 = weightHelper0.getBMICategory(0.0d, 5.537949004255821E-63d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 0.0d + "'", double9 == 0.0d);
    }

    @Test
    public void test0568() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0568");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory(999.9999999999998d, (double) (short) 100);
        java.lang.String str12 = weightHelper0.getBMICategory(4.49702797099099E-9d, (double) (short) 1);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str15 = weightHelper0.getBMICategory(0.0d, 5.543439602326208E40d);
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
    public void test0569() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0569");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getCategory((double) 1, (double) '4');
        java.lang.String str12 = weightHelper0.getCategory((double) (byte) 100, 0.07311616000000003d);
        java.lang.String str15 = weightHelper0.getBMICategory(1.0d, (double) 'a');
        java.lang.String str18 = weightHelper0.getCategory(3.4990206201747274E8d, 1870566.9248050777d);
        double double21 = weightHelper0.calculateBMI((double) '4', 9.999999999999992E13d);
        java.lang.String str24 = weightHelper0.getBMICategory(909494.7017729285d, 8.01332499036465E15d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 3.6982248520710025E14d + "'", double21 == 3.6982248520710025E14d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
    }

    @Test
    public void test0570() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0570");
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
        double double30 = weightHelper0.calculateBMI(7.311616000000002d, (double) 0);
        java.lang.String str33 = weightHelper0.getBMICategory(1.0379025401211599E7d, 1870566.9248050782d);
        java.lang.Class<?> wildcardClass34 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.0d + "'", double15 == 0.0d);
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 8163265.30612245d + "'", double18 == 8163265.30612245d);
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.003200000000000001d + "'", double21 == 0.003200000000000001d);
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 3.4990206201747274E8d + "'", double24 == 3.4990206201747274E8d);
        org.junit.Assert.assertTrue("'" + double27 + "' != '" + 1.8029247261338664E-20d + "'", double27 == 1.8029247261338664E-20d);
        org.junit.Assert.assertTrue("'" + double30 + "' != '" + 0.0d + "'", double30 == 0.0d);
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "Underweight" + "'", str33, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass34);
    }

    @Test
    public void test0571() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0571");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory((double) '4', (double) (short) 0);
        java.lang.String str9 = weightHelper0.getCategory((double) 100L, (double) 10);
        double double12 = weightHelper0.calculateBMI(0.7311616000000002d, 1.870566924805078E8d);
        double double15 = weightHelper0.calculateBMI((double) '#', 187.05669248050785d);
        java.lang.String str18 = weightHelper0.getCategory(8666.633905981493d, 2.052384862662374E-5d);
        double double21 = weightHelper0.calculateBMI(1.178894265244995E171d, 9.999999999999994E7d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 3.4990206201747266E12d + "'", double12 == 3.4990206201747266E12d);
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 1526.993408004146d + "'", double15 == 1526.993408004146d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.0d + "'", double21 == 0.0d);
    }

    @Test
    public void test0572() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0572");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 1.0f, 0.0d);
        java.lang.String str18 = weightHelper0.getCategory(999.9999999999998d, (double) 0);
        double double21 = weightHelper0.calculateBMI(369.82248520710056d, 10.0d);
        java.lang.String str24 = weightHelper0.getBMICategory((double) 10L, 369.82248520710056d);
        double double27 = weightHelper0.calculateBMI(8.167835760036932E-22d, 3.6982248520710025E-6d);
        double double30 = weightHelper0.calculateBMI(152699.34080041456d, (double) '4');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.7311616000000002d + "'", double21 == 0.7311616000000002d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertTrue("'" + double27 + "' != '" + 5.543439602326208E40d + "'", double27 == 5.543439602326208E40d);
        org.junit.Assert.assertTrue("'" + double30 + "' != '" + 2.2301240395692026E-5d + "'", double30 == 2.2301240395692026E-5d);
    }

    @Test
    public void test0573() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0573");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        java.lang.String str6 = weightHelper0.getBMICategory(1.0d, (double) (short) 10);
        java.lang.String str9 = weightHelper0.getBMICategory(2.7040000000000006d, 0.0d);
        java.lang.String str12 = weightHelper0.getBMICategory(81632.65306122448d, (double) 'a');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Obese" + "'", str6, "Obese");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
    }

    @Test
    public void test0574() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0574");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getCategory((double) 1, (double) '4');
        java.lang.String str12 = weightHelper0.getCategory((double) (byte) 100, 0.07311616000000003d);
        java.lang.String str15 = weightHelper0.getBMICategory(1.0d, (double) 'a');
        java.lang.String str18 = weightHelper0.getBMICategory(0.5200000000000001d, (double) (short) 100);
        java.lang.Class<?> wildcardClass19 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass19);
    }

    @Test
    public void test0575() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0575");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory((double) '4', (double) (short) 0);
        double double9 = weightHelper0.calculateBMI((double) 1.0f, (double) '#');
        java.lang.String str12 = weightHelper0.getBMICategory((double) 100, (double) 100.0f);
        java.lang.String str15 = weightHelper0.getBMICategory(3698.2248520710045d, 7.311616000000002d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 350000.0d + "'", double9 == 350000.0d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
    }

    @Test
    public void test0576() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0576");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory(999.9999999999998d, (double) (short) 100);
        java.lang.String str12 = weightHelper0.getCategory((double) (byte) 10, 1.0d);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 10, 0.07311616000000003d);
        double double18 = weightHelper0.calculateBMI((double) 10L, (double) 10.0f);
        java.lang.String str21 = weightHelper0.getCategory(4.801999999999999E-9d, 0.0027722042974172643d);
        java.lang.Class<?> wildcardClass22 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 999.9999999999998d + "'", double18 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass22);
    }

    @Test
    public void test0577() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0577");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        double double12 = weightHelper0.calculateBMI((double) 100, (double) '4');
        java.lang.String str15 = weightHelper0.getCategory(9.765625E-6d, 0.003200000000000001d);
        double double18 = weightHelper0.calculateBMI(3.698224852071007E-4d, 3.4990206201747266E12d);
        java.lang.String str21 = weightHelper0.getCategory(4.2656728951799765E-46d, 8.163265306122447E8d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 52.0d + "'", double12 == 52.0d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 2.5583495150799443E23d + "'", double18 == 2.5583495150799443E23d);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
    }

    @Test
    public void test0578() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0578");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI(1870566.9248050784d, 1.0d);
        double double9 = weightHelper0.calculateBMI((double) 100.0f, 350000.0d);
        java.lang.String str12 = weightHelper0.getCategory(0.09765625d, 3.6982248520710025E-6d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 2.857942574656973E-9d + "'", double6 == 2.857942574656973E-9d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 350000.0d + "'", double9 == 350000.0d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
    }

    @Test
    public void test0579() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0579");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        java.lang.String str9 = weightHelper0.getCategory((double) (byte) 1, (double) 0L);
        java.lang.String str12 = weightHelper0.getCategory((double) 1.0f, 1870566.9248050782d);
        java.lang.String str15 = weightHelper0.getBMICategory(0.7311616000000002d, 7.588744818790516E7d);
        double double18 = weightHelper0.calculateBMI(1.0741743412930342d, (double) (short) 1);
        java.lang.String str21 = weightHelper0.getBMICategory((double) (byte) 10, 7.588744818790516E7d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 8666.633905981493d + "'", double18 == 8666.633905981493d);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
    }

    @Test
    public void test0580() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0580");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        java.lang.String str9 = weightHelper0.getCategory((double) 100, 0.0d);
        double double12 = weightHelper0.calculateBMI(100000.0d, (double) 100);
        java.lang.String str15 = weightHelper0.getBMICategory(3.4990206201747274E8d, (double) 100.0f);
        java.lang.String str18 = weightHelper0.getCategory(1.2243145300407937E25d, 1.8039341487194443E-38d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.0E-4d + "'", double12 == 1.0E-4d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
    }

    @Test
    public void test0581() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0581");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        double double12 = weightHelper0.calculateBMI(100.0d, (double) 1L);
        double double15 = weightHelper0.calculateBMI(0.5200000000000001d, (double) (short) 10);
        java.lang.String str18 = weightHelper0.getBMICategory(0.7311616000000002d, 816.326530612245d);
        java.lang.String str21 = weightHelper0.getBMICategory(52.0d, 100000.0d);
        java.lang.String str24 = weightHelper0.getCategory((double) 1L, (double) (short) 1);
        java.lang.String str27 = weightHelper0.getCategory(1.0379025401211599E7d, 1500.624999999999d);
        java.lang.String str30 = weightHelper0.getCategory(1.2243145300407938E21d, 0.0d);
        java.lang.Class<?> wildcardClass31 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.0d + "'", double12 == 1.0d);
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 369822.4852071004d + "'", double15 == 369822.4852071004d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Underweight" + "'", str27, "Underweight");
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "Underweight" + "'", str30, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass31);
    }

    @Test
    public void test0582() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0582");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 1.0f, 0.0d);
        java.lang.String str18 = weightHelper0.getCategory((double) 100, (double) 10);
        java.lang.String str21 = weightHelper0.getBMICategory(2.5583495150799464E7d, 1.0379025401211599E7d);
        java.lang.String str24 = weightHelper0.getBMICategory((double) (short) 100, (double) 0L);
        java.lang.String str27 = weightHelper0.getBMICategory(39725.382444268995d, 0.005058012964672932d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Underweight" + "'", str24, "Underweight");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Underweight" + "'", str27, "Underweight");
    }

    @Test
    public void test0583() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0583");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory((double) '4', (double) (short) 0);
        double double9 = weightHelper0.calculateBMI((double) 1.0f, (double) '#');
        double double12 = weightHelper0.calculateBMI((double) '#', 0.9700000000000003d);
        double double15 = weightHelper0.calculateBMI(369.82248520710056d, 8.163265306122451d);
        java.lang.String str18 = weightHelper0.getBMICategory(8163265.30612245d, 2.857942574656973E-9d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str21 = weightHelper0.getCategory(3.246900796749102E20d, (double) (-1L));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 350000.0d + "'", double9 == 350000.0d);
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 7.918367346938779d + "'", double12 == 7.918367346938779d);
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.5968666122448982d + "'", double15 == 0.5968666122448982d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
    }

    @Test
    public void test0584() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0584");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(10.0d, (double) (byte) 100);
        java.lang.String str15 = weightHelper0.getCategory((double) 'a', (double) (short) 100);
        double double18 = weightHelper0.calculateBMI(1.5006249999999997E-9d, 0.07311616000000003d);
        double double21 = weightHelper0.calculateBMI(1367.686705647561d, 1367.686705647561d);
        java.lang.String str24 = weightHelper0.getCategory(4.288700076094618E-7d, 350000.0d);
        java.lang.String str27 = weightHelper0.getBMICategory(1.8029247261338664E-20d, (double) 1L);
        java.lang.Class<?> wildcardClass28 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 3.246900796749102E20d + "'", double18 == 3.246900796749102E20d);
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 7.311616000000002d + "'", double21 == 7.311616000000002d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Obese" + "'", str27, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass28);
    }

    @Test
    public void test0585() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0585");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory(999.9999999999998d, (double) (short) 100);
        double double12 = weightHelper0.calculateBMI(369.82248520710056d, 0.0d);
        java.lang.String str15 = weightHelper0.getCategory(1.0380989243844746E15d, 4.801999999999999E-9d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str18 = weightHelper0.getBMICategory(0.0d, 7.588744818790516E7d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 0.0d + "'", double12 == 0.0d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
    }

    @Test
    public void test0586() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0586");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 1, (double) 10);
        double double15 = weightHelper0.calculateBMI(27040.000000000004d, 369.82248520710056d);
        double double18 = weightHelper0.calculateBMI(8.163265306122447E8d, 0.10000000000000003d);
        java.lang.String str21 = weightHelper0.getCategory(0.010000000000000004d, 3698.2248520710045d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.005058012964672932d + "'", double15 == 0.005058012964672932d);
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 1.5006250000000012E-15d + "'", double18 == 1.5006250000000012E-15d);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
    }

    @Test
    public void test0587() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0587");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory((double) (byte) 100, (double) 'a');
        java.lang.String str15 = weightHelper0.getCategory(8.163265306122451d, (double) (byte) 1);
        java.lang.String str18 = weightHelper0.getCategory((double) 10, 4.299663290009387E-46d);
        double double21 = weightHelper0.calculateBMI(2.7040000000000006d, 1.5006249999999997E-9d);
        java.lang.String str24 = weightHelper0.getCategory(8163265.30612245d, 9.765625E-6d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 2.052384862662371E-6d + "'", double21 == 2.052384862662371E-6d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Underweight" + "'", str24, "Underweight");
    }

    @Test
    public void test0588() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0588");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getCategory((double) 1, (double) '4');
        java.lang.String str12 = weightHelper0.getCategory((double) (byte) 100, 0.07311616000000003d);
        double double15 = weightHelper0.calculateBMI((double) ' ', (double) 100L);
        java.lang.String str18 = weightHelper0.getCategory(100000.0d, 100.0d);
        // The following exception was thrown during execution in test generation
        try {
            double double21 = weightHelper0.calculateBMI((double) (short) 0, 7.918367346938779d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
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
    public void test0589() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0589");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        double double6 = weightHelper0.calculateBMI(999.9999999999998d, (double) '4');
        java.lang.String str9 = weightHelper0.getCategory((double) 1, (double) 0);
        java.lang.String str12 = weightHelper0.getBMICategory(152699.34080041456d, (double) (byte) 0);
        java.lang.String str15 = weightHelper0.getBMICategory(3.246900796749102E20d, 1.0380989243844746E15d);
        java.lang.String str18 = weightHelper0.getCategory(3.4990206201747266E12d, 0.5200000000000001d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str21 = weightHelper0.getBMICategory(1.3012164204918623E9d, (double) (short) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.5200000000000001d + "'", double6 == 0.5200000000000001d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
    }

    @Test
    public void test0590() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0590");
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
        java.lang.String str33 = weightHelper0.getCategory(3199.9999999999995d, 3.499020620174729d);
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
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "Underweight" + "'", str33, "Underweight");
    }

    @Test
    public void test0591() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0591");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(10.0d, (double) (byte) 100);
        double double15 = weightHelper0.calculateBMI(0.07311616000000003d, (double) (byte) 0);
        double double18 = weightHelper0.calculateBMI((double) (byte) 1, 816.326530612245d);
        double double21 = weightHelper0.calculateBMI(9999.999999999998d, (double) ' ');
        java.lang.Class<?> wildcardClass22 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.0d + "'", double15 == 0.0d);
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 8163265.30612245d + "'", double18 == 8163265.30612245d);
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.003200000000000001d + "'", double21 == 0.003200000000000001d);
        org.junit.Assert.assertNotNull(wildcardClass22);
    }

    @Test
    public void test0592() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0592");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory((double) (byte) 100, (double) 'a');
        java.lang.String str15 = weightHelper0.getCategory(8.163265306122451d, (double) (byte) 1);
        java.lang.String str18 = weightHelper0.getCategory(4.288700076094618E-7d, 0.6343571179135915d);
        java.lang.Class<?> wildcardClass19 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass19);
    }

    @Test
    public void test0593() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0593");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory((double) ' ', (double) 10);
        java.lang.String str6 = weightHelper0.getCategory((double) 1.0f, (double) 100L);
        java.lang.String str9 = weightHelper0.getBMICategory(1.8029247261338664E-20d, 1.8019158683881721E-6d);
        double double12 = weightHelper0.calculateBMI(3.6982248520710055d, 7.311616000000001E-6d);
        java.lang.Class<?> wildcardClass13 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Obese" + "'", str6, "Obese");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 0.005345972853145603d + "'", double12 == 0.005345972853145603d);
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test0594() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0594");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getBMICategory(10.0d, (double) 100.0f);
        java.lang.String str15 = weightHelper0.getCategory(8.167835760036932E-22d, 0.0d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
    }

    @Test
    public void test0595() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0595");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        java.lang.String str9 = weightHelper0.getCategory((double) (byte) 1, (double) 0L);
        java.lang.String str12 = weightHelper0.getBMICategory(1870566.9248050784d, (double) 0.0f);
        java.lang.String str15 = weightHelper0.getBMICategory(369.82248520710056d, 27040.000000000004d);
        java.lang.String str18 = weightHelper0.getBMICategory(3.6982248520710025E-6d, 0.10000000000000003d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
    }

    @Test
    public void test0596() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0596");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        double double12 = weightHelper0.calculateBMI((double) 10, 100.0d);
        double double15 = weightHelper0.calculateBMI((double) 'a', 791.8367346938777d);
        java.lang.Class<?> wildcardClass16 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 9999.999999999998d + "'", double12 == 9999.999999999998d);
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 841.5737428992218d + "'", double15 == 841.5737428992218d);
        org.junit.Assert.assertNotNull(wildcardClass16);
    }

    @Test
    public void test0597() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0597");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        double double12 = weightHelper0.calculateBMI(100.0d, (double) 1L);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 'a', 0.0d);
        java.lang.String str18 = weightHelper0.getCategory(4.7611907861170415E103d, 17.60668677865101d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.0d + "'", double12 == 1.0d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
    }

    @Test
    public void test0598() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0598");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        java.lang.String str6 = weightHelper0.getBMICategory(9536.743164062493d, 1.0E-4d);
        java.lang.String str9 = weightHelper0.getBMICategory(4.288700076094618E-7d, 1.8029247261338664E-20d);
        java.lang.String str12 = weightHelper0.getCategory(81632.65306122448d, 36982.248520710054d);
        java.lang.String str15 = weightHelper0.getCategory(8.071671046635121E-82d, 5.345972853145602E-7d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
    }

    @Test
    public void test0599() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0599");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 1.0f, 0.0d);
        java.lang.String str18 = weightHelper0.getCategory(999.9999999999998d, (double) 0);
        double double21 = weightHelper0.calculateBMI(369.82248520710056d, 10.0d);
        java.lang.String str24 = weightHelper0.getCategory(1.0E-4d, 0.1048576d);
        java.lang.String str27 = weightHelper0.getCategory(18705.66924805078d, 2.5583495150799464E7d);
        double double30 = weightHelper0.calculateBMI(4.7611907861170415E103d, 28070.194915356184d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.7311616000000002d + "'", double21 == 0.7311616000000002d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Obese" + "'", str27, "Obese");
        org.junit.Assert.assertTrue("'" + double30 + "' != '" + 1.2382668868122613E-199d + "'", double30 == 1.2382668868122613E-199d);
    }

    @Test
    public void test0600() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0600");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        java.lang.String str6 = weightHelper0.getCategory((double) '4', (double) (short) 0);
        double double9 = weightHelper0.calculateBMI((double) '4', 1.0d);
        java.lang.String str12 = weightHelper0.getCategory(100000.0d, 18705.66924805078d);
        double double15 = weightHelper0.calculateBMI(0.005345972853145603d, 7.918367346938779d);
        java.lang.String str18 = weightHelper0.getBMICategory(2.944683879801998E11d, 3.8049818981501697E-13d);
        java.lang.String str21 = weightHelper0.getBMICategory(1.802924726133865E-8d, 0.0d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 3.6982248520710055d + "'", double9 == 3.6982248520710055d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 2.770653062505704E9d + "'", double15 == 2.770653062505704E9d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
    }

    @Test
    public void test0601() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0601");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        double double12 = weightHelper0.calculateBMI((double) 100, (double) '4');
        java.lang.String str15 = weightHelper0.getCategory(9.765625E-6d, 0.003200000000000001d);
        java.lang.String str18 = weightHelper0.getBMICategory(1.5006250000000007E-14d, 3.1999999999999993E7d);
        java.lang.String str21 = weightHelper0.getBMICategory(18705.66924805078d, 1.2243145300407937E25d);
        java.lang.Class<?> wildcardClass22 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 52.0d + "'", double12 == 52.0d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass22);
    }

    @Test
    public void test0602() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0602");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        double double9 = weightHelper0.calculateBMI(1.0000000000000003E-4d, 1.8029247261338664E-20d);
        double double12 = weightHelper0.calculateBMI(816.326530612245d, 791.8367346938777d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 1.802924726133865E-8d + "'", double9 == 1.802924726133865E-8d);
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 11.882499999999997d + "'", double12 == 11.882499999999997d);
    }

    @Test
    public void test0603() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0603");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(10.0d, (double) (byte) 100);
        java.lang.String str15 = weightHelper0.getBMICategory(1.8029247261338664E-20d, 1.1130592235183502E42d);
        java.lang.String str18 = weightHelper0.getCategory(2.2073469387755106E-7d, 9.160037728872096E-25d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
    }

    @Test
    public void test0604() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0604");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        double double15 = weightHelper0.calculateBMI((double) '#', (double) (byte) 100);
        java.lang.String str18 = weightHelper0.getCategory((double) (byte) 1, 0.7311616000000002d);
        java.lang.String str21 = weightHelper0.getCategory((double) 10, (double) 10.0f);
        java.lang.String str24 = weightHelper0.getBMICategory(106281.22010840676d, 2.944683879801998E11d);
        java.lang.Class<?> wildcardClass25 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 816.326530612245d + "'", double15 == 816.326530612245d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass25);
    }

    @Test
    public void test0605() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0605");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(10.0d, (double) (byte) 100);
        double double15 = weightHelper0.calculateBMI(0.07311616000000003d, (double) (byte) 0);
        double double18 = weightHelper0.calculateBMI((double) (byte) 1, 816.326530612245d);
        double double21 = weightHelper0.calculateBMI(9999.999999999998d, (double) ' ');
        double double24 = weightHelper0.calculateBMI(0.07311616000000003d, 187.05669248050785d);
        double double27 = weightHelper0.calculateBMI(0.6343571179135915d, 8.071671046635121E-82d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.0d + "'", double15 == 0.0d);
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 8163265.30612245d + "'", double18 == 8163265.30612245d);
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.003200000000000001d + "'", double21 == 0.003200000000000001d);
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 3.4990206201747274E8d + "'", double24 == 3.4990206201747274E8d);
        org.junit.Assert.assertTrue("'" + double27 + "' != '" + 2.005837838722136E-77d + "'", double27 == 2.005837838722136E-77d);
    }

    @Test
    public void test0606() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0606");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 100, (double) '#');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str18 = weightHelper0.getCategory(0.0d, 9536.743164062493d);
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
    public void test0607() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0607");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        java.lang.String str6 = weightHelper0.getCategory((double) '#', (double) 1L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 10.0f, (double) 10.0f);
        double double12 = weightHelper0.calculateBMI(18705.66924805078d, (double) 'a');
        java.lang.String str15 = weightHelper0.getCategory(2.7040000000000006d, (double) (short) 0);
        java.lang.Class<?> wildcardClass16 = weightHelper0.getClass();
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 0.0027722042974172643d + "'", double12 == 0.0027722042974172643d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass16);
    }

    @Test
    public void test0608() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0608");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        java.lang.String str9 = weightHelper0.getCategory(1.5006249999999997E-9d, (double) (byte) 1);
        java.lang.String str12 = weightHelper0.getCategory((double) 10L, (double) 0L);
        java.lang.String str15 = weightHelper0.getBMICategory(1.2243145300407937E25d, (double) 1);
        java.lang.String str18 = weightHelper0.getBMICategory(100.0d, 841.5737428992218d);
        java.lang.Class<?> wildcardClass19 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass19);
    }

    @Test
    public void test0609() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0609");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        double double12 = weightHelper0.calculateBMI(100.0d, (double) 1L);
        double double15 = weightHelper0.calculateBMI(0.5200000000000001d, (double) (short) 10);
        java.lang.String str18 = weightHelper0.getBMICategory(0.7311616000000002d, 816.326530612245d);
        java.lang.String str21 = weightHelper0.getBMICategory(52.0d, 100000.0d);
        java.lang.String str24 = weightHelper0.getCategory(1.3048213212910569E-37d, 3.8049818981501697E-13d);
        java.lang.String str27 = weightHelper0.getCategory(791.8367346938777d, 2.005837838722136E-77d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.0d + "'", double12 == 1.0d);
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 369822.4852071004d + "'", double15 == 369822.4852071004d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Underweight" + "'", str27, "Underweight");
    }

    @Test
    public void test0610() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0610");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 1.0f, 0.0d);
        java.lang.String str18 = weightHelper0.getCategory(999.9999999999998d, (double) 0);
        double double21 = weightHelper0.calculateBMI((double) 'a', (double) 0L);
        java.lang.String str24 = weightHelper0.getBMICategory((double) 'a', 2.770653062505704E9d);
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
    public void test0611() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0611");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        double double9 = weightHelper0.calculateBMI((double) '4', 0.7311616000000002d);
        java.lang.String str12 = weightHelper0.getBMICategory(1.0E12d, 1.0E-4d);
        double double15 = weightHelper0.calculateBMI(3.4990206201747274E8d, 2.2073469387755106E-7d);
        java.lang.String str18 = weightHelper0.getBMICategory(1.0380989243844746E15d, 36982.248520710054d);
        java.lang.String str21 = weightHelper0.getCategory(7.066624487560918E99d, 5.9016959171314085E-86d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 2.7040000000000006d + "'", double9 == 2.7040000000000006d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 1.8029247261338664E-20d + "'", double15 == 1.8029247261338664E-20d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
    }

    @Test
    public void test0612() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0612");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        java.lang.String str6 = weightHelper0.getCategory((double) 100L, 0.7311616000000002d);
        java.lang.String str9 = weightHelper0.getBMICategory(55485.98803698586d, 1.5006250000000007E-14d);
        java.lang.Class<?> wildcardClass10 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test0613() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0613");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory(320000.0d, (double) '4');
        java.lang.String str15 = weightHelper0.getBMICategory(976.5625d, 0.0d);
        java.lang.String str18 = weightHelper0.getCategory(3.49902062017473d, 1.5006250000000012E-15d);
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
    public void test0614() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0614");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory((double) 1L, (double) 10L);
        double double6 = weightHelper0.calculateBMI((double) (byte) 100, 369822.4852071004d);
        double double9 = weightHelper0.calculateBMI(1.8029247261338664E-20d, 36982.248520710054d);
        java.lang.Class<?> wildcardClass10 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 369822.4852071004d + "'", double6 == 369822.4852071004d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 1.1377271526897437E48d + "'", double9 == 1.1377271526897437E48d);
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test0615() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0615");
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
        double double30 = weightHelper0.calculateBMI(0.010000000000000004d, 4.7611907861170415E103d);
        java.lang.String str33 = weightHelper0.getCategory(1.0380989243844737E19d, 3698.2248520710045d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 3.246900796749102E20d + "'", double18 == 3.246900796749102E20d);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 9309.47576718555d + "'", double24 == 9309.47576718555d);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Underweight" + "'", str27, "Underweight");
        org.junit.Assert.assertTrue("'" + double30 + "' != '" + 4.761190786117038E111d + "'", double30 == 4.761190786117038E111d);
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "Underweight" + "'", str33, "Underweight");
    }

    @Test
    public void test0616() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0616");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory(320000.0d, (double) (short) 0);
        java.lang.String str12 = weightHelper0.getCategory((double) 1, (double) '4');
        java.lang.String str15 = weightHelper0.getBMICategory(9.309475767185547E9d, 350000.0d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
    }

    @Test
    public void test0617() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0617");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        double double12 = weightHelper0.calculateBMI((double) 100, (double) '4');
        java.lang.String str15 = weightHelper0.getCategory(9.765625E-6d, 0.003200000000000001d);
        java.lang.String str18 = weightHelper0.getBMICategory(55485.98803698586d, 0.0d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 52.0d + "'", double12 == 52.0d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
    }

    @Test
    public void test0618() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0618");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI((double) (short) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getBMICategory(999.9999999999998d, (double) (byte) 100);
        java.lang.String str12 = weightHelper0.getCategory(9.765625E-6d, (double) ' ');
        java.lang.String str15 = weightHelper0.getCategory(1.5006249999999997E-9d, 106281.22010840676d);
        java.lang.Class<?> wildcardClass16 = weightHelper0.getClass();
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass16);
    }

    @Test
    public void test0619() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0619");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory(320000.0d, (double) (short) 0);
        java.lang.String str12 = weightHelper0.getCategory((double) 1, (double) '4');
        java.lang.String str15 = weightHelper0.getBMICategory(350000.0d, (double) 0L);
        double double18 = weightHelper0.calculateBMI(0.07311616000000003d, 1.0000000000000003E-4d);
        java.lang.String str21 = weightHelper0.getCategory(1.0E-4d, 3.6982248520710055d);
        java.lang.String str24 = weightHelper0.getBMICategory((double) '#', (double) (short) 10);
        java.lang.Class<?> wildcardClass25 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 187.05669248050785d + "'", double18 == 187.05669248050785d);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass25);
    }

    @Test
    public void test0620() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0620");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 100L, (double) 0);
        java.lang.String str18 = weightHelper0.getCategory((double) (byte) 100, 0.0d);
        double double21 = weightHelper0.calculateBMI(1.8039341487194443E-38d, 5.1784254523558475E22d);
        java.lang.String str24 = weightHelper0.getBMICategory(3698.2248520710045d, 791.8367346938777d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 1.5913157778326414E102d + "'", double21 == 1.5913157778326414E102d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Underweight" + "'", str24, "Underweight");
    }

    @Test
    public void test0621() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0621");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory((double) '4', (double) (short) 0);
        double double9 = weightHelper0.calculateBMI((double) 1.0f, (double) '#');
        java.lang.String str12 = weightHelper0.getBMICategory((double) 100, (double) 100.0f);
        java.lang.String str15 = weightHelper0.getBMICategory(52.0d, 976.5625d);
        double double18 = weightHelper0.calculateBMI((double) 1.0f, 187.05669248050785d);
        double double21 = weightHelper0.calculateBMI(1.2243145300407938E21d, 0.0d);
        double double24 = weightHelper0.calculateBMI(1.1130592235183502E42d, 0.10000000000000003d);
        java.lang.Class<?> wildcardClass25 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 350000.0d + "'", double9 == 350000.0d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 1870566.9248050784d + "'", double18 == 1870566.9248050784d);
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.0d + "'", double21 == 0.0d);
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 8.071671046635121E-82d + "'", double24 == 8.071671046635121E-82d);
        org.junit.Assert.assertNotNull(wildcardClass25);
    }

    @Test
    public void test0622() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0622");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 1.0f, 0.0d);
        java.lang.String str18 = weightHelper0.getCategory(999.9999999999998d, (double) 0);
        double double21 = weightHelper0.calculateBMI(369.82248520710056d, 10.0d);
        java.lang.String str24 = weightHelper0.getCategory(1.0E-4d, 0.1048576d);
        double double27 = weightHelper0.calculateBMI((double) (byte) 10, 100000.0d);
        java.lang.String str30 = weightHelper0.getBMICategory(52.0d, 1.8029247261338664E-20d);
        java.lang.String str33 = weightHelper0.getBMICategory((double) 1L, 350000.0d);
        java.lang.Class<?> wildcardClass34 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.7311616000000002d + "'", double21 == 0.7311616000000002d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertTrue("'" + double27 + "' != '" + 9999999.999999998d + "'", double27 == 9999999.999999998d);
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "Underweight" + "'", str30, "Underweight");
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "Obese" + "'", str33, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass34);
    }

    @Test
    public void test0623() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0623");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 1.0f, 0.0d);
        java.lang.String str18 = weightHelper0.getCategory(999.9999999999998d, (double) 0);
        double double21 = weightHelper0.calculateBMI(369.82248520710056d, 10.0d);
        java.lang.String str24 = weightHelper0.getBMICategory((double) 1, (double) 100);
        java.lang.String str27 = weightHelper0.getCategory(10.0d, 1870566.9248050777d);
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
    public void test0624() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0624");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        double double12 = weightHelper0.calculateBMI((double) 100, (double) '4');
        java.lang.Class<?> wildcardClass13 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 52.0d + "'", double12 == 52.0d);
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test0625() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0625");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 1.0f, 0.0d);
        java.lang.String str18 = weightHelper0.getCategory(999.9999999999998d, (double) 0);
        double double21 = weightHelper0.calculateBMI(369.82248520710056d, 10.0d);
        java.lang.String str24 = weightHelper0.getBMICategory((double) 1, (double) 100);
        java.lang.String str27 = weightHelper0.getCategory(10.0d, 1870566.9248050777d);
        // The following exception was thrown during execution in test generation
        try {
            double double30 = weightHelper0.calculateBMI((double) 1, (double) (byte) -1);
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
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Obese" + "'", str27, "Obese");
    }

    @Test
    public void test0626() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0626");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        java.lang.String str6 = weightHelper0.getBMICategory((double) 10L, (double) 100.0f);
        java.lang.String str9 = weightHelper0.getCategory((double) (short) 10, (double) 0);
        java.lang.String str12 = weightHelper0.getCategory(187.05669248050785d, (double) (byte) 0);
        double double15 = weightHelper0.calculateBMI(0.003200000000000001d, 9.765625E-6d);
        double double18 = weightHelper0.calculateBMI(1.0E-4d, 2.3740091815923526E-5d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Obese" + "'", str6, "Obese");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 9536.743164062493d + "'", double15 == 9536.743164062493d);
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 2.3740091815923527E7d + "'", double18 == 2.3740091815923527E7d);
    }

    @Test
    public void test0627() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0627");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        java.lang.String str9 = weightHelper0.getCategory((double) (byte) 1, (double) 0L);
        java.lang.String str12 = weightHelper0.getBMICategory(1870566.9248050784d, (double) 0.0f);
        double double15 = weightHelper0.calculateBMI(1.1130592235183502E42d, 8.951717706878747E15d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 7.22553206322641E-65d + "'", double15 == 7.22553206322641E-65d);
    }

    @Test
    public void test0628() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0628");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(320000.0d, (double) (byte) 1);
        java.lang.String str15 = weightHelper0.getBMICategory(320000.0d, (double) (short) 10);
        java.lang.String str18 = weightHelper0.getBMICategory(1.3012164204918623E9d, 28070.194915356184d);
        java.lang.Class<?> wildcardClass19 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass19);
    }

    @Test
    public void test0629() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0629");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI((double) (short) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory((double) 1L, 0.5200000000000001d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100, (double) (byte) 0);
        java.lang.Class<?> wildcardClass13 = weightHelper0.getClass();
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test0630() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0630");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        double double9 = weightHelper0.calculateBMI((double) '4', 0.7311616000000002d);
        java.lang.String str12 = weightHelper0.getBMICategory(1.0E12d, 1.0E-4d);
        java.lang.String str15 = weightHelper0.getBMICategory(10.0d, 3.246900796749102E20d);
        java.lang.String str18 = weightHelper0.getCategory((double) 100.0f, 791.8367346938777d);
        java.lang.String str21 = weightHelper0.getCategory(350000.0d, 3.1708015593252895E21d);
        // The following exception was thrown during execution in test generation
        try {
            double double24 = weightHelper0.calculateBMI(81632.65306122448d, (-1.0d));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 2.7040000000000006d + "'", double9 == 2.7040000000000006d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
    }

    @Test
    public void test0631() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0631");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        double double9 = weightHelper0.calculateBMI((double) '4', (double) 100);
        java.lang.String str12 = weightHelper0.getBMICategory(100000.0d, (double) 0L);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 1, (double) 10);
        java.lang.Class<?> wildcardClass16 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 369.82248520710056d + "'", double9 == 369.82248520710056d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass16);
    }

    @Test
    public void test0632() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0632");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 1.0f, 0.0d);
        java.lang.String str18 = weightHelper0.getCategory(999.9999999999998d, (double) 0);
        double double21 = weightHelper0.calculateBMI(369.82248520710056d, 10.0d);
        java.lang.String str24 = weightHelper0.getBMICategory((double) 1, (double) 100);
        java.lang.String str27 = weightHelper0.getCategory(8.167835760036927E-22d, 2.5583495150799464E7d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.7311616000000002d + "'", double21 == 0.7311616000000002d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Obese" + "'", str27, "Obese");
    }

    @Test
    public void test0633() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0633");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(10.0d, 18705.66924805078d);
        java.lang.String str12 = weightHelper0.getBMICategory((double) 1L, 350000.0d);
        java.lang.String str15 = weightHelper0.getCategory(0.7311616000000002d, 8.16326530612245E-8d);
        double double18 = weightHelper0.calculateBMI(55485.98803698586d, 1.9418335126293247E21d);
        double double21 = weightHelper0.calculateBMI(3.908770064862507E-6d, 841.5737428992218d);
        java.lang.String str24 = weightHelper0.getBMICategory(7.22553206322641E-65d, 976.5625d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 6.307326953817051E15d + "'", double18 == 6.307326953817051E15d);
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 5.50822826956431E17d + "'", double21 == 5.50822826956431E17d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
    }

    @Test
    public void test0634() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0634");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        double double15 = weightHelper0.calculateBMI((double) '#', (double) (byte) 100);
        java.lang.String str18 = weightHelper0.getCategory((double) 1, (double) 100L);
        java.lang.String str21 = weightHelper0.getBMICategory((double) (byte) 10, (double) 10.0f);
        double double24 = weightHelper0.calculateBMI((double) 10, (double) 0L);
        java.lang.String str27 = weightHelper0.getBMICategory(816.326530612245d, 0.0027722042974172643d);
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
    public void test0635() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0635");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getCategory((double) 1, (double) '4');
        java.lang.String str12 = weightHelper0.getCategory((double) (byte) 100, 0.07311616000000003d);
        java.lang.String str15 = weightHelper0.getBMICategory(1.0d, (double) 'a');
        java.lang.String str18 = weightHelper0.getCategory(3.908770064862504E10d, 4.160039073811791E-17d);
        java.lang.String str21 = weightHelper0.getBMICategory(8666.633905981493d, 5.689630136226775E-10d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
    }

    @Test
    public void test0636() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0636");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        double double12 = weightHelper0.calculateBMI(100.0d, (double) 1L);
        double double15 = weightHelper0.calculateBMI(0.5200000000000001d, (double) (short) 10);
        java.lang.String str18 = weightHelper0.getBMICategory(0.7311616000000002d, 816.326530612245d);
        java.lang.String str21 = weightHelper0.getBMICategory(52.0d, 100000.0d);
        java.lang.String str24 = weightHelper0.getCategory((double) 1L, (double) (short) 1);
        java.lang.String str27 = weightHelper0.getCategory(1.0379025401211599E7d, 1500.624999999999d);
        java.lang.String str30 = weightHelper0.getBMICategory(9.309475767185547E9d, 7.918367346938779d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.0d + "'", double12 == 1.0d);
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 369822.4852071004d + "'", double15 == 369822.4852071004d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Underweight" + "'", str27, "Underweight");
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "Underweight" + "'", str30, "Underweight");
    }

    @Test
    public void test0637() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0637");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        double double9 = weightHelper0.calculateBMI((double) (short) 100, (double) 0.0f);
        double double12 = weightHelper0.calculateBMI(3.670016E19d, 2.052384862662374E-5d);
        java.lang.Class<?> wildcardClass13 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 0.0d + "'", double9 == 0.0d);
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.5237821702778677E-40d + "'", double12 == 1.5237821702778677E-40d);
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test0638() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0638");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 1.0f, 3.6982248520710055d);
        java.lang.String str9 = weightHelper0.getCategory(3.4990206201747266E12d, 5.1784254523558475E22d);
        java.lang.Class<?> wildcardClass10 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 36982.248520710054d + "'", double6 == 36982.248520710054d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test0639() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0639");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        double double9 = weightHelper0.calculateBMI((double) (short) 100, (double) 0.0f);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str12 = weightHelper0.getBMICategory(1.870566924805078E8d, (double) (byte) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 0.0d + "'", double9 == 0.0d);
    }

    @Test
    public void test0640() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0640");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        java.lang.String str6 = weightHelper0.getBMICategory(9536.743164062493d, 1.0E-4d);
        java.lang.String str9 = weightHelper0.getBMICategory(4.288700076094618E-7d, 1.8029247261338664E-20d);
        java.lang.String str12 = weightHelper0.getCategory(81632.65306122448d, 36982.248520710054d);
        double double15 = weightHelper0.calculateBMI(369822.4852071004d, 5.689630136226775E-10d);
        java.lang.String str18 = weightHelper0.getCategory(10.0d, 1.178894265244995E171d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 4.160039073811791E-17d + "'", double15 == 4.160039073811791E-17d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
    }

    @Test
    public void test0641() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0641");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI((double) (short) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) (byte) 100, (double) (short) 10);
        java.lang.String str12 = weightHelper0.getCategory(369.82248520710056d, (double) 10L);
        double double15 = weightHelper0.calculateBMI(976.5625d, (double) (byte) 10);
        java.lang.String str18 = weightHelper0.getBMICategory(2.944683879801998E11d, 1.3048213212910569E-37d);
        double double21 = weightHelper0.calculateBMI(1.2243145300407938E21d, 0.010000000000000004d);
        double double24 = weightHelper0.calculateBMI(Double.POSITIVE_INFINITY, 2.3740091815923476E16d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.1048576d + "'", double15 == 0.1048576d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 6.671354100293804E-41d + "'", double21 == 6.671354100293804E-41d);
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 0.0d + "'", double24 == 0.0d);
    }

    @Test
    public void test0642() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0642");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        java.lang.String str9 = weightHelper0.getCategory((double) (byte) 1, (double) 0L);
        java.lang.String str12 = weightHelper0.getCategory((double) 100, (double) 10);
        java.lang.String str15 = weightHelper0.getBMICategory((double) '#', (double) (short) 10);
        double double18 = weightHelper0.calculateBMI(320000.0d, 1.1397726448827905E49d);
        java.lang.String str21 = weightHelper0.getCategory(9.527164509652061E72d, 1500.624999999999d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 1.1130592235183502E42d + "'", double18 == 1.1130592235183502E42d);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
    }

    @Test
    public void test0643() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0643");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        double double12 = weightHelper0.calculateBMI(100.0d, (double) 1L);
        double double15 = weightHelper0.calculateBMI(0.5200000000000001d, (double) (short) 10);
        java.lang.String str18 = weightHelper0.getBMICategory(0.7311616000000002d, 816.326530612245d);
        java.lang.String str21 = weightHelper0.getBMICategory(52.0d, 100000.0d);
        java.lang.String str24 = weightHelper0.getCategory(1.3048213212910569E-37d, 3.8049818981501697E-13d);
        double double27 = weightHelper0.calculateBMI(0.005345972853145603d, 2.5583495150799464E7d);
        java.lang.Class<?> wildcardClass28 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.0d + "'", double12 == 1.0d);
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 369822.4852071004d + "'", double15 == 369822.4852071004d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertTrue("'" + double27 + "' != '" + 8.951717706878747E15d + "'", double27 == 8.951717706878747E15d);
        org.junit.Assert.assertNotNull(wildcardClass28);
    }

    @Test
    public void test0644() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0644");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 'a', (double) (byte) 1);
        double double18 = weightHelper0.calculateBMI(1.0E12d, (double) (byte) 0);
        java.lang.String str21 = weightHelper0.getCategory(0.003200000000000001d, 0.006000022680560083d);
        java.lang.Class<?> wildcardClass22 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 0.0d + "'", double18 == 0.0d);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass22);
    }

    @Test
    public void test0645() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0645");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory((double) '4', (double) (short) 0);
        double double9 = weightHelper0.calculateBMI((double) 1.0f, (double) '#');
        java.lang.String str12 = weightHelper0.getBMICategory((double) 100, (double) 100.0f);
        java.lang.String str15 = weightHelper0.getBMICategory(52.0d, 976.5625d);
        java.lang.String str18 = weightHelper0.getBMICategory(3.246900796749102E20d, 1.870566924805078E8d);
        double double21 = weightHelper0.calculateBMI(3.908770064862504E10d, 3.9087700648625036E-6d);
        double double24 = weightHelper0.calculateBMI(1.0721980881908124E177d, (double) (short) 100);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 350000.0d + "'", double9 == 350000.0d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 2.558349515079947E-23d + "'", double21 == 2.558349515079947E-23d);
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 0.0d + "'", double24 == 0.0d);
    }

    @Test
    public void test0646() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0646");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        java.lang.String str6 = weightHelper0.getCategory((double) '#', (double) 1L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 10.0f, (double) 10.0f);
        double double12 = weightHelper0.calculateBMI(18705.66924805078d, (double) 'a');
        java.lang.String str15 = weightHelper0.getBMICategory((double) 1.0f, 791.8367346938777d);
        java.lang.String str18 = weightHelper0.getBMICategory(4.93393940523595E68d, 3.337860107421876E29d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 0.0027722042974172643d + "'", double12 == 0.0027722042974172643d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
    }

    @Test
    public void test0647() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0647");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        java.lang.String str6 = weightHelper0.getBMICategory(0.1048576d, 0.0d);
        java.lang.String str9 = weightHelper0.getBMICategory(3.670016E19d, 2.944683879801998E11d);
        double double12 = weightHelper0.calculateBMI(3.49902062017473d, 1.5006250000000007E-14d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.2256858537405404E-11d + "'", double12 == 1.2256858537405404E-11d);
    }

    @Test
    public void test0648() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0648");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI((double) (short) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100L, 0.07311616000000003d);
        java.lang.String str12 = weightHelper0.getBMICategory(816.326530612245d, 1.0000000000000003E-4d);
        double double15 = weightHelper0.calculateBMI(8.163265306122447E8d, (double) 1.0f);
        java.lang.String str18 = weightHelper0.getCategory(791.8367346938777d, 6.545152241309803E-19d);
        java.lang.String str21 = weightHelper0.getCategory(9.765625E-6d, 0.3200000000000002d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 1.5006250000000007E-14d + "'", double15 == 1.5006250000000007E-14d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
    }

    @Test
    public void test0649() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0649");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        java.lang.String str6 = weightHelper0.getCategory((double) '#', (double) 1L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 10.0f, (double) 10.0f);
        double double12 = weightHelper0.calculateBMI(18705.66924805078d, (double) 'a');
        java.lang.String str15 = weightHelper0.getBMICategory((double) 1.0f, 791.8367346938777d);
        java.lang.String str18 = weightHelper0.getCategory(1870566.9248050784d, 2.944683879801998E11d);
        // The following exception was thrown during execution in test generation
        try {
            double double21 = weightHelper0.calculateBMI(0.0d, 3.6982248520710055d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 0.0027722042974172643d + "'", double12 == 0.0027722042974172643d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
    }

    @Test
    public void test0650() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0650");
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
        java.lang.String str30 = weightHelper0.getBMICategory(3.908770064862507E-6d, 1.1130592235183502E42d);
        java.lang.Class<?> wildcardClass31 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.0d + "'", double15 == 0.0d);
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 8163265.30612245d + "'", double18 == 8163265.30612245d);
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.003200000000000001d + "'", double21 == 0.003200000000000001d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Obese" + "'", str27, "Obese");
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "Obese" + "'", str30, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass31);
    }

    @Test
    public void test0651() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0651");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 100L, (double) 0);
        java.lang.String str18 = weightHelper0.getCategory((double) (byte) 100, 0.0d);
        java.lang.String str21 = weightHelper0.getBMICategory(0.005345972853145603d, 8.163265306122451d);
        double double24 = weightHelper0.calculateBMI(28070.194915356184d, 5.9016959171314085E-86d);
        java.lang.Class<?> wildcardClass25 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 7.490071650708798E-91d + "'", double24 == 7.490071650708798E-91d);
        org.junit.Assert.assertNotNull(wildcardClass25);
    }

    @Test
    public void test0652() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0652");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 1.0f, 0.0d);
        java.lang.String str18 = weightHelper0.getCategory(999.9999999999998d, (double) 0);
        double double21 = weightHelper0.calculateBMI(369.82248520710056d, 10.0d);
        java.lang.String str24 = weightHelper0.getBMICategory((double) 10L, 369.82248520710056d);
        java.lang.String str27 = weightHelper0.getBMICategory((double) (byte) 1, (double) (byte) 0);
        java.lang.String str30 = weightHelper0.getBMICategory(2.770653062505704E9d, 1.0380989243844746E15d);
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
    public void test0653() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0653");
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
        double double33 = weightHelper0.calculateBMI(7.588744818790516E7d, 0.005345972853145605d);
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
        org.junit.Assert.assertTrue("'" + double33 + "' != '" + 9.282967935385618E-15d + "'", double33 == 9.282967935385618E-15d);
    }

    @Test
    public void test0654() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0654");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI(1870566.9248050784d, 1.0d);
        double double9 = weightHelper0.calculateBMI((double) '#', 220734.6938775509d);
        java.lang.Class<?> wildcardClass10 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 2.857942574656973E-9d + "'", double6 == 2.857942574656973E-9d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 1801915.8683881708d + "'", double9 == 1801915.8683881708d);
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test0655() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0655");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI((double) (short) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getBMICategory(999.9999999999998d, (double) (byte) 100);
        java.lang.String str12 = weightHelper0.getCategory(9.765625E-6d, (double) ' ');
        java.lang.String str15 = weightHelper0.getCategory(1.5006249999999997E-9d, 106281.22010840676d);
        double double18 = weightHelper0.calculateBMI(1.0379025401211599E7d, 187.05669248050785d);
        java.lang.String str21 = weightHelper0.getCategory(0.09765625d, (double) 0L);
        java.lang.Class<?> wildcardClass22 = weightHelper0.getClass();
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 1.736441278395842E-8d + "'", double18 == 1.736441278395842E-8d);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass22);
    }

    @Test
    public void test0656() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0656");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        double double9 = weightHelper0.calculateBMI((double) '4', (double) 100);
        java.lang.String str12 = weightHelper0.getBMICategory(100000.0d, (double) 0L);
        double double15 = weightHelper0.calculateBMI(0.005058012964672932d, (double) (short) 100);
        java.lang.String str18 = weightHelper0.getCategory(220734.6938775509d, 3.246900796749102E20d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str21 = weightHelper0.getBMICategory((double) (short) 0, 1.5006250000000012E-15d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 369.82248520710056d + "'", double9 == 369.82248520710056d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 3.908770064862504E10d + "'", double15 == 3.908770064862504E10d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
    }

    @Test
    public void test0657() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0657");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        double double9 = weightHelper0.calculateBMI((double) '4', 0.7311616000000002d);
        java.lang.String str12 = weightHelper0.getBMICategory(1.0E12d, 1.0E-4d);
        java.lang.String str15 = weightHelper0.getCategory((double) (short) 100, 0.0d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 2.7040000000000006d + "'", double9 == 2.7040000000000006d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
    }

    @Test
    public void test0658() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0658");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(10.0d, (double) (byte) 100);
        double double15 = weightHelper0.calculateBMI(0.07311616000000003d, (double) (byte) 0);
        double double18 = weightHelper0.calculateBMI((double) (byte) 1, 816.326530612245d);
        double double21 = weightHelper0.calculateBMI(9999.999999999998d, (double) ' ');
        double double24 = weightHelper0.calculateBMI(0.07311616000000003d, 187.05669248050785d);
        java.lang.Class<?> wildcardClass25 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.0d + "'", double15 == 0.0d);
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 8163265.30612245d + "'", double18 == 8163265.30612245d);
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.003200000000000001d + "'", double21 == 0.003200000000000001d);
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 3.4990206201747274E8d + "'", double24 == 3.4990206201747274E8d);
        org.junit.Assert.assertNotNull(wildcardClass25);
    }

    @Test
    public void test0659() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0659");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getCategory((double) 1, (double) '4');
        java.lang.String str12 = weightHelper0.getCategory((double) (byte) 100, 0.07311616000000003d);
        double double15 = weightHelper0.calculateBMI((double) ' ', (double) 100L);
        java.lang.String str18 = weightHelper0.getBMICategory(187.05669248050785d, 9999.999999999998d);
        java.lang.String str21 = weightHelper0.getCategory(2.857942574656973E-9d, 0.07311616000000003d);
        java.lang.String str24 = weightHelper0.getCategory(8.16326530612245E-8d, 0.0d);
        double double27 = weightHelper0.calculateBMI(5.1784254523558475E22d, 6.307326953817051E15d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 976.5625d + "'", double15 == 976.5625d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Underweight" + "'", str24, "Underweight");
        org.junit.Assert.assertTrue("'" + double27 + "' != '" + 2.3520680736323562E-26d + "'", double27 == 2.3520680736323562E-26d);
    }

    @Test
    public void test0660() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0660");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory(320000.0d, (double) (short) 0);
        java.lang.String str12 = weightHelper0.getCategory((double) 1, (double) '4');
        java.lang.String str15 = weightHelper0.getBMICategory(350000.0d, (double) 0L);
        java.lang.String str18 = weightHelper0.getCategory(81632.65306122448d, 2.5583495150799464E7d);
        double double21 = weightHelper0.calculateBMI(187.05669248050785d, 4.7611907861170415E103d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 1.3607209853708393E103d + "'", double21 == 1.3607209853708393E103d);
    }

    @Test
    public void test0661() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0661");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI(1870566.9248050784d, 1.0d);
        double double9 = weightHelper0.calculateBMI(0.7311616000000002d, 100.0d);
        double double12 = weightHelper0.calculateBMI(2.5583495150799443E23d, 1.1377271526897437E48d);
        java.lang.Class<?> wildcardClass13 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 2.857942574656973E-9d + "'", double6 == 2.857942574656973E-9d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 1870566.9248050782d + "'", double9 == 1870566.9248050782d);
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 173827.4543881453d + "'", double12 == 173827.4543881453d);
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test0662() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0662");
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
        double double30 = weightHelper0.calculateBMI(2.7040000000000006d, 3.908770064862507E-6d);
        java.lang.Class<?> wildcardClass31 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 976.5625d + "'", double15 == 976.5625d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Underweight" + "'", str24, "Underweight");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Obese" + "'", str27, "Obese");
        org.junit.Assert.assertTrue("'" + double30 + "' != '" + 0.005345972853145605d + "'", double30 == 0.005345972853145605d);
        org.junit.Assert.assertNotNull(wildcardClass31);
    }

    @Test
    public void test0663() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0663");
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
        java.lang.String str30 = weightHelper0.getBMICategory(1.178894265244995E171d, (double) 1L);
        double double33 = weightHelper0.calculateBMI((double) 1.0f, 100000.0d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str36 = weightHelper0.getCategory((-1.0d), 5.1784254523558475E22d);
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
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Obese" + "'", str27, "Obese");
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "Underweight" + "'", str30, "Underweight");
        org.junit.Assert.assertTrue("'" + double33 + "' != '" + 1.0E9d + "'", double33 == 1.0E9d);
    }

    @Test
    public void test0664() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0664");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        java.lang.String str6 = weightHelper0.getCategory((double) '4', (double) (short) 0);
        double double9 = weightHelper0.calculateBMI(1.5006249999999997E-9d, 3.4990206201747266E12d);
        double double12 = weightHelper0.calculateBMI(14119.380624999989d, 1.117104038291527E-44d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 1.5538251515789195E34d + "'", double9 == 1.5538251515789195E34d);
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 5.603538109544024E-49d + "'", double12 == 5.603538109544024E-49d);
    }

    @Test
    public void test0665() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0665");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory((double) '4', (double) (short) 0);
        java.lang.String str9 = weightHelper0.getCategory((double) 100L, (double) 10);
        java.lang.String str12 = weightHelper0.getCategory((double) 10L, 0.0d);
        java.lang.String str15 = weightHelper0.getCategory((double) (short) 1, (double) (byte) 0);
        double double18 = weightHelper0.calculateBMI(9.765625E-6d, 350000.0d);
        double double21 = weightHelper0.calculateBMI(36982.248520710054d, 9.765625E-6d);
        double double24 = weightHelper0.calculateBMI(1.870566924805078E8d, 2.2073469387755106E-7d);
        double double27 = weightHelper0.calculateBMI(5.345972853145602E-7d, 5.272871995220629E108d);
        java.lang.String str30 = weightHelper0.getBMICategory(1.2153549126237057E173d, 0.0d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 3.670016E19d + "'", double18 == 3.670016E19d);
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 7.140250000000002E-11d + "'", double21 == 7.140250000000002E-11d);
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 6.308470793365274E-20d + "'", double24 == 6.308470793365274E-20d);
        org.junit.Assert.assertTrue("'" + double27 + "' != '" + 1.8449887838818836E125d + "'", double27 == 1.8449887838818836E125d);
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "Underweight" + "'", str30, "Underweight");
    }

    @Test
    public void test0666() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0666");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        double double12 = weightHelper0.calculateBMI((double) 10L, (double) (short) 10);
        java.lang.String str15 = weightHelper0.getBMICategory(9999.999999999998d, 0.0d);
        double double18 = weightHelper0.calculateBMI(350000.0d, 2.7040000000000006d);
        double double21 = weightHelper0.calculateBMI(187.05669248050785d, 0.005345972853145603d);
        java.lang.String str24 = weightHelper0.getBMICategory(4.761190786117038E111d, 28070.194915356184d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 999.9999999999998d + "'", double12 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 2.2073469387755106E-7d + "'", double18 == 2.2073469387755106E-7d);
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.0015278483419965225d + "'", double21 == 0.0015278483419965225d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Underweight" + "'", str24, "Underweight");
    }

    @Test
    public void test0667() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0667");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 'a', (double) (byte) 1);
        double double18 = weightHelper0.calculateBMI((double) 10L, (double) 100L);
        java.lang.String str21 = weightHelper0.getCategory((double) ' ', 0.0d);
        java.lang.String str24 = weightHelper0.getBMICategory(1.0380989243844737E19d, 0.0027722042974172643d);
        java.lang.String str27 = weightHelper0.getBMICategory(1.1397726448827905E49d, 0.0d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 9999.999999999998d + "'", double18 == 9999.999999999998d);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Underweight" + "'", str24, "Underweight");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Underweight" + "'", str27, "Underweight");
    }

    @Test
    public void test0668() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0668");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory((double) '4', (double) (short) 0);
        double double9 = weightHelper0.calculateBMI((double) 1.0f, (double) '#');
        double double12 = weightHelper0.calculateBMI((double) '#', 0.9700000000000003d);
        double double15 = weightHelper0.calculateBMI(369.82248520710056d, 8.163265306122451d);
        java.lang.String str18 = weightHelper0.getBMICategory(8163265.30612245d, 2.857942574656973E-9d);
        double double21 = weightHelper0.calculateBMI(999999.9999999997d, 3.1999999999999993E7d);
        double double24 = weightHelper0.calculateBMI(9.282967935385618E-15d, 7.311616000000002d);
        java.lang.Class<?> wildcardClass25 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 350000.0d + "'", double9 == 350000.0d);
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 7.918367346938779d + "'", double12 == 7.918367346938779d);
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.5968666122448982d + "'", double15 == 0.5968666122448982d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.3200000000000002d + "'", double21 == 0.3200000000000002d);
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 8.484762177977701E32d + "'", double24 == 8.484762177977701E32d);
        org.junit.Assert.assertNotNull(wildcardClass25);
    }

    @Test
    public void test0669() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0669");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        java.lang.String str6 = weightHelper0.getBMICategory(1.0d, (double) (short) 10);
        java.lang.String str9 = weightHelper0.getBMICategory(2.7040000000000006d, 0.0d);
        java.lang.String str12 = weightHelper0.getBMICategory(10.0d, 0.0d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Obese" + "'", str6, "Obese");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
    }

    @Test
    public void test0670() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0670");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI((double) (short) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100L, 0.07311616000000003d);
        double double12 = weightHelper0.calculateBMI(0.0027722042974172643d, (double) 1);
        java.lang.String str15 = weightHelper0.getCategory(1.5006250000000007E-14d, 9309.47576718555d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str18 = weightHelper0.getBMICategory(0.0d, 1870566.9248050777d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.3012164204918623E9d + "'", double12 == 1.3012164204918623E9d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
    }

    @Test
    public void test0671() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0671");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 1.0f, 0.0d);
        java.lang.String str18 = weightHelper0.getCategory(999.9999999999998d, (double) 0);
        double double21 = weightHelper0.calculateBMI((double) 'a', (double) 0L);
        java.lang.String str24 = weightHelper0.getCategory(320000.0d, (double) (byte) 10);
        double double27 = weightHelper0.calculateBMI(5.583831202533444E9d, 1.0380989243844737E19d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.0d + "'", double21 == 0.0d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Underweight" + "'", str24, "Underweight");
        org.junit.Assert.assertTrue("'" + double27 + "' != '" + 3329.462889721061d + "'", double27 == 3329.462889721061d);
    }

    @Test
    public void test0672() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0672");
        WeightHelper weightHelper0 = new WeightHelper();
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str3 = weightHelper0.getBMICategory(0.0d, 3698.2248520710045d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0673() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0673");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(10.0d, (double) (byte) 100);
        double double15 = weightHelper0.calculateBMI(0.07311616000000003d, (double) (byte) 0);
        double double18 = weightHelper0.calculateBMI((double) (byte) 1, 816.326530612245d);
        double double21 = weightHelper0.calculateBMI(2.5583495150799443E23d, 7.311616000000001E-6d);
        java.lang.String str24 = weightHelper0.getBMICategory(2.3740091815923527E7d, 0.0d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.0d + "'", double15 == 0.0d);
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 8163265.30612245d + "'", double18 == 8163265.30612245d);
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 1.117104038291527E-48d + "'", double21 == 1.117104038291527E-48d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Underweight" + "'", str24, "Underweight");
    }

    @Test
    public void test0674() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0674");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getCategory((double) 1, (double) '4');
        java.lang.String str12 = weightHelper0.getCategory((double) (byte) 100, 0.07311616000000003d);
        java.lang.String str15 = weightHelper0.getBMICategory(1.0d, (double) 'a');
        java.lang.String str18 = weightHelper0.getCategory(3.4990206201747274E8d, 1870566.9248050777d);
        double double21 = weightHelper0.calculateBMI((double) '4', 9.999999999999992E13d);
        double double24 = weightHelper0.calculateBMI(0.9700000000000003d, 10.0d);
        java.lang.Class<?> wildcardClass25 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 3.6982248520710025E14d + "'", double21 == 3.6982248520710025E14d);
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 106281.22010840676d + "'", double24 == 106281.22010840676d);
        org.junit.Assert.assertNotNull(wildcardClass25);
    }

    @Test
    public void test0675() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0675");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory((double) '4', (double) (short) 0);
        java.lang.String str9 = weightHelper0.getCategory(0.5200000000000001d, 350000.0d);
        java.lang.String str12 = weightHelper0.getBMICategory(3.4990206201747237E24d, 1870566.9248050784d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
    }

    @Test
    public void test0676() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0676");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 1, (double) 10);
        double double15 = weightHelper0.calculateBMI(27040.000000000004d, 369.82248520710056d);
        double double18 = weightHelper0.calculateBMI(8.163265306122447E8d, 0.10000000000000003d);
        java.lang.String str21 = weightHelper0.getCategory(0.1048576d, 0.7311616000000002d);
        double double24 = weightHelper0.calculateBMI(2.0093149942970325E14d, 3.6982248520710055d);
        java.lang.String str27 = weightHelper0.getBMICategory((double) 100, 3.49902062017473d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.005058012964672932d + "'", double15 == 0.005058012964672932d);
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 1.5006250000000012E-15d + "'", double18 == 1.5006250000000012E-15d);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 9.160037728872096E-25d + "'", double24 == 9.160037728872096E-25d);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Underweight" + "'", str27, "Underweight");
    }

    @Test
    public void test0677() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0677");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        double double15 = weightHelper0.calculateBMI((double) '#', (double) (byte) 100);
        java.lang.String str18 = weightHelper0.getCategory((double) 1, (double) 100L);
        java.lang.String str21 = weightHelper0.getBMICategory(0.003200000000000001d, 1.0E12d);
        java.lang.String str24 = weightHelper0.getBMICategory(0.07311616000000003d, 1.3491723543310228E-36d);
        java.lang.String str27 = weightHelper0.getCategory((double) 100, 1.3607209853708393E103d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 816.326530612245d + "'", double15 == 816.326530612245d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Underweight" + "'", str24, "Underweight");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Obese" + "'", str27, "Obese");
    }

    @Test
    public void test0678() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0678");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        java.lang.String str6 = weightHelper0.getBMICategory((double) 10L, (double) 100.0f);
        java.lang.String str9 = weightHelper0.getCategory((double) (short) 10, (double) 0);
        java.lang.String str12 = weightHelper0.getBMICategory(5.1784254523558475E22d, 2.5583495150799464E7d);
        java.lang.String str15 = weightHelper0.getCategory(3.670016E19d, 3.6982248520710025E14d);
        java.lang.String str18 = weightHelper0.getCategory(1.0000000000000003E-4d, 350000.0d);
        double double21 = weightHelper0.calculateBMI(5.540693623171629E-11d, 4.141862773394946E-61d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str24 = weightHelper0.getBMICategory(0.0d, 369.82248520710056d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Obese" + "'", str6, "Obese");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 1.3491723543310228E-36d + "'", double21 == 1.3491723543310228E-36d);
    }

    @Test
    public void test0679() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0679");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory((double) '4', (double) (short) 0);
        java.lang.String str9 = weightHelper0.getCategory((double) 100L, (double) 10);
        java.lang.String str12 = weightHelper0.getCategory((double) 10L, 0.0d);
        java.lang.String str15 = weightHelper0.getBMICategory(0.3200000000000002d, 7.918367346938779d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
    }

    @Test
    public void test0680() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0680");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory((double) '4', (double) (short) 0);
        double double9 = weightHelper0.calculateBMI((double) 1.0f, (double) '#');
        java.lang.String str12 = weightHelper0.getBMICategory((double) 100, (double) 100.0f);
        java.lang.String str15 = weightHelper0.getBMICategory(0.7311616000000002d, (double) (byte) 0);
        double double18 = weightHelper0.calculateBMI(0.005345972853145605d, 841.5737428992218d);
        double double21 = weightHelper0.calculateBMI(1.2243145300407938E21d, 4.299663290009387E-46d);
        java.lang.Class<?> wildcardClass22 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 350000.0d + "'", double9 == 350000.0d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 2.944683879801998E11d + "'", double18 == 2.944683879801998E11d);
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 2.868457631968686E-84d + "'", double21 == 2.868457631968686E-84d);
        org.junit.Assert.assertNotNull(wildcardClass22);
    }

    @Test
    public void test0681() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0681");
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
        java.lang.String str30 = weightHelper0.getBMICategory(1.178894265244995E171d, (double) 1L);
        double double33 = weightHelper0.calculateBMI((double) 1.0f, 100000.0d);
        java.lang.String str36 = weightHelper0.getBMICategory(1.8029247261338664E-20d, (double) 1);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.7311616000000002d + "'", double21 == 0.7311616000000002d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Obese" + "'", str27, "Obese");
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "Underweight" + "'", str30, "Underweight");
        org.junit.Assert.assertTrue("'" + double33 + "' != '" + 1.0E9d + "'", double33 == 1.0E9d);
        org.junit.Assert.assertEquals("'" + str36 + "' != '" + "Obese" + "'", str36, "Obese");
    }

    @Test
    public void test0682() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0682");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getBMICategory(8.163265306122451d, 999.9999999999998d);
        double double15 = weightHelper0.calculateBMI(27040.000000000004d, (double) 0);
        double double18 = weightHelper0.calculateBMI(8.163265306122455E-16d, 0.0d);
        // The following exception was thrown during execution in test generation
        try {
            double double21 = weightHelper0.calculateBMI((double) 0, Double.POSITIVE_INFINITY);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.0d + "'", double15 == 0.0d);
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 0.0d + "'", double18 == 0.0d);
    }

    @Test
    public void test0683() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0683");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        double double9 = weightHelper0.calculateBMI((double) '4', 0.7311616000000002d);
        java.lang.String str12 = weightHelper0.getBMICategory(1.0E12d, 1.0E-4d);
        java.lang.String str15 = weightHelper0.getBMICategory(10.0d, 3.246900796749102E20d);
        java.lang.String str18 = weightHelper0.getCategory((double) 100.0f, 791.8367346938777d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str21 = weightHelper0.getCategory(0.0d, 1.2066295650465105E34d);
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
    public void test0684() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0684");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(10.0d, (double) (byte) 100);
        double double15 = weightHelper0.calculateBMI(0.07311616000000003d, (double) (byte) 0);
        java.lang.String str18 = weightHelper0.getCategory(8163265.30612245d, (double) 100);
        java.lang.String str21 = weightHelper0.getBMICategory((double) (short) 10, 0.0015278483419965225d);
        double double24 = weightHelper0.calculateBMI(0.10000000000000003d, 1801915.8683881708d);
        java.lang.Class<?> wildcardClass25 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.0d + "'", double15 == 0.0d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 1.8019158683881702E12d + "'", double24 == 1.8019158683881702E12d);
        org.junit.Assert.assertNotNull(wildcardClass25);
    }

    @Test
    public void test0685() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0685");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI((double) (short) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(4.288700076094618E-7d, 10.0d);
        java.lang.String str12 = weightHelper0.getCategory(841.5737428992218d, 173827.4543881453d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
    }

    @Test
    public void test0686() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0686");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        java.lang.String str9 = weightHelper0.getCategory(1.5006249999999997E-9d, (double) (byte) 1);
        java.lang.String str12 = weightHelper0.getCategory((double) 10L, (double) 0L);
        java.lang.String str15 = weightHelper0.getBMICategory(1.2243145300407937E25d, (double) 1);
        java.lang.String str18 = weightHelper0.getBMICategory(55485.98803698586d, (double) '4');
        java.lang.String str21 = weightHelper0.getBMICategory(14119.380624999989d, 100.0d);
        double double24 = weightHelper0.calculateBMI(7.140250000000002E-11d, 1.870566924805078E8d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 3.668989045820334E32d + "'", double24 == 3.668989045820334E32d);
    }

    @Test
    public void test0687() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0687");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        double double15 = weightHelper0.calculateBMI((double) '#', (double) (byte) 100);
        java.lang.String str18 = weightHelper0.getCategory((double) 1, (double) 100L);
        java.lang.String str21 = weightHelper0.getBMICategory((double) (byte) 10, (double) 10.0f);
        java.lang.String str24 = weightHelper0.getCategory(3.337860107421876E29d, 2.7040000000000006d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 816.326530612245d + "'", double15 == 816.326530612245d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Underweight" + "'", str24, "Underweight");
    }

    @Test
    public void test0688() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0688");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI((double) (short) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100L, 0.07311616000000003d);
        double double12 = weightHelper0.calculateBMI(0.0027722042974172643d, (double) 1);
        java.lang.Class<?> wildcardClass13 = weightHelper0.getClass();
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.3012164204918623E9d + "'", double12 == 1.3012164204918623E9d);
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test0689() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0689");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory((double) '4', (double) (short) 0);
        double double9 = weightHelper0.calculateBMI((double) 1.0f, (double) '#');
        java.lang.String str12 = weightHelper0.getBMICategory((double) 100, (double) 100.0f);
        java.lang.String str15 = weightHelper0.getBMICategory(52.0d, 976.5625d);
        double double18 = weightHelper0.calculateBMI(2.7040000000000006d, 1.0d);
        java.lang.String str21 = weightHelper0.getBMICategory(100.0d, 28070.194915356184d);
        java.lang.String str24 = weightHelper0.getBMICategory(1526.993408004146d, 1.1130592235183502E42d);
        java.lang.Class<?> wildcardClass25 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 350000.0d + "'", double9 == 350000.0d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 1367.686705647561d + "'", double18 == 1367.686705647561d);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass25);
    }

    @Test
    public void test0690() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0690");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        double double9 = weightHelper0.calculateBMI((double) '4', 0.7311616000000002d);
        java.lang.String str12 = weightHelper0.getBMICategory(1.0E12d, 1.0E-4d);
        java.lang.String str15 = weightHelper0.getCategory(1500.624999999999d, 4.160039073811791E-17d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 2.7040000000000006d + "'", double9 == 2.7040000000000006d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
    }

    @Test
    public void test0691() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0691");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(10.0d, (double) (byte) 100);
        java.lang.String str15 = weightHelper0.getCategory((double) 'a', (double) (short) 100);
        double double18 = weightHelper0.calculateBMI(1.5006249999999997E-9d, 0.07311616000000003d);
        java.lang.String str21 = weightHelper0.getBMICategory(1.0721980881908124E177d, 7.311616000000002d);
        java.lang.String str24 = weightHelper0.getBMICategory(9.282967935385618E-15d, 0.7311616000000002d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 3.246900796749102E20d + "'", double18 == 3.246900796749102E20d);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
    }

    @Test
    public void test0692() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0692");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory(320000.0d, (double) (short) 0);
        java.lang.String str12 = weightHelper0.getCategory((double) 1, (double) '4');
        java.lang.String str15 = weightHelper0.getBMICategory(350000.0d, (double) 0L);
        double double18 = weightHelper0.calculateBMI(0.07311616000000003d, 1.0000000000000003E-4d);
        double double21 = weightHelper0.calculateBMI(3.4734145481057967E164d, 7.311616000000002d);
        java.lang.String str24 = weightHelper0.getBMICategory((double) (short) 100, 3.6982248520710025E14d);
        double double27 = weightHelper0.calculateBMI(187.05669248050785d, 1.1377271526897437E48d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 187.05669248050785d + "'", double18 == 187.05669248050785d);
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.0d + "'", double21 == 0.0d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertTrue("'" + double27 + "' != '" + 3.2515588680152725E47d + "'", double27 == 3.2515588680152725E47d);
    }

    @Test
    public void test0693() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0693");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 1, (double) 10);
        double double15 = weightHelper0.calculateBMI(999999.9999999997d, (double) 0L);
        java.lang.Class<?> wildcardClass16 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.0d + "'", double15 == 0.0d);
        org.junit.Assert.assertNotNull(wildcardClass16);
    }

    @Test
    public void test0694() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0694");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getCategory((double) 1, (double) '4');
        java.lang.String str12 = weightHelper0.getCategory((double) 1, (double) 100);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 100, 187.05669248050785d);
        double double18 = weightHelper0.calculateBMI(1.0379025401211599E7d, (double) 0.0f);
        java.lang.String str21 = weightHelper0.getCategory(1870566.9248050784d, 1367.686705647561d);
        double double24 = weightHelper0.calculateBMI(2.5583495150799464E7d, 7.467466806407135E-73d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 0.0d + "'", double18 == 0.0d);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 1.1409156779083211E-83d + "'", double24 == 1.1409156779083211E-83d);
    }

    @Test
    public void test0695() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0695");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        double double15 = weightHelper0.calculateBMI((double) '#', (double) (byte) 100);
        java.lang.String str18 = weightHelper0.getCategory((double) 1, (double) 100L);
        java.lang.String str21 = weightHelper0.getBMICategory((double) '#', 100000.0d);
        java.lang.String str24 = weightHelper0.getBMICategory(1.0000000000000003E-4d, 976.5625d);
        java.lang.String str27 = weightHelper0.getCategory((double) '4', 1.0E-4d);
        java.lang.String str30 = weightHelper0.getCategory(8.163265306122447E8d, 187.05669248050785d);
        java.lang.String str33 = weightHelper0.getCategory(2.5583495150799464E7d, 999.9999999999998d);
        java.lang.String str36 = weightHelper0.getCategory(52.0d, 4.2656728951799765E-46d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 816.326530612245d + "'", double15 == 816.326530612245d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Underweight" + "'", str27, "Underweight");
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "Underweight" + "'", str30, "Underweight");
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "Underweight" + "'", str33, "Underweight");
        org.junit.Assert.assertEquals("'" + str36 + "' != '" + "Underweight" + "'", str36, "Underweight");
    }

    @Test
    public void test0696() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0696");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory(999.9999999999998d, (double) (short) 100);
        java.lang.String str12 = weightHelper0.getCategory((double) (byte) 10, 1.0d);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 10, 0.07311616000000003d);
        double double18 = weightHelper0.calculateBMI((double) 10L, (double) 10.0f);
        java.lang.String str21 = weightHelper0.getCategory(4.801999999999999E-9d, 0.0027722042974172643d);
        java.lang.String str24 = weightHelper0.getCategory(7.467466806407135E-73d, (double) '4');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 999.9999999999998d + "'", double18 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
    }

    @Test
    public void test0697() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0697");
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
        java.lang.String str30 = weightHelper0.getCategory(999999.9999999997d, 5.540693623171629E-11d);
        java.lang.String str33 = weightHelper0.getBMICategory(3.6982248520710025E14d, 369.82248520710056d);
        java.lang.String str36 = weightHelper0.getBMICategory(2.2073469387755106E-7d, 9.999999999999992E13d);
        java.lang.Class<?> wildcardClass37 = weightHelper0.getClass();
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
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "Underweight" + "'", str33, "Underweight");
        org.junit.Assert.assertEquals("'" + str36 + "' != '" + "Obese" + "'", str36, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass37);
    }

    @Test
    public void test0698() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0698");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory(999.9999999999998d, (double) (short) 100);
        java.lang.String str12 = weightHelper0.getCategory((double) (byte) 10, 1.0d);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 10, 0.07311616000000003d);
        java.lang.String str18 = weightHelper0.getBMICategory(1.870566924805078E8d, (double) (byte) 1);
        java.lang.String str21 = weightHelper0.getBMICategory(1.5006250000000012E-15d, 0.5200000000000001d);
        double double24 = weightHelper0.calculateBMI(9309.47576718555d, 9309.47576718555d);
        double double27 = weightHelper0.calculateBMI(2.770653062505704E9d, 9536.743164062493d);
        java.lang.Class<?> wildcardClass28 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 1.0741743412930342d + "'", double24 == 1.0741743412930342d);
        org.junit.Assert.assertTrue("'" + double27 + "' != '" + 1.242326622058476E-11d + "'", double27 == 1.242326622058476E-11d);
        org.junit.Assert.assertNotNull(wildcardClass28);
    }

    @Test
    public void test0699() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0699");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory(320000.0d, (double) '4');
        java.lang.String str15 = weightHelper0.getBMICategory(976.5625d, 0.0d);
        java.lang.Class<?> wildcardClass16 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass16);
    }

    @Test
    public void test0700() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0700");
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
        java.lang.String str30 = weightHelper0.getBMICategory(1.3491723543310228E-36d, 5.345972853145602E-7d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 976.5625d + "'", double15 == 976.5625d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Underweight" + "'", str24, "Underweight");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Obese" + "'", str27, "Obese");
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "Obese" + "'", str30, "Obese");
    }

    @Test
    public void test0701() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0701");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        java.lang.String str9 = weightHelper0.getCategory((double) (byte) 1, (double) 0L);
        java.lang.String str12 = weightHelper0.getBMICategory(1870566.9248050784d, (double) 0.0f);
        java.lang.String str15 = weightHelper0.getCategory((double) 1, 369822.4852071004d);
        java.lang.Class<?> wildcardClass16 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass16);
    }

    @Test
    public void test0702() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0702");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory((double) '4', (double) (short) 0);
        double double9 = weightHelper0.calculateBMI((double) 1.0f, (double) '#');
        double double12 = weightHelper0.calculateBMI((double) '#', 0.9700000000000003d);
        double double15 = weightHelper0.calculateBMI(369.82248520710056d, 8.163265306122451d);
        java.lang.String str18 = weightHelper0.getBMICategory(8163265.30612245d, 2.857942574656973E-9d);
        double double21 = weightHelper0.calculateBMI(999999.9999999997d, 3.1999999999999993E7d);
        double double24 = weightHelper0.calculateBMI(9.282967935385618E-15d, 7.311616000000002d);
        double double27 = weightHelper0.calculateBMI(320000.0d, 4.7735771766009655E39d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 350000.0d + "'", double9 == 350000.0d);
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 7.918367346938779d + "'", double12 == 7.918367346938779d);
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.5968666122448982d + "'", double15 == 0.5968666122448982d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.3200000000000002d + "'", double21 == 0.3200000000000002d);
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 8.484762177977701E32d + "'", double24 == 8.484762177977701E32d);
        org.junit.Assert.assertTrue("'" + double27 + "' != '" + 4.66169646152438E32d + "'", double27 == 4.66169646152438E32d);
    }

    @Test
    public void test0703() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0703");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        java.lang.String str9 = weightHelper0.getCategory(1.5006249999999997E-9d, (double) (byte) 1);
        java.lang.String str12 = weightHelper0.getCategory((double) 10L, (double) 0L);
        java.lang.String str15 = weightHelper0.getBMICategory(1.2243145300407937E25d, (double) 1);
        java.lang.String str18 = weightHelper0.getBMICategory(55485.98803698586d, (double) '4');
        java.lang.String str21 = weightHelper0.getBMICategory(14119.380624999989d, 100.0d);
        double double24 = weightHelper0.calculateBMI(3.6982248520710025E-6d, 1.3723840243502785E-17d);
        java.lang.String str27 = weightHelper0.getCategory(5.778367781401578E37d, 0.07577933008478051d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 0.010034344990583905d + "'", double24 == 0.010034344990583905d);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Underweight" + "'", str27, "Underweight");
    }

    @Test
    public void test0704() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0704");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        double double15 = weightHelper0.calculateBMI((double) '#', (double) (byte) 100);
        java.lang.String str18 = weightHelper0.getCategory((double) (byte) 1, 0.7311616000000002d);
        java.lang.String str21 = weightHelper0.getCategory((double) 10, (double) 10.0f);
        java.lang.String str24 = weightHelper0.getBMICategory(106281.22010840676d, 2.944683879801998E11d);
        java.lang.String str27 = weightHelper0.getCategory(7.588744818790516E7d, 6.545152241309803E-19d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 816.326530612245d + "'", double15 == 816.326530612245d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Underweight" + "'", str27, "Underweight");
    }

    @Test
    public void test0705() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0705");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        java.lang.String str6 = weightHelper0.getCategory((double) '#', (double) 1L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 10.0f, (double) 10.0f);
        double double12 = weightHelper0.calculateBMI(18705.66924805078d, (double) 'a');
        java.lang.String str15 = weightHelper0.getBMICategory((double) 'a', 0.0d);
        java.lang.String str18 = weightHelper0.getCategory(3.4734145481057967E164d, 0.0d);
        java.lang.String str21 = weightHelper0.getCategory(399800.50503395044d, 5.09426524416116E183d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 0.0027722042974172643d + "'", double12 == 0.0027722042974172643d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
    }

    @Test
    public void test0706() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0706");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        java.lang.String str9 = weightHelper0.getCategory((double) (byte) 1, (double) 0L);
        java.lang.String str12 = weightHelper0.getBMICategory(1870566.9248050784d, (double) 0.0f);
        java.lang.String str15 = weightHelper0.getBMICategory(369.82248520710056d, 27040.000000000004d);
        java.lang.String str18 = weightHelper0.getBMICategory(4.141862773394946E-61d, 5.50822826956431E17d);
        double double21 = weightHelper0.calculateBMI(2.558349515079947E-23d, (double) (short) 10);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 1.5278483419965221E50d + "'", double21 == 1.5278483419965221E50d);
    }

    @Test
    public void test0707() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0707");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 1.0f, 0.0d);
        java.lang.String str18 = weightHelper0.getCategory(999.9999999999998d, (double) 0);
        double double21 = weightHelper0.calculateBMI(369.82248520710056d, 10.0d);
        java.lang.String str24 = weightHelper0.getBMICategory(8.16326530612245E-8d, 1.3012164204918623E9d);
        double double27 = weightHelper0.calculateBMI(0.1048576d, 1.178894265244995E171d);
        double double30 = weightHelper0.calculateBMI(1.117104038291527E-48d, (double) 1);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.7311616000000002d + "'", double21 == 0.7311616000000002d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertTrue("'" + double27 + "' != '" + 1.0721980881908124E177d + "'", double27 == 1.0721980881908124E177d);
        org.junit.Assert.assertTrue("'" + double30 + "' != '" + 8.013324990364622E99d + "'", double30 == 8.013324990364622E99d);
    }

    @Test
    public void test0708() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0708");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 1.0f, 0.0d);
        java.lang.String str18 = weightHelper0.getCategory(999.9999999999998d, (double) 0);
        double double21 = weightHelper0.calculateBMI((double) (byte) 100, (double) 10);
        java.lang.String str24 = weightHelper0.getCategory(1.0380989243844737E19d, 3.1999999999999993E7d);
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
    public void test0709() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0709");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(320000.0d, (double) (byte) 1);
        java.lang.String str15 = weightHelper0.getBMICategory(320000.0d, (double) (short) 10);
        java.lang.String str18 = weightHelper0.getBMICategory(1.3012164204918623E9d, 28070.194915356184d);
        java.lang.String str21 = weightHelper0.getCategory(3.698224852071007E-4d, 1.0379025401211599E7d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
    }

    @Test
    public void test0710() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0710");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        double double9 = weightHelper0.calculateBMI((double) '4', 0.7311616000000002d);
        java.lang.String str12 = weightHelper0.getBMICategory(8666.633905981493d, 1.1397726448827905E49d);
        java.lang.String str15 = weightHelper0.getCategory(2.0093149942970325E14d, 5.1784254523558475E26d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 2.7040000000000006d + "'", double9 == 2.7040000000000006d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
    }

    @Test
    public void test0711() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0711");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory((double) '4', (double) (short) 0);
        double double9 = weightHelper0.calculateBMI((double) 1.0f, (double) '#');
        java.lang.String str12 = weightHelper0.getBMICategory((double) 100, (double) 100.0f);
        java.lang.String str15 = weightHelper0.getBMICategory(52.0d, 976.5625d);
        java.lang.String str18 = weightHelper0.getBMICategory(3.246900796749102E20d, 1.870566924805078E8d);
        // The following exception was thrown during execution in test generation
        try {
            double double21 = weightHelper0.calculateBMI(0.0d, 319999.9999999999d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 350000.0d + "'", double9 == 350000.0d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
    }

    @Test
    public void test0712() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0712");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        java.lang.String str6 = weightHelper0.getCategory((double) '#', (double) 1L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 10.0f, (double) 10.0f);
        double double12 = weightHelper0.calculateBMI(18705.66924805078d, (double) 'a');
        java.lang.String str15 = weightHelper0.getCategory(2.7040000000000006d, (double) (short) 0);
        java.lang.String str18 = weightHelper0.getBMICategory((double) 10L, 1.5237821702778677E-40d);
        java.lang.String str21 = weightHelper0.getCategory(187.05669248050785d, 0.0d);
        java.lang.Class<?> wildcardClass22 = weightHelper0.getClass();
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 0.0027722042974172643d + "'", double12 == 0.0027722042974172643d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass22);
    }

    @Test
    public void test0713() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0713");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI((double) (short) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory((double) 1L, 0.5200000000000001d);
        java.lang.String str12 = weightHelper0.getBMICategory(0.5968666122448982d, 5.345972853145602E-7d);
        java.lang.String str15 = weightHelper0.getCategory(3.4990206201747237E24d, 0.10000000000000003d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
    }

    @Test
    public void test0714() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0714");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(320000.0d, (double) (byte) 1);
        java.lang.String str15 = weightHelper0.getCategory(3.4990206201747274E8d, (double) 100);
        java.lang.String str18 = weightHelper0.getCategory(1.0E-4d, 10.0d);
        double double21 = weightHelper0.calculateBMI(1.0d, 1.117104038291527E-48d);
        java.lang.String str24 = weightHelper0.getBMICategory(4.66169646152438E32d, 2.2196885480120773E-78d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 1.117104038291527E-44d + "'", double21 == 1.117104038291527E-44d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Underweight" + "'", str24, "Underweight");
    }

    @Test
    public void test0715() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0715");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        double double15 = weightHelper0.calculateBMI((double) '#', (double) (byte) 100);
        double double18 = weightHelper0.calculateBMI((double) (byte) 100, 0.1048576d);
        double double21 = weightHelper0.calculateBMI(5.50822826956431E17d, 320000.0d);
        java.lang.Class<?> wildcardClass22 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 816.326530612245d + "'", double15 == 816.326530612245d);
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 0.1048576d + "'", double18 == 0.1048576d);
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 1.0546931338535656E-26d + "'", double21 == 1.0546931338535656E-26d);
        org.junit.Assert.assertNotNull(wildcardClass22);
    }

    @Test
    public void test0716() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0716");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(320000.0d, (double) (byte) 1);
        java.lang.String str15 = weightHelper0.getCategory(3.4990206201747274E8d, (double) 100);
        java.lang.String str18 = weightHelper0.getBMICategory(8.163265306122451d, (double) 10L);
        java.lang.String str21 = weightHelper0.getBMICategory(1.0379025401211599E7d, 4.288700076094618E-7d);
        double double24 = weightHelper0.calculateBMI(0.5200000000000001d, 1.0741743412930342d);
        java.lang.String str27 = weightHelper0.getCategory(9.309475767185547E9d, 1.2256858537405404E-11d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 39725.382444268995d + "'", double24 == 39725.382444268995d);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Underweight" + "'", str27, "Underweight");
    }

    @Test
    public void test0717() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0717");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        double double6 = weightHelper0.calculateBMI(999.9999999999998d, (double) '4');
        java.lang.String str9 = weightHelper0.getBMICategory(1.0303509615323316E8d, (double) (short) 0);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.5200000000000001d + "'", double6 == 0.5200000000000001d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
    }

    @Test
    public void test0718() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0718");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 1.0f, 0.0d);
        java.lang.String str18 = weightHelper0.getCategory(999.9999999999998d, (double) 0);
        double double21 = weightHelper0.calculateBMI(369.82248520710056d, 10.0d);
        java.lang.String str24 = weightHelper0.getCategory(1.0E-4d, 0.1048576d);
        double double27 = weightHelper0.calculateBMI((double) (byte) 10, 100000.0d);
        java.lang.String str30 = weightHelper0.getBMICategory(1526.993408004146d, 0.3200000000000002d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.7311616000000002d + "'", double21 == 0.7311616000000002d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertTrue("'" + double27 + "' != '" + 9999999.999999998d + "'", double27 == 9999999.999999998d);
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "Underweight" + "'", str30, "Underweight");
    }

    @Test
    public void test0719() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0719");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI((double) (short) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100L, 0.07311616000000003d);
        java.lang.String str12 = weightHelper0.getBMICategory(816.326530612245d, 1.0000000000000003E-4d);
        double double15 = weightHelper0.calculateBMI(8.163265306122447E8d, (double) 1.0f);
        java.lang.String str18 = weightHelper0.getCategory(791.8367346938777d, 6.545152241309803E-19d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str21 = weightHelper0.getBMICategory((double) (-1L), 220734.6938775509d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 1.5006250000000007E-14d + "'", double15 == 1.5006250000000007E-14d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
    }

    @Test
    public void test0720() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0720");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        java.lang.String str9 = weightHelper0.getCategory((double) (byte) 1, (double) 0L);
        java.lang.String str12 = weightHelper0.getCategory(14119.380624999989d, 0.0d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
    }

    @Test
    public void test0721() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0721");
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
        java.lang.String str33 = weightHelper0.getBMICategory(4.49702797099099E-9d, 1.5006249999999997E-9d);
        java.lang.Class<?> wildcardClass34 = weightHelper0.getClass();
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
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "Obese" + "'", str33, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass34);
    }

    @Test
    public void test0722() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0722");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory((double) '4', (double) (short) 0);
        java.lang.String str9 = weightHelper0.getCategory((double) 100L, (double) 10);
        java.lang.String str12 = weightHelper0.getCategory((double) 10L, 0.0d);
        java.lang.String str15 = weightHelper0.getCategory((double) (short) 1, (double) (byte) 0);
        java.lang.String str18 = weightHelper0.getBMICategory(0.003200000000000001d, (double) 10);
        java.lang.String str21 = weightHelper0.getCategory(Double.POSITIVE_INFINITY, 0.005345972853145603d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
    }

    @Test
    public void test0723() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0723");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory((double) (byte) 100, (double) 'a');
        java.lang.String str15 = weightHelper0.getCategory(8.163265306122451d, (double) (byte) 1);
        java.lang.String str18 = weightHelper0.getCategory(4.288700076094618E-7d, 0.6343571179135915d);
        double double21 = weightHelper0.calculateBMI(1.5538251515789195E34d, 9999.999999999998d);
        double double24 = weightHelper0.calculateBMI(2.0896178655943136E-43d, 4.160039073811791E-17d);
        double double27 = weightHelper0.calculateBMI(8.071671046635121E-82d, 5.689630136226775E-10d);
        java.lang.String str30 = weightHelper0.getBMICategory(1.117104038291527E-48d, (double) (short) 100);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 4.141862773394946E-61d + "'", double21 == 4.141862773394946E-61d);
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 9.527164509652061E72d + "'", double24 == 9.527164509652061E72d);
        org.junit.Assert.assertTrue("'" + double27 + "' != '" + 8.732872643376933E156d + "'", double27 == 8.732872643376933E156d);
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "Obese" + "'", str30, "Obese");
    }

    @Test
    public void test0724() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0724");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 1.0f, 0.0d);
        java.lang.String str18 = weightHelper0.getCategory(999.9999999999998d, (double) 0);
        double double21 = weightHelper0.calculateBMI((double) 'a', (double) 0L);
        java.lang.String str24 = weightHelper0.getCategory(52.0d, (double) ' ');
        java.lang.String str27 = weightHelper0.getBMICategory(1.5278483419965221E50d, 2.3740091815923476E16d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.0d + "'", double21 == 0.0d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Underweight" + "'", str27, "Underweight");
    }

    @Test
    public void test0725() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0725");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 'a', (double) (byte) 1);
        double double18 = weightHelper0.calculateBMI((double) 'a', 0.5968666122448982d);
        double double21 = weightHelper0.calculateBMI(11.882499999999997d, 3.6982248520710055d);
        java.lang.Class<?> wildcardClass22 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 0.6343571179135915d + "'", double18 == 0.6343571179135915d);
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 261.9254307460818d + "'", double21 == 261.9254307460818d);
        org.junit.Assert.assertNotNull(wildcardClass22);
    }

    @Test
    public void test0726() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0726");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        double double9 = weightHelper0.calculateBMI((double) '4', (double) 100);
        java.lang.String str12 = weightHelper0.getBMICategory(100000.0d, (double) 0L);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 1, (double) 10);
        java.lang.String str18 = weightHelper0.getBMICategory(1500.624999999999d, 0.0d);
        java.lang.String str21 = weightHelper0.getCategory(1.5237821702778677E-40d, 9.999999999999994E7d);
        // The following exception was thrown during execution in test generation
        try {
            double double24 = weightHelper0.calculateBMI((double) (-1), (double) (byte) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 369.82248520710056d + "'", double9 == 369.82248520710056d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
    }

    @Test
    public void test0727() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0727");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 1.0f, 0.0d);
        java.lang.String str18 = weightHelper0.getCategory(999.9999999999998d, (double) 0);
        double double21 = weightHelper0.calculateBMI(369.82248520710056d, 10.0d);
        java.lang.String str24 = weightHelper0.getCategory(1.0E-4d, 0.1048576d);
        java.lang.String str27 = weightHelper0.getCategory(18705.66924805078d, 2.5583495150799464E7d);
        java.lang.String str30 = weightHelper0.getCategory(1.3012164204918623E9d, 27040.000000000004d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.7311616000000002d + "'", double21 == 0.7311616000000002d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Obese" + "'", str27, "Obese");
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "Underweight" + "'", str30, "Underweight");
    }

    @Test
    public void test0728() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0728");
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
        // The following exception was thrown during execution in test generation
        try {
            double double30 = weightHelper0.calculateBMI((double) 0, 81632.65306122448d);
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
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.7311616000000002d + "'", double21 == 0.7311616000000002d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Underweight" + "'", str27, "Underweight");
    }

    @Test
    public void test0729() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0729");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        java.lang.String str6 = weightHelper0.getBMICategory((double) 10L, (double) 100.0f);
        java.lang.String str9 = weightHelper0.getCategory((double) (short) 10, (double) 0);
        java.lang.String str12 = weightHelper0.getBMICategory(5.1784254523558475E22d, 2.5583495150799464E7d);
        java.lang.String str15 = weightHelper0.getBMICategory(4.7611907861170415E103d, (double) 10L);
        double double18 = weightHelper0.calculateBMI(3.337860107421876E25d, 8.163265306122455E-16d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Obese" + "'", str6, "Obese");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 7.327024591593503E-63d + "'", double18 == 7.327024591593503E-63d);
    }

    @Test
    public void test0730() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0730");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI(1870566.9248050784d, 1.0d);
        double double9 = weightHelper0.calculateBMI((double) 100.0f, 350000.0d);
        java.lang.Class<?> wildcardClass10 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 2.857942574656973E-9d + "'", double6 == 2.857942574656973E-9d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 350000.0d + "'", double9 == 350000.0d);
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test0731() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0731");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        double double15 = weightHelper0.calculateBMI((double) '#', (double) (byte) 100);
        java.lang.String str18 = weightHelper0.getCategory((double) 1, (double) 100L);
        java.lang.String str21 = weightHelper0.getBMICategory((double) (byte) 10, (double) 10.0f);
        double double24 = weightHelper0.calculateBMI(1870566.9248050784d, 0.0d);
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
    public void test0732() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0732");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory((double) '4', (double) (short) 0);
        java.lang.String str9 = weightHelper0.getCategory((double) 100L, (double) 10);
        java.lang.String str12 = weightHelper0.getCategory((double) 10L, 0.0d);
        java.lang.String str15 = weightHelper0.getCategory((double) (short) 1, (double) (byte) 0);
        java.lang.String str18 = weightHelper0.getBMICategory(152699.34080041456d, 27040.000000000004d);
        double double21 = weightHelper0.calculateBMI(0.7311616000000002d, 1.5237821702778677E-40d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 2.850336528329479E-36d + "'", double21 == 2.850336528329479E-36d);
    }

    @Test
    public void test0733() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0733");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        java.lang.String str6 = weightHelper0.getBMICategory(0.1048576d, 0.0d);
        double double9 = weightHelper0.calculateBMI(8.16326530612245E-8d, 1.1130592235183502E42d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str12 = weightHelper0.getBMICategory(3.908770064862507E-6d, (double) (-1));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 1.670284497292224E60d + "'", double9 == 1.670284497292224E60d);
    }

    @Test
    public void test0734() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0734");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 'a', (double) (byte) 1);
        double double18 = weightHelper0.calculateBMI((double) 10L, (double) 100L);
        java.lang.String str21 = weightHelper0.getCategory((double) ' ', 0.0d);
        java.lang.String str24 = weightHelper0.getCategory(220734.6938775509d, 9999999.999999998d);
        // The following exception was thrown during execution in test generation
        try {
            double double27 = weightHelper0.calculateBMI((double) (byte) 0, 1.3048213212910569E-37d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 9999.999999999998d + "'", double18 == 9999.999999999998d);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Underweight" + "'", str24, "Underweight");
    }

    @Test
    public void test0735() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0735");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 1.0f, 0.0d);
        java.lang.String str18 = weightHelper0.getCategory(999.9999999999998d, (double) 0);
        double double21 = weightHelper0.calculateBMI((double) (byte) 100, (double) 10);
        java.lang.String str24 = weightHelper0.getBMICategory(999.9999999999998d, (double) (byte) 0);
        java.lang.String str27 = weightHelper0.getBMICategory(7.918367346938779d, 3.246900796749102E20d);
        double double30 = weightHelper0.calculateBMI(1367.686705647561d, (double) 100L);
        java.lang.String str33 = weightHelper0.getBMICategory(3.337860107421876E29d, 5.537949004255821E-63d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 10.0d + "'", double21 == 10.0d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Underweight" + "'", str24, "Underweight");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Obese" + "'", str27, "Obese");
        org.junit.Assert.assertTrue("'" + double30 + "' != '" + 0.5345972853145603d + "'", double30 == 0.5345972853145603d);
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "Underweight" + "'", str33, "Underweight");
    }

    @Test
    public void test0736() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0736");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory((double) (byte) 100, (double) 'a');
        java.lang.String str15 = weightHelper0.getCategory(8.163265306122451d, (double) (byte) 1);
        java.lang.String str18 = weightHelper0.getCategory(4.288700076094618E-7d, 0.6343571179135915d);
        double double21 = weightHelper0.calculateBMI(1.5538251515789195E34d, 9999.999999999998d);
        java.lang.String str24 = weightHelper0.getCategory(9.999999999999994E7d, (double) (byte) 10);
        java.lang.String str27 = weightHelper0.getCategory(0.5200000000000001d, 28070.194915356184d);
        java.lang.Class<?> wildcardClass28 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 4.141862773394946E-61d + "'", double21 == 4.141862773394946E-61d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Underweight" + "'", str24, "Underweight");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Obese" + "'", str27, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass28);
    }

    @Test
    public void test0737() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0737");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getCategory((double) 1, (double) '4');
        double double12 = weightHelper0.calculateBMI(9999.999999999998d, (double) 1);
        java.lang.String str15 = weightHelper0.getCategory(8163265.30612245d, 3.246900796749102E20d);
        java.lang.String str18 = weightHelper0.getCategory(1.9418335126293247E21d, (double) ' ');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.0000000000000003E-4d + "'", double12 == 1.0000000000000003E-4d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
    }

    @Test
    public void test0738() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0738");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        java.lang.String str6 = weightHelper0.getBMICategory((double) 10L, (double) 100.0f);
        double double9 = weightHelper0.calculateBMI(0.9700000000000003d, 976.5625d);
        java.lang.String str12 = weightHelper0.getCategory(5.537949004255821E-63d, 4.283901786192272E-98d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Obese" + "'", str6, "Obese");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 1.0379025401211599E7d + "'", double9 == 1.0379025401211599E7d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
    }

    @Test
    public void test0739() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0739");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory(320000.0d, (double) (short) 0);
        java.lang.String str12 = weightHelper0.getCategory((double) 1, (double) '4');
        java.lang.String str15 = weightHelper0.getCategory(0.5200000000000001d, (double) 1.0f);
        java.lang.String str18 = weightHelper0.getCategory((double) 1, 8.16326530612245E-8d);
        double double21 = weightHelper0.calculateBMI(9.309475767185547E9d, 1.5538251515789195E34d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 1.792881952134275E18d + "'", double21 == 1.792881952134275E18d);
    }

    @Test
    public void test0740() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0740");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI((double) (short) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) (byte) 100, (double) (short) 10);
        java.lang.String str12 = weightHelper0.getCategory(369.82248520710056d, (double) 10L);
        java.lang.String str15 = weightHelper0.getBMICategory((double) '4', 8.163265306122447E8d);
        java.lang.String str18 = weightHelper0.getCategory(4.49702797099099E-9d, 9.765625E-6d);
        double double21 = weightHelper0.calculateBMI(1.178894265244995E171d, 28070.194915356184d);
        java.lang.Class<?> wildcardClass22 = weightHelper0.getClass();
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.0d + "'", double21 == 0.0d);
        org.junit.Assert.assertNotNull(wildcardClass22);
    }

    @Test
    public void test0741() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0741");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        java.lang.String str9 = weightHelper0.getCategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory(8.163265306122447E8d, 7.918367346938779d);
        java.lang.String str15 = weightHelper0.getBMICategory(27040.000000000004d, 2.2073469387755106E-7d);
        java.lang.String str18 = weightHelper0.getBMICategory(5.345972853145602E-7d, 0.0d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
    }

    @Test
    public void test0742() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0742");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory(320000.0d, (double) '4');
        java.lang.String str15 = weightHelper0.getBMICategory(976.5625d, 0.0d);
        java.lang.String str18 = weightHelper0.getBMICategory(350000.0d, 0.003200000000000001d);
        java.lang.String str21 = weightHelper0.getCategory(7.140250000000002E-11d, 0.1048576d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
    }

    @Test
    public void test0743() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0743");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 1.0f, 0.0d);
        java.lang.String str18 = weightHelper0.getCategory(999.9999999999998d, (double) 0);
        double double21 = weightHelper0.calculateBMI((double) 'a', (double) 0L);
        java.lang.String str24 = weightHelper0.getCategory(52.0d, (double) ' ');
        java.lang.String str27 = weightHelper0.getBMICategory(5.1784254523558475E22d, (double) 1.0f);
        java.lang.String str30 = weightHelper0.getCategory(7.311616000000001E-6d, 976.5625d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.0d + "'", double21 == 0.0d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Underweight" + "'", str27, "Underweight");
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "Obese" + "'", str30, "Obese");
    }

    @Test
    public void test0744() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0744");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory((double) '4', (double) (short) 0);
        double double9 = weightHelper0.calculateBMI((double) 1.0f, (double) '#');
        java.lang.String str12 = weightHelper0.getBMICategory((double) 100, (double) 100.0f);
        java.lang.String str15 = weightHelper0.getBMICategory(0.7311616000000002d, (double) (byte) 0);
        double double18 = weightHelper0.calculateBMI(0.005345972853145605d, 841.5737428992218d);
        java.lang.String str21 = weightHelper0.getBMICategory(2.7683721890332596E24d, (double) (short) 0);
        double double24 = weightHelper0.calculateBMI(1.3048213212910569E-37d, 2.3740091815923527E7d);
        double double27 = weightHelper0.calculateBMI(8.163265306122447E8d, 1.2153549126237057E173d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 350000.0d + "'", double9 == 350000.0d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 2.944683879801998E11d + "'", double18 == 2.944683879801998E11d);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 1.3943773032839636E85d + "'", double24 == 1.3943773032839636E85d);
        org.junit.Assert.assertTrue("'" + double27 + "' != '" + 1.823791965755949E159d + "'", double27 == 1.823791965755949E159d);
    }

    @Test
    public void test0745() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0745");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        java.lang.String str6 = weightHelper0.getBMICategory((double) (byte) 10, 100000.0d);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 1, (double) 'a');
        java.lang.String str12 = weightHelper0.getBMICategory(5.543439602326208E40d, 1801915.8683881708d);
        java.lang.String str15 = weightHelper0.getBMICategory(1.187271801776517E18d, 8.732872643376933E156d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Obese" + "'", str6, "Obese");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
    }

    @Test
    public void test0746() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0746");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        java.lang.String str6 = weightHelper0.getCategory((double) '#', (double) 1L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 10.0f, (double) 10.0f);
        double double12 = weightHelper0.calculateBMI(8163265.30612245d, (double) 10.0f);
        java.lang.String str15 = weightHelper0.getBMICategory(1367.686705647561d, 1.2153549126237056E177d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.5006249999999997E-9d + "'", double12 == 1.5006249999999997E-9d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
    }

    @Test
    public void test0747() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0747");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory((double) '4', (double) (short) 0);
        java.lang.String str9 = weightHelper0.getCategory((double) 100L, (double) 10);
        double double12 = weightHelper0.calculateBMI(0.7311616000000002d, 1.870566924805078E8d);
        double double15 = weightHelper0.calculateBMI((double) '#', 187.05669248050785d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str18 = weightHelper0.getBMICategory((double) (byte) 0, 5.537949004255821E-63d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 3.4990206201747266E12d + "'", double12 == 3.4990206201747266E12d);
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 1526.993408004146d + "'", double15 == 1526.993408004146d);
    }

    @Test
    public void test0748() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0748");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        java.lang.String str6 = weightHelper0.getBMICategory((double) 10L, (double) 100.0f);
        java.lang.String str9 = weightHelper0.getCategory((double) (short) 10, (double) 0);
        java.lang.String str12 = weightHelper0.getBMICategory(3.4990206201747237E24d, 1870566.9248050782d);
        java.lang.String str15 = weightHelper0.getBMICategory(1.5913157778326414E102d, 3.668989045820334E32d);
        java.lang.String str18 = weightHelper0.getCategory(1.2153549126237057E173d, 999999.9999999997d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Obese" + "'", str6, "Obese");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
    }

    @Test
    public void test0749() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0749");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(369.82248520710056d, (double) (short) 0);
        java.lang.String str6 = weightHelper0.getBMICategory((double) 100L, 0.0d);
        java.lang.String str9 = weightHelper0.getCategory(9999.999999999998d, 3.337860107421876E25d);
        java.lang.Class<?> wildcardClass10 = weightHelper0.getClass();
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 0.0d + "'", double3 == 0.0d);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test0750() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0750");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(10.0d, (double) (byte) 100);
        java.lang.String str15 = weightHelper0.getCategory((double) 'a', (double) (short) 100);
        double double18 = weightHelper0.calculateBMI(1.5006249999999997E-9d, 0.07311616000000003d);
        double double21 = weightHelper0.calculateBMI(1367.686705647561d, 1367.686705647561d);
        java.lang.String str24 = weightHelper0.getCategory(4.288700076094618E-7d, 350000.0d);
        java.lang.String str27 = weightHelper0.getBMICategory(1.8029247261338664E-20d, (double) 1L);
        java.lang.String str30 = weightHelper0.getCategory(2.3740091815923476E16d, 6.308470793365274E-20d);
        java.lang.Class<?> wildcardClass31 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 3.246900796749102E20d + "'", double18 == 3.246900796749102E20d);
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 7.311616000000002d + "'", double21 == 7.311616000000002d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Obese" + "'", str27, "Obese");
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "Underweight" + "'", str30, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass31);
    }

    @Test
    public void test0751() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0751");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(320000.0d, (double) (byte) 1);
        java.lang.String str15 = weightHelper0.getCategory(3.4990206201747274E8d, (double) 100);
        java.lang.String str18 = weightHelper0.getCategory(0.0027722042974172643d, 0.6343571179135915d);
        java.lang.String str21 = weightHelper0.getBMICategory((double) 10, 3.6982248520710055d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
    }

    @Test
    public void test0752() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0752");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(320000.0d, (double) (byte) 1);
        java.lang.String str15 = weightHelper0.getCategory(3.4990206201747274E8d, (double) 100);
        java.lang.String str18 = weightHelper0.getBMICategory(8.163265306122451d, (double) 10L);
        java.lang.String str21 = weightHelper0.getBMICategory(1.0379025401211599E7d, 4.288700076094618E-7d);
        java.lang.String str24 = weightHelper0.getBMICategory(9.999999999999992E13d, 1.802924726133865E-8d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Underweight" + "'", str24, "Underweight");
    }

    @Test
    public void test0753() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0753");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        java.lang.String str6 = weightHelper0.getCategory((double) ' ', (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(8666.633905981493d, 8666.633905981493d);
        java.lang.Class<?> wildcardClass10 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Obese" + "'", str6, "Obese");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test0754() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0754");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(10.0d, (double) (byte) 100);
        double double15 = weightHelper0.calculateBMI(0.07311616000000003d, (double) (byte) 0);
        double double18 = weightHelper0.calculateBMI((double) (byte) 1, 816.326530612245d);
        double double21 = weightHelper0.calculateBMI(2.5583495150799443E23d, 7.311616000000001E-6d);
        double double24 = weightHelper0.calculateBMI(2.868457631968686E-84d, 100.0d);
        double double27 = weightHelper0.calculateBMI(5.873512680977473E79d, 173827.4543881453d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str30 = weightHelper0.getCategory(0.0d, 0.0d);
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
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 1.117104038291527E-48d + "'", double21 == 1.117104038291527E-48d);
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 1.2153549126237057E173d + "'", double24 == 1.2153549126237057E173d);
        org.junit.Assert.assertTrue("'" + double27 + "' != '" + 5.038746955216611E-151d + "'", double27 == 5.038746955216611E-151d);
    }

    @Test
    public void test0755() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0755");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 100L, (double) 0);
        java.lang.String str18 = weightHelper0.getCategory((double) (byte) 100, 0.0d);
        double double21 = weightHelper0.calculateBMI(1.8039341487194443E-38d, 5.1784254523558475E22d);
        java.lang.Class<?> wildcardClass22 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 1.5913157778326414E102d + "'", double21 == 1.5913157778326414E102d);
        org.junit.Assert.assertNotNull(wildcardClass22);
    }

    @Test
    public void test0756() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0756");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(10.0d, (double) (byte) 100);
        double double15 = weightHelper0.calculateBMI(0.07311616000000003d, (double) (byte) 0);
        double double18 = weightHelper0.calculateBMI((double) (byte) 1, 816.326530612245d);
        double double21 = weightHelper0.calculateBMI(9999.999999999998d, (double) ' ');
        java.lang.String str24 = weightHelper0.getCategory(1.0E-4d, 3.4990206201747237E24d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str27 = weightHelper0.getBMICategory(4.283901786192272E-98d, (double) (short) -1);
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
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
    }

    @Test
    public void test0757() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0757");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 1.0f, 0.0d);
        java.lang.String str18 = weightHelper0.getCategory(999.9999999999998d, (double) 0);
        double double21 = weightHelper0.calculateBMI((double) 'a', (double) 0L);
        java.lang.String str24 = weightHelper0.getCategory(320000.0d, (double) (byte) 10);
        java.lang.String str27 = weightHelper0.getBMICategory(1.1130592235183502E42d, 2.2196885480120773E-78d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.0d + "'", double21 == 0.0d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Underweight" + "'", str24, "Underweight");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Underweight" + "'", str27, "Underweight");
    }

    @Test
    public void test0758() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0758");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        java.lang.String str6 = weightHelper0.getBMICategory((double) 10L, (double) 100.0f);
        double double9 = weightHelper0.calculateBMI((double) '4', 2.7039999999999984E13d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Obese" + "'", str6, "Obese");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 9.999999999999994E13d + "'", double9 == 9.999999999999994E13d);
    }

    @Test
    public void test0759() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0759");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI((double) (short) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100L, 0.07311616000000003d);
        double double12 = weightHelper0.calculateBMI(0.0027722042974172643d, (double) 1);
        double double15 = weightHelper0.calculateBMI(1.3943773032839636E85d, 100.0d);
        java.lang.String str18 = weightHelper0.getBMICategory(3.9221947319697356E-26d, (double) (byte) 10);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.3012164204918623E9d + "'", double12 == 1.3012164204918623E9d);
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 5.143270786671406E-165d + "'", double15 == 5.143270786671406E-165d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
    }

    @Test
    public void test0760() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0760");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        double double12 = weightHelper0.calculateBMI(100.0d, (double) 1L);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 'a', 0.0d);
        java.lang.String str18 = weightHelper0.getBMICategory((double) 10L, 0.7311616000000002d);
        java.lang.String str21 = weightHelper0.getBMICategory((double) '4', 2.7040000000000006d);
        java.lang.String str24 = weightHelper0.getBMICategory(3.9087700648625036E-6d, 0.005058012964672932d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str27 = weightHelper0.getCategory(0.0d, (double) 100L);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.0d + "'", double12 == 1.0d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
    }

    @Test
    public void test0761() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0761");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(10.0d, (double) (byte) 100);
        java.lang.String str15 = weightHelper0.getCategory((double) 'a', (double) (short) 100);
        java.lang.String str18 = weightHelper0.getCategory(1.5006250000000012E-15d, 1.2243145300407938E21d);
        java.lang.Class<?> wildcardClass19 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass19);
    }

    @Test
    public void test0762() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0762");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI(1870566.9248050784d, 1.0d);
        double double9 = weightHelper0.calculateBMI((double) '#', 220734.6938775509d);
        java.lang.String str12 = weightHelper0.getBMICategory(8.484762177977701E32d, 2.3384545449153162E-7d);
        java.lang.Class<?> wildcardClass13 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 2.857942574656973E-9d + "'", double6 == 2.857942574656973E-9d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 1801915.8683881708d + "'", double9 == 1801915.8683881708d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test0763() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0763");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        double double15 = weightHelper0.calculateBMI((double) '#', (double) (byte) 100);
        java.lang.String str18 = weightHelper0.getCategory((double) 1, (double) 100L);
        java.lang.String str21 = weightHelper0.getBMICategory((double) (byte) 10, (double) 10.0f);
        java.lang.String str24 = weightHelper0.getCategory(5.50822826956431E17d, 1.2153549126237056E177d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 816.326530612245d + "'", double15 == 816.326530612245d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
    }

    @Test
    public void test0764() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0764");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        double double9 = weightHelper0.calculateBMI((double) '4', 0.7311616000000002d);
        java.lang.String str12 = weightHelper0.getBMICategory(1.0E12d, 1.0E-4d);
        java.lang.String str15 = weightHelper0.getBMICategory(10.0d, 3.246900796749102E20d);
        java.lang.String str18 = weightHelper0.getBMICategory(0.005345972853145603d, 9.999999999999992E13d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 2.7040000000000006d + "'", double9 == 2.7040000000000006d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
    }

    @Test
    public void test0765() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0765");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory((double) '4', (double) (short) 0);
        double double9 = weightHelper0.calculateBMI((double) 1.0f, (double) '#');
        double double12 = weightHelper0.calculateBMI((double) '#', 0.9700000000000003d);
        double double15 = weightHelper0.calculateBMI(369.82248520710056d, 8.163265306122451d);
        java.lang.String str18 = weightHelper0.getBMICategory(2125.146002715296d, 0.0d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 350000.0d + "'", double9 == 350000.0d);
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 7.918367346938779d + "'", double12 == 7.918367346938779d);
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.5968666122448982d + "'", double15 == 0.5968666122448982d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
    }

    @Test
    public void test0766() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0766");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI(1870566.9248050784d, 1.0d);
        double double9 = weightHelper0.calculateBMI((double) '#', 220734.6938775509d);
        java.lang.String str12 = weightHelper0.getBMICategory(8.484762177977701E32d, 2.3384545449153162E-7d);
        double double15 = weightHelper0.calculateBMI(0.005345972853145603d, 0.5968666122448982d);
        java.lang.Class<?> wildcardClass16 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 2.857942574656973E-9d + "'", double6 == 2.857942574656973E-9d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 1801915.8683881708d + "'", double9 == 1801915.8683881708d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 2.0884485837387323E8d + "'", double15 == 2.0884485837387323E8d);
        org.junit.Assert.assertNotNull(wildcardClass16);
    }

    @Test
    public void test0767() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0767");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        java.lang.String str6 = weightHelper0.getBMICategory((double) 10L, (double) 100.0f);
        double double9 = weightHelper0.calculateBMI(0.9700000000000003d, 976.5625d);
        java.lang.Class<?> wildcardClass10 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Obese" + "'", str6, "Obese");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 1.0379025401211599E7d + "'", double9 == 1.0379025401211599E7d);
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test0768() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0768");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory((double) '4', (double) (short) 0);
        double double9 = weightHelper0.calculateBMI((double) 1.0f, (double) '#');
        java.lang.String str12 = weightHelper0.getBMICategory((double) 1, 8.163265306122451d);
        java.lang.String str15 = weightHelper0.getCategory(1870566.9248050777d, 1.1377271526897437E48d);
        java.lang.String str18 = weightHelper0.getCategory(0.010000000000000004d, 369822.4852071004d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 350000.0d + "'", double9 == 350000.0d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
    }

    @Test
    public void test0769() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0769");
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
        double double30 = weightHelper0.calculateBMI(1.5006250000000007E-14d, 7.140250000000002E-11d);
        double double33 = weightHelper0.calculateBMI(0.5200000000000001d, (double) (short) 1);
        java.lang.String str36 = weightHelper0.getCategory(5.1784254523558475E26d, 1.0000000000000003E-4d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.7311616000000002d + "'", double21 == 0.7311616000000002d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertTrue("'" + double27 + "' != '" + 8.163265306122447E8d + "'", double27 == 8.163265306122447E8d);
        org.junit.Assert.assertTrue("'" + double30 + "' != '" + 3.1708015593252895E21d + "'", double30 == 3.1708015593252895E21d);
        org.junit.Assert.assertTrue("'" + double33 + "' != '" + 36982.24852071004d + "'", double33 == 36982.24852071004d);
        org.junit.Assert.assertEquals("'" + str36 + "' != '" + "Underweight" + "'", str36, "Underweight");
    }

    @Test
    public void test0770() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0770");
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
        double double30 = weightHelper0.calculateBMI(220734.6938775509d, 0.0027722042974172643d);
        java.lang.Class<?> wildcardClass31 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.0d + "'", double15 == 0.0d);
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 8163265.30612245d + "'", double18 == 8163265.30612245d);
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.003200000000000001d + "'", double21 == 0.003200000000000001d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Obese" + "'", str27, "Obese");
        org.junit.Assert.assertTrue("'" + double30 + "' != '" + 5.689630136226775E-10d + "'", double30 == 5.689630136226775E-10d);
        org.junit.Assert.assertNotNull(wildcardClass31);
    }

    @Test
    public void test0771() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0771");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        double double15 = weightHelper0.calculateBMI((double) '#', (double) (byte) 100);
        java.lang.String str18 = weightHelper0.getCategory((double) 1, (double) 100L);
        java.lang.String str21 = weightHelper0.getBMICategory((double) '#', 100000.0d);
        java.lang.String str24 = weightHelper0.getBMICategory(1.0000000000000003E-4d, 976.5625d);
        java.lang.String str27 = weightHelper0.getCategory((double) '4', 1.0E-4d);
        java.lang.String str30 = weightHelper0.getCategory(8.163265306122447E8d, 187.05669248050785d);
        java.lang.String str33 = weightHelper0.getCategory(0.10000000000000003d, 9.999999999999992E13d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 816.326530612245d + "'", double15 == 816.326530612245d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Underweight" + "'", str27, "Underweight");
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "Underweight" + "'", str30, "Underweight");
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "Obese" + "'", str33, "Obese");
    }

    @Test
    public void test0772() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0772");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(369.82248520710056d, (double) (short) 0);
        java.lang.String str6 = weightHelper0.getBMICategory((double) 100L, 0.0d);
        java.lang.String str9 = weightHelper0.getCategory(2660.594714277693d, 1870566.9248050777d);
        java.lang.Class<?> wildcardClass10 = weightHelper0.getClass();
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 0.0d + "'", double3 == 0.0d);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test0773() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0773");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        double double9 = weightHelper0.calculateBMI(1.0000000000000003E-4d, 1.8029247261338664E-20d);
        java.lang.String str12 = weightHelper0.getCategory(100.0d, 7.918367346938779d);
        double double15 = weightHelper0.calculateBMI(3.9087700648625036E-6d, 0.0d);
        double double18 = weightHelper0.calculateBMI(1.8029247261338664E-20d, 2.3740091815923476E16d);
        java.lang.String str21 = weightHelper0.getBMICategory(1.5237821702778677E-40d, 5.540693623171629E-11d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 1.802924726133865E-8d + "'", double9 == 1.802924726133865E-8d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.0d + "'", double15 == 0.0d);
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 7.30343560673393E59d + "'", double18 == 7.30343560673393E59d);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
    }

    @Test
    public void test0774() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0774");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI(320000.0d, 100.0d);
        double double9 = weightHelper0.calculateBMI(1367.686705647561d, 1.0379025401211599E7d);
        double double12 = weightHelper0.calculateBMI(2.7040000000000006d, 55485.98803698586d);
        double double15 = weightHelper0.calculateBMI(1.2243145300407938E21d, 2.7040000000000006d);
        java.lang.String str18 = weightHelper0.getCategory(3.627125991980393d, 1.8019158683881721E-6d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 9.765625E-6d + "'", double6 == 9.765625E-6d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 55485.98803698586d + "'", double9 == 55485.98803698586d);
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 7.588744818790516E7d + "'", double12 == 7.588744818790516E7d);
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 1.8039341487194443E-38d + "'", double15 == 1.8039341487194443E-38d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
    }

    @Test
    public void test0775() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0775");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        java.lang.String str6 = weightHelper0.getCategory((double) '#', (double) 1L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 10.0f, (double) 10.0f);
        double double12 = weightHelper0.calculateBMI(0.7311616000000002d, (double) 100);
        java.lang.String str15 = weightHelper0.getCategory(2.2073469387755106E-7d, 0.0027722042974172643d);
        double double18 = weightHelper0.calculateBMI((double) 1.0f, 5.1784254523558475E22d);
        java.lang.String str21 = weightHelper0.getCategory((double) 1, 4.583928089681262E199d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1870566.9248050782d + "'", double12 == 1870566.9248050782d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 5.1784254523558475E26d + "'", double18 == 5.1784254523558475E26d);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
    }

    @Test
    public void test0776() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0776");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 1, (double) 10);
        double double15 = weightHelper0.calculateBMI(27040.000000000004d, 369.82248520710056d);
        double double18 = weightHelper0.calculateBMI(8.163265306122447E8d, 0.10000000000000003d);
        java.lang.String str21 = weightHelper0.getCategory(0.1048576d, 0.7311616000000002d);
        java.lang.String str24 = weightHelper0.getCategory(2.2073469387755106E-7d, 2.052384862662371E-6d);
        java.lang.String str27 = weightHelper0.getBMICategory(2.249355943996306E42d, (double) 10);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.005058012964672932d + "'", double15 == 0.005058012964672932d);
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 1.5006250000000012E-15d + "'", double18 == 1.5006250000000012E-15d);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Underweight" + "'", str27, "Underweight");
    }

    @Test
    public void test0777() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0777");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 100, (double) '#');
        java.lang.String str18 = weightHelper0.getCategory(350000.0d, 0.07311616000000003d);
        java.lang.String str21 = weightHelper0.getCategory(4.160039073811791E-17d, 5.345972853145602E-7d);
        java.lang.String str24 = weightHelper0.getBMICategory((double) ' ', 7230926.271621583d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
    }

    @Test
    public void test0778() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0778");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getCategory((double) ' ', (double) 100);
        java.lang.String str18 = weightHelper0.getCategory(1.5006249999999997E-9d, 999.9999999999998d);
        double double21 = weightHelper0.calculateBMI(0.005345972853145605d, (double) (short) 100);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 3.499020620174724E10d + "'", double21 == 3.499020620174724E10d);
    }

    @Test
    public void test0779() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0779");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 1, (double) 10);
        double double15 = weightHelper0.calculateBMI(27040.000000000004d, 369.82248520710056d);
        double double18 = weightHelper0.calculateBMI(8.163265306122447E8d, 0.10000000000000003d);
        java.lang.String str21 = weightHelper0.getCategory(0.1048576d, 0.7311616000000002d);
        java.lang.Class<?> wildcardClass22 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.005058012964672932d + "'", double15 == 0.005058012964672932d);
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 1.5006250000000012E-15d + "'", double18 == 1.5006250000000012E-15d);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass22);
    }

    @Test
    public void test0780() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0780");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(10.0d, (double) (byte) 100);
        double double15 = weightHelper0.calculateBMI(0.07311616000000003d, (double) (byte) 0);
        java.lang.String str18 = weightHelper0.getCategory(8163265.30612245d, (double) 100);
        java.lang.String str21 = weightHelper0.getCategory((double) 10.0f, 1.0000000000000003E-4d);
        java.lang.String str24 = weightHelper0.getBMICategory((double) 1, 369.82248520710056d);
        java.lang.String str27 = weightHelper0.getBMICategory(0.07311616000000003d, 953674.3164062491d);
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
    public void test0781() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0781");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        java.lang.String str9 = weightHelper0.getCategory((double) (byte) 1, (double) 0L);
        java.lang.String str12 = weightHelper0.getCategory((double) 100, (double) 10);
        java.lang.String str15 = weightHelper0.getCategory(9309.47576718555d, 3.8979705925618926E161d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
    }

    @Test
    public void test0782() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0782");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory(320000.0d, (double) '4');
        java.lang.String str15 = weightHelper0.getBMICategory(976.5625d, 0.0d);
        java.lang.String str18 = weightHelper0.getCategory(3.49902062017473d, 1.5006250000000012E-15d);
        java.lang.String str21 = weightHelper0.getCategory(2.8011163836097028E-15d, 3.670016E19d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
    }

    @Test
    public void test0783() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0783");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 1.0f, 0.0d);
        java.lang.String str18 = weightHelper0.getCategory(999.9999999999998d, (double) 0);
        double double21 = weightHelper0.calculateBMI(369.82248520710056d, 10.0d);
        java.lang.String str24 = weightHelper0.getBMICategory((double) 1, (double) 100);
        java.lang.String str27 = weightHelper0.getCategory(10.0d, 1870566.9248050777d);
        java.lang.String str30 = weightHelper0.getBMICategory(8163265.30612245d, 1.178894265244995E171d);
        java.lang.String str33 = weightHelper0.getCategory(27040.000000000004d, 0.005345972853145605d);
        java.lang.Class<?> wildcardClass34 = weightHelper0.getClass();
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
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "Underweight" + "'", str33, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass34);
    }

    @Test
    public void test0784() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0784");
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
        java.lang.String str30 = weightHelper0.getBMICategory(10.0d, 0.0d);
        java.lang.Class<?> wildcardClass31 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 3.6982248520710025E14d + "'", double21 == 3.6982248520710025E14d);
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 106281.22010840676d + "'", double24 == 106281.22010840676d);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Obese" + "'", str27, "Obese");
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "Underweight" + "'", str30, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass31);
    }

    @Test
    public void test0785() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0785");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        java.lang.String str9 = weightHelper0.getCategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory(7.918367346938779d, (double) (byte) 0);
        java.lang.String str15 = weightHelper0.getBMICategory(1.3012164204918623E9d, (double) (short) 10);
        double double18 = weightHelper0.calculateBMI(1.8019158683881721E-6d, 1500.624999999999d);
        java.lang.String str21 = weightHelper0.getBMICategory(4.283901786192272E-98d, 2.5583495150799443E23d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 4.62171496432066E18d + "'", double18 == 4.62171496432066E18d);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
    }

    @Test
    public void test0786() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0786");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(10.0d, (double) (byte) 100);
        double double15 = weightHelper0.calculateBMI(0.07311616000000003d, (double) (byte) 0);
        double double18 = weightHelper0.calculateBMI((double) (byte) 1, 816.326530612245d);
        double double21 = weightHelper0.calculateBMI(2.5583495150799443E23d, 7.311616000000001E-6d);
        double double24 = weightHelper0.calculateBMI(7.490071650708798E-91d, 0.2857942574656974d);
        double double27 = weightHelper0.calculateBMI((double) (short) 10, 17.60668677865101d);
        java.lang.String str30 = weightHelper0.getCategory(1.802924726133865E-8d, 18705.66924805078d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.0d + "'", double15 == 0.0d);
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 8163265.30612245d + "'", double18 == 8163265.30612245d);
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 1.117104038291527E-48d + "'", double21 == 1.117104038291527E-48d);
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 5.09426524416116E183d + "'", double24 == 5.09426524416116E183d);
        org.junit.Assert.assertTrue("'" + double27 + "' != '" + 1760.6686778651006d + "'", double27 == 1760.6686778651006d);
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "Obese" + "'", str30, "Obese");
    }

    @Test
    public void test0787() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0787");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        java.lang.String str9 = weightHelper0.getCategory((double) (byte) 1, (double) 0L);
        java.lang.String str12 = weightHelper0.getCategory((double) 1.0f, 1870566.9248050782d);
        java.lang.String str15 = weightHelper0.getCategory(3.4990206201747237E24d, 0.0d);
        java.lang.String str18 = weightHelper0.getBMICategory(1.0E-4d, (double) (short) 10);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str21 = weightHelper0.getBMICategory(0.0d, 1.670284497292224E60d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
    }

    @Test
    public void test0788() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0788");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 100L, (double) 0);
        java.lang.String str18 = weightHelper0.getCategory((double) (byte) 100, 0.0d);
        java.lang.String str21 = weightHelper0.getBMICategory(0.005345972853145603d, 8.163265306122451d);
        double double24 = weightHelper0.calculateBMI(999999.9999999997d, 3.4990206201747274E8d);
        double double27 = weightHelper0.calculateBMI(3.4734145481057967E164d, 2.850336528329479E-36d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 3.49902062017473d + "'", double24 == 3.49902062017473d);
        org.junit.Assert.assertTrue("'" + double27 + "' != '" + 0.0d + "'", double27 == 0.0d);
    }

    @Test
    public void test0789() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0789");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        java.lang.String str9 = weightHelper0.getCategory(1.5006249999999997E-9d, (double) (byte) 1);
        java.lang.String str12 = weightHelper0.getCategory((double) 10L, (double) 0L);
        java.lang.String str15 = weightHelper0.getBMICategory(1.2243145300407937E25d, (double) 1);
        double double18 = weightHelper0.calculateBMI(1.3491723543310228E-36d, 55485.98803698586d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 3.048235080265338E80d + "'", double18 == 3.048235080265338E80d);
    }

    @Test
    public void test0790() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0790");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        double double15 = weightHelper0.calculateBMI((double) '#', (double) (byte) 100);
        double double18 = weightHelper0.calculateBMI((double) (byte) 100, 0.1048576d);
        double double21 = weightHelper0.calculateBMI(5.50822826956431E17d, 320000.0d);
        double double24 = weightHelper0.calculateBMI(4.141862773394946E-61d, 8.163265306122455E-16d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 816.326530612245d + "'", double15 == 816.326530612245d);
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 0.1048576d + "'", double18 == 0.1048576d);
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 1.0546931338535656E-26d + "'", double21 == 1.0546931338535656E-26d);
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 4.758526579379141E109d + "'", double24 == 4.758526579379141E109d);
    }

    @Test
    public void test0791() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0791");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getCategory((double) 1, (double) '4');
        java.lang.String str12 = weightHelper0.getCategory((double) (byte) 100, 0.07311616000000003d);
        double double15 = weightHelper0.calculateBMI((double) ' ', (double) 100L);
        java.lang.String str18 = weightHelper0.getBMICategory(187.05669248050785d, 9999.999999999998d);
        java.lang.String str21 = weightHelper0.getCategory(2.857942574656973E-9d, 0.07311616000000003d);
        java.lang.String str24 = weightHelper0.getCategory(8.16326530612245E-8d, 0.0d);
        java.lang.String str27 = weightHelper0.getCategory(4.761190786117038E111d, 4.6268916302088387E-113d);
        java.lang.String str30 = weightHelper0.getBMICategory(9.999999999999994E7d, 731.1615999999997d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 976.5625d + "'", double15 == 976.5625d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Underweight" + "'", str24, "Underweight");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Underweight" + "'", str27, "Underweight");
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "Underweight" + "'", str30, "Underweight");
    }

    @Test
    public void test0792() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0792");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        java.lang.String str6 = weightHelper0.getCategory((double) '#', (double) 1L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 10.0f, (double) 10.0f);
        double double12 = weightHelper0.calculateBMI(8163265.30612245d, (double) 10.0f);
        java.lang.String str15 = weightHelper0.getBMICategory(0.7311616000000002d, 3.6982248520710055d);
        java.lang.String str18 = weightHelper0.getBMICategory((double) 100.0f, (double) '#');
        double double21 = weightHelper0.calculateBMI(4.7735771766009655E39d, 0.005058012964672932d);
        java.lang.String str24 = weightHelper0.getCategory(2.3740091815923526E-5d, 1.5237821702778677E-40d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.5006249999999997E-9d + "'", double12 == 1.5006249999999997E-9d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 2.2196885480120773E-78d + "'", double21 == 2.2196885480120773E-78d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Underweight" + "'", str24, "Underweight");
    }

    @Test
    public void test0793() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0793");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        double double15 = weightHelper0.calculateBMI((double) '#', (double) (byte) 100);
        java.lang.String str18 = weightHelper0.getCategory((double) 1, (double) 100L);
        java.lang.String str21 = weightHelper0.getBMICategory((double) '#', 100000.0d);
        java.lang.String str24 = weightHelper0.getBMICategory(1.0000000000000003E-4d, 976.5625d);
        java.lang.String str27 = weightHelper0.getCategory((double) '4', 1.0E-4d);
        double double30 = weightHelper0.calculateBMI(36982.248520710054d, 2.3740091815923476E16d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 816.326530612245d + "'", double15 == 816.326530612245d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Underweight" + "'", str27, "Underweight");
        org.junit.Assert.assertTrue("'" + double30 + "' != '" + 1.7357843516277518E11d + "'", double30 == 1.7357843516277518E11d);
    }

    @Test
    public void test0794() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0794");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        double double15 = weightHelper0.calculateBMI((double) '#', (double) (byte) 100);
        java.lang.String str18 = weightHelper0.getCategory((double) 1, (double) 100L);
        java.lang.String str21 = weightHelper0.getBMICategory((double) '#', 100000.0d);
        java.lang.String str24 = weightHelper0.getBMICategory((double) (byte) 10, 1.3943773032839636E85d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 816.326530612245d + "'", double15 == 816.326530612245d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
    }

    @Test
    public void test0795() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0795");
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
        java.lang.String str30 = weightHelper0.getBMICategory(1870566.9248050782d, (double) 100L);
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
    public void test0796() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0796");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(10.0d, 18705.66924805078d);
        java.lang.String str12 = weightHelper0.getBMICategory(2.8011163836097028E-15d, 1.3048213212910569E-37d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
    }

    @Test
    public void test0797() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0797");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        double double9 = weightHelper0.calculateBMI((double) '4', 0.7311616000000002d);
        java.lang.String str12 = weightHelper0.getBMICategory(1.0E12d, 1.0E-4d);
        java.lang.String str15 = weightHelper0.getBMICategory(10.0d, 3.246900796749102E20d);
        java.lang.String str18 = weightHelper0.getCategory((double) 100.0f, 791.8367346938777d);
        java.lang.String str21 = weightHelper0.getCategory(3.908770064862507E-6d, 0.1048576d);
        double double24 = weightHelper0.calculateBMI(1.178894265244995E171d, 1.802924726133865E-8d);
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
    public void test0798() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0798");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(10.0d, (double) (byte) 100);
        double double15 = weightHelper0.calculateBMI(0.07311616000000003d, (double) (byte) 0);
        double double18 = weightHelper0.calculateBMI((double) (byte) 1, 816.326530612245d);
        double double21 = weightHelper0.calculateBMI(2.5583495150799443E23d, 7.311616000000001E-6d);
        double double24 = weightHelper0.calculateBMI(1.0d, 3.337860107421876E25d);
        java.lang.String str27 = weightHelper0.getCategory(3.4990206201747274E8d, 0.3200000000000002d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.0d + "'", double15 == 0.0d);
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 8163265.30612245d + "'", double18 == 8163265.30612245d);
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 1.117104038291527E-48d + "'", double21 == 1.117104038291527E-48d);
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 3.337860107421876E29d + "'", double24 == 3.337860107421876E29d);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Underweight" + "'", str27, "Underweight");
    }

    @Test
    public void test0799() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0799");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory((double) ' ', (double) 10);
        java.lang.String str6 = weightHelper0.getCategory((double) 1.0f, (double) 100L);
        java.lang.String str9 = weightHelper0.getBMICategory(1.8029247261338664E-20d, 1.8019158683881721E-6d);
        double double12 = weightHelper0.calculateBMI(3.6982248520710055d, 7.311616000000001E-6d);
        java.lang.String str15 = weightHelper0.getBMICategory(1.0721980881908124E177d, 3.6982248520710025E-6d);
        double double18 = weightHelper0.calculateBMI(0.7311616000000002d, 0.010000000000000004d);
        java.lang.Class<?> wildcardClass19 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Obese" + "'", str6, "Obese");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 0.005345972853145603d + "'", double12 == 0.005345972853145603d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 187.0566924805079d + "'", double18 == 187.0566924805079d);
        org.junit.Assert.assertNotNull(wildcardClass19);
    }

    @Test
    public void test0800() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0800");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(320000.0d, (double) (byte) 1);
        java.lang.String str15 = weightHelper0.getCategory(3.4990206201747274E8d, (double) 100);
        java.lang.String str18 = weightHelper0.getBMICategory(8.163265306122451d, (double) 10L);
        java.lang.String str21 = weightHelper0.getBMICategory(1.0379025401211599E7d, 4.288700076094618E-7d);
        java.lang.String str24 = weightHelper0.getBMICategory(2.7683721890332596E24d, 1.5538251515789195E34d);
        java.lang.String str27 = weightHelper0.getBMICategory(4.299663290009387E-46d, 261.9254307460818d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Underweight" + "'", str24, "Underweight");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Obese" + "'", str27, "Obese");
    }

    @Test
    public void test0801() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0801");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        java.lang.String str9 = weightHelper0.getCategory((double) (byte) 1, (double) 0L);
        java.lang.String str12 = weightHelper0.getCategory((double) 100, (double) 10);
        java.lang.String str15 = weightHelper0.getBMICategory(841.5737428992218d, 3.6982248520710025E-6d);
        java.lang.String str18 = weightHelper0.getCategory(3.337860107421876E29d, 1.778149886956718E-77d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
    }

    @Test
    public void test0802() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0802");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory((double) (byte) 100, (double) 'a');
        java.lang.String str15 = weightHelper0.getCategory(8.163265306122451d, (double) (byte) 1);
        java.lang.String str18 = weightHelper0.getBMICategory(8.01332499036465E15d, 9.309475767185547E9d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
    }

    @Test
    public void test0803() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0803");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        double double9 = weightHelper0.calculateBMI((double) '4', (double) 100);
        java.lang.String str12 = weightHelper0.getBMICategory(100000.0d, (double) 0L);
        double double15 = weightHelper0.calculateBMI(0.005058012964672932d, (double) (short) 100);
        java.lang.String str18 = weightHelper0.getCategory(4.7611907861170415E103d, 0.0d);
        double double21 = weightHelper0.calculateBMI(3.0197005472730016E-50d, (double) '#');
        java.lang.String str24 = weightHelper0.getBMICategory(3.048235080265338E80d, 9.527164509652061E72d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 369.82248520710056d + "'", double9 == 369.82248520710056d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 3.908770064862504E10d + "'", double15 == 3.908770064862504E10d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 3.838312134308439E104d + "'", double21 == 3.838312134308439E104d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Underweight" + "'", str24, "Underweight");
    }

    @Test
    public void test0804() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0804");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getCategory((double) 1, (double) '4');
        java.lang.String str12 = weightHelper0.getCategory((double) 1, (double) 100);
        java.lang.String str15 = weightHelper0.getBMICategory(100.0d, 0.0d);
        double double18 = weightHelper0.calculateBMI(999.9999999999998d, (double) 'a');
        java.lang.String str21 = weightHelper0.getCategory(55485.98803698586d, 1.3943773032839636E85d);
        java.lang.Class<?> wildcardClass22 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 0.9700000000000003d + "'", double18 == 0.9700000000000003d);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass22);
    }

    @Test
    public void test0805() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0805");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        double double15 = weightHelper0.calculateBMI(3.391600700013331E-44d, 5.272871995220629E108d);
        java.lang.String str18 = weightHelper0.getCategory(4.49702797099099E-9d, 7230926.271621583d);
        java.lang.String str21 = weightHelper0.getCategory((double) ' ', 3.908770064862507E-6d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 4.583928089681262E199d + "'", double15 == 4.583928089681262E199d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
    }

    @Test
    public void test0806() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0806");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        java.lang.String str9 = weightHelper0.getCategory((double) (byte) 1, (double) 0L);
        java.lang.String str12 = weightHelper0.getCategory((double) 100, (double) 10);
        java.lang.String str15 = weightHelper0.getBMICategory((double) '#', (double) (short) 10);
        java.lang.String str18 = weightHelper0.getCategory(9309.47576718555d, 999.9999999999998d);
        java.lang.String str21 = weightHelper0.getBMICategory(9.999999999999992E13d, 9.160037728872096E-25d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
    }

    @Test
    public void test0807() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0807");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        java.lang.String str6 = weightHelper0.getBMICategory((double) 10L, (double) 100.0f);
        java.lang.String str9 = weightHelper0.getCategory((double) (short) 10, (double) 0);
        java.lang.String str12 = weightHelper0.getBMICategory(5.1784254523558475E22d, 2.5583495150799464E7d);
        java.lang.String str15 = weightHelper0.getCategory(3.670016E19d, 3.6982248520710025E14d);
        java.lang.String str18 = weightHelper0.getCategory(1.0000000000000003E-4d, 350000.0d);
        double double21 = weightHelper0.calculateBMI(5.540693623171629E-11d, 4.141862773394946E-61d);
        java.lang.Class<?> wildcardClass22 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Obese" + "'", str6, "Obese");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 1.3491723543310228E-36d + "'", double21 == 1.3491723543310228E-36d);
        org.junit.Assert.assertNotNull(wildcardClass22);
    }

    @Test
    public void test0808() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0808");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        double double15 = weightHelper0.calculateBMI((double) '#', (double) (byte) 100);
        java.lang.String str18 = weightHelper0.getCategory((double) 1, (double) 100L);
        java.lang.String str21 = weightHelper0.getBMICategory((double) (byte) 10, (double) 10.0f);
        double double24 = weightHelper0.calculateBMI((double) 10, (double) 0L);
        java.lang.String str27 = weightHelper0.getBMICategory(3.9221947319697356E-26d, 1.8705669248050792E15d);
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
    public void test0809() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0809");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        double double12 = weightHelper0.calculateBMI((double) 100, (double) '4');
        java.lang.String str15 = weightHelper0.getCategory(9.765625E-6d, 0.003200000000000001d);
        java.lang.String str18 = weightHelper0.getBMICategory(1.5006250000000007E-14d, 3.1999999999999993E7d);
        double double21 = weightHelper0.calculateBMI(3.6982248520710025E14d, 3.246900796749102E20d);
        java.lang.String str24 = weightHelper0.getCategory(8.163265306122455E-16d, 1.1397726448827905E49d);
        java.lang.Class<?> wildcardClass25 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 52.0d + "'", double12 == 52.0d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 2.3740091815923526E-5d + "'", double21 == 2.3740091815923526E-5d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass25);
    }

    @Test
    public void test0810() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0810");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        java.lang.String str6 = weightHelper0.getCategory((double) '#', (double) 1L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 10.0f, (double) 10.0f);
        double double12 = weightHelper0.calculateBMI(8163265.30612245d, (double) 10.0f);
        java.lang.String str15 = weightHelper0.getBMICategory(0.7311616000000002d, 3.6982248520710055d);
        java.lang.String str18 = weightHelper0.getBMICategory((double) 100.0f, (double) '#');
        java.lang.String str21 = weightHelper0.getBMICategory(1526.993408004146d, 791.8367346938777d);
        java.lang.String str24 = weightHelper0.getCategory(1.5237821702778677E-40d, 1500.624999999999d);
        java.lang.String str27 = weightHelper0.getCategory(413.1301916758596d, 0.5968666122448982d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.5006249999999997E-9d + "'", double12 == 1.5006249999999997E-9d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Underweight" + "'", str27, "Underweight");
    }

    @Test
    public void test0811() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0811");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        double double12 = weightHelper0.calculateBMI(100.0d, (double) 1L);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 'a', 0.0d);
        java.lang.String str18 = weightHelper0.getBMICategory((double) 10L, 0.7311616000000002d);
        java.lang.String str21 = weightHelper0.getCategory((double) 1, (double) '4');
        java.lang.Class<?> wildcardClass22 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.0d + "'", double12 == 1.0d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass22);
    }

    @Test
    public void test0812() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0812");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory((double) ' ', (double) 10);
        java.lang.String str6 = weightHelper0.getCategory(36982.248520710054d, 2.5583495150799443E23d);
        double double9 = weightHelper0.calculateBMI(0.0015278483419965225d, 0.0d);
        java.lang.String str12 = weightHelper0.getBMICategory(8666.633905981493d, 320000.0d);
        java.lang.String str15 = weightHelper0.getCategory(39725.382444268995d, (double) 10.0f);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Obese" + "'", str6, "Obese");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 0.0d + "'", double9 == 0.0d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
    }

    @Test
    public void test0813() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0813");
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
        double double30 = weightHelper0.calculateBMI(1.3607209853708393E103d, 1.2243145300407937E25d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 976.5625d + "'", double15 == 976.5625d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Underweight" + "'", str24, "Underweight");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Obese" + "'", str27, "Obese");
        org.junit.Assert.assertTrue("'" + double30 + "' != '" + 6.612334853033735E-178d + "'", double30 == 6.612334853033735E-178d);
    }

    @Test
    public void test0814() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0814");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        java.lang.String str6 = weightHelper0.getCategory((double) '#', (double) 1L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 10.0f, (double) 10.0f);
        double double12 = weightHelper0.calculateBMI(18705.66924805078d, (double) 'a');
        java.lang.String str15 = weightHelper0.getCategory(2.7040000000000006d, (double) (short) 0);
        java.lang.String str18 = weightHelper0.getBMICategory((double) 10L, 1.5237821702778677E-40d);
        java.lang.String str21 = weightHelper0.getCategory(187.05669248050785d, 0.0d);
        double double24 = weightHelper0.calculateBMI(4.801999999999999E-9d, 1.1377271526897437E48d);
        java.lang.Class<?> wildcardClass25 = weightHelper0.getClass();
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 0.0027722042974172643d + "'", double12 == 0.0027722042974172643d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 4.93393940523595E68d + "'", double24 == 4.93393940523595E68d);
        org.junit.Assert.assertNotNull(wildcardClass25);
    }

    @Test
    public void test0815() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0815");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        double double6 = weightHelper0.calculateBMI(999.9999999999998d, (double) '4');
        java.lang.String str9 = weightHelper0.getCategory((double) 1, (double) 0);
        java.lang.String str12 = weightHelper0.getBMICategory(152699.34080041456d, (double) (byte) 0);
        java.lang.String str15 = weightHelper0.getBMICategory(3.246900796749102E20d, 1.0380989243844746E15d);
        java.lang.String str18 = weightHelper0.getCategory(100000.0d, 2125.146002715296d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.5200000000000001d + "'", double6 == 0.5200000000000001d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
    }

    @Test
    public void test0816() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0816");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory((double) '4', (double) (short) 0);
        double double9 = weightHelper0.calculateBMI((double) 1.0f, (double) '#');
        java.lang.String str12 = weightHelper0.getBMICategory((double) 1, 8.163265306122451d);
        java.lang.String str15 = weightHelper0.getCategory(3.670016E19d, (double) 0);
        java.lang.String str18 = weightHelper0.getCategory(0.07577933008478051d, 3.1708015593252895E21d);
        double double21 = weightHelper0.calculateBMI(1.8029247261338664E-20d, 0.07311616000000003d);
        java.lang.String str24 = weightHelper0.getBMICategory((double) 1L, 152699.34080041456d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 350000.0d + "'", double9 == 350000.0d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 2.249355943996306E42d + "'", double21 == 2.249355943996306E42d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
    }

    @Test
    public void test0817() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0817");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory((double) '4', (double) (short) 0);
        java.lang.String str9 = weightHelper0.getCategory((double) 100L, (double) 10);
        java.lang.String str12 = weightHelper0.getCategory((double) 10L, 0.0d);
        java.lang.String str15 = weightHelper0.getCategory((double) (short) 1, (double) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            double double18 = weightHelper0.calculateBMI(0.0d, 7.213214636551769E8d);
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
    public void test0818() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0818");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 100L, (double) 0);
        java.lang.String str18 = weightHelper0.getCategory((double) 100.0f, 0.5200000000000001d);
        double double21 = weightHelper0.calculateBMI((double) 'a', 3.6982248520710025E14d);
        java.lang.Class<?> wildcardClass22 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 3.9305184951333856E14d + "'", double21 == 3.9305184951333856E14d);
        org.junit.Assert.assertNotNull(wildcardClass22);
    }

    @Test
    public void test0819() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0819");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        double double9 = weightHelper0.calculateBMI((double) '4', 0.7311616000000002d);
        java.lang.String str12 = weightHelper0.getBMICategory(0.5200000000000001d, (double) 100.0f);
        double double15 = weightHelper0.calculateBMI(36982.248520710054d, 9.765625E-6d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 2.7040000000000006d + "'", double9 == 2.7040000000000006d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 7.140250000000002E-11d + "'", double15 == 7.140250000000002E-11d);
    }

    @Test
    public void test0820() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0820");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        double double12 = weightHelper0.calculateBMI(100.0d, (double) 1L);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 'a', 0.0d);
        java.lang.String str18 = weightHelper0.getCategory(3.4990206201747237E24d, 0.003200000000000001d);
        java.lang.String str21 = weightHelper0.getCategory(1.0E12d, 0.3200000000000002d);
        double double24 = weightHelper0.calculateBMI(2.944683879801998E11d, 1.2022116190208758E18d);
        java.lang.String str27 = weightHelper0.getBMICategory(1.5006249999999997E-9d, 791.8367346938777d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.0d + "'", double12 == 1.0d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 0.13864479285553924d + "'", double24 == 0.13864479285553924d);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Obese" + "'", str27, "Obese");
    }

    @Test
    public void test0821() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0821");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        java.lang.String str6 = weightHelper0.getBMICategory(1.0d, (double) (short) 10);
        java.lang.String str9 = weightHelper0.getCategory(0.07311616000000003d, (double) ' ');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str12 = weightHelper0.getCategory(0.0d, 5.540693623171629E-11d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Obese" + "'", str6, "Obese");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
    }

    @Test
    public void test0822() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0822");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI(1870566.9248050784d, 1.0d);
        double double9 = weightHelper0.calculateBMI((double) '#', 220734.6938775509d);
        double double12 = weightHelper0.calculateBMI(152699.34080041456d, 2.7683721890332596E24d);
        java.lang.Class<?> wildcardClass13 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 2.857942574656973E-9d + "'", double6 == 2.857942574656973E-9d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 1801915.8683881708d + "'", double9 == 1801915.8683881708d);
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.187271801776517E18d + "'", double12 == 1.187271801776517E18d);
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test0823() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0823");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        double double12 = weightHelper0.calculateBMI((double) 100, (double) '4');
        java.lang.String str15 = weightHelper0.getCategory(9.765625E-6d, 0.003200000000000001d);
        java.lang.String str18 = weightHelper0.getBMICategory(2.868457631968686E-84d, 8.163265306122447E8d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 52.0d + "'", double12 == 52.0d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
    }

    @Test
    public void test0824() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0824");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(10.0d, (double) (byte) 100);
        java.lang.String str15 = weightHelper0.getBMICategory(2.249355943996306E42d, 1.870566924805078E23d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
    }

    @Test
    public void test0825() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0825");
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
        java.lang.String str30 = weightHelper0.getBMICategory(0.09765625d, 5.873512680977473E79d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 816.326530612245d + "'", double15 == 816.326530612245d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 0.0d + "'", double24 == 0.0d);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Underweight" + "'", str27, "Underweight");
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "Obese" + "'", str30, "Obese");
    }

    @Test
    public void test0826() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0826");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory((double) 1L, (double) 10L);
        double double6 = weightHelper0.calculateBMI(100.0d, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(1.0d, 3.49902062017473d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str12 = weightHelper0.getCategory(2.770653062505704E9d, (double) (-1.0f));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
    }

    @Test
    public void test0827() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0827");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(10.0d, (double) (byte) 100);
        double double15 = weightHelper0.calculateBMI(0.07311616000000003d, (double) (byte) 0);
        java.lang.String str18 = weightHelper0.getCategory(8163265.30612245d, (double) 100);
        java.lang.String str21 = weightHelper0.getCategory((double) 10.0f, 1.0000000000000003E-4d);
        double double24 = weightHelper0.calculateBMI(0.1048576d, (double) 1);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str27 = weightHelper0.getBMICategory(0.0d, 1.0000000000000003E-4d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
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
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 909494.7017729285d + "'", double24 == 909494.7017729285d);
    }

    @Test
    public void test0828() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0828");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        java.lang.String str9 = weightHelper0.getCategory((double) (byte) 1, (double) 0L);
        java.lang.String str12 = weightHelper0.getCategory((double) 100, (double) 10);
        java.lang.Class<?> wildcardClass13 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test0829() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0829");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 1, (double) 10);
        double double15 = weightHelper0.calculateBMI(27040.000000000004d, 369.82248520710056d);
        double double18 = weightHelper0.calculateBMI(8.163265306122447E8d, 0.10000000000000003d);
        java.lang.String str21 = weightHelper0.getCategory(0.1048576d, 0.7311616000000002d);
        java.lang.String str24 = weightHelper0.getCategory(2.2073469387755106E-7d, 2.052384862662371E-6d);
        java.lang.Class<?> wildcardClass25 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.005058012964672932d + "'", double15 == 0.005058012964672932d);
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 1.5006250000000012E-15d + "'", double18 == 1.5006250000000012E-15d);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass25);
    }

    @Test
    public void test0830() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0830");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI((double) (short) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory((double) 1L, 0.5200000000000001d);
        java.lang.String str12 = weightHelper0.getBMICategory((double) 10, (double) 1.0f);
        java.lang.String str15 = weightHelper0.getBMICategory(3.4990206201747237E24d, 3.6982248520710055d);
        java.lang.String str18 = weightHelper0.getBMICategory(2.264290939457275d, 5.345972853145602E-7d);
        java.lang.Class<?> wildcardClass19 = weightHelper0.getClass();
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass19);
    }

    @Test
    public void test0831() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0831");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        java.lang.String str9 = weightHelper0.getCategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory(8.163265306122447E8d, 7.918367346938779d);
        java.lang.String str15 = weightHelper0.getBMICategory(27040.000000000004d, 2.2073469387755106E-7d);
        java.lang.String str18 = weightHelper0.getBMICategory(0.10000000000000003d, (double) 1L);
        java.lang.String str21 = weightHelper0.getBMICategory(2.558349515079947E-23d, 7.213214636551769E8d);
        java.lang.String str24 = weightHelper0.getBMICategory(4.761190786117038E111d, 3.4990206201747266E12d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Underweight" + "'", str24, "Underweight");
    }

    @Test
    public void test0832() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0832");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        double double12 = weightHelper0.calculateBMI(100.0d, (double) 1L);
        double double15 = weightHelper0.calculateBMI(0.5200000000000001d, (double) (short) 10);
        java.lang.String str18 = weightHelper0.getBMICategory(0.7311616000000002d, 816.326530612245d);
        java.lang.String str21 = weightHelper0.getBMICategory((double) ' ', (double) (byte) 10);
        double double24 = weightHelper0.calculateBMI((double) 1.0f, (double) (short) 0);
        java.lang.String str27 = weightHelper0.getCategory(1.5278483419965221E50d, 1.117104038291527E-48d);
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
    public void test0833() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0833");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory(320000.0d, (double) (short) 0);
        java.lang.String str12 = weightHelper0.getCategory((double) 1, (double) '4');
        java.lang.String str15 = weightHelper0.getBMICategory(350000.0d, (double) 0L);
        double double18 = weightHelper0.calculateBMI(0.07311616000000003d, 1.0000000000000003E-4d);
        java.lang.String str21 = weightHelper0.getCategory(1.0E-4d, 3.6982248520710055d);
        java.lang.String str24 = weightHelper0.getBMICategory(2.2073469387755106E-7d, (double) (byte) 10);
        java.lang.String str27 = weightHelper0.getCategory(152699.34080041456d, 220734.6938775509d);
        java.lang.Class<?> wildcardClass28 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 187.05669248050785d + "'", double18 == 187.05669248050785d);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Underweight" + "'", str27, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass28);
    }

    @Test
    public void test0834() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0834");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        java.lang.String str6 = weightHelper0.getCategory((double) '#', (double) 1L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 10.0f, (double) 10.0f);
        double double12 = weightHelper0.calculateBMI(0.7311616000000002d, (double) 100);
        java.lang.String str15 = weightHelper0.getCategory(2.2073469387755106E-7d, 0.0027722042974172643d);
        double double18 = weightHelper0.calculateBMI((double) 1.0f, 5.1784254523558475E22d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str21 = weightHelper0.getCategory((double) (-1L), 0.0d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1870566.9248050782d + "'", double12 == 1870566.9248050782d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 5.1784254523558475E26d + "'", double18 == 5.1784254523558475E26d);
    }

    @Test
    public void test0835() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0835");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 1, (double) 10);
        double double15 = weightHelper0.calculateBMI(27040.000000000004d, 369.82248520710056d);
        double double18 = weightHelper0.calculateBMI(8.163265306122447E8d, 0.10000000000000003d);
        java.lang.String str21 = weightHelper0.getCategory(0.1048576d, 0.7311616000000002d);
        java.lang.String str24 = weightHelper0.getCategory(2.2073469387755106E-7d, 2.052384862662371E-6d);
        java.lang.String str27 = weightHelper0.getCategory(8.071671046635121E-82d, 3.499020620174724E10d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.005058012964672932d + "'", double15 == 0.005058012964672932d);
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 1.5006250000000012E-15d + "'", double18 == 1.5006250000000012E-15d);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Obese" + "'", str27, "Obese");
    }

    @Test
    public void test0836() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0836");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        java.lang.String str9 = weightHelper0.getCategory(1.5006249999999997E-9d, (double) (byte) 1);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str12 = weightHelper0.getCategory(0.0d, 3.391600700013331E-44d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
    }

    @Test
    public void test0837() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0837");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        double double9 = weightHelper0.calculateBMI(1.0000000000000003E-4d, 1.8029247261338664E-20d);
        double double12 = weightHelper0.calculateBMI(7.311616000000001E-6d, 1.0741743412930342d);
        double double15 = weightHelper0.calculateBMI(52.0d, 0.0d);
        java.lang.String str18 = weightHelper0.getBMICategory(9.160037728872096E-25d, 2.0896178655943136E-43d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 1.802924726133865E-8d + "'", double9 == 1.802924726133865E-8d);
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 2.0093149942970325E14d + "'", double12 == 2.0093149942970325E14d);
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.0d + "'", double15 == 0.0d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
    }

    @Test
    public void test0838() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0838");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(369.82248520710056d, (double) (short) 0);
        java.lang.String str6 = weightHelper0.getBMICategory((double) 100L, 0.0d);
        java.lang.String str9 = weightHelper0.getCategory(9999.999999999998d, 3.337860107421876E25d);
        double double12 = weightHelper0.calculateBMI(1.8048281821935056E14d, 3.391600700013331E-44d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str15 = weightHelper0.getBMICategory(0.0d, 3.499020620174729d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 0.0d + "'", double3 == 0.0d);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.0411971929687832E-68d + "'", double12 == 1.0411971929687832E-68d);
    }

    @Test
    public void test0839() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0839");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        java.lang.String str9 = weightHelper0.getCategory(1.5006249999999997E-9d, (double) (byte) 1);
        java.lang.String str12 = weightHelper0.getCategory((double) 10L, (double) 0L);
        java.lang.String str15 = weightHelper0.getBMICategory(1.2243145300407937E25d, (double) 1);
        java.lang.String str18 = weightHelper0.getBMICategory(55485.98803698586d, (double) '4');
        java.lang.String str21 = weightHelper0.getBMICategory(14119.380624999989d, 100.0d);
        double double24 = weightHelper0.calculateBMI(3.6982248520710025E-6d, 1.3723840243502785E-17d);
        java.lang.String str27 = weightHelper0.getBMICategory(9.999999999999994E7d, 3.048235080265338E80d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 0.010034344990583905d + "'", double24 == 0.010034344990583905d);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Obese" + "'", str27, "Obese");
    }

    @Test
    public void test0840() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0840");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        double double12 = weightHelper0.calculateBMI((double) 10, 100.0d);
        // The following exception was thrown during execution in test generation
        try {
            double double15 = weightHelper0.calculateBMI(0.0d, 7.213214636551769E8d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 9999.999999999998d + "'", double12 == 9999.999999999998d);
    }

    @Test
    public void test0841() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0841");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        java.lang.String str6 = weightHelper0.getCategory((double) '#', (double) 1L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 10.0f, (double) 10.0f);
        double double12 = weightHelper0.calculateBMI(18705.66924805078d, (double) 'a');
        java.lang.String str15 = weightHelper0.getBMICategory((double) 1.0f, 791.8367346938777d);
        double double18 = weightHelper0.calculateBMI(0.5200000000000001d, 9.282967935385618E-15d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 0.0027722042974172643d + "'", double12 == 0.0027722042974172643d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 3.433050271962135E-10d + "'", double18 == 3.433050271962135E-10d);
    }

    @Test
    public void test0842() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0842");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 100L, (double) 0);
        java.lang.String str18 = weightHelper0.getCategory((double) 100.0f, 0.5200000000000001d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str21 = weightHelper0.getCategory(0.0d, 1.670284497292224E60d);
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
    public void test0843() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0843");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(320000.0d, (double) (byte) 1);
        java.lang.String str15 = weightHelper0.getCategory(3.4990206201747274E8d, (double) 100);
        java.lang.String str18 = weightHelper0.getCategory(1.0E-4d, 10.0d);
        double double21 = weightHelper0.calculateBMI(1.0d, 1.117104038291527E-48d);
        java.lang.String str24 = weightHelper0.getBMICategory(369822.4852071004d, 2.264290939457275d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 1.117104038291527E-44d + "'", double21 == 1.117104038291527E-44d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Underweight" + "'", str24, "Underweight");
    }

    @Test
    public void test0844() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0844");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        double double15 = weightHelper0.calculateBMI((double) '#', (double) (byte) 100);
        java.lang.String str18 = weightHelper0.getCategory((double) 1, (double) 100L);
        java.lang.String str21 = weightHelper0.getBMICategory((double) (byte) 10, (double) 10.0f);
        java.lang.String str24 = weightHelper0.getBMICategory(3.49902062017473d, 2.944683879801998E11d);
        java.lang.String str27 = weightHelper0.getCategory(976.5625d, 1.242326622058476E-11d);
        double double30 = weightHelper0.calculateBMI(1.5913157778326414E102d, 7.490071650708798E-91d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 816.326530612245d + "'", double15 == 816.326530612245d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Underweight" + "'", str27, "Underweight");
        org.junit.Assert.assertTrue("'" + double30 + "' != '" + 2.9578301709822802E-291d + "'", double30 == 2.9578301709822802E-291d);
    }

    @Test
    public void test0845() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0845");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        java.lang.String str9 = weightHelper0.getCategory((double) (byte) 1, (double) 0L);
        java.lang.String str12 = weightHelper0.getCategory((double) 100, (double) 10);
        java.lang.String str15 = weightHelper0.getBMICategory(841.5737428992218d, 3.6982248520710025E-6d);
        java.lang.String str18 = weightHelper0.getBMICategory(0.5200000000000001d, 5.540693623171629E-11d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
    }

    @Test
    public void test0846() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0846");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        java.lang.String str6 = weightHelper0.getCategory((double) '#', (double) 1L);
        java.lang.String str9 = weightHelper0.getCategory(0.005345972853145603d, 3.6982248520710055d);
        double double12 = weightHelper0.calculateBMI(9309.47576718555d, 1.2153549126237057E173d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.4023378924369908E169d + "'", double12 == 1.4023378924369908E169d);
    }

    @Test
    public void test0847() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0847");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        java.lang.String str6 = weightHelper0.getCategory((double) '4', (double) (short) 0);
        double double9 = weightHelper0.calculateBMI((double) '4', 1.0d);
        java.lang.String str12 = weightHelper0.getCategory(100000.0d, 18705.66924805078d);
        java.lang.String str15 = weightHelper0.getCategory(2.3520680736323562E-26d, 1.2243145300407938E21d);
        java.lang.Class<?> wildcardClass16 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 3.6982248520710055d + "'", double9 == 3.6982248520710055d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass16);
    }

    @Test
    public void test0848() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0848");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        java.lang.String str6 = weightHelper0.getCategory((double) '#', (double) 1L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 10.0f, (double) 10.0f);
        double double12 = weightHelper0.calculateBMI(8163265.30612245d, (double) 10.0f);
        java.lang.String str15 = weightHelper0.getBMICategory(0.7311616000000002d, 3.6982248520710055d);
        java.lang.String str18 = weightHelper0.getBMICategory((double) 100.0f, (double) '#');
        double double21 = weightHelper0.calculateBMI(4.7735771766009655E39d, 0.005058012964672932d);
        java.lang.String str24 = weightHelper0.getCategory(1.3491723543310228E-36d, 1.9418335126293247E21d);
        java.lang.Class<?> wildcardClass25 = weightHelper0.getClass();
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.5006249999999997E-9d + "'", double12 == 1.5006249999999997E-9d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 2.2196885480120773E-78d + "'", double21 == 2.2196885480120773E-78d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass25);
    }

    @Test
    public void test0849() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0849");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 1.0f, 0.0d);
        java.lang.String str18 = weightHelper0.getCategory((double) 100, (double) 10);
        java.lang.String str21 = weightHelper0.getBMICategory(2.5583495150799464E7d, 1.0379025401211599E7d);
        java.lang.String str24 = weightHelper0.getBMICategory((double) (short) 100, (double) 0L);
        double double27 = weightHelper0.calculateBMI(999.9999999999998d, (double) 1.0f);
        java.lang.String str30 = weightHelper0.getCategory(976.5625d, 106281.22010840676d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Underweight" + "'", str24, "Underweight");
        org.junit.Assert.assertTrue("'" + double27 + "' != '" + 0.010000000000000004d + "'", double27 == 0.010000000000000004d);
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "Obese" + "'", str30, "Obese");
    }

    @Test
    public void test0850() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0850");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI((double) (short) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory((double) 1L, 0.5200000000000001d);
        java.lang.String str12 = weightHelper0.getBMICategory(0.5968666122448982d, 5.345972853145602E-7d);
        java.lang.String str15 = weightHelper0.getBMICategory(4.288700076094618E-7d, 2.7044457970007723E-38d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
    }

    @Test
    public void test0851() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0851");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory((double) (byte) 100, (double) 'a');
        java.lang.String str15 = weightHelper0.getCategory(8.163265306122451d, (double) (byte) 1);
        java.lang.String str18 = weightHelper0.getCategory(4.288700076094618E-7d, 0.6343571179135915d);
        double double21 = weightHelper0.calculateBMI(1.5538251515789195E34d, 9999.999999999998d);
        double double24 = weightHelper0.calculateBMI(2.0896178655943136E-43d, 4.160039073811791E-17d);
        double double27 = weightHelper0.calculateBMI(8.071671046635121E-82d, 5.689630136226775E-10d);
        java.lang.String str30 = weightHelper0.getCategory(8.484762177977701E32d, 5.778367781401578E37d);
        java.lang.String str33 = weightHelper0.getCategory(1.117104038291527E-48d, 3.8049818981501697E-13d);
        java.lang.String str36 = weightHelper0.getCategory(8.167835760036927E-22d, 1.117104038291527E-44d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 4.141862773394946E-61d + "'", double21 == 4.141862773394946E-61d);
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 9.527164509652061E72d + "'", double24 == 9.527164509652061E72d);
        org.junit.Assert.assertTrue("'" + double27 + "' != '" + 8.732872643376933E156d + "'", double27 == 8.732872643376933E156d);
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "Underweight" + "'", str30, "Underweight");
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "Obese" + "'", str33, "Obese");
        org.junit.Assert.assertEquals("'" + str36 + "' != '" + "Obese" + "'", str36, "Obese");
    }

    @Test
    public void test0852() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0852");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        double double9 = weightHelper0.calculateBMI(1.0000000000000003E-4d, 1.8029247261338664E-20d);
        java.lang.String str12 = weightHelper0.getCategory(100.0d, 7.918367346938779d);
        java.lang.String str15 = weightHelper0.getBMICategory(2.3740091815923476E16d, 2.770653062505704E9d);
        java.lang.String str18 = weightHelper0.getBMICategory(3.6985009212546566E45d, 2.0093149942970325E14d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 1.802924726133865E-8d + "'", double9 == 1.802924726133865E-8d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
    }

    @Test
    public void test0853() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0853");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        java.lang.String str9 = weightHelper0.getCategory((double) (byte) 1, (double) 0L);
        java.lang.String str12 = weightHelper0.getCategory((double) 1.0f, 1870566.9248050782d);
        java.lang.String str15 = weightHelper0.getBMICategory(0.7311616000000002d, 7.588744818790516E7d);
        double double18 = weightHelper0.calculateBMI(1.0741743412930342d, (double) (short) 1);
        java.lang.String str21 = weightHelper0.getBMICategory(1.8029247261338664E-20d, 0.010000000000000004d);
        java.lang.Class<?> wildcardClass22 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 8666.633905981493d + "'", double18 == 8666.633905981493d);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass22);
    }

    @Test
    public void test0854() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0854");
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
        double double36 = weightHelper0.calculateBMI(2.3740091815923527E7d, 2.7683721890332596E24d);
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
        org.junit.Assert.assertTrue("'" + double36 + "' != '" + 4.912015054012797E13d + "'", double36 == 4.912015054012797E13d);
    }

    @Test
    public void test0855() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0855");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI(1870566.9248050784d, 1.0d);
        java.lang.String str9 = weightHelper0.getCategory(816.326530612245d, 3.4990206201747266E12d);
        double double12 = weightHelper0.calculateBMI(1.5538251515789195E34d, 1.802924726133865E-8d);
        java.lang.String str15 = weightHelper0.getBMICategory(4.93393940523595E68d, 3199.9999999999995d);
        java.lang.Class<?> wildcardClass16 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 2.857942574656973E-9d + "'", double6 == 2.857942574656973E-9d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 7.467466806407135E-73d + "'", double12 == 7.467466806407135E-73d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass16);
    }

    @Test
    public void test0856() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0856");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        double double12 = weightHelper0.calculateBMI((double) 100, (double) '4');
        java.lang.String str15 = weightHelper0.getCategory(9.765625E-6d, 0.003200000000000001d);
        java.lang.String str18 = weightHelper0.getBMICategory(1.5006250000000007E-14d, 3.1999999999999993E7d);
        java.lang.String str21 = weightHelper0.getBMICategory(18705.66924805078d, 1.2243145300407937E25d);
        // The following exception was thrown during execution in test generation
        try {
            double double24 = weightHelper0.calculateBMI((double) (short) 0, 3.048235080265338E80d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 52.0d + "'", double12 == 52.0d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
    }

    @Test
    public void test0857() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0857");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getCategory((double) 1, (double) '4');
        java.lang.String str12 = weightHelper0.getCategory((double) 1, (double) 100);
        java.lang.String str15 = weightHelper0.getBMICategory(100.0d, 0.0d);
        java.lang.String str18 = weightHelper0.getCategory(953674.3164062491d, 8.163265306122454E-14d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
    }

    @Test
    public void test0858() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0858");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        double double9 = weightHelper0.calculateBMI((double) (short) 100, (double) 0.0f);
        double double12 = weightHelper0.calculateBMI(3.670016E19d, 2.052384862662374E-5d);
        java.lang.String str15 = weightHelper0.getCategory(5.754638688565151E27d, 18705.66924805078d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 0.0d + "'", double9 == 0.0d);
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.5237821702778677E-40d + "'", double12 == 1.5237821702778677E-40d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
    }

    @Test
    public void test0859() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0859");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        java.lang.String str6 = weightHelper0.getCategory((double) '#', (double) 1L);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str9 = weightHelper0.getCategory(8.163265306122454E-14d, (double) (byte) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
    }

    @Test
    public void test0860() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0860");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        java.lang.String str9 = weightHelper0.getCategory((double) 100, 0.0d);
        double double12 = weightHelper0.calculateBMI(100000.0d, (double) 100);
        java.lang.String str15 = weightHelper0.getBMICategory(3.4990206201747274E8d, (double) 100.0f);
        double double18 = weightHelper0.calculateBMI(8.732872643376933E156d, 2.3740091815923476E16d);
        java.lang.Class<?> wildcardClass19 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.0E-4d + "'", double12 == 1.0E-4d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 0.0d + "'", double18 == 0.0d);
        org.junit.Assert.assertNotNull(wildcardClass19);
    }

    @Test
    public void test0861() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0861");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 1.0f, 0.0d);
        java.lang.String str18 = weightHelper0.getCategory((double) 100, (double) 10);
        java.lang.String str21 = weightHelper0.getBMICategory(2.5583495150799464E7d, 1.0379025401211599E7d);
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
    public void test0862() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0862");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory((double) 1L, (double) 10L);
        double double6 = weightHelper0.calculateBMI(100.0d, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(1.0d, 3.49902062017473d);
        java.lang.String str12 = weightHelper0.getBMICategory(2.052384862662374E-5d, 909494.7017729285d);
        java.lang.Class<?> wildcardClass13 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test0863() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0863");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 1.0f, 3.6982248520710055d);
        java.lang.Class<?> wildcardClass7 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 36982.248520710054d + "'", double6 == 36982.248520710054d);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test0864() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0864");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory(320000.0d, (double) '4');
        java.lang.String str15 = weightHelper0.getBMICategory(976.5625d, 0.0d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str18 = weightHelper0.getBMICategory((double) (-1.0f), 8163265.30612245d);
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
    public void test0865() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0865");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        double double15 = weightHelper0.calculateBMI((double) '#', (double) (byte) 100);
        java.lang.String str18 = weightHelper0.getCategory((double) 1, (double) 100L);
        java.lang.String str21 = weightHelper0.getBMICategory((double) '#', 100000.0d);
        java.lang.String str24 = weightHelper0.getBMICategory(1.0000000000000003E-4d, 976.5625d);
        java.lang.String str27 = weightHelper0.getCategory((double) '4', 1.0E-4d);
        java.lang.String str30 = weightHelper0.getCategory(8.163265306122447E8d, 187.05669248050785d);
        java.lang.String str33 = weightHelper0.getCategory(2.5583495150799464E7d, 999.9999999999998d);
        java.lang.String str36 = weightHelper0.getBMICategory(1.3012164204918623E9d, 1.8029247261338664E-20d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 816.326530612245d + "'", double15 == 816.326530612245d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Underweight" + "'", str27, "Underweight");
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "Underweight" + "'", str30, "Underweight");
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "Underweight" + "'", str33, "Underweight");
        org.junit.Assert.assertEquals("'" + str36 + "' != '" + "Underweight" + "'", str36, "Underweight");
    }

    @Test
    public void test0866() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0866");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        double double15 = weightHelper0.calculateBMI((double) '#', (double) (byte) 100);
        java.lang.String str18 = weightHelper0.getCategory((double) 1, (double) 100L);
        double double21 = weightHelper0.calculateBMI(4.141862773394946E-61d, 8.167835760036927E-22d);
        java.lang.Class<?> wildcardClass22 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 816.326530612245d + "'", double15 == 816.326530612245d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 4.7611907861170415E103d + "'", double21 == 4.7611907861170415E103d);
        org.junit.Assert.assertNotNull(wildcardClass22);
    }

    @Test
    public void test0867() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0867");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(10.0d, (double) (byte) 100);
        double double15 = weightHelper0.calculateBMI(0.07311616000000003d, (double) (byte) 0);
        double double18 = weightHelper0.calculateBMI((double) (byte) 1, 816.326530612245d);
        double double21 = weightHelper0.calculateBMI(2.5583495150799443E23d, 7.311616000000001E-6d);
        double double24 = weightHelper0.calculateBMI(2.868457631968686E-84d, 100.0d);
        java.lang.String str27 = weightHelper0.getBMICategory(816.326530612245d, 3.1708015593252895E21d);
        java.lang.String str30 = weightHelper0.getCategory(1.802924726133865E-8d, 3.1999999999999993E7d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.0d + "'", double15 == 0.0d);
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 8163265.30612245d + "'", double18 == 8163265.30612245d);
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 1.117104038291527E-48d + "'", double21 == 1.117104038291527E-48d);
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 1.2153549126237057E173d + "'", double24 == 1.2153549126237057E173d);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Obese" + "'", str27, "Obese");
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "Obese" + "'", str30, "Obese");
    }

    @Test
    public void test0868() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0868");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        java.lang.String str6 = weightHelper0.getCategory((double) '4', (double) (short) 0);
        double double9 = weightHelper0.calculateBMI((double) '4', 1.0d);
        java.lang.String str12 = weightHelper0.getCategory(100000.0d, 18705.66924805078d);
        double double15 = weightHelper0.calculateBMI(52.0d, 0.7311616000000002d);
        java.lang.String str18 = weightHelper0.getBMICategory(3.8979705925618926E161d, 1.0741743412930342d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 3.6982248520710055d + "'", double9 == 3.6982248520710055d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 2.7040000000000006d + "'", double15 == 2.7040000000000006d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
    }

    @Test
    public void test0869() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0869");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        double double9 = weightHelper0.calculateBMI((double) '4', (double) 100);
        java.lang.String str12 = weightHelper0.getBMICategory(100000.0d, (double) 0L);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 1, (double) 10);
        java.lang.String str18 = weightHelper0.getCategory(1.802924726133865E-8d, 0.0d);
        double double21 = weightHelper0.calculateBMI(52.0d, 999.9999999999998d);
        java.lang.String str24 = weightHelper0.getBMICategory(1.1017236471597017E-136d, 7.918367346938779d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 369.82248520710056d + "'", double9 == 369.82248520710056d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 3698.2248520710045d + "'", double21 == 3698.2248520710045d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
    }

    @Test
    public void test0870() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0870");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getCategory((double) 1, (double) '4');
        java.lang.String str12 = weightHelper0.getCategory((double) 1, (double) 100);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 100, 187.05669248050785d);
        java.lang.String str18 = weightHelper0.getCategory(1.0d, 0.0027722042974172643d);
        java.lang.String str21 = weightHelper0.getBMICategory(18705.66924805078d, 2.857942574656973E-9d);
        double double24 = weightHelper0.calculateBMI(2.633350300462211E8d, 3.627125991980393d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Overweight" + "'", str18, "Overweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 5.230526080057757E-13d + "'", double24 == 5.230526080057757E-13d);
    }

    @Test
    public void test0871() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0871");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        java.lang.String str9 = weightHelper0.getCategory(1.5006249999999997E-9d, (double) (byte) 1);
        java.lang.String str12 = weightHelper0.getCategory((double) 10L, (double) 0L);
        java.lang.String str15 = weightHelper0.getBMICategory(1.2243145300407937E25d, (double) 1);
        java.lang.String str18 = weightHelper0.getBMICategory(100.0d, 841.5737428992218d);
        java.lang.String str21 = weightHelper0.getCategory(0.006000022680560083d, 3.6982248520710025E-6d);
        java.lang.String str24 = weightHelper0.getBMICategory(8.993710407750416E43d, 4.66169646152438E32d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Underweight" + "'", str24, "Underweight");
    }

    @Test
    public void test0872() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0872");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        java.lang.String str6 = weightHelper0.getCategory((double) '4', (double) (short) 0);
        double double9 = weightHelper0.calculateBMI(1.5006249999999997E-9d, 3.4990206201747266E12d);
        java.lang.Class<?> wildcardClass10 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 1.5538251515789195E34d + "'", double9 == 1.5538251515789195E34d);
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test0873() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0873");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        double double9 = weightHelper0.calculateBMI((double) '4', 0.7311616000000002d);
        java.lang.String str12 = weightHelper0.getBMICategory(0.5200000000000001d, (double) 100.0f);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str15 = weightHelper0.getBMICategory((double) (-1.0f), 0.0d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 2.7040000000000006d + "'", double9 == 2.7040000000000006d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
    }

    @Test
    public void test0874() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0874");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory((double) '4', (double) (short) 0);
        double double9 = weightHelper0.calculateBMI((double) 1.0f, (double) '#');
        java.lang.String str12 = weightHelper0.getBMICategory((double) 100, (double) 100.0f);
        java.lang.String str15 = weightHelper0.getBMICategory(0.7311616000000002d, (double) (byte) 0);
        double double18 = weightHelper0.calculateBMI(0.005345972853145605d, 841.5737428992218d);
        double double21 = weightHelper0.calculateBMI(1.2243145300407938E21d, 4.299663290009387E-46d);
        java.lang.String str24 = weightHelper0.getBMICategory(8.167835760036927E-22d, 2.005837838722136E-77d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 350000.0d + "'", double9 == 350000.0d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 2.944683879801998E11d + "'", double18 == 2.944683879801998E11d);
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 2.868457631968686E-84d + "'", double21 == 2.868457631968686E-84d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Underweight" + "'", str24, "Underweight");
    }

    @Test
    public void test0875() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0875");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 'a', (double) (byte) 1);
        double double18 = weightHelper0.calculateBMI((double) 10L, (double) 100L);
        java.lang.String str21 = weightHelper0.getBMICategory(320000.0d, 100000.0d);
        double double24 = weightHelper0.calculateBMI(7.588744818790516E7d, 0.6343571179135915d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 9999.999999999998d + "'", double18 == 9999.999999999998d);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 1.1015238847893782E-12d + "'", double24 == 1.1015238847893782E-12d);
    }

    @Test
    public void test0876() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0876");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        double double12 = weightHelper0.calculateBMI(100.0d, (double) 1L);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 'a', 0.0d);
        java.lang.String str18 = weightHelper0.getBMICategory((double) 10L, 0.7311616000000002d);
        double double21 = weightHelper0.calculateBMI(0.2857942574656974d, 841.5737428992218d);
        double double24 = weightHelper0.calculateBMI(1.870566924805078E23d, 2.3740091815923527E7d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.0d + "'", double12 == 1.0d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 1.0303509615323316E8d + "'", double21 == 1.0303509615323316E8d);
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 6.784781912699345E-36d + "'", double24 == 6.784781912699345E-36d);
    }

    @Test
    public void test0877() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0877");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory((double) 1L, (double) 10L);
        double double6 = weightHelper0.calculateBMI(100.0d, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory((double) (byte) 10, 1.0d);
        java.lang.String str12 = weightHelper0.getCategory(2.857942574656973E-9d, 1500.624999999999d);
        java.lang.String str15 = weightHelper0.getCategory(1870566.9248050782d, 1.0E12d);
        java.lang.Class<?> wildcardClass16 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass16);
    }

    @Test
    public void test0878() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0878");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        java.lang.String str6 = weightHelper0.getCategory((double) '#', (double) 1L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 10.0f, (double) 10.0f);
        double double12 = weightHelper0.calculateBMI(18705.66924805078d, (double) 'a');
        java.lang.String str15 = weightHelper0.getBMICategory((double) 1.0f, 791.8367346938777d);
        java.lang.String str18 = weightHelper0.getCategory(1870566.9248050784d, 2.944683879801998E11d);
        java.lang.Class<?> wildcardClass19 = weightHelper0.getClass();
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 0.0027722042974172643d + "'", double12 == 0.0027722042974172643d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass19);
    }

    @Test
    public void test0879() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0879");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        double double12 = weightHelper0.calculateBMI(100.0d, (double) 1L);
        double double15 = weightHelper0.calculateBMI(0.5200000000000001d, (double) (short) 10);
        java.lang.String str18 = weightHelper0.getBMICategory(0.7311616000000002d, 816.326530612245d);
        java.lang.String str21 = weightHelper0.getBMICategory(52.0d, 100000.0d);
        java.lang.String str24 = weightHelper0.getCategory(1526.993408004146d, 17.60668677865101d);
        java.lang.String str27 = weightHelper0.getBMICategory(5.1784254523558475E22d, (double) 1L);
        java.lang.Class<?> wildcardClass28 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.0d + "'", double12 == 1.0d);
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 369822.4852071004d + "'", double15 == 369822.4852071004d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Underweight" + "'", str24, "Underweight");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Underweight" + "'", str27, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass28);
    }

    @Test
    public void test0880() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0880");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory((double) 1L, (double) 10L);
        double double6 = weightHelper0.calculateBMI(100.0d, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(1.0d, 3.49902062017473d);
        java.lang.String str12 = weightHelper0.getBMICategory(4.288700076094618E-7d, 100.0d);
        java.lang.Class<?> wildcardClass13 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test0881() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0881");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        java.lang.String str6 = weightHelper0.getBMICategory(9536.743164062493d, 1.0E-4d);
        java.lang.String str9 = weightHelper0.getBMICategory(4.288700076094618E-7d, 1.8029247261338664E-20d);
        java.lang.String str12 = weightHelper0.getCategory(1.0379025401211599E7d, 5.1784254523558475E22d);
        java.lang.Class<?> wildcardClass13 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test0882() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0882");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI(1870566.9248050784d, 1.0d);
        java.lang.String str9 = weightHelper0.getBMICategory(791.8367346938777d, 3.6982248520710055d);
        double double12 = weightHelper0.calculateBMI(0.9700000000000003d, 3.9305184951333856E14d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 2.857942574656973E-9d + "'", double6 == 2.857942574656973E-9d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 4.177403013214351E18d + "'", double12 == 4.177403013214351E18d);
    }

    @Test
    public void test0883() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0883");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 100, (double) '#');
        java.lang.String str18 = weightHelper0.getCategory(350000.0d, 0.07311616000000003d);
        java.lang.String str21 = weightHelper0.getCategory(4.160039073811791E-17d, 5.345972853145602E-7d);
        java.lang.Class<?> wildcardClass22 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass22);
    }

    @Test
    public void test0884() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0884");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        java.lang.String str9 = weightHelper0.getCategory((double) (byte) 1, (double) 0L);
        java.lang.String str12 = weightHelper0.getBMICategory(1870566.9248050784d, (double) 0.0f);
        java.lang.String str15 = weightHelper0.getBMICategory(0.07577933008478051d, 0.0d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
    }

    @Test
    public void test0885() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0885");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        double double9 = weightHelper0.calculateBMI((double) '4', 0.7311616000000002d);
        java.lang.String str12 = weightHelper0.getBMICategory(1.0E12d, 1.0E-4d);
        double double15 = weightHelper0.calculateBMI(3.4990206201747274E8d, 2.2073469387755106E-7d);
        java.lang.String str18 = weightHelper0.getBMICategory(1.0380989243844746E15d, 36982.248520710054d);
        java.lang.String str21 = weightHelper0.getCategory(1.0d, 1.0741743412930342d);
        double double24 = weightHelper0.calculateBMI(1870566.9248050782d, 5.603538109544024E-49d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 2.7040000000000006d + "'", double9 == 2.7040000000000006d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 1.8029247261338664E-20d + "'", double15 == 1.8029247261338664E-20d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 1.601459013197872E-57d + "'", double24 == 1.601459013197872E-57d);
    }

    @Test
    public void test0886() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0886");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI((double) (short) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) (byte) 100, (double) (short) 10);
        java.lang.String str12 = weightHelper0.getCategory(369.82248520710056d, (double) 10L);
        java.lang.String str15 = weightHelper0.getCategory(7.918367346938779d, 1500.624999999999d);
        java.lang.String str18 = weightHelper0.getCategory(1.0000000000000003E-4d, 0.3200000000000002d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
    }

    @Test
    public void test0887() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0887");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        java.lang.String str6 = weightHelper0.getBMICategory((double) 10L, (double) 100.0f);
        double double9 = weightHelper0.calculateBMI(0.9700000000000003d, 976.5625d);
        java.lang.String str12 = weightHelper0.getCategory(1.8705669248050792E15d, 1.2243145300407937E25d);
        double double15 = weightHelper0.calculateBMI(3.391600700013331E-44d, 1.1377271526897437E48d);
        java.lang.String str18 = weightHelper0.getBMICategory((double) 10, 5.603538109544024E-49d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Obese" + "'", str6, "Obese");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 1.0379025401211599E7d + "'", double9 == 1.0379025401211599E7d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 9.890737833830879E138d + "'", double15 == 9.890737833830879E138d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
    }

    @Test
    public void test0888() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0888");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getBMICategory(8.163265306122451d, 999.9999999999998d);
        double double15 = weightHelper0.calculateBMI(27040.000000000004d, (double) 0);
        double double18 = weightHelper0.calculateBMI(8.163265306122455E-16d, 0.0d);
        java.lang.String str21 = weightHelper0.getBMICategory(5.143270786671406E-165d, 7.327024591593503E-63d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.0d + "'", double15 == 0.0d);
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 0.0d + "'", double18 == 0.0d);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
    }

    @Test
    public void test0889() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0889");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        double double9 = weightHelper0.calculateBMI((double) '4', (double) 100);
        java.lang.String str12 = weightHelper0.getCategory(18705.66924805078d, 1870566.9248050782d);
        java.lang.String str15 = weightHelper0.getCategory(3698.2248520710045d, 7.066624487560918E99d);
        java.lang.Class<?> wildcardClass16 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 369.82248520710056d + "'", double9 == 369.82248520710056d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass16);
    }

    @Test
    public void test0890() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0890");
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
        java.lang.String str30 = weightHelper0.getBMICategory(1.178894265244995E171d, (double) 1L);
        double double33 = weightHelper0.calculateBMI((double) 1.0f, 100000.0d);
        double double36 = weightHelper0.calculateBMI(1.5278483419965221E50d, 2.5583495150799463E11d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.7311616000000002d + "'", double21 == 0.7311616000000002d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Obese" + "'", str27, "Obese");
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "Underweight" + "'", str30, "Underweight");
        org.junit.Assert.assertTrue("'" + double33 + "' != '" + 1.0E9d + "'", double33 == 1.0E9d);
        org.junit.Assert.assertTrue("'" + double36 + "' != '" + 1.095971805735511E-85d + "'", double36 == 1.095971805735511E-85d);
    }

    @Test
    public void test0891() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0891");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory((double) '4', (double) (short) 0);
        java.lang.String str9 = weightHelper0.getCategory((double) 100L, (double) 10);
        java.lang.String str12 = weightHelper0.getCategory((double) 10L, 0.0d);
        java.lang.String str15 = weightHelper0.getCategory((double) (short) 1, (double) (byte) 0);
        double double18 = weightHelper0.calculateBMI(9.765625E-6d, 350000.0d);
        double double21 = weightHelper0.calculateBMI(1.2382668868122613E-199d, 1870566.9248050782d);
        double double24 = weightHelper0.calculateBMI(7.588744818790516E7d, 8.484762177977701E32d);
        java.lang.String str27 = weightHelper0.getCategory(1.1397726448827905E49d, 2.2894429358597828E-74d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 3.670016E19d + "'", double18 == 3.670016E19d);
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + Double.POSITIVE_INFINITY + "'", double21 == Double.POSITIVE_INFINITY);
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 1.4733291283212282E21d + "'", double24 == 1.4733291283212282E21d);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Underweight" + "'", str27, "Underweight");
    }

    @Test
    public void test0892() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0892");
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
        java.lang.String str30 = weightHelper0.getCategory(999999.9999999997d, 5.540693623171629E-11d);
        java.lang.String str33 = weightHelper0.getBMICategory(3.6982248520710025E14d, 369.82248520710056d);
        java.lang.String str36 = weightHelper0.getBMICategory(2.2073469387755106E-7d, 9.999999999999992E13d);
        java.lang.String str39 = weightHelper0.getCategory(731.1615999999997d, 8.163265306122455E-16d);
        java.lang.String str42 = weightHelper0.getCategory(6.671354100293804E-41d, 8.16326530612245E-8d);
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
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "Underweight" + "'", str33, "Underweight");
        org.junit.Assert.assertEquals("'" + str36 + "' != '" + "Obese" + "'", str36, "Obese");
        org.junit.Assert.assertEquals("'" + str39 + "' != '" + "Underweight" + "'", str39, "Underweight");
        org.junit.Assert.assertEquals("'" + str42 + "' != '" + "Obese" + "'", str42, "Obese");
    }

    @Test
    public void test0893() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0893");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        java.lang.String str9 = weightHelper0.getCategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory(7.918367346938779d, (double) (byte) 0);
        java.lang.String str15 = weightHelper0.getBMICategory(1.3012164204918623E9d, (double) (short) 10);
        double double18 = weightHelper0.calculateBMI(3.670016E19d, 1.242326622058476E-11d);
        java.lang.String str21 = weightHelper0.getBMICategory(8.163265306122451d, 0.003200000000000001d);
        java.lang.Class<?> wildcardClass22 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 9.22358759700933E-47d + "'", double18 == 9.22358759700933E-47d);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass22);
    }

    @Test
    public void test0894() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0894");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(10.0d, 18705.66924805078d);
        java.lang.String str12 = weightHelper0.getBMICategory((double) 1L, 350000.0d);
        java.lang.String str15 = weightHelper0.getCategory(10.0d, 1.0000000000000003E-4d);
        java.lang.Class<?> wildcardClass16 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass16);
    }

    @Test
    public void test0895() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0895");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        java.lang.String str6 = weightHelper0.getBMICategory(1.0d, (double) (short) 10);
        java.lang.String str9 = weightHelper0.getCategory(0.07311616000000003d, (double) ' ');
        double double12 = weightHelper0.calculateBMI(100000.0d, 8163265.30612245d);
        java.lang.String str15 = weightHelper0.getCategory(1.3066375964685249E44d, 3.6982248520710055d);
        java.lang.String str18 = weightHelper0.getBMICategory(7.918367346938779d, 2.7683721890332596E24d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Obese" + "'", str6, "Obese");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 8.163265306122451d + "'", double12 == 8.163265306122451d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
    }

    @Test
    public void test0896() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0896");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        double double12 = weightHelper0.calculateBMI(100.0d, (double) 1L);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 'a', 0.0d);
        java.lang.String str18 = weightHelper0.getCategory(3.6982248520710055d, 369.82248520710056d);
        java.lang.String str21 = weightHelper0.getCategory((double) 10L, 1.117104038291527E-44d);
        double double24 = weightHelper0.calculateBMI(4.758526579379141E109d, 4.141862773394946E-61d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.0d + "'", double12 == 1.0d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 1.8291558358580852E-276d + "'", double24 == 1.8291558358580852E-276d);
    }

    @Test
    public void test0897() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0897");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory((double) 1L, (double) 10L);
        double double6 = weightHelper0.calculateBMI(100.0d, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory((double) (byte) 10, 1.0d);
        java.lang.String str12 = weightHelper0.getCategory(2.857942574656973E-9d, 1500.624999999999d);
        java.lang.String str15 = weightHelper0.getCategory(1870566.9248050782d, 1.0E12d);
        java.lang.String str18 = weightHelper0.getBMICategory((double) 100L, 3.908770064862504E10d);
        double double21 = weightHelper0.calculateBMI(369.82248520710056d, 9999999.999999998d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 731161.6000000001d + "'", double21 == 731161.6000000001d);
    }

    @Test
    public void test0898() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0898");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory(999.9999999999998d, (double) (short) 100);
        double double12 = weightHelper0.calculateBMI(369.82248520710056d, 0.0d);
        double double15 = weightHelper0.calculateBMI(3.246900796749102E20d, 4.49702797099099E-9d);
        java.lang.String str18 = weightHelper0.getBMICategory(7.490071650708798E-91d, 7.206001249999986E25d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 0.0d + "'", double12 == 0.0d);
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 4.2656728951799765E-46d + "'", double15 == 4.2656728951799765E-46d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
    }

    @Test
    public void test0899() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0899");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        java.lang.String str6 = weightHelper0.getBMICategory((double) (byte) 10, 100000.0d);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 1, (double) 'a');
        java.lang.String str12 = weightHelper0.getCategory(2.633350300462211E8d, 10.0d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Obese" + "'", str6, "Obese");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
    }

    @Test
    public void test0900() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0900");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory((double) '4', (double) (short) 0);
        double double9 = weightHelper0.calculateBMI((double) 1.0f, (double) '#');
        java.lang.String str12 = weightHelper0.getBMICategory((double) 100, (double) 100.0f);
        java.lang.String str15 = weightHelper0.getBMICategory(0.7311616000000002d, (double) (byte) 0);
        double double18 = weightHelper0.calculateBMI(0.005345972853145605d, 841.5737428992218d);
        java.lang.String str21 = weightHelper0.getBMICategory(2.7683721890332596E24d, (double) (short) 0);
        double double24 = weightHelper0.calculateBMI(1.3048213212910569E-37d, 2.3740091815923527E7d);
        java.lang.String str27 = weightHelper0.getCategory(1.0303509615323316E8d, 1.5913157778326414E102d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 350000.0d + "'", double9 == 350000.0d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 2.944683879801998E11d + "'", double18 == 2.944683879801998E11d);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 1.3943773032839636E85d + "'", double24 == 1.3943773032839636E85d);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Obese" + "'", str27, "Obese");
    }

    @Test
    public void test0901() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0901");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        java.lang.String str9 = weightHelper0.getCategory(1.5006249999999997E-9d, (double) (byte) 1);
        java.lang.String str12 = weightHelper0.getCategory((double) 10L, (double) 0L);
        java.lang.String str15 = weightHelper0.getBMICategory(1.2243145300407937E25d, (double) 1);
        java.lang.String str18 = weightHelper0.getBMICategory(55485.98803698586d, (double) '4');
        java.lang.String str21 = weightHelper0.getBMICategory(14119.380624999989d, 100.0d);
        double double24 = weightHelper0.calculateBMI(3.6982248520710025E-6d, 1.3723840243502785E-17d);
        double double27 = weightHelper0.calculateBMI(3.1708015593252895E21d, 3.1708015593252895E21d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 0.010034344990583905d + "'", double24 == 0.010034344990583905d);
        org.junit.Assert.assertTrue("'" + double27 + "' != '" + 3.1537766753615086E-18d + "'", double27 == 3.1537766753615086E-18d);
    }

    @Test
    public void test0902() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0902");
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
        java.lang.String str30 = weightHelper0.getCategory(3.49902062017473d, 3.6982248520710055d);
        double double33 = weightHelper0.calculateBMI(3.49902062017473d, 2.743090284920927E114d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 816.326530612245d + "'", double15 == 816.326530612245d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 0.0d + "'", double24 == 0.0d);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Underweight" + "'", str27, "Underweight");
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "Obese" + "'", str30, "Obese");
        org.junit.Assert.assertTrue("'" + double33 + "' != '" + 2.2405110922187E117d + "'", double33 == 2.2405110922187E117d);
    }

    @Test
    public void test0903() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0903");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 100L, (double) 0);
        java.lang.String str18 = weightHelper0.getCategory((double) (byte) 100, 0.0d);
        java.lang.String str21 = weightHelper0.getBMICategory(0.005345972853145603d, 8.163265306122451d);
        java.lang.String str24 = weightHelper0.getBMICategory(1.5006250000000012E-15d, 1.5006250000000012E-15d);
        double double27 = weightHelper0.calculateBMI(5.603538109544024E-49d, 5.583831202533444E9d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertTrue("'" + double27 + "' != '" + 1.778310617253202E110d + "'", double27 == 1.778310617253202E110d);
    }

    @Test
    public void test0904() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0904");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory((double) '4', (double) (short) 0);
        java.lang.String str9 = weightHelper0.getCategory((double) 100L, (double) 10);
        double double12 = weightHelper0.calculateBMI(0.7311616000000002d, 1.870566924805078E8d);
        double double15 = weightHelper0.calculateBMI(5.038746955216611E-151d, 3.4734145481057967E164d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str18 = weightHelper0.getCategory((double) (-1L), 1.5006249999999997E-9d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 3.4990206201747266E12d + "'", double12 == 3.4990206201747266E12d);
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + Double.POSITIVE_INFINITY + "'", double15 == Double.POSITIVE_INFINITY);
    }

    @Test
    public void test0905() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0905");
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
        java.lang.String str30 = weightHelper0.getCategory(7.311616000000001E-6d, 8.251674381089638E-216d);
        java.lang.Class<?> wildcardClass31 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.0d + "'", double15 == 0.0d);
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 8163265.30612245d + "'", double18 == 8163265.30612245d);
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.003200000000000001d + "'", double21 == 0.003200000000000001d);
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 3.4990206201747274E8d + "'", double24 == 3.4990206201747274E8d);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Underweight" + "'", str27, "Underweight");
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "Underweight" + "'", str30, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass31);
    }

    @Test
    public void test0906() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0906");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getCategory((double) 1, (double) '4');
        java.lang.String str12 = weightHelper0.getCategory((double) 1, (double) 100);
        java.lang.String str15 = weightHelper0.getBMICategory(100.0d, 0.0d);
        double double18 = weightHelper0.calculateBMI(999.9999999999998d, (double) 'a');
        java.lang.String str21 = weightHelper0.getCategory(55485.98803698586d, 1.3943773032839636E85d);
        java.lang.String str24 = weightHelper0.getCategory(4.62171496432066E18d, 8.163265306122455E-16d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 0.9700000000000003d + "'", double18 == 0.9700000000000003d);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Underweight" + "'", str24, "Underweight");
    }

    @Test
    public void test0907() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0907");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        java.lang.String str6 = weightHelper0.getBMICategory((double) 10L, (double) 100.0f);
        java.lang.String str9 = weightHelper0.getCategory((double) (short) 10, (double) 0);
        java.lang.String str12 = weightHelper0.getBMICategory(5.1784254523558475E22d, 2.5583495150799464E7d);
        java.lang.String str15 = weightHelper0.getCategory(3.670016E19d, 3.6982248520710025E14d);
        java.lang.String str18 = weightHelper0.getCategory(1.0000000000000003E-4d, 350000.0d);
        java.lang.Class<?> wildcardClass19 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Obese" + "'", str6, "Obese");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass19);
    }

    @Test
    public void test0908() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0908");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory(320000.0d, (double) (short) 0);
        java.lang.String str12 = weightHelper0.getCategory((double) 1, (double) '4');
        java.lang.String str15 = weightHelper0.getBMICategory(350000.0d, (double) 0L);
        double double18 = weightHelper0.calculateBMI(0.07311616000000003d, 1.0000000000000003E-4d);
        java.lang.String str21 = weightHelper0.getBMICategory(976.5625d, (double) (short) 100);
        double double24 = weightHelper0.calculateBMI(8.01332499036465E15d, 0.0d);
        java.lang.String str27 = weightHelper0.getCategory(1.117104038291527E-48d, 261.9254307460818d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 187.05669248050785d + "'", double18 == 187.05669248050785d);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 0.0d + "'", double24 == 0.0d);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Obese" + "'", str27, "Obese");
    }

    @Test
    public void test0909() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0909");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory(999.9999999999998d, (double) (short) 100);
        double double12 = weightHelper0.calculateBMI(369.82248520710056d, 0.0d);
        java.lang.String str15 = weightHelper0.getCategory((double) 10, 0.5200000000000001d);
        java.lang.String str18 = weightHelper0.getBMICategory(1.0d, 0.0d);
        java.lang.String str21 = weightHelper0.getCategory(1.117104038291527E-44d, (double) (byte) 10);
        java.lang.String str24 = weightHelper0.getCategory(1.0411971929687832E-68d, 1870566.9248050784d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 0.0d + "'", double12 == 0.0d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
    }

    @Test
    public void test0910() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0910");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 100L, (double) 0);
        java.lang.String str18 = weightHelper0.getCategory((double) (byte) 100, 0.0d);
        java.lang.String str21 = weightHelper0.getBMICategory(0.005345972853145603d, 8.163265306122451d);
        java.lang.String str24 = weightHelper0.getCategory((double) ' ', 1.0411971929687832E-68d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Underweight" + "'", str24, "Underweight");
    }

    @Test
    public void test0911() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0911");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory((double) '4', (double) (short) 0);
        java.lang.String str9 = weightHelper0.getCategory(0.5200000000000001d, 350000.0d);
        // The following exception was thrown during execution in test generation
        try {
            double double12 = weightHelper0.calculateBMI(0.09765625d, (double) (short) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
    }

    @Test
    public void test0912() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0912");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory((double) 1L, (double) 10L);
        double double6 = weightHelper0.calculateBMI(100.0d, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(1.0d, 3.49902062017473d);
        java.lang.String str12 = weightHelper0.getBMICategory(4.288700076094618E-7d, 100.0d);
        java.lang.String str15 = weightHelper0.getCategory(350000.0d, 1.5006249999999997E-9d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
    }

    @Test
    public void test0913() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0913");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        java.lang.String str6 = weightHelper0.getBMICategory((double) 10L, (double) 100.0f);
        java.lang.String str9 = weightHelper0.getCategory((double) (short) 10, (double) 0);
        java.lang.String str12 = weightHelper0.getBMICategory(5.1784254523558475E22d, 2.5583495150799464E7d);
        java.lang.String str15 = weightHelper0.getCategory(3.670016E19d, 3.6982248520710025E14d);
        java.lang.Class<?> wildcardClass16 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Obese" + "'", str6, "Obese");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass16);
    }

    @Test
    public void test0914() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0914");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        java.lang.String str6 = weightHelper0.getCategory(1.178894265244995E171d, 8.163265306122454E-14d);
        java.lang.String str9 = weightHelper0.getBMICategory(8.251674381089638E-216d, 3698.2248520710045d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
    }

    @Test
    public void test0915() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0915");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        double double9 = weightHelper0.calculateBMI((double) '4', 0.7311616000000002d);
        double double12 = weightHelper0.calculateBMI(2.5583495150799464E7d, 2.7039999999999984E13d);
        java.lang.String str15 = weightHelper0.getCategory(1.8019158683881721E-6d, 6.545152241309803E-19d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 2.7040000000000006d + "'", double9 == 2.7040000000000006d);
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 413.1301916758596d + "'", double12 == 413.1301916758596d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
    }

    @Test
    public void test0916() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0916");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory((double) ' ', (double) 10);
        java.lang.String str6 = weightHelper0.getCategory((double) 1.0f, (double) 100L);
        java.lang.String str9 = weightHelper0.getBMICategory(1.8029247261338664E-20d, 1.8019158683881721E-6d);
        double double12 = weightHelper0.calculateBMI(3.6982248520710055d, 7.311616000000001E-6d);
        java.lang.String str15 = weightHelper0.getBMICategory(1.0721980881908124E177d, 3.6982248520710025E-6d);
        java.lang.Class<?> wildcardClass16 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Obese" + "'", str6, "Obese");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 0.005345972853145603d + "'", double12 == 0.005345972853145603d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass16);
    }

    @Test
    public void test0917() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0917");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory((double) '4', (double) (short) 0);
        double double9 = weightHelper0.calculateBMI((double) 1.0f, (double) '#');
        double double12 = weightHelper0.calculateBMI((double) '#', 0.9700000000000003d);
        java.lang.String str15 = weightHelper0.getBMICategory(36982.248520710054d, 0.0015278483419965225d);
        java.lang.Class<?> wildcardClass16 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 350000.0d + "'", double9 == 350000.0d);
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 7.918367346938779d + "'", double12 == 7.918367346938779d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass16);
    }

    @Test
    public void test0918() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0918");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        double double9 = weightHelper0.calculateBMI((double) '4', (double) 100);
        java.lang.String str12 = weightHelper0.getCategory(18705.66924805078d, 1870566.9248050782d);
        java.lang.String str15 = weightHelper0.getBMICategory(5.583831202533444E9d, 2.0896178655943136E-43d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 369.82248520710056d + "'", double9 == 369.82248520710056d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
    }

    @Test
    public void test0919() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0919");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory((double) '4', (double) (short) 0);
        java.lang.String str9 = weightHelper0.getCategory((double) 100L, (double) 10);
        java.lang.String str12 = weightHelper0.getBMICategory(1.5006250000000012E-15d, 1.0d);
        java.lang.String str15 = weightHelper0.getCategory(9.160037728872096E-25d, 1.8048281821935056E14d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
    }

    @Test
    public void test0920() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0920");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory(320000.0d, (double) (short) 0);
        java.lang.String str12 = weightHelper0.getCategory(36982.24852071004d, 1.8019158683881721E-6d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
    }

    @Test
    public void test0921() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0921");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 'a', (double) (byte) 1);
        double double18 = weightHelper0.calculateBMI((double) 'a', 0.5968666122448982d);
        double double21 = weightHelper0.calculateBMI(4.177403013214351E18d, 36982.248520710054d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 0.6343571179135915d + "'", double18 == 0.6343571179135915d);
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 2.1192420439195367E-29d + "'", double21 == 2.1192420439195367E-29d);
    }

    @Test
    public void test0922() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0922");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getCategory((double) 1, (double) '4');
        java.lang.String str12 = weightHelper0.getCategory((double) 1, (double) 100);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 100, 187.05669248050785d);
        java.lang.String str18 = weightHelper0.getBMICategory(399800.50503395044d, 2.0093149942970325E14d);
        java.lang.String str21 = weightHelper0.getBMICategory(3.8979705925618926E161d, 0.9700000000000003d);
        double double24 = weightHelper0.calculateBMI(1.2066295650465105E34d, (double) 100.0f);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 6.868344582818765E-63d + "'", double24 == 6.868344582818765E-63d);
    }

    @Test
    public void test0923() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0923");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory((double) '4', (double) (short) 0);
        java.lang.String str9 = weightHelper0.getCategory((double) 100L, (double) 10);
        double double12 = weightHelper0.calculateBMI(0.7311616000000002d, 1.870566924805078E8d);
        double double15 = weightHelper0.calculateBMI(2.0884485837387323E8d, 173827.4543881453d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 3.4990206201747266E12d + "'", double12 == 3.4990206201747266E12d);
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 3.985389707130936E-8d + "'", double15 == 3.985389707130936E-8d);
    }

    @Test
    public void test0924() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0924");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        java.lang.String str6 = weightHelper0.getCategory((double) '4', (double) (short) 0);
        double double9 = weightHelper0.calculateBMI((double) '4', 1.0d);
        java.lang.String str12 = weightHelper0.getCategory(100000.0d, 18705.66924805078d);
        java.lang.String str15 = weightHelper0.getCategory(2.3520680736323562E-26d, 1.2243145300407938E21d);
        java.lang.String str18 = weightHelper0.getCategory(1.5913157778326414E102d, 5.1784254523558475E26d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 3.6982248520710055d + "'", double9 == 3.6982248520710055d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
    }

    @Test
    public void test0925() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0925");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        double double15 = weightHelper0.calculateBMI((double) '#', (double) (byte) 100);
        java.lang.String str18 = weightHelper0.getCategory((double) 1, (double) 100L);
        java.lang.String str21 = weightHelper0.getBMICategory((double) '#', 100000.0d);
        java.lang.String str24 = weightHelper0.getBMICategory(1.0000000000000003E-4d, 976.5625d);
        java.lang.String str27 = weightHelper0.getCategory((double) '4', 1.0E-4d);
        java.lang.String str30 = weightHelper0.getCategory(1.1015238847893782E-12d, 0.0d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 816.326530612245d + "'", double15 == 816.326530612245d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Underweight" + "'", str27, "Underweight");
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "Underweight" + "'", str30, "Underweight");
    }

    @Test
    public void test0926() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0926");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        double double12 = weightHelper0.calculateBMI(100.0d, (double) 1L);
        double double15 = weightHelper0.calculateBMI(0.5200000000000001d, (double) (short) 10);
        java.lang.String str18 = weightHelper0.getBMICategory(0.7311616000000002d, 816.326530612245d);
        java.lang.String str21 = weightHelper0.getBMICategory((double) ' ', (double) (byte) 10);
        double double24 = weightHelper0.calculateBMI((double) 1.0f, (double) (short) 0);
        java.lang.Class<?> wildcardClass25 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.0d + "'", double12 == 1.0d);
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 369822.4852071004d + "'", double15 == 369822.4852071004d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 0.0d + "'", double24 == 0.0d);
        org.junit.Assert.assertNotNull(wildcardClass25);
    }

    @Test
    public void test0927() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0927");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI((double) (short) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) (byte) 100, (double) (short) 10);
        java.lang.String str12 = weightHelper0.getCategory(2.2073469387755106E-7d, 369.82248520710056d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
    }

    @Test
    public void test0928() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0928");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(10.0d, (double) (byte) 100);
        double double15 = weightHelper0.calculateBMI(0.07311616000000003d, (double) (byte) 0);
        java.lang.String str18 = weightHelper0.getBMICategory(816.326530612245d, 0.0d);
        double double21 = weightHelper0.calculateBMI(1.2243145300407937E25d, 1.2243145300407937E25d);
        java.lang.String str24 = weightHelper0.getBMICategory(9.160037728872096E-25d, (double) ' ');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.0d + "'", double15 == 0.0d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 8.167835760036927E-22d + "'", double21 == 8.167835760036927E-22d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
    }

    @Test
    public void test0929() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0929");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        java.lang.String str6 = weightHelper0.getBMICategory(9536.743164062493d, 1.0E-4d);
        double double9 = weightHelper0.calculateBMI(1801915.8683881708d, 1.178894265244995E171d);
        java.lang.String str12 = weightHelper0.getCategory(731161.6000000001d, 4.66169646152438E32d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 3.6308293324678805E162d + "'", double9 == 3.6308293324678805E162d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
    }

    @Test
    public void test0930() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0930");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory((double) '4', (double) (short) 0);
        java.lang.String str9 = weightHelper0.getCategory((double) 100L, (double) 10);
        java.lang.String str12 = weightHelper0.getCategory((double) 10L, 0.0d);
        java.lang.String str15 = weightHelper0.getCategory((double) (short) 1, (double) (byte) 0);
        double double18 = weightHelper0.calculateBMI(9.765625E-6d, 350000.0d);
        double double21 = weightHelper0.calculateBMI(1.2382668868122613E-199d, 1870566.9248050782d);
        double double24 = weightHelper0.calculateBMI(2.249355943996306E42d, 1.2153549126237057E173d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 3.670016E19d + "'", double18 == 3.670016E19d);
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + Double.POSITIVE_INFINITY + "'", double21 == Double.POSITIVE_INFINITY);
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 2.402076039814884E92d + "'", double24 == 2.402076039814884E92d);
    }

    @Test
    public void test0931() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0931");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(10.0d, (double) (byte) 100);
        java.lang.String str15 = weightHelper0.getCategory(10.0d, (double) (byte) 10);
        java.lang.String str18 = weightHelper0.getCategory(7.30343560673393E59d, 8163265.30612245d);
        java.lang.String str21 = weightHelper0.getBMICategory(2.0093149942970325E14d, 0.0d);
        java.lang.String str24 = weightHelper0.getBMICategory(2125.146002715296d, 731161.6000000001d);
        java.lang.Class<?> wildcardClass25 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass25);
    }

    @Test
    public void test0932() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0932");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getBMICategory(8.163265306122451d, 999.9999999999998d);
        double double15 = weightHelper0.calculateBMI(27040.000000000004d, (double) 0);
        double double18 = weightHelper0.calculateBMI(8.163265306122455E-16d, 0.0d);
        java.lang.Class<?> wildcardClass19 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.0d + "'", double15 == 0.0d);
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 0.0d + "'", double18 == 0.0d);
        org.junit.Assert.assertNotNull(wildcardClass19);
    }

    @Test
    public void test0933() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0933");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        java.lang.String str6 = weightHelper0.getCategory((double) '4', (double) (short) 0);
        double double9 = weightHelper0.calculateBMI((double) '4', 1.0d);
        java.lang.String str12 = weightHelper0.getCategory(100000.0d, 18705.66924805078d);
        double double15 = weightHelper0.calculateBMI(52.0d, 0.7311616000000002d);
        java.lang.String str18 = weightHelper0.getCategory(3199.9999999999995d, 3.6982248520710055d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 3.6982248520710055d + "'", double9 == 3.6982248520710055d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 2.7040000000000006d + "'", double15 == 2.7040000000000006d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
    }

    @Test
    public void test0934() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0934");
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
        java.lang.String str30 = weightHelper0.getCategory(3.9087700648625036E-6d, 1500.624999999999d);
        double double33 = weightHelper0.calculateBMI(0.9700000000000003d, 841.5737428992218d);
        java.lang.Class<?> wildcardClass34 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.7311616000000002d + "'", double21 == 0.7311616000000002d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Underweight" + "'", str27, "Underweight");
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "Obese" + "'", str30, "Obese");
        org.junit.Assert.assertTrue("'" + double33 + "' != '" + 8944348.420652792d + "'", double33 == 8944348.420652792d);
        org.junit.Assert.assertNotNull(wildcardClass34);
    }

    @Test
    public void test0935() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0935");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 1, (double) 10);
        java.lang.String str15 = weightHelper0.getCategory(9309.47576718555d, (double) 100);
        java.lang.Class<?> wildcardClass16 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass16);
    }

    @Test
    public void test0936() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0936");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        java.lang.String str6 = weightHelper0.getBMICategory(1.0d, (double) (short) 10);
        java.lang.String str9 = weightHelper0.getCategory(36982.24852071004d, 3.4990206201747266E12d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Obese" + "'", str6, "Obese");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
    }

    @Test
    public void test0937() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0937");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        double double9 = weightHelper0.calculateBMI((double) '4', (double) 100);
        java.lang.String str12 = weightHelper0.getBMICategory(100000.0d, (double) 0L);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 1, (double) 10);
        java.lang.String str18 = weightHelper0.getBMICategory(1500.624999999999d, 0.0d);
        java.lang.String str21 = weightHelper0.getBMICategory(3.4990206201747266E12d, 3.908770064862507E-6d);
        double double24 = weightHelper0.calculateBMI(1526.993408004146d, 1.1130592235183502E42d);
        java.lang.Class<?> wildcardClass25 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 369.82248520710056d + "'", double9 == 369.82248520710056d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 4.7735771766009655E39d + "'", double24 == 4.7735771766009655E39d);
        org.junit.Assert.assertNotNull(wildcardClass25);
    }

    @Test
    public void test0938() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0938");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        java.lang.String str6 = weightHelper0.getBMICategory((double) 10L, (double) 100.0f);
        double double9 = weightHelper0.calculateBMI(0.9700000000000003d, 976.5625d);
        double double12 = weightHelper0.calculateBMI(2.7039999999999984E13d, 2.5583495150799443E23d);
        java.lang.String str15 = weightHelper0.getBMICategory(4.288700076094618E-7d, 3.499020620174724E10d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Obese" + "'", str6, "Obese");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 1.0379025401211599E7d + "'", double9 == 1.0379025401211599E7d);
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 3.499020620174729d + "'", double12 == 3.499020620174729d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
    }

    @Test
    public void test0939() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0939");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        java.lang.String str6 = weightHelper0.getBMICategory(1.0d, (double) (short) 10);
        java.lang.String str9 = weightHelper0.getCategory(0.9700000000000003d, (double) 100);
        double double12 = weightHelper0.calculateBMI(2.005837838722136E-77d, 2.6093178123163424E154d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Obese" + "'", str6, "Obese");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + Double.POSITIVE_INFINITY + "'", double12 == Double.POSITIVE_INFINITY);
    }

    @Test
    public void test0940() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0940");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getCategory((double) 1, (double) '4');
        java.lang.String str12 = weightHelper0.getCategory((double) 1, (double) 100);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 100, 187.05669248050785d);
        double double18 = weightHelper0.calculateBMI(1.0379025401211599E7d, (double) 0.0f);
        java.lang.String str21 = weightHelper0.getCategory(1870566.9248050784d, 1367.686705647561d);
        // The following exception was thrown during execution in test generation
        try {
            double double24 = weightHelper0.calculateBMI(0.0d, (double) (short) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 0.0d + "'", double18 == 0.0d);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
    }

    @Test
    public void test0941() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0941");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getBMICategory(369822.4852071004d, 1.0741743412930342d);
        java.lang.String str12 = weightHelper0.getCategory(7.490071650708798E-91d, 3.337860107421876E29d);
        java.lang.Class<?> wildcardClass13 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test0942() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0942");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        double double9 = weightHelper0.calculateBMI((double) '4', 0.7311616000000002d);
        double double12 = weightHelper0.calculateBMI(2.5583495150799464E7d, 2.7039999999999984E13d);
        java.lang.Class<?> wildcardClass13 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 2.7040000000000006d + "'", double9 == 2.7040000000000006d);
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 413.1301916758596d + "'", double12 == 413.1301916758596d);
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test0943() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0943");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 1.0f, 0.0d);
        java.lang.String str18 = weightHelper0.getCategory(999.9999999999998d, (double) 0);
        double double21 = weightHelper0.calculateBMI((double) (byte) 100, (double) 10);
        java.lang.String str24 = weightHelper0.getBMICategory(999.9999999999998d, (double) (byte) 0);
        java.lang.String str27 = weightHelper0.getBMICategory(3.337860107421876E29d, 3.481199873082593E110d);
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
    public void test0944() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0944");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI(9999999.999999998d, 1526.993408004146d);
        java.lang.String str9 = weightHelper0.getCategory(1.5006249999999997E-9d, 0.0d);
        java.lang.String str12 = weightHelper0.getBMICategory(5.999230786685234E-111d, 173827.4543881453d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 1.5269934080041466E-7d + "'", double6 == 1.5269934080041466E-7d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
    }

    @Test
    public void test0945() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0945");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory((double) '4', (double) (short) 0);
        java.lang.String str9 = weightHelper0.getCategory((double) 100L, (double) 10);
        java.lang.String str12 = weightHelper0.getCategory((double) 10L, 0.0d);
        java.lang.String str15 = weightHelper0.getCategory((double) (short) 1, (double) (byte) 0);
        double double18 = weightHelper0.calculateBMI(9.765625E-6d, 350000.0d);
        double double21 = weightHelper0.calculateBMI(1.2382668868122613E-199d, 1870566.9248050782d);
        java.lang.Class<?> wildcardClass22 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 3.670016E19d + "'", double18 == 3.670016E19d);
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + Double.POSITIVE_INFINITY + "'", double21 == Double.POSITIVE_INFINITY);
        org.junit.Assert.assertNotNull(wildcardClass22);
    }

    @Test
    public void test0946() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0946");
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
        java.lang.String str30 = weightHelper0.getCategory(999999.9999999997d, 5.540693623171629E-11d);
        java.lang.String str33 = weightHelper0.getBMICategory(3.6982248520710025E14d, 369.82248520710056d);
        java.lang.String str36 = weightHelper0.getBMICategory(2.2073469387755106E-7d, 9.999999999999992E13d);
        java.lang.String str39 = weightHelper0.getCategory(731.1615999999997d, 8.163265306122455E-16d);
        java.lang.Class<?> wildcardClass40 = weightHelper0.getClass();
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
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "Underweight" + "'", str33, "Underweight");
        org.junit.Assert.assertEquals("'" + str36 + "' != '" + "Obese" + "'", str36, "Obese");
        org.junit.Assert.assertEquals("'" + str39 + "' != '" + "Underweight" + "'", str39, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass40);
    }

    @Test
    public void test0947() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0947");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        double double15 = weightHelper0.calculateBMI((double) '#', (double) (byte) 100);
        java.lang.String str18 = weightHelper0.getCategory((double) 1, (double) 100L);
        double double21 = weightHelper0.calculateBMI(4.141862773394946E-61d, 8.167835760036927E-22d);
        java.lang.String str24 = weightHelper0.getCategory(5.1784254523558475E22d, 0.0d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 816.326530612245d + "'", double15 == 816.326530612245d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 4.7611907861170415E103d + "'", double21 == 4.7611907861170415E103d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Underweight" + "'", str24, "Underweight");
    }

    @Test
    public void test0948() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0948");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(10.0d, (double) (byte) 100);
        java.lang.String str15 = weightHelper0.getCategory((double) 'a', (double) (short) 100);
        java.lang.String str18 = weightHelper0.getCategory(1870566.9248050784d, 3.246900796749102E20d);
        java.lang.String str21 = weightHelper0.getCategory(369.82248520710056d, 27040.000000000004d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
    }

    @Test
    public void test0949() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0949");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        double double12 = weightHelper0.calculateBMI(100.0d, (double) 1L);
        double double15 = weightHelper0.calculateBMI(0.5200000000000001d, (double) (short) 10);
        java.lang.String str18 = weightHelper0.getBMICategory(0.7311616000000002d, 816.326530612245d);
        java.lang.String str21 = weightHelper0.getBMICategory(52.0d, 100000.0d);
        java.lang.String str24 = weightHelper0.getCategory((double) 1L, (double) (short) 1);
        java.lang.String str27 = weightHelper0.getCategory(1.0379025401211599E7d, 1500.624999999999d);
        double double30 = weightHelper0.calculateBMI(10628.122010840676d, 5.999230786685234E-111d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.0d + "'", double12 == 1.0d);
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 369822.4852071004d + "'", double15 == 369822.4852071004d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Underweight" + "'", str27, "Underweight");
        org.junit.Assert.assertTrue("'" + double30 + "' != '" + 5.31107588098309E-115d + "'", double30 == 5.31107588098309E-115d);
    }

    @Test
    public void test0950() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0950");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        java.lang.String str6 = weightHelper0.getBMICategory((double) 10L, (double) 100.0f);
        double double9 = weightHelper0.calculateBMI(0.9700000000000003d, 976.5625d);
        java.lang.String str12 = weightHelper0.getBMICategory(4.288700076094618E-7d, (double) 1.0f);
        java.lang.Class<?> wildcardClass13 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Obese" + "'", str6, "Obese");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 1.0379025401211599E7d + "'", double9 == 1.0379025401211599E7d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test0951() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0951");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getCategory((double) 1, (double) '4');
        java.lang.String str12 = weightHelper0.getCategory((double) 1, (double) 100);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 100, 187.05669248050785d);
        java.lang.String str18 = weightHelper0.getCategory(1.0d, 0.0027722042974172643d);
        java.lang.String str21 = weightHelper0.getBMICategory(18705.66924805078d, 2.857942574656973E-9d);
        double double24 = weightHelper0.calculateBMI(1.117104038291527E-44d, 14119.380624999989d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Overweight" + "'", str18, "Overweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 1.131431856107825E96d + "'", double24 == 1.131431856107825E96d);
    }

    @Test
    public void test0952() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0952");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        java.lang.String str6 = weightHelper0.getCategory((double) '#', (double) 1L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 10.0f, (double) 10.0f);
        double double12 = weightHelper0.calculateBMI(18705.66924805078d, (double) 'a');
        java.lang.String str15 = weightHelper0.getBMICategory((double) 1.0f, 791.8367346938777d);
        // The following exception was thrown during execution in test generation
        try {
            double double18 = weightHelper0.calculateBMI((double) (short) 0, 8.951717706878747E15d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 0.0027722042974172643d + "'", double12 == 0.0027722042974172643d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
    }

    @Test
    public void test0953() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0953");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        java.lang.String str6 = weightHelper0.getCategory((double) '#', (double) 1L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 10.0f, (double) 10.0f);
        double double12 = weightHelper0.calculateBMI(0.7311616000000002d, (double) 100);
        java.lang.String str15 = weightHelper0.getBMICategory((double) '#', 1.5006249999999997E-9d);
        java.lang.String str18 = weightHelper0.getCategory((double) 100, 1870566.9248050782d);
        java.lang.String str21 = weightHelper0.getBMICategory(27040.000000000004d, 10.0d);
        java.lang.String str24 = weightHelper0.getBMICategory(5.31107588098309E-115d, 36982.248520710054d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1870566.9248050782d + "'", double12 == 1870566.9248050782d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
    }

    @Test
    public void test0954() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0954");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        java.lang.String str6 = weightHelper0.getBMICategory((double) 10L, (double) 100.0f);
        double double9 = weightHelper0.calculateBMI(0.9700000000000003d, 976.5625d);
        double double12 = weightHelper0.calculateBMI(2.7039999999999984E13d, 2.5583495150799443E23d);
        java.lang.Class<?> wildcardClass13 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Obese" + "'", str6, "Obese");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 1.0379025401211599E7d + "'", double9 == 1.0379025401211599E7d);
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 3.499020620174729d + "'", double12 == 3.499020620174729d);
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test0955() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0955");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory((double) 1L, (double) 10L);
        double double6 = weightHelper0.calculateBMI((double) (byte) 100, 369822.4852071004d);
        java.lang.String str9 = weightHelper0.getCategory(3.668989045820334E32d, 0.1048576d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 369822.4852071004d + "'", double6 == 369822.4852071004d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
    }

    @Test
    public void test0956() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0956");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        double double6 = weightHelper0.calculateBMI(999.9999999999998d, (double) '4');
        java.lang.String str9 = weightHelper0.getCategory((double) 1, (double) 0);
        java.lang.String str12 = weightHelper0.getCategory(1.0E9d, 999.9999999999998d);
        java.lang.String str15 = weightHelper0.getCategory((double) '#', 0.0d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.5200000000000001d + "'", double6 == 0.5200000000000001d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
    }

    @Test
    public void test0957() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0957");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        java.lang.String str6 = weightHelper0.getBMICategory(1.0d, (double) (short) 10);
        java.lang.String str9 = weightHelper0.getCategory(0.07311616000000003d, (double) ' ');
        double double12 = weightHelper0.calculateBMI(100000.0d, 8163265.30612245d);
        java.lang.String str15 = weightHelper0.getBMICategory(5.689630136226775E-10d, 3.4990206201747274E8d);
        java.lang.Class<?> wildcardClass16 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Obese" + "'", str6, "Obese");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 8.163265306122451d + "'", double12 == 8.163265306122451d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass16);
    }

    @Test
    public void test0958() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0958");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory((double) 1L, (double) 10L);
        double double6 = weightHelper0.calculateBMI(100.0d, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory((double) (byte) 10, 1.0d);
        java.lang.String str12 = weightHelper0.getBMICategory(999.9999999999998d, 2.8011163836097028E-15d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
    }

    @Test
    public void test0959() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0959");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(10.0d, (double) (byte) 100);
        java.lang.String str15 = weightHelper0.getCategory((double) 'a', (double) (short) 100);
        java.lang.String str18 = weightHelper0.getCategory(1.5006250000000012E-15d, 1.2243145300407938E21d);
        double double21 = weightHelper0.calculateBMI(3.4990206201747266E12d, 3.49902062017473d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 2.8579425746569764E-21d + "'", double21 == 2.8579425746569764E-21d);
    }

    @Test
    public void test0960() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0960");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        java.lang.String str6 = weightHelper0.getBMICategory((double) 10L, (double) 100.0f);
        java.lang.String str9 = weightHelper0.getCategory((double) (short) 10, (double) 0);
        java.lang.String str12 = weightHelper0.getCategory(187.05669248050785d, (double) (byte) 0);
        double double15 = weightHelper0.calculateBMI(0.003200000000000001d, 9.765625E-6d);
        double double18 = weightHelper0.calculateBMI(3.391600700013331E-44d, 3.6308293324678805E162d);
        java.lang.String str21 = weightHelper0.getBMICategory(3.4734145481057967E164d, 3.810968853561786E-60d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Obese" + "'", str6, "Obese");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 9536.743164062493d + "'", double15 == 9536.743164062493d);
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 3.1564317474469215E253d + "'", double18 == 3.1564317474469215E253d);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
    }

    @Test
    public void test0961() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0961");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getCategory((double) 1, (double) '4');
        java.lang.String str12 = weightHelper0.getCategory((double) (byte) 100, 0.07311616000000003d);
        double double15 = weightHelper0.calculateBMI((double) ' ', (double) 100L);
        java.lang.String str18 = weightHelper0.getCategory(100000.0d, 100.0d);
        java.lang.String str21 = weightHelper0.getCategory(8944348.420652792d, 2.558349515079947E-23d);
        java.lang.String str24 = weightHelper0.getCategory(10.0d, 187.05669248050785d);
        double double27 = weightHelper0.calculateBMI(1.5237821702778677E-40d, (double) 1.0f);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 976.5625d + "'", double15 == 976.5625d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertTrue("'" + double27 + "' != '" + 4.306795244066032E83d + "'", double27 == 4.306795244066032E83d);
    }

    @Test
    public void test0962() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0962");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(10.0d, (double) (byte) 100);
        double double15 = weightHelper0.calculateBMI(0.07311616000000003d, (double) (byte) 0);
        java.lang.String str18 = weightHelper0.getCategory(8163265.30612245d, (double) 100);
        java.lang.String str21 = weightHelper0.getBMICategory((double) (short) 10, 0.0015278483419965225d);
        java.lang.String str24 = weightHelper0.getCategory(7.490071650708798E-91d, 791.8367346938777d);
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
    public void test0963() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0963");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory(999.9999999999998d, (double) (short) 100);
        double double12 = weightHelper0.calculateBMI(369.82248520710056d, 0.0d);
        java.lang.String str15 = weightHelper0.getCategory((double) 10, 0.5200000000000001d);
        double double18 = weightHelper0.calculateBMI((double) (byte) 100, (double) (byte) 0);
        java.lang.Class<?> wildcardClass19 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 0.0d + "'", double12 == 0.0d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 0.0d + "'", double18 == 0.0d);
        org.junit.Assert.assertNotNull(wildcardClass19);
    }

    @Test
    public void test0964() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0964");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        double double9 = weightHelper0.calculateBMI(1.0000000000000003E-4d, 1.8029247261338664E-20d);
        double double12 = weightHelper0.calculateBMI(7.311616000000001E-6d, 1.0741743412930342d);
        double double15 = weightHelper0.calculateBMI(52.0d, 0.0d);
        java.lang.String str18 = weightHelper0.getCategory(1.778149886956718E-77d, 2.6093178123163424E154d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 1.802924726133865E-8d + "'", double9 == 1.802924726133865E-8d);
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 2.0093149942970325E14d + "'", double12 == 2.0093149942970325E14d);
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.0d + "'", double15 == 0.0d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
    }

    @Test
    public void test0965() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0965");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getBMICategory(369822.4852071004d, 1.0741743412930342d);
        java.lang.String str12 = weightHelper0.getBMICategory(0.09765625d, (double) 'a');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
    }

    @Test
    public void test0966() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0966");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 1.0f, 0.0d);
        java.lang.String str18 = weightHelper0.getCategory(999.9999999999998d, (double) 0);
        double double21 = weightHelper0.calculateBMI(369.82248520710056d, 10.0d);
        java.lang.String str24 = weightHelper0.getBMICategory((double) 10L, 369.82248520710056d);
        java.lang.String str27 = weightHelper0.getBMICategory((double) (byte) 1, (double) (byte) 0);
        java.lang.String str30 = weightHelper0.getBMICategory(2.770653062505704E9d, 1.0380989243844746E15d);
        java.lang.String str33 = weightHelper0.getCategory(1.0000000000000003E-4d, 28070.194915356184d);
        java.lang.String str36 = weightHelper0.getBMICategory(1.8449887838818836E125d, (double) '4');
        java.lang.String str39 = weightHelper0.getCategory(1.802924726133865E-8d, 731.1615999999997d);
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
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "Obese" + "'", str33, "Obese");
        org.junit.Assert.assertEquals("'" + str36 + "' != '" + "Underweight" + "'", str36, "Underweight");
        org.junit.Assert.assertEquals("'" + str39 + "' != '" + "Obese" + "'", str39, "Obese");
    }

    @Test
    public void test0967() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0967");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        java.lang.String str9 = weightHelper0.getCategory((double) (byte) 1, (double) 0L);
        java.lang.String str12 = weightHelper0.getCategory((double) 1.0f, 1870566.9248050782d);
        java.lang.String str15 = weightHelper0.getBMICategory(0.7311616000000002d, 7.588744818790516E7d);
        double double18 = weightHelper0.calculateBMI(1.0741743412930342d, (double) (short) 1);
        java.lang.String str21 = weightHelper0.getBMICategory(1.8029247261338664E-20d, 0.010000000000000004d);
        java.lang.String str24 = weightHelper0.getBMICategory(1.0E12d, 0.0d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 8666.633905981493d + "'", double18 == 8666.633905981493d);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Underweight" + "'", str24, "Underweight");
    }

    @Test
    public void test0968() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0968");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getCategory((double) 1, (double) '4');
        java.lang.String str12 = weightHelper0.getCategory((double) 1, (double) 100);
        java.lang.String str15 = weightHelper0.getBMICategory(100.0d, 0.0d);
        double double18 = weightHelper0.calculateBMI(999.9999999999998d, (double) 'a');
        java.lang.String str21 = weightHelper0.getBMICategory(2.3520680736323562E-26d, 2.8011163836097028E-15d);
        double double24 = weightHelper0.calculateBMI(3.4990206201747274E8d, 0.13864479285553924d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 0.9700000000000003d + "'", double18 == 0.9700000000000003d);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 1.1324278970283861E-14d + "'", double24 == 1.1324278970283861E-14d);
    }

    @Test
    public void test0969() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0969");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        double double9 = weightHelper0.calculateBMI((double) '4', 0.7311616000000002d);
        java.lang.String str12 = weightHelper0.getBMICategory(1.0E12d, 1.0E-4d);
        java.lang.String str15 = weightHelper0.getBMICategory(10.0d, 3.246900796749102E20d);
        java.lang.String str18 = weightHelper0.getCategory((double) 100.0f, 791.8367346938777d);
        java.lang.String str21 = weightHelper0.getCategory(350000.0d, 3.1708015593252895E21d);
        double double24 = weightHelper0.calculateBMI(9.22358759700933E-47d, 1.870566924805078E23d);
        java.lang.Class<?> wildcardClass25 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 2.7040000000000006d + "'", double9 == 2.7040000000000006d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 2.198738077980716E119d + "'", double24 == 2.198738077980716E119d);
        org.junit.Assert.assertNotNull(wildcardClass25);
    }

    @Test
    public void test0970() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0970");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        java.lang.String str6 = weightHelper0.getBMICategory((double) 10L, (double) 100.0f);
        java.lang.String str9 = weightHelper0.getCategory((double) (short) 10, (double) 0);
        java.lang.String str12 = weightHelper0.getBMICategory(5.1784254523558475E22d, 2.5583495150799464E7d);
        java.lang.String str15 = weightHelper0.getBMICategory(6.308470793365274E-20d, 2.264290939457275d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Obese" + "'", str6, "Obese");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
    }

    @Test
    public void test0971() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0971");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        double double12 = weightHelper0.calculateBMI(100.0d, (double) 1L);
        double double15 = weightHelper0.calculateBMI(0.5200000000000001d, (double) (short) 10);
        java.lang.String str18 = weightHelper0.getBMICategory(0.7311616000000002d, 816.326530612245d);
        java.lang.String str21 = weightHelper0.getBMICategory(52.0d, 100000.0d);
        java.lang.String str24 = weightHelper0.getCategory((double) 1L, (double) (short) 1);
        java.lang.String str27 = weightHelper0.getBMICategory(1.2243145300407937E25d, 3.4734145481057967E164d);
        java.lang.Class<?> wildcardClass28 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.0d + "'", double12 == 1.0d);
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 369822.4852071004d + "'", double15 == 369822.4852071004d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Obese" + "'", str27, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass28);
    }

    @Test
    public void test0972() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0972");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory((double) '4', (double) (short) 0);
        java.lang.String str9 = weightHelper0.getCategory((double) 100L, (double) 10);
        java.lang.String str12 = weightHelper0.getCategory((double) 10L, 0.0d);
        java.lang.String str15 = weightHelper0.getCategory((double) (short) 1, (double) (byte) 0);
        double double18 = weightHelper0.calculateBMI(9.765625E-6d, 350000.0d);
        double double21 = weightHelper0.calculateBMI(36982.248520710054d, 9.765625E-6d);
        double double24 = weightHelper0.calculateBMI(1.870566924805078E8d, 2.2073469387755106E-7d);
        double double27 = weightHelper0.calculateBMI(5.345972853145602E-7d, 5.272871995220629E108d);
        java.lang.Class<?> wildcardClass28 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 3.670016E19d + "'", double18 == 3.670016E19d);
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 7.140250000000002E-11d + "'", double21 == 7.140250000000002E-11d);
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 6.308470793365274E-20d + "'", double24 == 6.308470793365274E-20d);
        org.junit.Assert.assertTrue("'" + double27 + "' != '" + 1.8449887838818836E125d + "'", double27 == 1.8449887838818836E125d);
        org.junit.Assert.assertNotNull(wildcardClass28);
    }

    @Test
    public void test0973() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0973");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 100L, (double) 0);
        java.lang.String str18 = weightHelper0.getCategory((double) 'a', 320000.0d);
        double double21 = weightHelper0.calculateBMI(9309.47576718555d, (double) 10.0f);
        java.lang.String str24 = weightHelper0.getBMICategory(3.337860107421876E25d, 0.0d);
        java.lang.String str27 = weightHelper0.getBMICategory(976.5625d, 4.160039073811791E-17d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.0011538505154923236d + "'", double21 == 0.0011538505154923236d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Underweight" + "'", str24, "Underweight");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Underweight" + "'", str27, "Underweight");
    }

    @Test
    public void test0974() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0974");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        java.lang.String str9 = weightHelper0.getCategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory(8.163265306122447E8d, 7.918367346938779d);
        java.lang.String str15 = weightHelper0.getBMICategory(27040.000000000004d, 2.2073469387755106E-7d);
        java.lang.String str18 = weightHelper0.getBMICategory(0.10000000000000003d, (double) 1L);
        java.lang.String str21 = weightHelper0.getBMICategory(2.558349515079947E-23d, 7.213214636551769E8d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str24 = weightHelper0.getBMICategory((double) (-1.0f), 0.1048576d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
    }

    @Test
    public void test0975() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0975");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getBMICategory(8.163265306122451d, 999.9999999999998d);
        double double15 = weightHelper0.calculateBMI(27040.000000000004d, (double) 0);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str18 = weightHelper0.getCategory(0.0d, 1760.6686778651006d);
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
    public void test0976() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0976");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        double double9 = weightHelper0.calculateBMI((double) '4', (double) 100);
        java.lang.String str12 = weightHelper0.getBMICategory(100000.0d, (double) 0L);
        double double15 = weightHelper0.calculateBMI(0.005058012964672932d, (double) (short) 100);
        java.lang.String str18 = weightHelper0.getCategory(220734.6938775509d, 3.246900796749102E20d);
        double double21 = weightHelper0.calculateBMI(1870566.9248050777d, 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 369.82248520710056d + "'", double9 == 369.82248520710056d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 3.908770064862504E10d + "'", double15 == 3.908770064862504E10d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 2.8579425746569747E-6d + "'", double21 == 2.8579425746569747E-6d);
    }

    @Test
    public void test0977() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0977");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(320000.0d, (double) (byte) 1);
        java.lang.String str15 = weightHelper0.getBMICategory(320000.0d, (double) (short) 10);
        java.lang.String str18 = weightHelper0.getBMICategory(8163265.30612245d, 0.07577933008478051d);
        // The following exception was thrown during execution in test generation
        try {
            double double21 = weightHelper0.calculateBMI(8.163265306122447E8d, (double) (-1L));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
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
    public void test0978() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0978");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory((double) '4', (double) (short) 0);
        double double9 = weightHelper0.calculateBMI((double) 1.0f, (double) '#');
        double double12 = weightHelper0.calculateBMI((double) '#', 0.9700000000000003d);
        double double15 = weightHelper0.calculateBMI(1870566.9248050777d, 1367.686705647561d);
        java.lang.String str18 = weightHelper0.getBMICategory(7.311616000000002d, 2.5583495150799464E7d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 350000.0d + "'", double9 == 350000.0d);
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 7.918367346938779d + "'", double12 == 7.918367346938779d);
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 3.908770064862507E-6d + "'", double15 == 3.908770064862507E-6d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
    }

    @Test
    public void test0979() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0979");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory(999.9999999999998d, (double) (short) 100);
        java.lang.String str12 = weightHelper0.getCategory((double) (byte) 10, 1.0d);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 10, 0.07311616000000003d);
        java.lang.String str18 = weightHelper0.getCategory(9.694572197057706E17d, 8.732872643376933E156d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
    }

    @Test
    public void test0980() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0980");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory((double) 1L, (double) 10L);
        double double6 = weightHelper0.calculateBMI((double) (byte) 100, 369822.4852071004d);
        java.lang.String str9 = weightHelper0.getCategory(1.736441278395842E-8d, 5.327318760393474E-305d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 369822.4852071004d + "'", double6 == 369822.4852071004d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
    }

    @Test
    public void test0981() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0981");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        java.lang.String str6 = weightHelper0.getBMICategory((double) 10L, (double) 100.0f);
        double double9 = weightHelper0.calculateBMI(0.9700000000000003d, 976.5625d);
        java.lang.String str12 = weightHelper0.getCategory(0.0015278483419965225d, 187.05669248050785d);
        double double15 = weightHelper0.calculateBMI(7.311616000000002d, 1.0380989243844737E19d);
        java.lang.String str18 = weightHelper0.getCategory((double) (byte) 1, 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Obese" + "'", str6, "Obese");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 1.0379025401211599E7d + "'", double9 == 1.0379025401211599E7d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 1.9418335126293247E21d + "'", double15 == 1.9418335126293247E21d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
    }

    @Test
    public void test0982() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0982");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        java.lang.String str6 = weightHelper0.getCategory((double) '#', (double) 1L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 10.0f, (double) 10.0f);
        double double12 = weightHelper0.calculateBMI(18705.66924805078d, (double) 'a');
        java.lang.Class<?> wildcardClass13 = weightHelper0.getClass();
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 0.0027722042974172643d + "'", double12 == 0.0027722042974172643d);
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test0983() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0983");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        double double9 = weightHelper0.calculateBMI((double) '4', 0.7311616000000002d);
        java.lang.String str12 = weightHelper0.getBMICategory(1.0E12d, 1.0E-4d);
        java.lang.String str15 = weightHelper0.getBMICategory(10.0d, 3.246900796749102E20d);
        java.lang.String str18 = weightHelper0.getCategory((double) 100.0f, 791.8367346938777d);
        double double21 = weightHelper0.calculateBMI(36982.248520710054d, 2.868457631968686E-84d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 2.7040000000000006d + "'", double9 == 2.7040000000000006d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 2.097306071722436E-89d + "'", double21 == 2.097306071722436E-89d);
    }

    @Test
    public void test0984() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0984");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        java.lang.String str6 = weightHelper0.getCategory((double) '#', (double) 1L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 10.0f, (double) 10.0f);
        java.lang.String str12 = weightHelper0.getBMICategory(3.49902062017473d, (double) (byte) 0);
        java.lang.Class<?> wildcardClass13 = weightHelper0.getClass();
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test0985() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0985");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory(320000.0d, (double) (short) 0);
        java.lang.String str12 = weightHelper0.getCategory((double) 1, (double) '4');
        double double15 = weightHelper0.calculateBMI((double) 100.0f, (double) 1L);
        java.lang.String str18 = weightHelper0.getCategory(976.5625d, 791.8367346938777d);
        java.lang.String str21 = weightHelper0.getBMICategory(187.0566924805079d, 8.167835760036927E-22d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 1.0d + "'", double15 == 1.0d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
    }

    @Test
    public void test0986() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0986");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory(320000.0d, (double) (short) 0);
        java.lang.String str12 = weightHelper0.getCategory((double) 1, (double) '4');
        java.lang.String str15 = weightHelper0.getBMICategory(350000.0d, (double) 0L);
        double double18 = weightHelper0.calculateBMI(0.07311616000000003d, 1.0000000000000003E-4d);
        double double21 = weightHelper0.calculateBMI(3.4734145481057967E164d, 7.311616000000002d);
        java.lang.String str24 = weightHelper0.getCategory(4.177403013214351E18d, 2.743090284920927E114d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 187.05669248050785d + "'", double18 == 187.05669248050785d);
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.0d + "'", double21 == 0.0d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
    }

    @Test
    public void test0987() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0987");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        double double15 = weightHelper0.calculateBMI((double) '#', (double) (byte) 100);
        java.lang.String str18 = weightHelper0.getCategory((double) 1, (double) 100L);
        java.lang.String str21 = weightHelper0.getBMICategory((double) (byte) 10, (double) 10.0f);
        double double24 = weightHelper0.calculateBMI((double) 10, (double) 0L);
        java.lang.String str27 = weightHelper0.getCategory(3.9305184951333856E14d, 2.558349515079947E-23d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 816.326530612245d + "'", double15 == 816.326530612245d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 0.0d + "'", double24 == 0.0d);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Underweight" + "'", str27, "Underweight");
    }

    @Test
    public void test0988() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0988");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        double double12 = weightHelper0.calculateBMI(100.0d, (double) 1L);
        double double15 = weightHelper0.calculateBMI(320000.0d, 3.9305184951333856E14d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.0d + "'", double12 == 1.0d);
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 3.838396967903697E7d + "'", double15 == 3.838396967903697E7d);
    }

    @Test
    public void test0989() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0989");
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
        java.lang.String str30 = weightHelper0.getCategory(3.9087700648625036E-6d, 1500.624999999999d);
        double double33 = weightHelper0.calculateBMI(0.9700000000000003d, 841.5737428992218d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str36 = weightHelper0.getBMICategory(0.0d, 1.8019158683881721E-6d);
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
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.7311616000000002d + "'", double21 == 0.7311616000000002d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Underweight" + "'", str27, "Underweight");
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "Obese" + "'", str30, "Obese");
        org.junit.Assert.assertTrue("'" + double33 + "' != '" + 8944348.420652792d + "'", double33 == 8944348.420652792d);
    }

    @Test
    public void test0990() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0990");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory(999.9999999999998d, (double) (short) 100);
        java.lang.String str12 = weightHelper0.getCategory((double) (byte) 10, 1.0d);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 10, 0.07311616000000003d);
        java.lang.String str18 = weightHelper0.getBMICategory(1.870566924805078E8d, (double) (byte) 1);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str21 = weightHelper0.getBMICategory((double) (byte) -1, 2.295331232724729E94d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
    }

    @Test
    public void test0991() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0991");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(10.0d, (double) (byte) 100);
        java.lang.String str15 = weightHelper0.getCategory(999999.9999999997d, 2.7040000000000006d);
        java.lang.String str18 = weightHelper0.getBMICategory(1.0380989243844737E19d, 5.603538109544024E-49d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
    }

    @Test
    public void test0992() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0992");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory(999.9999999999998d, (double) (short) 100);
        java.lang.String str12 = weightHelper0.getCategory((double) (byte) 10, 1.0d);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 10, 0.07311616000000003d);
        double double18 = weightHelper0.calculateBMI((double) 10L, (double) 10.0f);
        java.lang.String str21 = weightHelper0.getCategory(4.801999999999999E-9d, 0.0027722042974172643d);
        java.lang.String str24 = weightHelper0.getCategory(0.3200000000000002d, 2.7683721890332596E24d);
        double double27 = weightHelper0.calculateBMI(1.5278483419965221E50d, 0.10000000000000003d);
        double double30 = weightHelper0.calculateBMI(8.163265306122451d, 1.8039341487194443E-38d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 999.9999999999998d + "'", double18 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertTrue("'" + double27 + "' != '" + 4.283901786192272E-98d + "'", double27 == 4.283901786192272E-98d);
        org.junit.Assert.assertTrue("'" + double30 + "' != '" + 2.7070286819221148E-36d + "'", double30 == 2.7070286819221148E-36d);
    }

    @Test
    public void test0993() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0993");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory((double) '4', (double) (short) 0);
        java.lang.String str9 = weightHelper0.getCategory((double) 100L, (double) 10);
        double double12 = weightHelper0.calculateBMI(0.7311616000000002d, 1.870566924805078E8d);
        double double15 = weightHelper0.calculateBMI((double) '#', 187.05669248050785d);
        java.lang.String str18 = weightHelper0.getCategory(8666.633905981493d, 2.052384862662374E-5d);
        java.lang.String str21 = weightHelper0.getCategory(2.2085827895139864E-13d, 4.7611907861170415E103d);
        java.lang.String str24 = weightHelper0.getCategory(1.3607209853708393E103d, 4.299663290009387E-46d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 3.4990206201747266E12d + "'", double12 == 3.4990206201747266E12d);
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 1526.993408004146d + "'", double15 == 1526.993408004146d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Underweight" + "'", str24, "Underweight");
    }

    @Test
    public void test0994() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0994");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI((double) (short) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100L, 0.07311616000000003d);
        java.lang.String str12 = weightHelper0.getBMICategory(816.326530612245d, 1.0000000000000003E-4d);
        double double15 = weightHelper0.calculateBMI(8.163265306122447E8d, (double) 1.0f);
        double double18 = weightHelper0.calculateBMI(0.1048576d, 0.3200000000000002d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 1.5006250000000007E-14d + "'", double15 == 1.5006250000000007E-14d);
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 291038.30456733727d + "'", double18 == 291038.30456733727d);
    }

    @Test
    public void test0995() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0995");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI((double) (short) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) (byte) 100, (double) (short) 10);
        java.lang.String str12 = weightHelper0.getBMICategory(3.8049818981501697E-13d, 1.0380989243844746E15d);
        java.lang.String str15 = weightHelper0.getCategory(2.2468393161786995E83d, 220734.6938775509d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
    }

    @Test
    public void test0996() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0996");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        double double9 = weightHelper0.calculateBMI((double) '4', (double) 100);
        java.lang.String str12 = weightHelper0.getCategory(18705.66924805078d, 1870566.9248050782d);
        java.lang.String str15 = weightHelper0.getBMICategory(6.545152241309803E-19d, 2.0884485837387323E8d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 369.82248520710056d + "'", double9 == 369.82248520710056d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
    }

    @Test
    public void test0997() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0997");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory(999.9999999999998d, (double) (short) 100);
        java.lang.String str12 = weightHelper0.getCategory((double) (byte) 10, 1.0d);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 10, 0.07311616000000003d);
        double double18 = weightHelper0.calculateBMI((double) 10L, (double) 10.0f);
        java.lang.String str21 = weightHelper0.getCategory(4.801999999999999E-9d, 0.0027722042974172643d);
        java.lang.String str24 = weightHelper0.getCategory(7.588744818790516E7d, 9.309475767185547E9d);
        double double27 = weightHelper0.calculateBMI(3.4990206201747274E8d, 2.7040000000000006d);
        double double30 = weightHelper0.calculateBMI(369.82248520710056d, 2.3740091815923527E7d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 999.9999999999998d + "'", double18 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Underweight" + "'", str24, "Underweight");
        org.junit.Assert.assertTrue("'" + double27 + "' != '" + 2.2085827895139864E-13d + "'", double27 == 2.2085827895139864E-13d);
        org.junit.Assert.assertTrue("'" + double30 + "' != '" + 1735784.3516277557d + "'", double30 == 1735784.3516277557d);
    }

    @Test
    public void test0998() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0998");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 100L, (double) 0);
        java.lang.String str18 = weightHelper0.getCategory((double) 100.0f, 0.5200000000000001d);
        java.lang.String str21 = weightHelper0.getCategory((double) (short) 10, 1.5006250000000012E-15d);
        java.lang.String str24 = weightHelper0.getCategory(3.499020620174729d, 8.163265306122451d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
    }

    @Test
    public void test0999() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test0999");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 1.0f, 0.0d);
        java.lang.String str18 = weightHelper0.getCategory(999.9999999999998d, (double) 0);
        double double21 = weightHelper0.calculateBMI(369.82248520710056d, 10.0d);
        java.lang.String str24 = weightHelper0.getCategory(1.0E-4d, 0.1048576d);
        java.lang.String str27 = weightHelper0.getCategory(2.005837838722136E-77d, (double) (short) 10);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.7311616000000002d + "'", double21 == 0.7311616000000002d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Obese" + "'", str27, "Obese");
    }

    @Test
    public void test1000() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test1000");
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
        java.lang.String str30 = weightHelper0.getCategory(3.9087700648625036E-6d, 1500.624999999999d);
        double double33 = weightHelper0.calculateBMI(0.9700000000000003d, 841.5737428992218d);
        double double36 = weightHelper0.calculateBMI(55485.98803698586d, 7.066624487560918E99d);
        double double39 = weightHelper0.calculateBMI(953674.3164062491d, 5.537949004255821E-63d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.7311616000000002d + "'", double21 == 0.7311616000000002d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Underweight" + "'", str27, "Underweight");
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "Obese" + "'", str30, "Obese");
        org.junit.Assert.assertTrue("'" + double33 + "' != '" + 8944348.420652792d + "'", double33 == 8944348.420652792d);
        org.junit.Assert.assertTrue("'" + double36 + "' != '" + 2.295331232724729E94d + "'", double36 == 2.295331232724729E94d);
        org.junit.Assert.assertTrue("'" + double39 + "' != '" + 6.0890393242098075E-71d + "'", double39 == 6.0890393242098075E-71d);
    }
}

