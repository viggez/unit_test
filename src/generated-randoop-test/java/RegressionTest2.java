import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class RegressionTest2 {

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
    public void test1001() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1001");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 'a', (double) (byte) 1);
        double double18 = weightHelper0.calculateBMI(1.0E12d, (double) (byte) 0);
        java.lang.String str21 = weightHelper0.getCategory(0.003200000000000001d, 0.006000022680560083d);
        java.lang.String str24 = weightHelper0.getBMICategory(8.163265306122447E8d, 1.9418335126293247E21d);
        double double27 = weightHelper0.calculateBMI(4.93393940523595E68d, 5.09426524416116E183d);
        java.lang.String str30 = weightHelper0.getCategory(1.5538251515789195E34d, 1.0d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 0.0d + "'", double18 == 0.0d);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertTrue("'" + double27 + "' != '" + 2.092637148606185E50d + "'", double27 == 2.092637148606185E50d);
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "Underweight" + "'", str30, "Underweight");
    }

    @Test
    public void test1002() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1002");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        double double12 = weightHelper0.calculateBMI((double) 10, 100.0d);
        double double15 = weightHelper0.calculateBMI((double) 'a', 791.8367346938777d);
        java.lang.String str18 = weightHelper0.getCategory(3698.2248520710045d, 6.307326953817051E15d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 9999.999999999998d + "'", double12 == 9999.999999999998d);
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 841.5737428992218d + "'", double15 == 841.5737428992218d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
    }

    @Test
    public void test1003() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1003");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory((double) 1L, (double) 10L);
        double double6 = weightHelper0.calculateBMI((double) (byte) 100, 369822.4852071004d);
        double double9 = weightHelper0.calculateBMI(3.9221947319697356E-26d, 3.838312134308439E104d);
        java.lang.String str12 = weightHelper0.getCategory(1.5913157778326414E102d, 173827.4543881453d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 369822.4852071004d + "'", double6 == 369822.4852071004d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 2.4950656940623443E159d + "'", double9 == 2.4950656940623443E159d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
    }

    @Test
    public void test1004() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1004");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI((double) (short) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100L, 0.07311616000000003d);
        java.lang.String str12 = weightHelper0.getBMICategory((double) 1, (double) 100.0f);
        double double15 = weightHelper0.calculateBMI(7.22553206322641E-65d, (double) 1L);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 1.9154037568127104E132d + "'", double15 == 1.9154037568127104E132d);
    }

    @Test
    public void test1005() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1005");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI((double) (short) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getBMICategory(999.9999999999998d, (double) (byte) 100);
        java.lang.String str12 = weightHelper0.getBMICategory((double) 10L, 0.7311616000000002d);
        java.lang.String str15 = weightHelper0.getCategory(0.1048576d, (double) (byte) 10);
        double double18 = weightHelper0.calculateBMI(2.7039999999999984E13d, 4.160039073811791E-17d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 5.689630136226787E-40d + "'", double18 == 5.689630136226787E-40d);
    }

    @Test
    public void test1006() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1006");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        double double9 = weightHelper0.calculateBMI((double) '4', 0.7311616000000002d);
        java.lang.String str12 = weightHelper0.getBMICategory(1.0E12d, 1.0E-4d);
        java.lang.String str15 = weightHelper0.getCategory(369822.4852071004d, (double) 'a');
        double double18 = weightHelper0.calculateBMI(1870566.9248050782d, 0.010034344990583905d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 2.7040000000000006d + "'", double9 == 2.7040000000000006d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 2.8677581757385676E-11d + "'", double18 == 2.8677581757385676E-11d);
    }

    @Test
    public void test1007() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1007");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI((double) (short) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100L, 0.07311616000000003d);
        java.lang.String str12 = weightHelper0.getBMICategory((double) 1, (double) 100.0f);
        java.lang.String str15 = weightHelper0.getCategory(369.82248520710056d, 1.0000000000000003E-4d);
        java.lang.String str18 = weightHelper0.getBMICategory(0.003200000000000001d, 2.198738077980716E119d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
    }

    @Test
    public void test1008() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1008");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        double double15 = weightHelper0.calculateBMI((double) '#', (double) (byte) 100);
        java.lang.String str18 = weightHelper0.getCategory((double) 1, (double) 100L);
        java.lang.String str21 = weightHelper0.getBMICategory(0.003200000000000001d, 1.0E12d);
        java.lang.String str24 = weightHelper0.getBMICategory(0.07311616000000003d, 1.3491723543310228E-36d);
        double double27 = weightHelper0.calculateBMI(4.7735771766009655E39d, 1.0741743412930342d);
        java.lang.String str30 = weightHelper0.getBMICategory(0.0027722042974172643d, 1.0380989243844746E15d);
        double double33 = weightHelper0.calculateBMI(841.5737428992218d, (double) 100L);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 816.326530612245d + "'", double15 == 816.326530612245d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Underweight" + "'", str24, "Underweight");
        org.junit.Assert.assertTrue("'" + double27 + "' != '" + 4.7139706849105386E-76d + "'", double27 == 4.7139706849105386E-76d);
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "Obese" + "'", str30, "Obese");
        org.junit.Assert.assertTrue("'" + double33 + "' != '" + 1.4119380624999993d + "'", double33 == 1.4119380624999993d);
    }

    @Test
    public void test1009() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1009");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory(100.0d, 369.82248520710056d);
        java.lang.String str6 = weightHelper0.getCategory(1870566.9248050777d, 5.583831202533444E9d);
        double double9 = weightHelper0.calculateBMI(0.005345972853145605d, 4.299663290009387E-46d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 1.5044610511551138E-37d + "'", double9 == 1.5044610511551138E-37d);
    }

    @Test
    public void test1010() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1010");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        double double9 = weightHelper0.calculateBMI((double) '4', (double) 100);
        java.lang.String str12 = weightHelper0.getBMICategory(100000.0d, (double) 0L);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 1, (double) 10);
        java.lang.String str18 = weightHelper0.getBMICategory(1500.624999999999d, 0.0d);
        java.lang.String str21 = weightHelper0.getCategory(1.5237821702778677E-40d, 9.999999999999994E7d);
        java.lang.String str24 = weightHelper0.getBMICategory(9.22358759700933E-47d, 3.1999999999999993E7d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 369.82248520710056d + "'", double9 == 369.82248520710056d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
    }

    @Test
    public void test1011() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1011");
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
        java.lang.String str30 = weightHelper0.getBMICategory(5.754638688565151E27d, 8.167835760036932E-22d);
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
    public void test1012() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1012");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        java.lang.String str6 = weightHelper0.getCategory((double) '#', (double) 1L);
        java.lang.String str9 = weightHelper0.getCategory(0.005345972853145603d, 3.6982248520710055d);
        double double12 = weightHelper0.calculateBMI(2.770653062505704E9d, (double) 1.0f);
        double double15 = weightHelper0.calculateBMI(1.3026738800515895E-15d, 1.0379025401211599E7d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.3026738800515895E-15d + "'", double12 == 1.3026738800515895E-15d);
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 6.116249094385444E40d + "'", double15 == 6.116249094385444E40d);
    }

    @Test
    public void test1013() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1013");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory((double) '4', (double) (short) 0);
        java.lang.String str9 = weightHelper0.getCategory((double) 100L, (double) 10);
        double double12 = weightHelper0.calculateBMI(0.7311616000000002d, 1.870566924805078E8d);
        double double15 = weightHelper0.calculateBMI((double) '#', 187.05669248050785d);
        java.lang.String str18 = weightHelper0.getCategory(8666.633905981493d, 2.052384862662374E-5d);
        java.lang.String str21 = weightHelper0.getCategory(2.2085827895139864E-13d, 4.7611907861170415E103d);
        java.lang.String str24 = weightHelper0.getCategory(0.005345972853145605d, 8.951717706878747E15d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 3.4990206201747266E12d + "'", double12 == 3.4990206201747266E12d);
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 1526.993408004146d + "'", double15 == 1526.993408004146d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
    }

    @Test
    public void test1014() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1014");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        double double9 = weightHelper0.calculateBMI((double) '4', 0.7311616000000002d);
        java.lang.String str12 = weightHelper0.getBMICategory(1.0E12d, 1.0E-4d);
        java.lang.String str15 = weightHelper0.getBMICategory(10.0d, 3.246900796749102E20d);
        java.lang.String str18 = weightHelper0.getCategory((double) 100.0f, 791.8367346938777d);
        java.lang.String str21 = weightHelper0.getCategory(350000.0d, 3.1708015593252895E21d);
        double double24 = weightHelper0.calculateBMI(9.22358759700933E-47d, 1.870566924805078E23d);
        java.lang.String str27 = weightHelper0.getBMICategory(0.07311616000000003d, 3.9305184951333856E14d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 2.7040000000000006d + "'", double9 == 2.7040000000000006d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 2.198738077980716E119d + "'", double24 == 2.198738077980716E119d);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Obese" + "'", str27, "Obese");
    }

    @Test
    public void test1015() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1015");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        double double6 = weightHelper0.calculateBMI(999.9999999999998d, (double) '4');
        java.lang.String str9 = weightHelper0.getCategory((double) 1, (double) 0);
        java.lang.String str12 = weightHelper0.getBMICategory(152699.34080041456d, (double) (byte) 0);
        double double15 = weightHelper0.calculateBMI(6.308470793365274E-20d, 4.801999999999999E-9d);
        java.lang.String str18 = weightHelper0.getBMICategory(1.242326622058476E-11d, 3.1564317474469215E253d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.5200000000000001d + "'", double6 == 0.5200000000000001d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 1.2066295650465105E34d + "'", double15 == 1.2066295650465105E34d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
    }

    @Test
    public void test1016() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1016");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI((double) (short) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100L, 0.07311616000000003d);
        java.lang.String str12 = weightHelper0.getBMICategory(816.326530612245d, 1.0000000000000003E-4d);
        java.lang.Class<?> wildcardClass13 = weightHelper0.getClass();
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test1017() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1017");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 'a', (double) (byte) 1);
        double double18 = weightHelper0.calculateBMI((double) 10L, (double) 100L);
        java.lang.String str21 = weightHelper0.getCategory((double) ' ', 0.0d);
        java.lang.String str24 = weightHelper0.getBMICategory(1.0380989243844737E19d, 0.0027722042974172643d);
        java.lang.Class<?> wildcardClass25 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 9999.999999999998d + "'", double18 == 9999.999999999998d);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Underweight" + "'", str24, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass25);
    }

    @Test
    public void test1018() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1018");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        double double15 = weightHelper0.calculateBMI(36982.248520710054d, (double) (byte) 1);
        java.lang.String str18 = weightHelper0.getCategory(4.62171496432066E18d, 9.527164509652061E72d);
        java.lang.String str21 = weightHelper0.getCategory(7.213214636551769E8d, 1.3066375964685249E44d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 7.311616000000001E-6d + "'", double15 == 7.311616000000001E-6d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
    }

    @Test
    public void test1019() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1019");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory((double) '4', (double) (short) 0);
        java.lang.String str9 = weightHelper0.getCategory((double) 100L, (double) 10);
        java.lang.String str12 = weightHelper0.getCategory((double) 10L, 0.0d);
        java.lang.String str15 = weightHelper0.getCategory((double) (short) 1, (double) (byte) 0);
        java.lang.String str18 = weightHelper0.getBMICategory(152699.34080041456d, 27040.000000000004d);
        double double21 = weightHelper0.calculateBMI(350000.0d, 5.543439602326208E40d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 4.525256818225476E33d + "'", double21 == 4.525256818225476E33d);
    }

    @Test
    public void test1020() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1020");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 'a', (double) (byte) 1);
        double double18 = weightHelper0.calculateBMI((double) 10L, (double) 100L);
        java.lang.String str21 = weightHelper0.getCategory((double) ' ', 0.0d);
        java.lang.String str24 = weightHelper0.getCategory(1.1015238847893782E-12d, 0.0d);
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
    public void test1021() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1021");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getBMICategory(369822.4852071004d, 1.0741743412930342d);
        java.lang.String str12 = weightHelper0.getCategory(3.6982248520710025E-6d, 9.309475767185547E9d);
        java.lang.String str15 = weightHelper0.getCategory((double) (byte) 100, 4.583928089681262E199d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
    }

    @Test
    public void test1022() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1022");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI((double) (short) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) (byte) 100, (double) (short) 10);
        java.lang.String str12 = weightHelper0.getCategory(369.82248520710056d, (double) 10L);
        double double15 = weightHelper0.calculateBMI(976.5625d, (double) (byte) 10);
        java.lang.String str18 = weightHelper0.getBMICategory(2.944683879801998E11d, 1.3048213212910569E-37d);
        double double21 = weightHelper0.calculateBMI(8.167835760036932E-22d, 0.006000022680560083d);
        java.lang.Class<?> wildcardClass22 = weightHelper0.getClass();
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.1048576d + "'", double15 == 0.1048576d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 8.993710407750416E43d + "'", double21 == 8.993710407750416E43d);
        org.junit.Assert.assertNotNull(wildcardClass22);
    }

    @Test
    public void test1023() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1023");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory((double) '4', (double) (short) 0);
        double double9 = weightHelper0.calculateBMI((double) 1.0f, (double) '#');
        java.lang.String str12 = weightHelper0.getBMICategory((double) 100, (double) 100.0f);
        java.lang.String str15 = weightHelper0.getCategory(8163265.30612245d, 1.8029247261338664E-20d);
        double double18 = weightHelper0.calculateBMI(9.694572197057706E17d, 4.583928089681262E199d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 350000.0d + "'", double9 == 350000.0d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 4.877311543679556E167d + "'", double18 == 4.877311543679556E167d);
    }

    @Test
    public void test1024() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1024");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI((double) (short) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory((double) 1L, 0.5200000000000001d);
        java.lang.String str12 = weightHelper0.getBMICategory(0.5968666122448982d, 5.345972853145602E-7d);
        java.lang.String str15 = weightHelper0.getCategory(2.857942574656973E-9d, 3.49902062017473d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
    }

    @Test
    public void test1025() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1025");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        double double9 = weightHelper0.calculateBMI((double) (short) 100, (double) 0.0f);
        java.lang.Class<?> wildcardClass10 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 0.0d + "'", double9 == 0.0d);
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test1026() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1026");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        double double9 = weightHelper0.calculateBMI((double) '4', (double) 100);
        java.lang.String str12 = weightHelper0.getBMICategory(100000.0d, (double) 0L);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 1, (double) 10);
        java.lang.String str18 = weightHelper0.getBMICategory(1500.624999999999d, 0.0d);
        java.lang.String str21 = weightHelper0.getCategory(1.5237821702778677E-40d, 9.999999999999994E7d);
        double double24 = weightHelper0.calculateBMI(1367.686705647561d, 5.1784254523558475E26d);
        java.lang.String str27 = weightHelper0.getCategory(8.163265306122451d, 4.801999999999999E-9d);
        double double30 = weightHelper0.calculateBMI(17.60668677865101d, 8163265.30612245d);
        java.lang.String str33 = weightHelper0.getBMICategory(8.167835760036932E-22d, 1.2243145300407938E21d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 369.82248520710056d + "'", double9 == 369.82248520710056d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 2.7683721890332596E24d + "'", double24 == 2.7683721890332596E24d);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Underweight" + "'", str27, "Underweight");
        org.junit.Assert.assertTrue("'" + double30 + "' != '" + 2.633350300462211E8d + "'", double30 == 2.633350300462211E8d);
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "Obese" + "'", str33, "Obese");
    }

    @Test
    public void test1027() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1027");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        java.lang.String str6 = weightHelper0.getBMICategory(1.0d, (double) (short) 10);
        java.lang.String str9 = weightHelper0.getCategory(0.07311616000000003d, (double) ' ');
        java.lang.String str12 = weightHelper0.getBMICategory(187.05669248050785d, 2.2073469387755106E-7d);
        double double15 = weightHelper0.calculateBMI(1.0411971929687832E-68d, 8.993710407750416E43d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Obese" + "'", str6, "Obese");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 8.2960798258809655E183d + "'", double15 == 8.2960798258809655E183d);
    }

    @Test
    public void test1028() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1028");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 1.0f, 0.0d);
        java.lang.String str18 = weightHelper0.getCategory((double) 100, (double) 10);
        java.lang.String str21 = weightHelper0.getCategory(9.765625E-6d, (double) 0);
        java.lang.String str24 = weightHelper0.getCategory(3.606824573092736E59d, 8.951717706878747E15d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Underweight" + "'", str24, "Underweight");
    }

    @Test
    public void test1029() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1029");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        java.lang.String str6 = weightHelper0.getBMICategory(1.0d, (double) (short) 10);
        java.lang.String str9 = weightHelper0.getBMICategory((double) (short) 1, 0.0d);
        double double12 = weightHelper0.calculateBMI((double) (short) 10, 18705.66924805078d);
        java.lang.Class<?> wildcardClass13 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Obese" + "'", str6, "Obese");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1870566.9248050777d + "'", double12 == 1870566.9248050777d);
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test1030() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1030");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory(320000.0d, (double) (short) 0);
        java.lang.String str12 = weightHelper0.getCategory((double) 1, (double) '4');
        java.lang.String str15 = weightHelper0.getBMICategory(350000.0d, (double) 0L);
        double double18 = weightHelper0.calculateBMI(0.07311616000000003d, 1.0000000000000003E-4d);
        java.lang.String str21 = weightHelper0.getCategory(0.0027722042974172643d, 1526.993408004146d);
        java.lang.String str24 = weightHelper0.getCategory(0.010000000000000004d, 4.6268916302088387E-113d);
        java.lang.Class<?> wildcardClass25 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 187.05669248050785d + "'", double18 == 187.05669248050785d);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Underweight" + "'", str24, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass25);
    }

    @Test
    public void test1031() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1031");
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
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str30 = weightHelper0.getBMICategory(0.0d, 1801915.8683881708d);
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
    public void test1032() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1032");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getCategory((double) 1, (double) '4');
        java.lang.String str12 = weightHelper0.getCategory((double) (byte) 100, 0.07311616000000003d);
        java.lang.String str15 = weightHelper0.getBMICategory(1.0d, (double) 'a');
        java.lang.String str18 = weightHelper0.getCategory(3.4990206201747274E8d, 1870566.9248050777d);
        double double21 = weightHelper0.calculateBMI((double) '4', 9.999999999999992E13d);
        java.lang.String str24 = weightHelper0.getBMICategory(1.2066295650465105E34d, 1.870566924805078E23d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 3.6982248520710025E14d + "'", double21 == 3.6982248520710025E14d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Underweight" + "'", str24, "Underweight");
    }

    @Test
    public void test1033() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1033");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory((double) '4', (double) (short) 0);
        double double9 = weightHelper0.calculateBMI((double) 1.0f, (double) '#');
        java.lang.String str12 = weightHelper0.getBMICategory((double) 1, 8.163265306122451d);
        java.lang.String str15 = weightHelper0.getCategory(3.670016E19d, (double) 0);
        java.lang.String str18 = weightHelper0.getCategory(0.07577933008478051d, 3.1708015593252895E21d);
        double double21 = weightHelper0.calculateBMI(1.8029247261338664E-20d, 0.07311616000000003d);
        java.lang.String str24 = weightHelper0.getCategory(8.163265306122455E-16d, 0.010000000000000004d);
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
    public void test1034() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1034");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI(1870566.9248050784d, 1.0d);
        double double9 = weightHelper0.calculateBMI((double) '#', 220734.6938775509d);
        double double12 = weightHelper0.calculateBMI(152699.34080041456d, 2.7683721890332596E24d);
        java.lang.String str15 = weightHelper0.getCategory(1.5006250000000007E-14d, 2.5583495150799464E7d);
        double double18 = weightHelper0.calculateBMI(9309.47576718555d, 1.5237821702778677E-40d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 2.857942574656973E-9d + "'", double6 == 2.857942574656973E-9d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 1801915.8683881708d + "'", double9 == 1801915.8683881708d);
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.187271801776517E18d + "'", double12 == 1.187271801776517E18d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 1.7582168426731293E-44d + "'", double18 == 1.7582168426731293E-44d);
    }

    @Test
    public void test1035() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1035");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        java.lang.String str9 = weightHelper0.getCategory((double) (byte) 1, (double) 0L);
        java.lang.String str12 = weightHelper0.getCategory((double) 1.0f, 1870566.9248050782d);
        java.lang.String str15 = weightHelper0.getCategory(3.4990206201747237E24d, 0.0d);
        java.lang.String str18 = weightHelper0.getBMICategory(8.16326530612245E-8d, 3.0197005472730016E-50d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
    }

    @Test
    public void test1036() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1036");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(10.0d, (double) (byte) 100);
        double double15 = weightHelper0.calculateBMI(0.07311616000000003d, (double) (byte) 0);
        double double18 = weightHelper0.calculateBMI((double) (byte) 1, 816.326530612245d);
        double double21 = weightHelper0.calculateBMI(2.5583495150799443E23d, 7.311616000000001E-6d);
        double double24 = weightHelper0.calculateBMI(2.868457631968686E-84d, 100.0d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str27 = weightHelper0.getCategory(55485.98803698586d, (double) (-1.0f));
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
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 1.117104038291527E-48d + "'", double21 == 1.117104038291527E-48d);
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 1.2153549126237057E173d + "'", double24 == 1.2153549126237057E173d);
    }

    @Test
    public void test1037() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1037");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        java.lang.String str6 = weightHelper0.getBMICategory((double) 10L, (double) 100.0f);
        java.lang.String str9 = weightHelper0.getCategory((double) (short) 10, (double) 0);
        java.lang.String str12 = weightHelper0.getBMICategory(5.1784254523558475E22d, 2.5583495150799464E7d);
        java.lang.String str15 = weightHelper0.getCategory(3.670016E19d, 3.6982248520710025E14d);
        java.lang.String str18 = weightHelper0.getBMICategory(2.868457631968686E-84d, (double) 1.0f);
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
    public void test1038() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1038");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI((double) (short) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) (byte) 100, (double) (short) 10);
        java.lang.String str12 = weightHelper0.getCategory(3.6982248520710025E14d, 2.7683721890332596E24d);
        double double15 = weightHelper0.calculateBMI(6.307326953817051E15d, 106281.22010840676d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 2.6715656027021497E-23d + "'", double15 == 2.6715656027021497E-23d);
    }

    @Test
    public void test1039() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1039");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        java.lang.String str6 = weightHelper0.getCategory((double) '#', (double) 1L);
        java.lang.String str9 = weightHelper0.getCategory(0.005345972853145603d, 3.6982248520710055d);
        java.lang.String str12 = weightHelper0.getBMICategory(1.0000000000000003E-4d, 1.0380989243844737E19d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
    }

    @Test
    public void test1040() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1040");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        java.lang.String str6 = weightHelper0.getCategory((double) '#', (double) 1L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 10.0f, (double) 10.0f);
        double double12 = weightHelper0.calculateBMI(8163265.30612245d, (double) 10.0f);
        java.lang.String str15 = weightHelper0.getBMICategory(0.7311616000000002d, 3.6982248520710055d);
        java.lang.String str18 = weightHelper0.getBMICategory((double) 100.0f, (double) '#');
        java.lang.String str21 = weightHelper0.getBMICategory(1526.993408004146d, 791.8367346938777d);
        java.lang.String str24 = weightHelper0.getBMICategory(9.890737833830879E138d, 1.2153549126237056E177d);
        java.lang.String str27 = weightHelper0.getBMICategory(3.2753992455819896E-96d, 2.770653062505704E9d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.5006249999999997E-9d + "'", double12 == 1.5006249999999997E-9d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Underweight" + "'", str24, "Underweight");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Obese" + "'", str27, "Obese");
    }

    @Test
    public void test1041() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1041");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        java.lang.String str6 = weightHelper0.getBMICategory((double) 10L, (double) 100.0f);
        double double9 = weightHelper0.calculateBMI(0.9700000000000003d, 976.5625d);
        java.lang.String str12 = weightHelper0.getCategory(0.0015278483419965225d, 187.05669248050785d);
        double double15 = weightHelper0.calculateBMI(7.311616000000002d, 1.0380989243844737E19d);
        double double18 = weightHelper0.calculateBMI(1.2022116190208758E18d, 3.908770064862507E-6d);
        java.lang.String str21 = weightHelper0.getBMICategory(14119.380624999989d, 6.545152241309803E-19d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Obese" + "'", str6, "Obese");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 1.0379025401211599E7d + "'", double9 == 1.0379025401211599E7d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 1.9418335126293247E21d + "'", double15 == 1.9418335126293247E21d);
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 2.7044457970007723E-38d + "'", double18 == 2.7044457970007723E-38d);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
    }

    @Test
    public void test1042() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1042");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        java.lang.String str6 = weightHelper0.getBMICategory((double) 10L, (double) 100.0f);
        java.lang.String str9 = weightHelper0.getCategory((double) (short) 10, (double) 0);
        java.lang.String str12 = weightHelper0.getBMICategory(5.1784254523558475E22d, 2.5583495150799464E7d);
        java.lang.String str15 = weightHelper0.getCategory(3.670016E19d, 3.6982248520710025E14d);
        java.lang.String str18 = weightHelper0.getBMICategory(2.868457631968686E-84d, (double) 1.0f);
        java.lang.String str21 = weightHelper0.getBMICategory(2.944683879801998E11d, 1.2153549126237056E177d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Obese" + "'", str6, "Obese");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
    }

    @Test
    public void test1043() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1043");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI((double) (short) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100L, 0.07311616000000003d);
        java.lang.String str12 = weightHelper0.getBMICategory(816.326530612245d, 1.0000000000000003E-4d);
        double double15 = weightHelper0.calculateBMI(8.163265306122447E8d, (double) 1.0f);
        java.lang.Class<?> wildcardClass16 = weightHelper0.getClass();
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 1.5006250000000007E-14d + "'", double15 == 1.5006250000000007E-14d);
        org.junit.Assert.assertNotNull(wildcardClass16);
    }

    @Test
    public void test1044() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1044");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        double double6 = weightHelper0.calculateBMI(999.9999999999998d, (double) '4');
        java.lang.Class<?> wildcardClass7 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.5200000000000001d + "'", double6 == 0.5200000000000001d);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test1045() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1045");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI((double) (short) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getBMICategory(999.9999999999998d, (double) (byte) 100);
        java.lang.String str12 = weightHelper0.getCategory(9.765625E-6d, (double) ' ');
        java.lang.String str15 = weightHelper0.getCategory(1.5006249999999997E-9d, 106281.22010840676d);
        double double18 = weightHelper0.calculateBMI(1.0379025401211599E7d, 187.05669248050785d);
        java.lang.String str21 = weightHelper0.getCategory(0.09765625d, (double) 0L);
        java.lang.String str24 = weightHelper0.getCategory(8.163265306122454E-14d, 1526.993408004146d);
        double double27 = weightHelper0.calculateBMI(1526.993408004146d, 1.3012164204918623E9d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 1.736441278395842E-8d + "'", double18 == 1.736441278395842E-8d);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertTrue("'" + double27 + "' != '" + 5580526.961579017d + "'", double27 == 5580526.961579017d);
    }

    @Test
    public void test1046() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1046");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(10.0d, (double) (byte) 100);
        double double15 = weightHelper0.calculateBMI(0.07311616000000003d, (double) (byte) 0);
        double double18 = weightHelper0.calculateBMI((double) (byte) 1, 816.326530612245d);
        double double21 = weightHelper0.calculateBMI(2.5583495150799443E23d, 7.311616000000001E-6d);
        java.lang.String str24 = weightHelper0.getBMICategory(8.943898497602011E-80d, 1.736441278395842E-8d);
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
    public void test1047() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1047");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        double double15 = weightHelper0.calculateBMI((double) '#', (double) (byte) 100);
        double double18 = weightHelper0.calculateBMI(1.0379025401211599E7d, 7.490071650708798E-91d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 816.326530612245d + "'", double15 == 816.326530612245d);
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 6.953009496727057E-101d + "'", double18 == 6.953009496727057E-101d);
    }

    @Test
    public void test1048() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1048");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory(320000.0d, (double) (short) 0);
        java.lang.String str12 = weightHelper0.getCategory((double) 1, (double) '4');
        java.lang.String str15 = weightHelper0.getBMICategory(350000.0d, (double) 0L);
        double double18 = weightHelper0.calculateBMI(0.07311616000000003d, 1.0000000000000003E-4d);
        double double21 = weightHelper0.calculateBMI(3.4734145481057967E164d, 7.311616000000002d);
        java.lang.Class<?> wildcardClass22 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 187.05669248050785d + "'", double18 == 187.05669248050785d);
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.0d + "'", double21 == 0.0d);
        org.junit.Assert.assertNotNull(wildcardClass22);
    }

    @Test
    public void test1049() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1049");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        double double9 = weightHelper0.calculateBMI((double) '4', 0.7311616000000002d);
        java.lang.String str12 = weightHelper0.getBMICategory(1.0E12d, 1.0E-4d);
        java.lang.String str15 = weightHelper0.getBMICategory(10.0d, 3.246900796749102E20d);
        java.lang.String str18 = weightHelper0.getCategory(1.131431856107825E96d, 0.0d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 2.7040000000000006d + "'", double9 == 2.7040000000000006d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
    }

    @Test
    public void test1050() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1050");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        java.lang.String str6 = weightHelper0.getCategory(5.689630136226775E-10d, 3.8049818981501697E-13d);
        double double9 = weightHelper0.calculateBMI(1.2153549126237056E177d, 8.167835760036927E-22d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Obese" + "'", str6, "Obese");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 0.0d + "'", double9 == 0.0d);
    }

    @Test
    public void test1051() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1051");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        double double6 = weightHelper0.calculateBMI(999.9999999999998d, (double) '4');
        java.lang.String str9 = weightHelper0.getCategory((double) 1, (double) 0);
        java.lang.String str12 = weightHelper0.getBMICategory(152699.34080041456d, (double) (byte) 0);
        java.lang.String str15 = weightHelper0.getBMICategory(3.246900796749102E20d, 1.0380989243844746E15d);
        double double18 = weightHelper0.calculateBMI(17.60668677865101d, 2.633350300462211E8d);
        java.lang.String str21 = weightHelper0.getCategory(5.1784254523558475E26d, 1.0741743412930342d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.5200000000000001d + "'", double6 == 0.5200000000000001d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 8.49480391105691E9d + "'", double18 == 8.49480391105691E9d);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
    }

    @Test
    public void test1052() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1052");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory((double) '4', (double) (short) 0);
        java.lang.String str9 = weightHelper0.getCategory((double) 100L, (double) 10);
        double double12 = weightHelper0.calculateBMI(0.7311616000000002d, 1.870566924805078E8d);
        java.lang.String str15 = weightHelper0.getCategory(9.309475767185547E9d, 8.167835760036927E-22d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 3.4990206201747266E12d + "'", double12 == 3.4990206201747266E12d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
    }

    @Test
    public void test1053() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1053");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        double double15 = weightHelper0.calculateBMI((double) '#', (double) (byte) 100);
        java.lang.String str18 = weightHelper0.getCategory((double) (byte) 1, 0.7311616000000002d);
        java.lang.String str21 = weightHelper0.getCategory((double) 10, (double) 10.0f);
        java.lang.String str24 = weightHelper0.getBMICategory(413.1301916758596d, 399800.50503395044d);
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
    public void test1054() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1054");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory((double) ' ', (double) 10);
        java.lang.String str6 = weightHelper0.getCategory((double) 1.0f, (double) 100L);
        java.lang.String str9 = weightHelper0.getBMICategory(1.8029247261338664E-20d, 1.8019158683881721E-6d);
        double double12 = weightHelper0.calculateBMI(2.6715656027021497E-23d, 1.5006249999999997E-9d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Obese" + "'", str6, "Obese");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 2.102521720797513E40d + "'", double12 == 2.102521720797513E40d);
    }

    @Test
    public void test1055() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1055");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        double double15 = weightHelper0.calculateBMI((double) '#', (double) (byte) 100);
        java.lang.String str18 = weightHelper0.getCategory((double) 1, (double) 100L);
        java.lang.String str21 = weightHelper0.getBMICategory(0.003200000000000001d, 1.0E12d);
        java.lang.String str24 = weightHelper0.getBMICategory(0.07311616000000003d, 1.3491723543310228E-36d);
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
    public void test1056() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1056");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        java.lang.String str6 = weightHelper0.getCategory((double) '4', (double) (short) 0);
        double double9 = weightHelper0.calculateBMI(1.5006249999999997E-9d, 3.4990206201747266E12d);
        double double12 = weightHelper0.calculateBMI(8.163265306122447E8d, (double) 0.0f);
        java.lang.String str15 = weightHelper0.getBMICategory(2.5583495150799463E11d, 1.1409156779083211E-83d);
        double double18 = weightHelper0.calculateBMI(2.4950656940623443E159d, 9.282967935385618E-15d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 1.5538251515789195E34d + "'", double9 == 1.5538251515789195E34d);
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 0.0d + "'", double12 == 0.0d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 0.0d + "'", double18 == 0.0d);
    }

    @Test
    public void test1057() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1057");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        java.lang.String str6 = weightHelper0.getBMICategory(1.0d, (double) (short) 10);
        java.lang.String str9 = weightHelper0.getCategory(0.9700000000000003d, (double) 100);
        double double12 = weightHelper0.calculateBMI((double) (byte) 1, 9.765625E-6d);
        java.lang.Class<?> wildcardClass13 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Obese" + "'", str6, "Obese");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 0.09765625d + "'", double12 == 0.09765625d);
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test1058() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1058");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        java.lang.String str9 = weightHelper0.getCategory(1.5006249999999997E-9d, (double) (byte) 1);
        java.lang.String str12 = weightHelper0.getBMICategory(9.160037728872096E-25d, 2.2301240395692026E-5d);
        java.lang.String str15 = weightHelper0.getCategory(5.1784254523558475E22d, 0.0d);
        java.lang.String str18 = weightHelper0.getBMICategory(0.07577933008478051d, 5.09426524416116E183d);
        java.lang.Class<?> wildcardClass19 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass19);
    }

    @Test
    public void test1059() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1059");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 1.0f, 0.0d);
        java.lang.String str18 = weightHelper0.getCategory((double) 100, (double) 10);
        java.lang.String str21 = weightHelper0.getCategory(9.765625E-6d, (double) 0);
        // The following exception was thrown during execution in test generation
        try {
            double double24 = weightHelper0.calculateBMI(0.0d, 1.8039341487194443E-38d);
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
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
    }

    @Test
    public void test1060() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1060");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory((double) '4', (double) (short) 0);
        double double9 = weightHelper0.calculateBMI((double) 1.0f, (double) '#');
        double double12 = weightHelper0.calculateBMI(1526.993408004146d, 1.0000000000000003E-4d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 350000.0d + "'", double9 == 350000.0d);
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 4.28870007609462E-7d + "'", double12 == 4.28870007609462E-7d);
    }

    @Test
    public void test1061() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1061");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(10.0d, 18705.66924805078d);
        java.lang.String str12 = weightHelper0.getBMICategory((double) 1L, 350000.0d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str15 = weightHelper0.getCategory(0.0d, 5.689630136226775E-10d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
    }

    @Test
    public void test1062() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1062");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 'a', (double) (byte) 1);
        double double18 = weightHelper0.calculateBMI((double) 10L, (double) 100L);
        java.lang.String str21 = weightHelper0.getCategory((double) ' ', 0.0d);
        java.lang.String str24 = weightHelper0.getCategory(220734.6938775509d, 9999999.999999998d);
        double double27 = weightHelper0.calculateBMI(9999.999999999998d, 3.627125991980393d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 9999.999999999998d + "'", double18 == 9999.999999999998d);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Underweight" + "'", str24, "Underweight");
        org.junit.Assert.assertTrue("'" + double27 + "' != '" + 3.6271259919803945E-4d + "'", double27 == 3.6271259919803945E-4d);
    }

    @Test
    public void test1063() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1063");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI((double) (short) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100L, 0.07311616000000003d);
        java.lang.String str12 = weightHelper0.getBMICategory((double) 1, (double) 100.0f);
        double double15 = weightHelper0.calculateBMI(1.3012164204918623E9d, 2.2301240395692026E-5d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 1.3171339644362867E-19d + "'", double15 == 1.3171339644362867E-19d);
    }

    @Test
    public void test1064() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1064");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory(999.9999999999998d, (double) (short) 100);
        double double12 = weightHelper0.calculateBMI(369.82248520710056d, 0.0d);
        java.lang.String str15 = weightHelper0.getCategory((double) 10, 0.5200000000000001d);
        double double18 = weightHelper0.calculateBMI((double) (byte) 100, (double) (byte) 0);
        java.lang.String str21 = weightHelper0.getBMICategory(9.765625E-6d, 152699.34080041456d);
        double double24 = weightHelper0.calculateBMI((double) (byte) 100, 1367.686705647561d);
        java.lang.String str27 = weightHelper0.getBMICategory(4.6268916302088387E-113d, 7.206001249999986E25d);
        java.lang.Class<?> wildcardClass28 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 0.0d + "'", double12 == 0.0d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 0.0d + "'", double18 == 0.0d);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 1367.686705647561d + "'", double24 == 1367.686705647561d);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Obese" + "'", str27, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass28);
    }

    @Test
    public void test1065() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1065");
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
        java.lang.String str33 = weightHelper0.getBMICategory(5.9016959171314085E-86d, 1.792881952134275E18d);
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
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "Obese" + "'", str33, "Obese");
    }

    @Test
    public void test1066() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1066");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory(320000.0d, (double) (short) 0);
        java.lang.String str12 = weightHelper0.getCategory((double) 1, (double) '4');
        java.lang.String str15 = weightHelper0.getBMICategory(350000.0d, (double) 0L);
        double double18 = weightHelper0.calculateBMI(0.07311616000000003d, 1.0000000000000003E-4d);
        double double21 = weightHelper0.calculateBMI(3.4734145481057967E164d, 7.311616000000002d);
        java.lang.String str24 = weightHelper0.getBMICategory((double) (short) 100, 3.6982248520710025E14d);
        java.lang.String str27 = weightHelper0.getBMICategory(3.698224852071007E-4d, 1.2243145300407938E21d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 187.05669248050785d + "'", double18 == 187.05669248050785d);
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.0d + "'", double21 == 0.0d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Obese" + "'", str27, "Obese");
    }

    @Test
    public void test1067() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1067");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        java.lang.String str6 = weightHelper0.getBMICategory((double) 10L, (double) 100.0f);
        double double9 = weightHelper0.calculateBMI(0.9700000000000003d, 976.5625d);
        java.lang.String str12 = weightHelper0.getCategory(1.8705669248050792E15d, 1.2243145300407937E25d);
        double double15 = weightHelper0.calculateBMI(3.391600700013331E-44d, 1.1377271526897437E48d);
        java.lang.String str18 = weightHelper0.getCategory(2.0896178655943136E-43d, 6.953009496727057E-101d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Obese" + "'", str6, "Obese");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 1.0379025401211599E7d + "'", double9 == 1.0379025401211599E7d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 9.890737833830879E138d + "'", double15 == 9.890737833830879E138d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
    }

    @Test
    public void test1068() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1068");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        double double15 = weightHelper0.calculateBMI((double) '#', (double) (byte) 100);
        java.lang.String str18 = weightHelper0.getCategory((double) (byte) 1, 0.7311616000000002d);
        java.lang.String str21 = weightHelper0.getCategory((double) 10, (double) 10.0f);
        double double24 = weightHelper0.calculateBMI(1.3012164204918623E9d, 1.2243145300407938E21d);
        java.lang.String str27 = weightHelper0.getCategory(3.499020620174729d, 3.8979705925618926E161d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 816.326530612245d + "'", double15 == 816.326530612245d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 7230926.271621583d + "'", double24 == 7230926.271621583d);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Obese" + "'", str27, "Obese");
    }

    @Test
    public void test1069() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1069");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        double double15 = weightHelper0.calculateBMI((double) '#', (double) (byte) 100);
        java.lang.String str18 = weightHelper0.getBMICategory((double) (byte) 1, (double) 0L);
        double double21 = weightHelper0.calculateBMI(1.8048281821935056E14d, 1.8039341487194443E-38d);
        double double24 = weightHelper0.calculateBMI(2.264290939457275d, 369822.4852071004d);
        double double27 = weightHelper0.calculateBMI(8.163265306122454E-14d, 0.3200000000000002d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 816.326530612245d + "'", double15 == 816.326530612245d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 5.537949004255821E-63d + "'", double21 == 5.537949004255821E-63d);
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 7.213214636551769E8d + "'", double24 == 7.213214636551769E8d);
        org.junit.Assert.assertTrue("'" + double27 + "' != '" + 4.801999999999996E29d + "'", double27 == 4.801999999999996E29d);
    }

    @Test
    public void test1070() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1070");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getCategory((double) 1, (double) '4');
        java.lang.String str12 = weightHelper0.getCategory((double) 1, (double) 100);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 100, 187.05669248050785d);
        double double18 = weightHelper0.calculateBMI(1.0379025401211599E7d, (double) 0.0f);
        double double21 = weightHelper0.calculateBMI(1.0E-4d, (double) 1);
        java.lang.String str24 = weightHelper0.getBMICategory(4.801999999999999E-9d, 0.0d);
        java.lang.String str27 = weightHelper0.getBMICategory(999999.9999999997d, 4.364059471955597E-12d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 0.0d + "'", double18 == 0.0d);
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 1.0E12d + "'", double21 == 1.0E12d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Underweight" + "'", str24, "Underweight");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Underweight" + "'", str27, "Underweight");
    }

    @Test
    public void test1071() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1071");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        java.lang.String str9 = weightHelper0.getCategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getBMICategory((double) '#', 3.6982248520710055d);
        double double15 = weightHelper0.calculateBMI(0.9700000000000003d, (double) 1);
        java.lang.Class<?> wildcardClass16 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 10628.122010840676d + "'", double15 == 10628.122010840676d);
        org.junit.Assert.assertNotNull(wildcardClass16);
    }

    @Test
    public void test1072() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1072");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getCategory((double) 1, (double) '4');
        java.lang.String str12 = weightHelper0.getCategory((double) (byte) 100, 0.07311616000000003d);
        java.lang.String str15 = weightHelper0.getBMICategory(1.0d, (double) 'a');
        java.lang.String str18 = weightHelper0.getCategory(3.4990206201747274E8d, 1870566.9248050777d);
        double double21 = weightHelper0.calculateBMI((double) (short) 100, (double) 0.0f);
        java.lang.Class<?> wildcardClass22 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.0d + "'", double21 == 0.0d);
        org.junit.Assert.assertNotNull(wildcardClass22);
    }

    @Test
    public void test1073() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1073");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(10.0d, (double) (byte) 100);
        double double15 = weightHelper0.calculateBMI(0.07311616000000003d, (double) (byte) 0);
        java.lang.String str18 = weightHelper0.getBMICategory(1.802924726133865E-8d, 1.0000000000000003E-4d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.0d + "'", double15 == 0.0d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
    }

    @Test
    public void test1074() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1074");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory((double) '4', (double) (short) 0);
        double double9 = weightHelper0.calculateBMI((double) 1.0f, (double) '#');
        double double12 = weightHelper0.calculateBMI((double) '#', 0.9700000000000003d);
        java.lang.String str15 = weightHelper0.getBMICategory(1.0E-4d, (double) 0L);
        double double18 = weightHelper0.calculateBMI(6.612334853033735E-178d, 3.8979705925618926E161d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 350000.0d + "'", double9 == 350000.0d);
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 7.918367346938779d + "'", double12 == 7.918367346938779d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + Double.POSITIVE_INFINITY + "'", double18 == Double.POSITIVE_INFINITY);
    }

    @Test
    public void test1075() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1075");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        java.lang.String str9 = weightHelper0.getCategory(1.5006249999999997E-9d, (double) (byte) 1);
        java.lang.String str12 = weightHelper0.getCategory((double) 10L, (double) 0L);
        java.lang.String str15 = weightHelper0.getBMICategory((double) ' ', (double) 10);
        double double18 = weightHelper0.calculateBMI(369822.4852071004d, 8.16326530612245E-8d);
        java.lang.Class<?> wildcardClass19 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 5.9686661224489855E-15d + "'", double18 == 5.9686661224489855E-15d);
        org.junit.Assert.assertNotNull(wildcardClass19);
    }

    @Test
    public void test1076() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1076");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        java.lang.String str6 = weightHelper0.getCategory((double) 100L, 0.7311616000000002d);
        java.lang.String str9 = weightHelper0.getBMICategory(731.1615999999997d, 8.951717706878747E15d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
    }

    @Test
    public void test1077() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1077");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI((double) (short) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100L, 0.07311616000000003d);
        java.lang.String str12 = weightHelper0.getBMICategory((double) 1, (double) 100.0f);
        java.lang.String str15 = weightHelper0.getCategory(8.163265306122451d, (double) 10L);
        double double18 = weightHelper0.calculateBMI((double) '#', 18705.66924805078d);
        double double21 = weightHelper0.calculateBMI(8.993710407750416E43d, 2.295331232724729E94d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 152699.34080041456d + "'", double18 == 152699.34080041456d);
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 2.8377071035381596E10d + "'", double21 == 2.8377071035381596E10d);
    }

    @Test
    public void test1078() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1078");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory(320000.0d, (double) (short) 0);
        java.lang.String str12 = weightHelper0.getCategory((double) 1, (double) '4');
        java.lang.String str15 = weightHelper0.getBMICategory(350000.0d, (double) 0L);
        java.lang.String str18 = weightHelper0.getCategory(0.9700000000000003d, 1367.686705647561d);
        java.lang.String str21 = weightHelper0.getCategory((double) '4', 1.5006249999999997E-9d);
        java.lang.Class<?> wildcardClass22 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass22);
    }

    @Test
    public void test1079() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1079");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        double double9 = weightHelper0.calculateBMI((double) '4', (double) 100);
        java.lang.String str12 = weightHelper0.getBMICategory(100000.0d, (double) 0L);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 1, (double) 10);
        java.lang.String str18 = weightHelper0.getBMICategory(5.999474544284852E131d, (double) 0);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 369.82248520710056d + "'", double9 == 369.82248520710056d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
    }

    @Test
    public void test1080() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1080");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory(320000.0d, (double) (short) 0);
        java.lang.String str12 = weightHelper0.getCategory((double) 1, (double) '4');
        java.lang.String str15 = weightHelper0.getBMICategory(350000.0d, (double) 0L);
        double double18 = weightHelper0.calculateBMI(0.07311616000000003d, 1.0000000000000003E-4d);
        java.lang.String str21 = weightHelper0.getBMICategory(976.5625d, (double) (short) 100);
        java.lang.String str24 = weightHelper0.getBMICategory(6.307326953817051E15d, 2.5583495150799443E23d);
        java.lang.Class<?> wildcardClass25 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 187.05669248050785d + "'", double18 == 187.05669248050785d);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Underweight" + "'", str24, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass25);
    }

    @Test
    public void test1081() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1081");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI((double) (short) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) (byte) 100, (double) (short) 10);
        java.lang.String str12 = weightHelper0.getCategory(369.82248520710056d, (double) 10L);
        double double15 = weightHelper0.calculateBMI(976.5625d, (double) (byte) 10);
        java.lang.String str18 = weightHelper0.getBMICategory(2.944683879801998E11d, 1.3048213212910569E-37d);
        java.lang.String str21 = weightHelper0.getCategory(791.8367346938777d, 0.005058012964672932d);
        java.lang.String str24 = weightHelper0.getBMICategory((double) (short) 1, 1760.6686778651006d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.1048576d + "'", double15 == 0.1048576d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
    }

    @Test
    public void test1082() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1082");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        java.lang.String str9 = weightHelper0.getCategory((double) (byte) 1, (double) 0L);
        java.lang.String str12 = weightHelper0.getCategory((double) 1.0f, 1870566.9248050782d);
        java.lang.String str15 = weightHelper0.getBMICategory(0.7311616000000002d, 7.588744818790516E7d);
        java.lang.String str18 = weightHelper0.getCategory(3.908770064862504E10d, 8.163265306122451d);
        java.lang.String str21 = weightHelper0.getBMICategory(8.49480391105691E9d, 1.8291558358580852E-276d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
    }

    @Test
    public void test1083() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1083");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        double double9 = weightHelper0.calculateBMI((double) '4', (double) 100);
        java.lang.String str12 = weightHelper0.getBMICategory(100000.0d, (double) 0L);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 1, (double) 10);
        java.lang.String str18 = weightHelper0.getBMICategory(1500.624999999999d, 0.0d);
        java.lang.String str21 = weightHelper0.getCategory(1.5237821702778677E-40d, 9.999999999999994E7d);
        double double24 = weightHelper0.calculateBMI(1367.686705647561d, 5.1784254523558475E26d);
        java.lang.String str27 = weightHelper0.getCategory(8.163265306122451d, 4.801999999999999E-9d);
        double double30 = weightHelper0.calculateBMI(17.60668677865101d, 8163265.30612245d);
        java.lang.Class<?> wildcardClass31 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 369.82248520710056d + "'", double9 == 369.82248520710056d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 2.7683721890332596E24d + "'", double24 == 2.7683721890332596E24d);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Underweight" + "'", str27, "Underweight");
        org.junit.Assert.assertTrue("'" + double30 + "' != '" + 2.633350300462211E8d + "'", double30 == 2.633350300462211E8d);
        org.junit.Assert.assertNotNull(wildcardClass31);
    }

    @Test
    public void test1084() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1084");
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
        java.lang.String str30 = weightHelper0.getBMICategory(2.0093149942970325E14d, 0.5345972853145603d);
        double double33 = weightHelper0.calculateBMI(3.499020620174724E10d, 2.3520680736323562E-26d);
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
        org.junit.Assert.assertTrue("'" + double33 + "' != '" + 1.921130572185557E-43d + "'", double33 == 1.921130572185557E-43d);
    }

    @Test
    public void test1085() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1085");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        java.lang.String str9 = weightHelper0.getCategory((double) (byte) 1, (double) 0L);
        java.lang.String str12 = weightHelper0.getCategory((double) 1.0f, 1870566.9248050782d);
        java.lang.String str15 = weightHelper0.getCategory(3.4990206201747237E24d, 0.0d);
        java.lang.String str18 = weightHelper0.getBMICategory(1.0E-4d, (double) (short) 10);
        java.lang.Class<?> wildcardClass19 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass19);
    }

    @Test
    public void test1086() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1086");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI((double) (short) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getBMICategory(4.877311543679556E167d, (double) (byte) 10);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
    }

    @Test
    public void test1087() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1087");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(10.0d, (double) (byte) 100);
        double double15 = weightHelper0.calculateBMI(0.07311616000000003d, (double) (byte) 0);
        java.lang.String str18 = weightHelper0.getCategory(8163265.30612245d, (double) 100);
        double double21 = weightHelper0.calculateBMI(1.9418335126293247E21d, 399800.50503395044d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.0d + "'", double15 == 0.0d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 1.0602770337881857E-33d + "'", double21 == 1.0602770337881857E-33d);
    }

    @Test
    public void test1088() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1088");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI(320000.0d, 100.0d);
        double double9 = weightHelper0.calculateBMI(1367.686705647561d, 1.0379025401211599E7d);
        double double12 = weightHelper0.calculateBMI(2.7040000000000006d, 55485.98803698586d);
        double double15 = weightHelper0.calculateBMI(1.2243145300407938E21d, 2.7040000000000006d);
        java.lang.String str18 = weightHelper0.getCategory(6.0890393242098075E-71d, 1.8048281821935056E14d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 9.765625E-6d + "'", double6 == 9.765625E-6d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 55485.98803698586d + "'", double9 == 55485.98803698586d);
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 7.588744818790516E7d + "'", double12 == 7.588744818790516E7d);
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 1.8039341487194443E-38d + "'", double15 == 1.8039341487194443E-38d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
    }

    @Test
    public void test1089() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1089");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI(1870566.9248050784d, 1.0d);
        double double9 = weightHelper0.calculateBMI((double) '#', 220734.6938775509d);
        double double12 = weightHelper0.calculateBMI(152699.34080041456d, 2.7683721890332596E24d);
        java.lang.String str15 = weightHelper0.getCategory(1.5006250000000007E-14d, 2.5583495150799464E7d);
        double double18 = weightHelper0.calculateBMI(1.2066295650465105E34d, 55485.98803698586d);
        java.lang.Class<?> wildcardClass19 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 2.857942574656973E-9d + "'", double6 == 2.857942574656973E-9d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 1801915.8683881708d + "'", double9 == 1801915.8683881708d);
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.187271801776517E18d + "'", double12 == 1.187271801776517E18d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 3.810968853561786E-60d + "'", double18 == 3.810968853561786E-60d);
        org.junit.Assert.assertNotNull(wildcardClass19);
    }

    @Test
    public void test1090() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1090");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI((double) (short) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory((double) 1L, 0.5200000000000001d);
        double double12 = weightHelper0.calculateBMI(0.5968666122448982d, 3.6982248520710025E14d);
        double double15 = weightHelper0.calculateBMI((double) '#', (double) (short) 100);
        double double18 = weightHelper0.calculateBMI(5.31107588098309E-115d, 319999.9999999999d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.0380989243844737E19d + "'", double12 == 1.0380989243844737E19d);
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 816.326530612245d + "'", double15 == 816.326530612245d);
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 1.1344489711776758E238d + "'", double18 == 1.1344489711776758E238d);
    }

    @Test
    public void test1091() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1091");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI(1870566.9248050784d, 1.0d);
        double double9 = weightHelper0.calculateBMI((double) '#', 220734.6938775509d);
        java.lang.String str12 = weightHelper0.getBMICategory(8.484762177977701E32d, 2.3384545449153162E-7d);
        double double15 = weightHelper0.calculateBMI(0.005345972853145603d, 0.5968666122448982d);
        double double18 = weightHelper0.calculateBMI(5.9016959171314085E-86d, (double) 1.0f);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 2.857942574656973E-9d + "'", double6 == 2.857942574656973E-9d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 1801915.8683881708d + "'", double9 == 1801915.8683881708d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 2.0884485837387323E8d + "'", double15 == 2.0884485837387323E8d);
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 2.8710869308051816E174d + "'", double18 == 2.8710869308051816E174d);
    }

    @Test
    public void test1092() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1092");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 100L, (double) 0);
        java.lang.String str18 = weightHelper0.getCategory((double) 'a', 320000.0d);
        double double21 = weightHelper0.calculateBMI(9309.47576718555d, (double) 10.0f);
        double double24 = weightHelper0.calculateBMI(1.5538251515789195E34d, 1.117104038291527E-48d);
        java.lang.Class<?> wildcardClass25 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.0011538505154923236d + "'", double21 == 0.0011538505154923236d);
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 4.6268916302088387E-113d + "'", double24 == 4.6268916302088387E-113d);
        org.junit.Assert.assertNotNull(wildcardClass25);
    }

    @Test
    public void test1093() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1093");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory((double) '4', (double) (short) 0);
        double double9 = weightHelper0.calculateBMI(976.5625d, 4.288700076094618E-7d);
        java.lang.String str12 = weightHelper0.getBMICategory(1.8449887838818836E125d, (double) 0);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 4.49702797099099E-9d + "'", double9 == 4.49702797099099E-9d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
    }

    @Test
    public void test1094() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1094");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        double double15 = weightHelper0.calculateBMI((double) '#', (double) (byte) 100);
        java.lang.String str18 = weightHelper0.getCategory((double) 1, (double) 100L);
        java.lang.String str21 = weightHelper0.getBMICategory((double) (byte) 10, (double) 10.0f);
        double double24 = weightHelper0.calculateBMI((double) 10, (double) 0L);
        java.lang.String str27 = weightHelper0.getCategory(220734.6938775509d, 3.49902062017473d);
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
    public void test1095() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1095");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(369.82248520710056d, (double) (short) 0);
        java.lang.String str6 = weightHelper0.getBMICategory(1.0E-4d, (double) 100.0f);
        double double9 = weightHelper0.calculateBMI(1.3066375964685249E44d, 0.0d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 0.0d + "'", double3 == 0.0d);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Obese" + "'", str6, "Obese");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 0.0d + "'", double9 == 0.0d);
    }

    @Test
    public void test1096() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1096");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory((double) (byte) 100, (double) 'a');
        java.lang.String str15 = weightHelper0.getBMICategory(100.0d, 4.177403013214351E18d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
    }

    @Test
    public void test1097() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1097");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        java.lang.String str9 = weightHelper0.getCategory((double) 100, 0.0d);
        double double12 = weightHelper0.calculateBMI(100000.0d, (double) 100);
        double double15 = weightHelper0.calculateBMI(1.0721980881908124E177d, 1.8449887838818836E125d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str18 = weightHelper0.getBMICategory((-1.0d), 2.8579425746569747E-6d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.0E-4d + "'", double12 == 1.0E-4d);
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.0d + "'", double15 == 0.0d);
    }

    @Test
    public void test1098() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1098");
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
        java.lang.String str33 = weightHelper0.getCategory(5.9686661224489855E-15d, (double) ' ');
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
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "Obese" + "'", str33, "Obese");
    }

    @Test
    public void test1099() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1099");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        double double9 = weightHelper0.calculateBMI((double) '4', (double) 100);
        double double12 = weightHelper0.calculateBMI((double) 10, (double) 0L);
        double double15 = weightHelper0.calculateBMI(2.868457631968686E-84d, 152699.34080041456d);
        java.lang.String str18 = weightHelper0.getCategory(2.2894429358597828E-74d, 4.7139706849105386E-76d);
        java.lang.String str21 = weightHelper0.getCategory(2.402076039814884E92d, 152699.34080041456d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 369.82248520710056d + "'", double9 == 369.82248520710056d);
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 0.0d + "'", double12 == 0.0d);
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 1.855838939961853E176d + "'", double15 == 1.855838939961853E176d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
    }

    @Test
    public void test1100() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1100");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        double double12 = weightHelper0.calculateBMI((double) 10L, (double) (short) 10);
        java.lang.String str15 = weightHelper0.getBMICategory(9999.999999999998d, 0.0d);
        java.lang.String str18 = weightHelper0.getBMICategory(0.07311616000000003d, 1.870566924805078E8d);
        java.lang.Class<?> wildcardClass19 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 999.9999999999998d + "'", double12 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass19);
    }

    @Test
    public void test1101() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1101");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI((double) (short) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100L, 0.07311616000000003d);
        java.lang.String str12 = weightHelper0.getBMICategory((double) 1, (double) 100.0f);
        java.lang.String str15 = weightHelper0.getCategory(8.163265306122451d, (double) 10L);
        java.lang.String str18 = weightHelper0.getCategory(6.308470793365274E-20d, 0.0027722042974172643d);
        java.lang.Class<?> wildcardClass19 = weightHelper0.getClass();
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass19);
    }

    @Test
    public void test1102() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1102");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        java.lang.String str6 = weightHelper0.getCategory((double) '#', (double) 1L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 10.0f, (double) 10.0f);
        double double12 = weightHelper0.calculateBMI(8163265.30612245d, (double) 10.0f);
        java.lang.String str15 = weightHelper0.getBMICategory(0.7311616000000002d, 3.6982248520710055d);
        java.lang.String str18 = weightHelper0.getBMICategory((double) 100.0f, (double) '#');
        double double21 = weightHelper0.calculateBMI(4.7735771766009655E39d, 0.005058012964672932d);
        java.lang.String str24 = weightHelper0.getCategory(1.3491723543310228E-36d, 1.9418335126293247E21d);
        java.lang.String str27 = weightHelper0.getCategory(3.4990206201747266E12d, 1.2153549126237057E173d);
        java.lang.Class<?> wildcardClass28 = weightHelper0.getClass();
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.5006249999999997E-9d + "'", double12 == 1.5006249999999997E-9d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 2.2196885480120773E-78d + "'", double21 == 2.2196885480120773E-78d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Obese" + "'", str27, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass28);
    }

    @Test
    public void test1103() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1103");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        java.lang.String str9 = weightHelper0.getCategory((double) (byte) 1, (double) 0L);
        double double12 = weightHelper0.calculateBMI(2.2073469387755106E-7d, 0.005058012964672932d);
        double double15 = weightHelper0.calculateBMI(1.670284497292224E60d, 1.2066295650465105E34d);
        double double18 = weightHelper0.calculateBMI(Double.POSITIVE_INFINITY, 3.1537766753615086E-18d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.0380989243844746E15d + "'", double12 == 1.0380989243844746E15d);
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 4.32506921330877E-83d + "'", double15 == 4.32506921330877E-83d);
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 0.0d + "'", double18 == 0.0d);
    }

    @Test
    public void test1104() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1104");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        double double15 = weightHelper0.calculateBMI((double) '#', (double) (byte) 100);
        java.lang.String str18 = weightHelper0.getBMICategory((double) (byte) 1, (double) 0L);
        java.lang.String str21 = weightHelper0.getBMICategory(1760.6686778651006d, 5.543439602326208E40d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 816.326530612245d + "'", double15 == 816.326530612245d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
    }

    @Test
    public void test1105() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1105");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory((double) '4', (double) (short) 0);
        java.lang.String str9 = weightHelper0.getCategory((double) 100L, (double) 10);
        double double12 = weightHelper0.calculateBMI(0.7311616000000002d, 1.870566924805078E8d);
        java.lang.String str15 = weightHelper0.getCategory(5.778367781401578E37d, 4.299663290009387E-46d);
        java.lang.String str18 = weightHelper0.getBMICategory(5.9686661224489855E-15d, 5.272871995220629E108d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 3.4990206201747266E12d + "'", double12 == 3.4990206201747266E12d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
    }

    @Test
    public void test1106() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1106");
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
        java.lang.String str30 = weightHelper0.getBMICategory(2.2405110922187E117d, 3.908770064862507E-6d);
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
    }

    @Test
    public void test1107() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1107");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory((double) '4', (double) (short) 0);
        double double9 = weightHelper0.calculateBMI((double) 1.0f, (double) '#');
        double double12 = weightHelper0.calculateBMI((double) '#', 0.9700000000000003d);
        double double15 = weightHelper0.calculateBMI(369.82248520710056d, 8.163265306122451d);
        java.lang.String str18 = weightHelper0.getBMICategory((double) (short) 100, 2.5583495150799464E7d);
        java.lang.Class<?> wildcardClass19 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 350000.0d + "'", double9 == 350000.0d);
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 7.918367346938779d + "'", double12 == 7.918367346938779d);
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.5968666122448982d + "'", double15 == 0.5968666122448982d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass19);
    }

    @Test
    public void test1108() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1108");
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
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str30 = weightHelper0.getCategory(999.9999999999998d, (double) (byte) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 4.141862773394946E-61d + "'", double21 == 4.141862773394946E-61d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Underweight" + "'", str24, "Underweight");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Obese" + "'", str27, "Obese");
    }

    @Test
    public void test1109() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1109");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        double double15 = weightHelper0.calculateBMI((double) '#', (double) (byte) 100);
        java.lang.String str18 = weightHelper0.getCategory((double) 1, (double) 100L);
        java.lang.String str21 = weightHelper0.getBMICategory((double) '#', 100000.0d);
        java.lang.String str24 = weightHelper0.getBMICategory(2.7044457970007723E-38d, 4.28870007609462E-7d);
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
    public void test1110() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1110");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        java.lang.String str9 = weightHelper0.getCategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getBMICategory((double) '#', 3.6982248520710055d);
        java.lang.String str15 = weightHelper0.getCategory(0.10000000000000003d, 27040.000000000004d);
        double double18 = weightHelper0.calculateBMI(0.5345972853145603d, (double) 100L);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 3499020.620174727d + "'", double18 == 3499020.620174727d);
    }

    @Test
    public void test1111() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1111");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        double double12 = weightHelper0.calculateBMI((double) 100, (double) '4');
        java.lang.String str15 = weightHelper0.getCategory(9.765625E-6d, 0.003200000000000001d);
        java.lang.String str18 = weightHelper0.getBMICategory(1.5006250000000007E-14d, 3.1999999999999993E7d);
        java.lang.String str21 = weightHelper0.getBMICategory(3.908770064862504E10d, 0.7311616000000002d);
        java.lang.Class<?> wildcardClass22 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 52.0d + "'", double12 == 52.0d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass22);
    }

    @Test
    public void test1112() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1112");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 1.0f, 0.0d);
        java.lang.String str18 = weightHelper0.getCategory(999.9999999999998d, (double) 0);
        double double21 = weightHelper0.calculateBMI(369.82248520710056d, 10.0d);
        double double24 = weightHelper0.calculateBMI(8.163265306122451d, (double) 10.0f);
        java.lang.String str27 = weightHelper0.getCategory(9536.743164062493d, 36982.24852071004d);
        java.lang.String str30 = weightHelper0.getBMICategory(8.163265306122455E-16d, 1.117104038291527E-44d);
        java.lang.String str33 = weightHelper0.getCategory(0.010034344990583905d, 1.2243145300407938E21d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.7311616000000002d + "'", double21 == 0.7311616000000002d);
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 1500.624999999999d + "'", double24 == 1500.624999999999d);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Underweight" + "'", str27, "Underweight");
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "Underweight" + "'", str30, "Underweight");
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "Obese" + "'", str33, "Obese");
    }

    @Test
    public void test1113() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1113");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        java.lang.String str6 = weightHelper0.getCategory((double) '#', (double) 1L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 10.0f, (double) 10.0f);
        double double12 = weightHelper0.calculateBMI(18705.66924805078d, (double) 'a');
        java.lang.String str15 = weightHelper0.getBMICategory((double) 1.0f, 791.8367346938777d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str18 = weightHelper0.getCategory(0.0d, 8.732872643376933E156d);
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
    public void test1114() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1114");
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
        double double33 = weightHelper0.calculateBMI(1870566.9248050782d, 4.801999999999999E-9d);
        java.lang.String str36 = weightHelper0.getBMICategory(3.4990206201747237E24d, 1.8019158683881702E12d);
        // The following exception was thrown during execution in test generation
        try {
            double double39 = weightHelper0.calculateBMI(5.540693623171629E-11d, (double) (-1L));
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
        org.junit.Assert.assertTrue("'" + double30 + "' != '" + 999999.9999999997d + "'", double30 == 999999.9999999997d);
        org.junit.Assert.assertTrue("'" + double33 + "' != '" + 1.3723840243502785E-17d + "'", double33 == 1.3723840243502785E-17d);
        org.junit.Assert.assertEquals("'" + str36 + "' != '" + "Underweight" + "'", str36, "Underweight");
    }

    @Test
    public void test1115() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1115");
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
        double double39 = weightHelper0.calculateBMI(1.2022116190208758E18d, 5.778367781401578E37d);
        double double42 = weightHelper0.calculateBMI(1.802924726133865E-8d, 1.870566924805078E8d);
        java.lang.String str45 = weightHelper0.getCategory(2.097306071722436E-89d, 1.5006250000000012E-15d);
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
        org.junit.Assert.assertTrue("'" + double39 + "' != '" + 399800.50503395044d + "'", double39 == 399800.50503395044d);
        org.junit.Assert.assertTrue("'" + double42 + "' != '" + 5.754638688565151E27d + "'", double42 == 5.754638688565151E27d);
        org.junit.Assert.assertEquals("'" + str45 + "' != '" + "Obese" + "'", str45, "Obese");
    }

    @Test
    public void test1116() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1116");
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
        double double33 = weightHelper0.calculateBMI(1.8705669248050792E15d, 3.985389707130936E-8d);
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
        org.junit.Assert.assertTrue("'" + double33 + "' != '" + 1.1390014920609174E-34d + "'", double33 == 1.1390014920609174E-34d);
    }

    @Test
    public void test1117() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1117");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        java.lang.String str9 = weightHelper0.getCategory(1.5006249999999997E-9d, (double) (byte) 1);
        java.lang.String str12 = weightHelper0.getCategory((double) 10L, (double) 0L);
        java.lang.String str15 = weightHelper0.getBMICategory(1.2243145300407937E25d, (double) 1);
        java.lang.String str18 = weightHelper0.getBMICategory(55485.98803698586d, (double) '4');
        java.lang.String str21 = weightHelper0.getCategory(2.3740091815923527E7d, 3.4734145481057967E164d);
        java.lang.String str24 = weightHelper0.getCategory(55485.98803698586d, 4.306795244066032E83d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
    }

    @Test
    public void test1118() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1118");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getCategory((double) 1, (double) '4');
        java.lang.String str12 = weightHelper0.getCategory((double) (byte) 100, 0.07311616000000003d);
        java.lang.String str15 = weightHelper0.getBMICategory(1.0d, (double) 'a');
        double double18 = weightHelper0.calculateBMI(3.908770064862504E10d, 0.10000000000000003d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str21 = weightHelper0.getCategory(0.0d, 3.433050271962135E-10d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 6.545152241309803E-19d + "'", double18 == 6.545152241309803E-19d);
    }

    @Test
    public void test1119() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1119");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getCategory((double) 1, (double) '4');
        java.lang.String str12 = weightHelper0.getCategory((double) 1, (double) 100);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 100, 187.05669248050785d);
        java.lang.String str18 = weightHelper0.getCategory(1.0d, 0.0027722042974172643d);
        java.lang.String str21 = weightHelper0.getBMICategory(18705.66924805078d, 2.857942574656973E-9d);
        java.lang.Class<?> wildcardClass22 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Overweight" + "'", str18, "Overweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass22);
    }

    @Test
    public void test1120() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1120");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI((double) (short) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) (byte) 100, (double) (short) 10);
        java.lang.String str12 = weightHelper0.getCategory(369.82248520710056d, (double) 10L);
        double double15 = weightHelper0.calculateBMI(976.5625d, (double) (byte) 10);
        java.lang.String str18 = weightHelper0.getBMICategory(2.944683879801998E11d, 1.3048213212910569E-37d);
        java.lang.String str21 = weightHelper0.getBMICategory(2.7683721890332596E24d, 8.16326530612245E-8d);
        java.lang.String str24 = weightHelper0.getBMICategory(5.345972853145602E-7d, 27040.000000000004d);
        java.lang.Class<?> wildcardClass25 = weightHelper0.getClass();
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.1048576d + "'", double15 == 0.1048576d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass25);
    }

    @Test
    public void test1121() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1121");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        double double12 = weightHelper0.calculateBMI(100.0d, (double) 1L);
        double double15 = weightHelper0.calculateBMI(0.5200000000000001d, (double) (short) 10);
        java.lang.String str18 = weightHelper0.getBMICategory(0.7311616000000002d, 816.326530612245d);
        java.lang.String str21 = weightHelper0.getBMICategory((double) ' ', (double) (byte) 10);
        double double24 = weightHelper0.calculateBMI((double) 1.0f, (double) (short) 0);
        java.lang.String str27 = weightHelper0.getBMICategory(2.005837838722136E-77d, 17.60668677865101d);
        double double30 = weightHelper0.calculateBMI((double) 10, 5580526.961579017d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.0d + "'", double12 == 1.0d);
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 369822.4852071004d + "'", double15 == 369822.4852071004d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 0.0d + "'", double24 == 0.0d);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Obese" + "'", str27, "Obese");
        org.junit.Assert.assertTrue("'" + double30 + "' != '" + 5.580526961579016E8d + "'", double30 == 5.580526961579016E8d);
    }

    @Test
    public void test1122() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1122");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory((double) 1L, (double) 10L);
        double double6 = weightHelper0.calculateBMI(100.0d, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(1.0d, 3.49902062017473d);
        java.lang.String str12 = weightHelper0.getBMICategory(2.052384862662374E-5d, 909494.7017729285d);
        double double15 = weightHelper0.calculateBMI(8.2960798258809655E183d, 1.5538251515789195E34d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.0d + "'", double15 == 0.0d);
    }

    @Test
    public void test1123() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1123");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        double double12 = weightHelper0.calculateBMI(100.0d, (double) 1L);
        double double15 = weightHelper0.calculateBMI(0.5200000000000001d, (double) (short) 10);
        java.lang.String str18 = weightHelper0.getBMICategory(0.7311616000000002d, 816.326530612245d);
        java.lang.String str21 = weightHelper0.getBMICategory((double) ' ', (double) (byte) 10);
        double double24 = weightHelper0.calculateBMI((double) 1.0f, (double) (short) 0);
        double double27 = weightHelper0.calculateBMI((double) 10, 3.0197005472730016E-50d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.0d + "'", double12 == 1.0d);
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 369822.4852071004d + "'", double15 == 369822.4852071004d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 0.0d + "'", double24 == 0.0d);
        org.junit.Assert.assertTrue("'" + double27 + "' != '" + 3.019700547273001E-48d + "'", double27 == 3.019700547273001E-48d);
    }

    @Test
    public void test1124() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1124");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        java.lang.String str6 = weightHelper0.getCategory((double) '4', (double) (short) 0);
        double double9 = weightHelper0.calculateBMI((double) '4', 1.0d);
        double double12 = weightHelper0.calculateBMI(7.311616000000002d, 11.882499999999997d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 3.6982248520710055d + "'", double9 == 3.6982248520710055d);
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 2222.701148399634d + "'", double12 == 2222.701148399634d);
    }

    @Test
    public void test1125() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1125");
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
        java.lang.String str30 = weightHelper0.getCategory(2.0884485837387323E8d, 4.283901786192272E-98d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 976.5625d + "'", double15 == 976.5625d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Underweight" + "'", str24, "Underweight");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Obese" + "'", str27, "Obese");
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "Underweight" + "'", str30, "Underweight");
    }

    @Test
    public void test1126() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1126");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getCategory((double) 1, (double) '4');
        java.lang.String str12 = weightHelper0.getCategory((double) 1, (double) 100);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 100, 187.05669248050785d);
        java.lang.String str18 = weightHelper0.getBMICategory(399800.50503395044d, 2.0093149942970325E14d);
        java.lang.Class<?> wildcardClass19 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass19);
    }

    @Test
    public void test1127() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1127");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        java.lang.String str6 = weightHelper0.getCategory((double) '#', (double) 1L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 10.0f, (double) 10.0f);
        double double12 = weightHelper0.calculateBMI(8163265.30612245d, (double) 10.0f);
        java.lang.String str15 = weightHelper0.getCategory(1.2256858537405404E-11d, 0.5200000000000001d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.5006249999999997E-9d + "'", double12 == 1.5006249999999997E-9d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
    }

    @Test
    public void test1128() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1128");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 1, (double) 10);
        double double15 = weightHelper0.calculateBMI(2.558349515079947E-23d, 413.1301916758596d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 6.312002783806675E51d + "'", double15 == 6.312002783806675E51d);
    }

    @Test
    public void test1129() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1129");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory((double) (byte) 100, (double) 'a');
        java.lang.String str15 = weightHelper0.getCategory(8.163265306122451d, (double) (byte) 1);
        java.lang.String str18 = weightHelper0.getCategory((double) 10, 4.299663290009387E-46d);
        java.lang.String str21 = weightHelper0.getCategory(1870566.9248050777d, 362.71259919803975d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
    }

    @Test
    public void test1130() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1130");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI((double) (short) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getBMICategory(999.9999999999998d, (double) (byte) 100);
        java.lang.String str12 = weightHelper0.getCategory(9.765625E-6d, (double) ' ');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str15 = weightHelper0.getCategory(0.0d, 1.670284497292224E60d);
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
    public void test1131() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1131");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory((double) '4', (double) (short) 0);
        java.lang.String str9 = weightHelper0.getCategory((double) 100L, (double) 10);
        java.lang.String str12 = weightHelper0.getCategory((double) 10L, 0.0d);
        java.lang.String str15 = weightHelper0.getCategory((double) (short) 1, (double) (byte) 0);
        double double18 = weightHelper0.calculateBMI(9.765625E-6d, 350000.0d);
        double double21 = weightHelper0.calculateBMI(1.2382668868122613E-199d, 1870566.9248050782d);
        double double24 = weightHelper0.calculateBMI(7.588744818790516E7d, 8.484762177977701E32d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str27 = weightHelper0.getCategory(0.0d, 3329.462889721061d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 3.670016E19d + "'", double18 == 3.670016E19d);
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + Double.POSITIVE_INFINITY + "'", double21 == Double.POSITIVE_INFINITY);
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 1.4733291283212282E21d + "'", double24 == 1.4733291283212282E21d);
    }

    @Test
    public void test1132() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1132");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory((double) '4', (double) (short) 0);
        double double9 = weightHelper0.calculateBMI((double) 1.0f, (double) '#');
        java.lang.String str12 = weightHelper0.getBMICategory((double) 100, (double) 100.0f);
        java.lang.String str15 = weightHelper0.getBMICategory(52.0d, 976.5625d);
        java.lang.String str18 = weightHelper0.getBMICategory(3.246900796749102E20d, 1.870566924805078E8d);
        java.lang.String str21 = weightHelper0.getBMICategory((double) 100.0f, 3.391600700013331E-44d);
        java.lang.String str24 = weightHelper0.getBMICategory(1870566.9248050784d, 6.671354100293804E-41d);
        java.lang.String str27 = weightHelper0.getBMICategory(81632.65306122448d, 3.4734145481057967E164d);
        java.lang.Class<?> wildcardClass28 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 350000.0d + "'", double9 == 350000.0d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Underweight" + "'", str24, "Underweight");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Obese" + "'", str27, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass28);
    }

    @Test
    public void test1133() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1133");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 1.0f, 0.0d);
        java.lang.String str18 = weightHelper0.getCategory(999.9999999999998d, (double) 0);
        double double21 = weightHelper0.calculateBMI(369.82248520710056d, 10.0d);
        double double24 = weightHelper0.calculateBMI(8.163265306122451d, (double) 10.0f);
        double double27 = weightHelper0.calculateBMI(3.9221947319697356E-26d, 55485.98803698586d);
        java.lang.String str30 = weightHelper0.getBMICategory(8.16326530612245E-8d, 4.7735771766009655E39d);
        java.lang.String str33 = weightHelper0.getCategory(17.60668677865101d, 10.0d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.7311616000000002d + "'", double21 == 0.7311616000000002d);
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 1500.624999999999d + "'", double24 == 1500.624999999999d);
        org.junit.Assert.assertTrue("'" + double27 + "' != '" + 3.606824573092736E59d + "'", double27 == 3.606824573092736E59d);
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "Obese" + "'", str30, "Obese");
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "Obese" + "'", str33, "Obese");
    }

    @Test
    public void test1134() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1134");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory(320000.0d, (double) (short) 0);
        java.lang.String str12 = weightHelper0.getCategory((double) 1, (double) '4');
        java.lang.String str15 = weightHelper0.getBMICategory(350000.0d, (double) 0L);
        double double18 = weightHelper0.calculateBMI(0.07311616000000003d, 1.0000000000000003E-4d);
        double double21 = weightHelper0.calculateBMI(3.4734145481057967E164d, 7.311616000000002d);
        double double24 = weightHelper0.calculateBMI((double) 10L, 9536.743164062493d);
        java.lang.String str27 = weightHelper0.getCategory(8.732872643376933E156d, 5.345972853145602E-7d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 187.05669248050785d + "'", double18 == 187.05669248050785d);
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.0d + "'", double21 == 0.0d);
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 953674.3164062491d + "'", double24 == 953674.3164062491d);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Underweight" + "'", str27, "Underweight");
    }

    @Test
    public void test1135() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1135");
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
        java.lang.String str33 = weightHelper0.getCategory(3.6982248520710025E14d, 9999999.999999998d);
        double double36 = weightHelper0.calculateBMI(320000.0d, 976.5625d);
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
        org.junit.Assert.assertTrue("'" + double36 + "' != '" + 9.5367431640625E-5d + "'", double36 == 9.5367431640625E-5d);
    }

    @Test
    public void test1136() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1136");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        java.lang.String str6 = weightHelper0.getBMICategory((double) 10L, (double) 100.0f);
        java.lang.String str9 = weightHelper0.getCategory((double) (short) 10, (double) 0);
        java.lang.String str12 = weightHelper0.getBMICategory(3.4990206201747237E24d, 1870566.9248050782d);
        java.lang.String str15 = weightHelper0.getBMICategory(1.5913157778326414E102d, 3.668989045820334E32d);
        double double18 = weightHelper0.calculateBMI(0.10000000000000003d, 3.908770064862507E-6d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Obese" + "'", str6, "Obese");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 3.9087700648625057d + "'", double18 == 3.9087700648625057d);
    }

    @Test
    public void test1137() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1137");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 100L, (double) 0);
        java.lang.String str18 = weightHelper0.getCategory((double) (byte) 100, 0.0d);
        java.lang.String str21 = weightHelper0.getBMICategory(0.005345972853145603d, 8.163265306122451d);
        java.lang.String str24 = weightHelper0.getBMICategory(1.5006250000000012E-15d, 1.5006250000000012E-15d);
        // The following exception was thrown during execution in test generation
        try {
            double double27 = weightHelper0.calculateBMI(0.0d, (double) '4');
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
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
    }

    @Test
    public void test1138() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1138");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(10.0d, (double) (byte) 100);
        double double15 = weightHelper0.calculateBMI(0.07311616000000003d, (double) (byte) 0);
        double double18 = weightHelper0.calculateBMI((double) (byte) 1, 816.326530612245d);
        double double21 = weightHelper0.calculateBMI(9999.999999999998d, (double) ' ');
        java.lang.String str24 = weightHelper0.getCategory(1.0E-4d, 3.4990206201747237E24d);
        double double27 = weightHelper0.calculateBMI(2.5583495150799463E11d, (double) '4');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.0d + "'", double15 == 0.0d);
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 8163265.30612245d + "'", double18 == 8163265.30612245d);
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.003200000000000001d + "'", double21 == 0.003200000000000001d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertTrue("'" + double27 + "' != '" + 7.944811378381919E-18d + "'", double27 == 7.944811378381919E-18d);
    }

    @Test
    public void test1139() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1139");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        double double9 = weightHelper0.calculateBMI((double) '4', 0.7311616000000002d);
        java.lang.String str12 = weightHelper0.getBMICategory(1.0E12d, 1.0E-4d);
        double double15 = weightHelper0.calculateBMI(3.4990206201747274E8d, 2.2073469387755106E-7d);
        double double18 = weightHelper0.calculateBMI(1.1017236471597017E-136d, 0.0d);
        java.lang.Class<?> wildcardClass19 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 2.7040000000000006d + "'", double9 == 2.7040000000000006d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 1.8029247261338664E-20d + "'", double15 == 1.8029247261338664E-20d);
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 0.0d + "'", double18 == 0.0d);
        org.junit.Assert.assertNotNull(wildcardClass19);
    }

    @Test
    public void test1140() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1140");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        double double12 = weightHelper0.calculateBMI(100.0d, (double) 1L);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 'a', 0.0d);
        java.lang.String str18 = weightHelper0.getCategory(3.4990206201747237E24d, 0.003200000000000001d);
        double double21 = weightHelper0.calculateBMI((double) 100L, 2.2073469387755106E-7d);
        java.lang.String str24 = weightHelper0.getCategory(3.1999999999999993E7d, 1.9418335126293247E21d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str27 = weightHelper0.getCategory(0.0d, 7.30343560673393E59d);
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
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 2.2073469387755106E-7d + "'", double21 == 2.2073469387755106E-7d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
    }

    @Test
    public void test1141() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1141");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(320000.0d, (double) (byte) 1);
        java.lang.String str15 = weightHelper0.getBMICategory(320000.0d, (double) (short) 10);
        java.lang.String str18 = weightHelper0.getCategory(1.2243145300407937E25d, (double) (byte) 10);
        java.lang.String str21 = weightHelper0.getCategory((double) ' ', 1.5913157778326414E102d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
    }

    @Test
    public void test1142() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1142");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory(999.9999999999998d, (double) (short) 100);
        java.lang.String str12 = weightHelper0.getBMICategory(5.230526080057757E-13d, 100000.0d);
        java.lang.String str15 = weightHelper0.getCategory(976.5625d, 2.3520680736323562E-26d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
    }

    @Test
    public void test1143() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1143");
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
        double double33 = weightHelper0.calculateBMI(8.163265306122455E-16d, 1.5006250000000012E-15d);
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
        org.junit.Assert.assertTrue("'" + double33 + "' != '" + 2.2518753906249978E19d + "'", double33 == 2.2518753906249978E19d);
    }

    @Test
    public void test1144() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1144");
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
        double double30 = weightHelper0.calculateBMI(5.583831202533444E9d, 1.5913157778326414E102d);
        java.lang.String str33 = weightHelper0.getBMICategory(0.5968666122448982d, 2.7683721890332596E24d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.0d + "'", double15 == 0.0d);
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 8163265.30612245d + "'", double18 == 8163265.30612245d);
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.003200000000000001d + "'", double21 == 0.003200000000000001d);
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 3.4990206201747274E8d + "'", double24 == 3.4990206201747274E8d);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Underweight" + "'", str27, "Underweight");
        org.junit.Assert.assertTrue("'" + double30 + "' != '" + 5.103778362223902E86d + "'", double30 == 5.103778362223902E86d);
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "Obese" + "'", str33, "Obese");
    }

    @Test
    public void test1145() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1145");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        java.lang.String str6 = weightHelper0.getBMICategory(9536.743164062493d, 1.0E-4d);
        java.lang.String str9 = weightHelper0.getBMICategory(4.288700076094618E-7d, 1.8029247261338664E-20d);
        java.lang.String str12 = weightHelper0.getCategory(81632.65306122448d, 36982.248520710054d);
        java.lang.String str15 = weightHelper0.getBMICategory(9.22358759700933E-47d, 1870566.9248050782d);
        java.lang.String str18 = weightHelper0.getCategory(3.1564317474469215E253d, 9.765625E-6d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
    }

    @Test
    public void test1146() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1146");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory(320000.0d, (double) (short) 0);
        java.lang.String str12 = weightHelper0.getCategory((double) 1, (double) '4');
        java.lang.String str15 = weightHelper0.getBMICategory(350000.0d, (double) 0L);
        double double18 = weightHelper0.calculateBMI(0.07311616000000003d, 1.0000000000000003E-4d);
        java.lang.String str21 = weightHelper0.getBMICategory(976.5625d, (double) (short) 100);
        double double24 = weightHelper0.calculateBMI(8.01332499036465E15d, 0.0d);
        double double27 = weightHelper0.calculateBMI(2.2518753906249978E19d, 2.850336528329479E-36d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 187.05669248050785d + "'", double18 == 187.05669248050785d);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 0.0d + "'", double24 == 0.0d);
        org.junit.Assert.assertTrue("'" + double27 + "' != '" + 5.620920319662434E-71d + "'", double27 == 5.620920319662434E-71d);
    }

    @Test
    public void test1147() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1147");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getCategory((double) 1, (double) '4');
        java.lang.String str12 = weightHelper0.getCategory((double) 1, (double) 100);
        java.lang.String str15 = weightHelper0.getCategory((double) 10, 1.0d);
        java.lang.String str18 = weightHelper0.getCategory((double) 'a', (double) (byte) 0);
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
    public void test1148() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1148");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory(2.1192420439195367E-29d, 28070.194915356184d);
        java.lang.Class<?> wildcardClass7 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Obese" + "'", str6, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test1149() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1149");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getCategory((double) 1, (double) '4');
        java.lang.String str12 = weightHelper0.getCategory((double) 1, (double) 100);
        java.lang.String str15 = weightHelper0.getBMICategory(100.0d, 0.0d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str18 = weightHelper0.getBMICategory(0.0d, 1.9154037568127104E132d);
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
    public void test1150() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1150");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        java.lang.String str6 = weightHelper0.getBMICategory(1.0d, (double) (short) 10);
        java.lang.String str9 = weightHelper0.getCategory(0.07311616000000003d, (double) ' ');
        double double12 = weightHelper0.calculateBMI(100000.0d, 8163265.30612245d);
        java.lang.String str15 = weightHelper0.getCategory(1.3066375964685249E44d, 3.6982248520710055d);
        double double18 = weightHelper0.calculateBMI(3.838312134308439E104d, 0.007213214636551766d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Obese" + "'", str6, "Obese");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 8.163265306122451d + "'", double12 == 8.163265306122451d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 4.8960774286086514E-208d + "'", double18 == 4.8960774286086514E-208d);
    }

    @Test
    public void test1151() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1151");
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
        double double36 = weightHelper0.calculateBMI(3.908770064862507E-6d, 1.802924726133865E-8d);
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
        org.junit.Assert.assertTrue("'" + double36 + "' != '" + 1.1800416812167905E7d + "'", double36 == 1.1800416812167905E7d);
    }

    @Test
    public void test1152() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1152");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        java.lang.String str6 = weightHelper0.getCategory((double) '#', (double) 1L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 10.0f, (double) 10.0f);
        double double12 = weightHelper0.calculateBMI(0.7311616000000002d, (double) 100);
        java.lang.String str15 = weightHelper0.getBMICategory((double) '#', 1.5006249999999997E-9d);
        java.lang.String str18 = weightHelper0.getCategory((double) 100, 1870566.9248050782d);
        java.lang.String str21 = weightHelper0.getBMICategory(5.620920319662434E-71d, 14119.380624999989d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1870566.9248050782d + "'", double12 == 1870566.9248050782d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
    }

    @Test
    public void test1153() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1153");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(320000.0d, (double) (byte) 1);
        java.lang.String str15 = weightHelper0.getCategory(3.4990206201747274E8d, (double) 100);
        java.lang.String str18 = weightHelper0.getBMICategory(8.163265306122451d, (double) 10L);
        java.lang.String str21 = weightHelper0.getCategory(4.299663290009387E-46d, 1.8048281821935056E14d);
        double double24 = weightHelper0.calculateBMI(1.5538251515789195E34d, 1.1397726448827905E49d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 4.720781887973928E-16d + "'", double24 == 4.720781887973928E-16d);
    }

    @Test
    public void test1154() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1154");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory((double) 1L, (double) 10L);
        double double6 = weightHelper0.calculateBMI(100.0d, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(1.0d, 3.49902062017473d);
        java.lang.String str12 = weightHelper0.getBMICategory(4.288700076094618E-7d, 100.0d);
        java.lang.String str15 = weightHelper0.getCategory(1.3066375964685249E44d, 5.873512680977473E79d);
        java.lang.String str18 = weightHelper0.getCategory(5.689630136226775E-10d, 4.288700076094618E-7d);
        double double21 = weightHelper0.calculateBMI((double) (byte) 1, 3.4734145481057967E164d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 3.4734145481057965E168d + "'", double21 == 3.4734145481057965E168d);
    }

    @Test
    public void test1155() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1155");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory((double) '4', (double) (short) 0);
        double double9 = weightHelper0.calculateBMI((double) 1.0f, (double) '#');
        double double12 = weightHelper0.calculateBMI((double) '#', 0.9700000000000003d);
        double double15 = weightHelper0.calculateBMI(8163265.30612245d, (double) ' ');
        double double18 = weightHelper0.calculateBMI(1.0000000000000003E-4d, 3.4990206201747266E12d);
        java.lang.String str21 = weightHelper0.getCategory(2.5583495150799464E7d, 4.62171496432066E18d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 350000.0d + "'", double9 == 350000.0d);
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 7.918367346938779d + "'", double12 == 7.918367346938779d);
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 4.801999999999999E-9d + "'", double15 == 4.801999999999999E-9d);
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 3.4990206201747237E24d + "'", double18 == 3.4990206201747237E24d);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
    }

    @Test
    public void test1156() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1156");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        double double12 = weightHelper0.calculateBMI(100.0d, (double) 1L);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 'a', 0.0d);
        java.lang.String str18 = weightHelper0.getBMICategory((double) 10L, 0.7311616000000002d);
        double double21 = weightHelper0.calculateBMI(0.2857942574656974d, 841.5737428992218d);
        java.lang.String str24 = weightHelper0.getBMICategory(9.22358759700933E-47d, 8.943898497602011E-80d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.0d + "'", double12 == 1.0d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 1.0303509615323316E8d + "'", double21 == 1.0303509615323316E8d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
    }

    @Test
    public void test1157() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1157");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(10.0d, (double) (byte) 100);
        double double15 = weightHelper0.calculateBMI(0.07311616000000003d, (double) (byte) 0);
        java.lang.String str18 = weightHelper0.getBMICategory(816.326530612245d, 0.0d);
        double double21 = weightHelper0.calculateBMI(1.2243145300407937E25d, 1.2243145300407937E25d);
        java.lang.String str24 = weightHelper0.getBMICategory(731161.6000000001d, 3.6271259919803945E-4d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.0d + "'", double15 == 0.0d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 8.167835760036927E-22d + "'", double21 == 8.167835760036927E-22d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Underweight" + "'", str24, "Underweight");
    }

    @Test
    public void test1158() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1158");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        double double12 = weightHelper0.calculateBMI(100.0d, (double) 1L);
        double double15 = weightHelper0.calculateBMI(0.5200000000000001d, (double) (short) 10);
        java.lang.String str18 = weightHelper0.getBMICategory(0.7311616000000002d, 816.326530612245d);
        java.lang.String str21 = weightHelper0.getBMICategory((double) ' ', (double) (byte) 10);
        double double24 = weightHelper0.calculateBMI((double) 1.0f, (double) (short) 0);
        java.lang.String str27 = weightHelper0.getBMICategory(2.005837838722136E-77d, 17.60668677865101d);
        java.lang.String str30 = weightHelper0.getBMICategory((double) 1L, 17.60668677865101d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.0d + "'", double12 == 1.0d);
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 369822.4852071004d + "'", double15 == 369822.4852071004d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 0.0d + "'", double24 == 0.0d);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Obese" + "'", str27, "Obese");
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "Obese" + "'", str30, "Obese");
    }

    @Test
    public void test1159() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1159");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory((double) '4', (double) (short) 0);
        java.lang.String str9 = weightHelper0.getBMICategory(8.163265306122451d, 1.2243145300407938E21d);
        java.lang.String str12 = weightHelper0.getCategory(1.823791965755949E159d, 7.311616000000002d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
    }

    @Test
    public void test1160() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1160");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getCategory((double) 1, (double) '4');
        java.lang.String str12 = weightHelper0.getCategory((double) 1, (double) 100);
        java.lang.String str15 = weightHelper0.getBMICategory(100.0d, 0.0d);
        double double18 = weightHelper0.calculateBMI(999.9999999999998d, (double) 'a');
        java.lang.String str21 = weightHelper0.getBMICategory(2.3520680736323562E-26d, 2.8011163836097028E-15d);
        java.lang.String str24 = weightHelper0.getCategory(1.178894265244995E171d, 1.131431856107825E96d);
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
    public void test1161() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1161");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory((double) 1L, (double) 10L);
        double double6 = weightHelper0.calculateBMI((double) (byte) 100, 369822.4852071004d);
        double double9 = weightHelper0.calculateBMI(1.8029247261338664E-20d, 36982.248520710054d);
        java.lang.String str12 = weightHelper0.getCategory(1.870566924805078E8d, (double) 1L);
        java.lang.String str15 = weightHelper0.getBMICategory(1.1017236471597017E-136d, 0.5968666122448982d);
        java.lang.Class<?> wildcardClass16 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 369822.4852071004d + "'", double6 == 369822.4852071004d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 1.1377271526897437E48d + "'", double9 == 1.1377271526897437E48d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass16);
    }

    @Test
    public void test1162() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1162");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        double double9 = weightHelper0.calculateBMI(1.0000000000000003E-4d, 1.8029247261338664E-20d);
        java.lang.String str12 = weightHelper0.getCategory(100.0d, 7.918367346938779d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str15 = weightHelper0.getCategory(0.0d, 2.9578301709822802E-291d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 1.802924726133865E-8d + "'", double9 == 1.802924726133865E-8d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
    }

    @Test
    public void test1163() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1163");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        double double15 = weightHelper0.calculateBMI((double) '#', (double) (byte) 100);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str18 = weightHelper0.getBMICategory(0.0d, 2.6162660052171167E173d);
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
    public void test1164() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1164");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getCategory((double) 1, (double) '4');
        java.lang.String str12 = weightHelper0.getCategory((double) 1, (double) 100);
        java.lang.String str15 = weightHelper0.getCategory(3.481199873082593E110d, 5.543439602326208E40d);
        java.lang.String str18 = weightHelper0.getCategory(1.670284497292224E60d, 3.473414548105796E166d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
    }

    @Test
    public void test1165() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1165");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(10.0d, (double) (byte) 100);
        java.lang.String str15 = weightHelper0.getCategory((double) 'a', (double) (short) 100);
        double double18 = weightHelper0.calculateBMI(1.5006249999999997E-9d, 0.07311616000000003d);
        double double21 = weightHelper0.calculateBMI(1367.686705647561d, 1367.686705647561d);
        java.lang.String str24 = weightHelper0.getCategory(4.288700076094618E-7d, 350000.0d);
        java.lang.String str27 = weightHelper0.getBMICategory(1.8029247261338664E-20d, (double) (short) 100);
        java.lang.String str30 = weightHelper0.getCategory(413.1301916758596d, (double) (short) 10);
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
    public void test1166() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1166");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 100, (double) '#');
        java.lang.String str18 = weightHelper0.getCategory(350000.0d, 0.07311616000000003d);
        java.lang.String str21 = weightHelper0.getCategory(5.345972853145602E-7d, 976.5625d);
        java.lang.String str24 = weightHelper0.getBMICategory(4.761190786117038E111d, 6.953009496727057E-101d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Underweight" + "'", str24, "Underweight");
    }

    @Test
    public void test1167() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1167");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        double double9 = weightHelper0.calculateBMI((double) '4', 0.7311616000000002d);
        java.lang.String str12 = weightHelper0.getBMICategory(1.0E12d, 1.0E-4d);
        java.lang.String str15 = weightHelper0.getCategory(369822.4852071004d, (double) 'a');
        double double18 = weightHelper0.calculateBMI((double) (byte) 100, 106281.22010840676d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str21 = weightHelper0.getCategory(0.0d, 3.4990206201747274E8d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 2.7040000000000006d + "'", double9 == 2.7040000000000006d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 106281.22010840676d + "'", double18 == 106281.22010840676d);
    }

    @Test
    public void test1168() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1168");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        double double9 = weightHelper0.calculateBMI((double) '4', (double) 100);
        java.lang.String str12 = weightHelper0.getCategory(18705.66924805078d, 1870566.9248050782d);
        java.lang.String str15 = weightHelper0.getCategory(3698.2248520710045d, 7.066624487560918E99d);
        double double18 = weightHelper0.calculateBMI(1.5044610511551138E-37d, 1.736441278395842E-8d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 369.82248520710056d + "'", double9 == 369.82248520710056d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 7.671816449074085E69d + "'", double18 == 7.671816449074085E69d);
    }

    @Test
    public void test1169() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1169");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI((double) (short) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100L, 0.07311616000000003d);
        java.lang.String str12 = weightHelper0.getBMICategory((double) 1, (double) 100.0f);
        java.lang.String str15 = weightHelper0.getCategory(8.163265306122451d, (double) 10L);
        double double18 = weightHelper0.calculateBMI((double) '#', 18705.66924805078d);
        double double21 = weightHelper0.calculateBMI(6.784781912699345E-36d, 7.213214636551769E8d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str24 = weightHelper0.getCategory((double) (-1), 0.07577933008478051d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 152699.34080041456d + "'", double18 == 152699.34080041456d);
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 1.5669569695048045E83d + "'", double21 == 1.5669569695048045E83d);
    }

    @Test
    public void test1170() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1170");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        java.lang.String str6 = weightHelper0.getCategory((double) '#', (double) 1L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 10.0f, (double) 10.0f);
        double double12 = weightHelper0.calculateBMI(0.7311616000000002d, (double) 100);
        java.lang.String str15 = weightHelper0.getBMICategory((double) '#', 1.5006249999999997E-9d);
        java.lang.String str18 = weightHelper0.getCategory((double) 100, 1870566.9248050782d);
        java.lang.String str21 = weightHelper0.getCategory(1.870566924805078E8d, 0.0d);
        double double24 = weightHelper0.calculateBMI(7.22553206322641E-65d, 5.9016959171314085E-86d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1870566.9248050782d + "'", double12 == 1870566.9248050782d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 1.1304130531239735E47d + "'", double24 == 1.1304130531239735E47d);
    }

    @Test
    public void test1171() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1171");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory(100.0d, 369.82248520710056d);
        double double6 = weightHelper0.calculateBMI(1.3491723543310228E-36d, 0.0d);
        java.lang.Class<?> wildcardClass7 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test1172() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1172");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(10.0d, (double) (byte) 100);
        double double15 = weightHelper0.calculateBMI(0.07311616000000003d, (double) (byte) 0);
        java.lang.String str18 = weightHelper0.getCategory(8163265.30612245d, (double) 100);
        java.lang.String str21 = weightHelper0.getBMICategory((double) (short) 10, 0.0015278483419965225d);
        java.lang.String str24 = weightHelper0.getCategory(731.1615999999997d, 1.0380989243844737E19d);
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
    public void test1173() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1173");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 1.0f, 0.0d);
        java.lang.String str18 = weightHelper0.getCategory(999.9999999999998d, (double) 0);
        // The following exception was thrown during execution in test generation
        try {
            double double21 = weightHelper0.calculateBMI(0.0d, 1.8291558358580852E-276d);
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
    public void test1174() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1174");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        double double9 = weightHelper0.calculateBMI((double) '4', (double) 100);
        java.lang.String str12 = weightHelper0.getBMICategory(9765624.999999993d, 8.484762177977701E32d);
        double double15 = weightHelper0.calculateBMI(8.951717706878747E15d, 8.943898497602011E-80d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 369.82248520710056d + "'", double9 == 369.82248520710056d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 1.1161282624074647E-107d + "'", double15 == 1.1161282624074647E-107d);
    }

    @Test
    public void test1175() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1175");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getCategory((double) 1, (double) '4');
        java.lang.String str12 = weightHelper0.getCategory((double) 1, (double) 100);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 100, 187.05669248050785d);
        double double18 = weightHelper0.calculateBMI(1.0379025401211599E7d, (double) 0.0f);
        double double21 = weightHelper0.calculateBMI(1.0E-4d, (double) 1);
        java.lang.String str24 = weightHelper0.getCategory(909494.7017729285d, 1.8029247261338664E-20d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 0.0d + "'", double18 == 0.0d);
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 1.0E12d + "'", double21 == 1.0E12d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Underweight" + "'", str24, "Underweight");
    }

    @Test
    public void test1176() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1176");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getBMICategory(320000.0d, (double) 10.0f);
        double double12 = weightHelper0.calculateBMI(9309.47576718555d, (double) '4');
        double double15 = weightHelper0.calculateBMI(1.5237821702778677E-40d, 1.2243145300407937E25d);
        java.lang.String str18 = weightHelper0.getCategory(976.5625d, 0.0d);
        double double21 = weightHelper0.calculateBMI(3.0197005472730016E-50d, 0.0011538505154923236d);
        java.lang.Class<?> wildcardClass22 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 0.006000022680560083d + "'", double12 == 0.006000022680560083d);
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 5.272871995220629E108d + "'", double15 == 5.272871995220629E108d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 1.2653824099406382E100d + "'", double21 == 1.2653824099406382E100d);
        org.junit.Assert.assertNotNull(wildcardClass22);
    }

    @Test
    public void test1177() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1177");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI((double) (short) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getBMICategory(999.9999999999998d, (double) (byte) 100);
        java.lang.String str12 = weightHelper0.getBMICategory((double) 10L, 0.7311616000000002d);
        double double15 = weightHelper0.calculateBMI(1.8019158683881702E12d, 909494.7017729285d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str18 = weightHelper0.getCategory((double) (-1), 1.3491723543310228E-36d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 2.8011163836097028E-15d + "'", double15 == 2.8011163836097028E-15d);
    }

    @Test
    public void test1178() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1178");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory((double) '4', (double) (short) 0);
        java.lang.String str9 = weightHelper0.getCategory((double) 100L, (double) 10);
        double double12 = weightHelper0.calculateBMI(0.7311616000000002d, 1.870566924805078E8d);
        double double15 = weightHelper0.calculateBMI((double) '#', 187.05669248050785d);
        java.lang.String str18 = weightHelper0.getCategory(8666.633905981493d, 2.052384862662374E-5d);
        double double21 = weightHelper0.calculateBMI(3.627125991980393d, 2.2405110922187E117d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 3.4990206201747266E12d + "'", double12 == 3.4990206201747266E12d);
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 1526.993408004146d + "'", double15 == 1526.993408004146d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 1.7030281055947753E120d + "'", double21 == 1.7030281055947753E120d);
    }

    @Test
    public void test1179() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1179");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory((double) '4', (double) (short) 0);
        double double9 = weightHelper0.calculateBMI((double) 1.0f, (double) '#');
        java.lang.String str12 = weightHelper0.getBMICategory((double) 100, (double) 100.0f);
        java.lang.String str15 = weightHelper0.getBMICategory(52.0d, 976.5625d);
        java.lang.String str18 = weightHelper0.getCategory(0.5200000000000001d, 0.7311616000000002d);
        java.lang.String str21 = weightHelper0.getCategory(9.999999999999994E7d, (double) '#');
        double double24 = weightHelper0.calculateBMI((double) ' ', 2.743090284920927E114d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 350000.0d + "'", double9 == 350000.0d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 2.6787991063680925E115d + "'", double24 == 2.6787991063680925E115d);
    }

    @Test
    public void test1180() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1180");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory((double) '4', (double) (short) 0);
        double double9 = weightHelper0.calculateBMI((double) 1.0f, (double) '#');
        java.lang.String str12 = weightHelper0.getBMICategory((double) 1, 8.163265306122451d);
        java.lang.String str15 = weightHelper0.getCategory(3.670016E19d, (double) 0);
        java.lang.String str18 = weightHelper0.getCategory(2222.701148399634d, 1.601459013197872E-57d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 350000.0d + "'", double9 == 350000.0d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
    }

    @Test
    public void test1181() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1181");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI((double) (short) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100L, 0.07311616000000003d);
        java.lang.String str12 = weightHelper0.getBMICategory(7.140250000000002E-11d, 7.311616000000001E-6d);
        java.lang.String str15 = weightHelper0.getCategory(4.160039073811791E-17d, 9999.999999999998d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
    }

    @Test
    public void test1182() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1182");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory((double) '4', (double) (short) 0);
        double double9 = weightHelper0.calculateBMI((double) 1.0f, (double) '#');
        java.lang.String str12 = weightHelper0.getBMICategory((double) 100, (double) 100.0f);
        java.lang.String str15 = weightHelper0.getBMICategory(52.0d, 976.5625d);
        double double18 = weightHelper0.calculateBMI(2.7040000000000006d, 1.0d);
        java.lang.String str21 = weightHelper0.getBMICategory(100.0d, 28070.194915356184d);
        java.lang.String str24 = weightHelper0.getCategory(1.5006249999999997E-9d, (double) (byte) 100);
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
    public void test1183() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1183");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(10.0d, (double) (byte) 100);
        double double15 = weightHelper0.calculateBMI(0.07311616000000003d, (double) (byte) 0);
        java.lang.String str18 = weightHelper0.getCategory(8163265.30612245d, (double) 100);
        // The following exception was thrown during execution in test generation
        try {
            double double21 = weightHelper0.calculateBMI(0.0d, 5.1784254523558475E26d);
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
    }

    @Test
    public void test1184() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1184");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        java.lang.String str9 = weightHelper0.getCategory((double) (byte) 1, (double) 0L);
        java.lang.String str12 = weightHelper0.getCategory((double) 1.0f, 1870566.9248050782d);
        java.lang.String str15 = weightHelper0.getCategory(3.4990206201747237E24d, 0.0d);
        java.lang.String str18 = weightHelper0.getBMICategory(1.0E-4d, (double) (short) 10);
        java.lang.String str21 = weightHelper0.getCategory(Double.POSITIVE_INFINITY, 1.242326622058476E-11d);
        java.lang.String str24 = weightHelper0.getCategory(2.770653062505704E9d, 1.778310617253202E110d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
    }

    @Test
    public void test1185() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1185");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 'a', (double) (byte) 1);
        double double18 = weightHelper0.calculateBMI(1.0E12d, (double) (byte) 0);
        java.lang.String str21 = weightHelper0.getCategory(0.003200000000000001d, 0.006000022680560083d);
        java.lang.String str24 = weightHelper0.getCategory(8.251674381089638E-216d, 2.3520680736323562E-26d);
        java.lang.String str27 = weightHelper0.getBMICategory(1.8019158683881702E12d, 3199.9999999999995d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 0.0d + "'", double18 == 0.0d);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Underweight" + "'", str27, "Underweight");
    }

    @Test
    public void test1186() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1186");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        java.lang.String str9 = weightHelper0.getCategory((double) 100, 0.0d);
        double double12 = weightHelper0.calculateBMI(100000.0d, (double) 100);
        java.lang.String str15 = weightHelper0.getBMICategory(3.4990206201747274E8d, (double) 100.0f);
        java.lang.String str18 = weightHelper0.getBMICategory(1.5006250000000007E-14d, 9.282967935385618E-15d);
        java.lang.Class<?> wildcardClass19 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.0E-4d + "'", double12 == 1.0E-4d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass19);
    }

    @Test
    public void test1187() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1187");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory(999.9999999999998d, (double) (short) 100);
        double double12 = weightHelper0.calculateBMI(369.82248520710056d, 0.0d);
        java.lang.String str15 = weightHelper0.getCategory((double) 10, 0.5200000000000001d);
        double double18 = weightHelper0.calculateBMI((double) (byte) 100, (double) (byte) 0);
        java.lang.String str21 = weightHelper0.getBMICategory(9.765625E-6d, 152699.34080041456d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str24 = weightHelper0.getCategory(0.0d, 3.6985009212546566E45d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 0.0d + "'", double12 == 0.0d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 0.0d + "'", double18 == 0.0d);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
    }

    @Test
    public void test1188() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1188");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        double double15 = weightHelper0.calculateBMI((double) '#', (double) (byte) 100);
        java.lang.String str18 = weightHelper0.getCategory((double) 1, (double) 100L);
        java.lang.String str21 = weightHelper0.getBMICategory((double) (byte) 10, (double) 10.0f);
        java.lang.String str24 = weightHelper0.getBMICategory(18705.66924805078d, 1.0E12d);
        java.lang.String str27 = weightHelper0.getCategory(1.5913157778326414E102d, 0.003200000000000001d);
        java.lang.String str30 = weightHelper0.getCategory(8163265.30612245d, 3.838396967903697E7d);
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
    public void test1189() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1189");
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
        java.lang.String str30 = weightHelper0.getCategory(9999.999999999998d, 3.627125991980393d);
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
    public void test1190() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1190");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        double double12 = weightHelper0.calculateBMI(100.0d, (double) 1L);
        double double15 = weightHelper0.calculateBMI(0.5200000000000001d, (double) (short) 10);
        java.lang.String str18 = weightHelper0.getBMICategory(0.7311616000000002d, 816.326530612245d);
        java.lang.String str21 = weightHelper0.getBMICategory(52.0d, 100000.0d);
        java.lang.String str24 = weightHelper0.getCategory((double) 1L, (double) (short) 1);
        double double27 = weightHelper0.calculateBMI(18705.66924805078d, 1.5269934080041466E-7d);
        java.lang.String str30 = weightHelper0.getBMICategory(9.999999999999994E13d, 5.620920319662434E-71d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.0d + "'", double12 == 1.0d);
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 369822.4852071004d + "'", double15 == 369822.4852071004d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertTrue("'" + double27 + "' != '" + 4.364059471955597E-12d + "'", double27 == 4.364059471955597E-12d);
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "Underweight" + "'", str30, "Underweight");
    }

    @Test
    public void test1191() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1191");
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
        java.lang.String str30 = weightHelper0.getCategory(0.0015278483419965225d, 2.3740091815923526E-5d);
        java.lang.String str33 = weightHelper0.getCategory(5.689630136226787E-40d, 5.1784254523558475E22d);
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
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "Obese" + "'", str33, "Obese");
    }

    @Test
    public void test1192() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1192");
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
        java.lang.String str30 = weightHelper0.getBMICategory(1.3026738800515895E-15d, 3698.2248520710045d);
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
    }

    @Test
    public void test1193() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1193");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory(320000.0d, (double) (short) 0);
        java.lang.String str12 = weightHelper0.getCategory((double) 1, (double) '4');
        java.lang.String str15 = weightHelper0.getBMICategory(350000.0d, (double) 0L);
        double double18 = weightHelper0.calculateBMI(0.07311616000000003d, 1.0000000000000003E-4d);
        double double21 = weightHelper0.calculateBMI(1.792881952134275E18d, (double) 0L);
        java.lang.String str24 = weightHelper0.getCategory(1.870566924805078E23d, 1.187271801776517E18d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 187.05669248050785d + "'", double18 == 187.05669248050785d);
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.0d + "'", double21 == 0.0d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Underweight" + "'", str24, "Underweight");
    }

    @Test
    public void test1194() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1194");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        double double9 = weightHelper0.calculateBMI(4.912015054012797E13d, 291038.30456733727d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 1.206231799628245E-18d + "'", double9 == 1.206231799628245E-18d);
    }

    @Test
    public void test1195() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1195");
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
        java.lang.String str30 = weightHelper0.getBMICategory(28070.194915356184d, (double) 0.0f);
        java.lang.Class<?> wildcardClass31 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 10.0d + "'", double21 == 10.0d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Underweight" + "'", str24, "Underweight");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Obese" + "'", str27, "Obese");
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "Underweight" + "'", str30, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass31);
    }

    @Test
    public void test1196() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1196");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI((double) (short) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory((double) 1L, 0.5200000000000001d);
        java.lang.String str12 = weightHelper0.getBMICategory((double) 10, (double) 1.0f);
        java.lang.String str15 = weightHelper0.getCategory(0.5200000000000001d, (double) 0.0f);
        double double18 = weightHelper0.calculateBMI(5.583831202533444E9d, 1.2153549126237056E177d);
        double double21 = weightHelper0.calculateBMI(0.0027722042974172643d, 2.2073469387755106E-7d);
        double double24 = weightHelper0.calculateBMI(4.758526579379141E109d, 731.1615999999997d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 3.8979705925618926E161d + "'", double18 == 3.8979705925618926E161d);
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 287.223608245714d + "'", double21 == 287.223608245714d);
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 3.2290024579909136E-213d + "'", double24 == 3.2290024579909136E-213d);
    }

    @Test
    public void test1197() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1197");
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
        double double33 = weightHelper0.calculateBMI(1870566.9248050782d, 4.801999999999999E-9d);
        java.lang.String str36 = weightHelper0.getBMICategory(3.4990206201747237E24d, 1.8019158683881702E12d);
        double double39 = weightHelper0.calculateBMI(1.187271801776517E18d, 731.1615999999997d);
        java.lang.String str42 = weightHelper0.getBMICategory(2.2405110922187E117d, 7.490071650708798E-91d);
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
        org.junit.Assert.assertTrue("'" + double33 + "' != '" + 1.3723840243502785E-17d + "'", double33 == 1.3723840243502785E-17d);
        org.junit.Assert.assertEquals("'" + str36 + "' != '" + "Underweight" + "'", str36, "Underweight");
        org.junit.Assert.assertTrue("'" + double39 + "' != '" + 5.18696202051936E-30d + "'", double39 == 5.18696202051936E-30d);
        org.junit.Assert.assertEquals("'" + str42 + "' != '" + "Underweight" + "'", str42, "Underweight");
    }

    @Test
    public void test1198() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1198");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        java.lang.String str6 = weightHelper0.getCategory((double) '4', (double) (short) 0);
        java.lang.String str9 = weightHelper0.getBMICategory(9.765625E-6d, 7.918367346938779d);
        java.lang.String str12 = weightHelper0.getCategory(2.868457631968686E-84d, 4.6268916302088387E-113d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
    }

    @Test
    public void test1199() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1199");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI((double) (short) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100L, 0.07311616000000003d);
        java.lang.String str12 = weightHelper0.getBMICategory((double) 1, (double) 100.0f);
        java.lang.String str15 = weightHelper0.getCategory(8.163265306122451d, (double) 10L);
        double double18 = weightHelper0.calculateBMI((double) '#', 18705.66924805078d);
        java.lang.String str21 = weightHelper0.getCategory(7.066624487560918E99d, 4.2656728951799765E-46d);
        double double24 = weightHelper0.calculateBMI(362.71259919803975d, 2.249355943996306E42d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 152699.34080041456d + "'", double18 == 152699.34080041456d);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 1.7097511391112736E41d + "'", double24 == 1.7097511391112736E41d);
    }

    @Test
    public void test1200() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1200");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        java.lang.String str6 = weightHelper0.getCategory((double) '#', (double) 1L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 10.0f, (double) 10.0f);
        double double12 = weightHelper0.calculateBMI(18705.66924805078d, (double) 'a');
        java.lang.String str15 = weightHelper0.getBMICategory((double) 'a', 0.0d);
        java.lang.String str18 = weightHelper0.getCategory(3.4734145481057967E164d, 0.0d);
        java.lang.String str21 = weightHelper0.getCategory(2.2196885480120773E-78d, 6.868344582818765E-63d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 0.0027722042974172643d + "'", double12 == 0.0027722042974172643d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
    }

    @Test
    public void test1201() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1201");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory(100.0d, 369.82248520710056d);
        java.lang.String str6 = weightHelper0.getCategory(1870566.9248050777d, 5.583831202533444E9d);
        java.lang.String str9 = weightHelper0.getCategory(5.603538109544024E-49d, 5.583831202533444E9d);
        double double12 = weightHelper0.calculateBMI(6.671354100293804E-41d, 5.09426524416116E183d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.1445995437623973E268d + "'", double12 == 1.1445995437623973E268d);
    }

    @Test
    public void test1202() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1202");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        java.lang.String str9 = weightHelper0.getCategory((double) (byte) 1, (double) 0L);
        java.lang.String str12 = weightHelper0.getCategory((double) 100, (double) 10);
        java.lang.String str15 = weightHelper0.getBMICategory((double) '#', (double) (short) 10);
        java.lang.String str18 = weightHelper0.getCategory(9309.47576718555d, 999.9999999999998d);
        java.lang.Class<?> wildcardClass19 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass19);
    }

    @Test
    public void test1203() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1203");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        double double12 = weightHelper0.calculateBMI(100.0d, (double) 1L);
        java.lang.String str15 = weightHelper0.getBMICategory(8.163265306122451d, (double) (short) 1);
        java.lang.String str18 = weightHelper0.getCategory(9999.999999999998d, 100000.0d);
        double double21 = weightHelper0.calculateBMI((double) 100L, 0.07311616000000003d);
        java.lang.String str24 = weightHelper0.getBMICategory(3.337860107421876E25d, 3.048235080265338E80d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.0d + "'", double12 == 1.0d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.07311616000000003d + "'", double21 == 0.07311616000000003d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
    }

    @Test
    public void test1204() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1204");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        java.lang.String str6 = weightHelper0.getBMICategory(0.1048576d, 0.0d);
        java.lang.String str9 = weightHelper0.getCategory(1.0379025401211599E7d, 1.2066295650465105E34d);
        java.lang.String str12 = weightHelper0.getBMICategory(1.2066295650465105E34d, 1.870566924805078E23d);
        java.lang.Class<?> wildcardClass13 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test1205() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1205");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory(999.9999999999998d, (double) (short) 100);
        double double12 = weightHelper0.calculateBMI(369.82248520710056d, 0.0d);
        java.lang.String str15 = weightHelper0.getCategory((double) 10, 0.5200000000000001d);
        double double18 = weightHelper0.calculateBMI((double) (byte) 100, (double) (byte) 0);
        java.lang.String str21 = weightHelper0.getBMICategory(9.765625E-6d, 152699.34080041456d);
        java.lang.String str24 = weightHelper0.getBMICategory(1.8705669248050792E15d, 1.1377271526897437E48d);
        java.lang.String str27 = weightHelper0.getBMICategory(2.1192420439195367E-29d, 4.912015054012797E13d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 0.0d + "'", double12 == 0.0d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 0.0d + "'", double18 == 0.0d);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Obese" + "'", str27, "Obese");
    }

    @Test
    public void test1206() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1206");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI((double) (short) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(4.288700076094618E-7d, 10.0d);
        java.lang.String str12 = weightHelper0.getCategory(8944348.420652792d, 7.944811378381919E-18d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
    }

    @Test
    public void test1207() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1207");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        double double9 = weightHelper0.calculateBMI(1.0000000000000003E-4d, 1.8029247261338664E-20d);
        double double12 = weightHelper0.calculateBMI(1.3491723543310228E-36d, 3.9087700648625036E-6d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 1.802924726133865E-8d + "'", double9 == 1.802924726133865E-8d);
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 2.1473619654141693E70d + "'", double12 == 2.1473619654141693E70d);
    }

    @Test
    public void test1208() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1208");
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
        java.lang.String str33 = weightHelper0.getBMICategory(0.005345972853145605d, 8944348.420652792d);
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
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "Obese" + "'", str33, "Obese");
    }

    @Test
    public void test1209() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1209");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory(320000.0d, (double) '4');
        double double15 = weightHelper0.calculateBMI(7.22553206322641E-65d, 1.7582168426731293E-44d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 3.367695145747494E88d + "'", double15 == 3.367695145747494E88d);
    }

    @Test
    public void test1210() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1210");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        double double12 = weightHelper0.calculateBMI(100.0d, (double) 1L);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 'a', 0.0d);
        java.lang.String str18 = weightHelper0.getCategory(3.4990206201747237E24d, 0.003200000000000001d);
        java.lang.String str21 = weightHelper0.getCategory(1.0E12d, 0.3200000000000002d);
        java.lang.String str24 = weightHelper0.getBMICategory(999.9999999999998d, (double) 100.0f);
        double double27 = weightHelper0.calculateBMI(369822.4852071004d, 1.1324278970283861E-14d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.0d + "'", double12 == 1.0d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Underweight" + "'", str24, "Underweight");
        org.junit.Assert.assertTrue("'" + double27 + "' != '" + 8.2798779307591085E-22d + "'", double27 == 8.2798779307591085E-22d);
    }

    @Test
    public void test1211() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1211");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI((double) (short) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) (byte) 100, (double) (short) 10);
        java.lang.String str12 = weightHelper0.getCategory(369.82248520710056d, (double) 10L);
        java.lang.String str15 = weightHelper0.getCategory(7.918367346938779d, 1500.624999999999d);
        java.lang.Class<?> wildcardClass16 = weightHelper0.getClass();
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass16);
    }

    @Test
    public void test1212() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1212");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        java.lang.String str6 = weightHelper0.getCategory((double) '#', (double) 1L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 10.0f, (double) 10.0f);
        double double12 = weightHelper0.calculateBMI(0.7311616000000002d, (double) 100);
        java.lang.String str15 = weightHelper0.getBMICategory((double) '#', 1.5006249999999997E-9d);
        java.lang.String str18 = weightHelper0.getCategory((double) 100, 1870566.9248050782d);
        java.lang.String str21 = weightHelper0.getBMICategory(27040.000000000004d, 10.0d);
        java.lang.Class<?> wildcardClass22 = weightHelper0.getClass();
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1870566.9248050782d + "'", double12 == 1870566.9248050782d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass22);
    }

    @Test
    public void test1213() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1213");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        double double12 = weightHelper0.calculateBMI(100.0d, (double) 1L);
        java.lang.String str15 = weightHelper0.getBMICategory(8.163265306122451d, (double) (short) 1);
        java.lang.String str18 = weightHelper0.getCategory(9999.999999999998d, 100000.0d);
        java.lang.String str21 = weightHelper0.getCategory(2.8377071035381596E10d, 3.9305184951333856E14d);
        java.lang.String str24 = weightHelper0.getBMICategory(2.102521720797513E40d, 953674.3164062491d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.0d + "'", double12 == 1.0d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Underweight" + "'", str24, "Underweight");
    }

    @Test
    public void test1214() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1214");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        double double12 = weightHelper0.calculateBMI(100.0d, (double) 1L);
        double double15 = weightHelper0.calculateBMI(0.5200000000000001d, (double) (short) 10);
        java.lang.String str18 = weightHelper0.getBMICategory(0.7311616000000002d, 816.326530612245d);
        java.lang.String str21 = weightHelper0.getBMICategory(52.0d, 100000.0d);
        java.lang.String str24 = weightHelper0.getCategory((double) 1L, (double) (short) 1);
        double double27 = weightHelper0.calculateBMI(18705.66924805078d, 1.5269934080041466E-7d);
        java.lang.String str30 = weightHelper0.getBMICategory(1.5044610511551138E-37d, 4.8960774286086514E-208d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.0d + "'", double12 == 1.0d);
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 369822.4852071004d + "'", double15 == 369822.4852071004d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertTrue("'" + double27 + "' != '" + 4.364059471955597E-12d + "'", double27 == 4.364059471955597E-12d);
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "Underweight" + "'", str30, "Underweight");
    }

    @Test
    public void test1215() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1215");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getBMICategory(8.163265306122451d, 999.9999999999998d);
        double double15 = weightHelper0.calculateBMI(27040.000000000004d, (double) 0);
        java.lang.String str18 = weightHelper0.getBMICategory(2.558349515079947E-23d, 1.0380989243844746E15d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.0d + "'", double15 == 0.0d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
    }

    @Test
    public void test1216() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1216");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 1.0f, 3.6982248520710055d);
        java.lang.String str9 = weightHelper0.getCategory(3.4990206201747266E12d, 5.1784254523558475E22d);
        java.lang.String str12 = weightHelper0.getCategory(0.1048576d, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory(2.8710869308051816E174d, 0.010034344990583905d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 36982.248520710054d + "'", double6 == 36982.248520710054d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
    }

    @Test
    public void test1217() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1217");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory((double) '4', (double) (short) 0);
        java.lang.String str9 = weightHelper0.getCategory((double) 100L, (double) 10);
        java.lang.String str12 = weightHelper0.getBMICategory(1.5006250000000012E-15d, 1.0d);
        double double15 = weightHelper0.calculateBMI(1.1017236471597017E-136d, 3.4990206201747237E24d);
        double double18 = weightHelper0.calculateBMI(27040.000000000004d, 2.770653062505704E9d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 2.8827113601734603E300d + "'", double15 == 2.8827113601734603E300d);
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 37893.85359550752d + "'", double18 == 37893.85359550752d);
    }

    @Test
    public void test1218() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1218");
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
        double double33 = weightHelper0.calculateBMI(7.671816449074085E69d, 5.045168706415107E148d);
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
        org.junit.Assert.assertTrue("'" + double33 + "' != '" + 8.571943227121165E12d + "'", double33 == 8.571943227121165E12d);
    }

    @Test
    public void test1219() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1219");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        double double9 = weightHelper0.calculateBMI((double) '4', 0.7311616000000002d);
        java.lang.String str12 = weightHelper0.getBMICategory(1.0E12d, 1.0E-4d);
        double double15 = weightHelper0.calculateBMI(3.4990206201747274E8d, 2.2073469387755106E-7d);
        java.lang.String str18 = weightHelper0.getBMICategory(1.0380989243844746E15d, 36982.248520710054d);
        java.lang.String str21 = weightHelper0.getBMICategory((double) 10.0f, 7.918367346938779d);
        double double24 = weightHelper0.calculateBMI(3.9221947319697356E-26d, 5.038746955216611E-151d);
        java.lang.Class<?> wildcardClass25 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 2.7040000000000006d + "'", double9 == 2.7040000000000006d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 1.8029247261338664E-20d + "'", double15 == 1.8029247261338664E-20d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 3.2753992455819896E-96d + "'", double24 == 3.2753992455819896E-96d);
        org.junit.Assert.assertNotNull(wildcardClass25);
    }

    @Test
    public void test1220() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1220");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI((double) (short) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) (byte) 100, (double) (short) 10);
        java.lang.String str12 = weightHelper0.getCategory(369.82248520710056d, (double) 10L);
        double double15 = weightHelper0.calculateBMI(976.5625d, (double) (byte) 10);
        java.lang.String str18 = weightHelper0.getBMICategory(2.944683879801998E11d, 1.3048213212910569E-37d);
        java.lang.String str21 = weightHelper0.getCategory(791.8367346938777d, 0.005058012964672932d);
        double double24 = weightHelper0.calculateBMI(4.7139706849105386E-76d, 1.117104038291527E-44d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.1048576d + "'", double15 == 0.1048576d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 5.0271271159007254E110d + "'", double24 == 5.0271271159007254E110d);
    }

    @Test
    public void test1221() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1221");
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
        double double30 = weightHelper0.calculateBMI(8.163265306122455E-16d, 4.801999999999999E-9d);
        java.lang.Class<?> wildcardClass31 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.7311616000000002d + "'", double21 == 0.7311616000000002d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertTrue("'" + double27 + "' != '" + 8.163265306122447E8d + "'", double27 == 8.163265306122447E8d);
        org.junit.Assert.assertTrue("'" + double30 + "' != '" + 7.206001249999986E25d + "'", double30 == 7.206001249999986E25d);
        org.junit.Assert.assertNotNull(wildcardClass31);
    }

    @Test
    public void test1222() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1222");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI((double) (short) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) (byte) 100, (double) (short) 10);
        java.lang.String str12 = weightHelper0.getCategory(369.82248520710056d, (double) 10L);
        double double15 = weightHelper0.calculateBMI(976.5625d, (double) (byte) 10);
        java.lang.String str18 = weightHelper0.getBMICategory(2.944683879801998E11d, 1.3048213212910569E-37d);
        java.lang.String str21 = weightHelper0.getBMICategory(2.7683721890332596E24d, 8.16326530612245E-8d);
        java.lang.String str24 = weightHelper0.getBMICategory(5.345972853145602E-7d, 27040.000000000004d);
        java.lang.String str27 = weightHelper0.getCategory(291038.30456733727d, (double) 10L);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.1048576d + "'", double15 == 0.1048576d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Underweight" + "'", str27, "Underweight");
    }

    @Test
    public void test1223() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1223");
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
        java.lang.String str33 = weightHelper0.getBMICategory(2.0896178655943136E-43d, 4.288700076094618E-7d);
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
    }

    @Test
    public void test1224() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1224");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        java.lang.String str9 = weightHelper0.getCategory((double) (byte) 1, (double) 0L);
        java.lang.String str12 = weightHelper0.getBMICategory(1870566.9248050784d, (double) 0.0f);
        java.lang.String str15 = weightHelper0.getCategory((double) 1, 369822.4852071004d);
        java.lang.String str18 = weightHelper0.getBMICategory(4.160039073811791E-17d, 8.16326530612245E-8d);
        java.lang.String str21 = weightHelper0.getBMICategory(1.601459013197872E-57d, 1.0411971929687832E-68d);
        double double24 = weightHelper0.calculateBMI(1.1015238847893782E-12d, (double) '4');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 4.28563822001047E29d + "'", double24 == 4.28563822001047E29d);
    }

    @Test
    public void test1225() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1225");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory((double) '4', (double) (short) 0);
        double double9 = weightHelper0.calculateBMI((double) 1.0f, (double) '#');
        double double12 = weightHelper0.calculateBMI((double) '#', 0.9700000000000003d);
        double double15 = weightHelper0.calculateBMI(8163265.30612245d, (double) ' ');
        double double18 = weightHelper0.calculateBMI(1.0000000000000003E-4d, 3.4990206201747266E12d);
        java.lang.String str21 = weightHelper0.getCategory(909494.7017729285d, 3.670016E19d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 350000.0d + "'", double9 == 350000.0d);
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 7.918367346938779d + "'", double12 == 7.918367346938779d);
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 4.801999999999999E-9d + "'", double15 == 4.801999999999999E-9d);
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 3.4990206201747237E24d + "'", double18 == 3.4990206201747237E24d);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
    }

    @Test
    public void test1226() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1226");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getCategory((double) ' ', (double) 100);
        java.lang.String str18 = weightHelper0.getCategory(1.5006249999999997E-9d, 999.9999999999998d);
        java.lang.String str21 = weightHelper0.getCategory(173827.4543881453d, 10628.122010840676d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
    }

    @Test
    public void test1227() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1227");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        java.lang.String str6 = weightHelper0.getCategory((double) '#', (double) 1L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 10.0f, (double) 10.0f);
        double double12 = weightHelper0.calculateBMI(8163265.30612245d, (double) 10.0f);
        java.lang.String str15 = weightHelper0.getBMICategory(0.7311616000000002d, 3.6982248520710055d);
        java.lang.String str18 = weightHelper0.getBMICategory((double) 100.0f, (double) '#');
        double double21 = weightHelper0.calculateBMI(4.7735771766009655E39d, 0.005058012964672932d);
        java.lang.String str24 = weightHelper0.getCategory(1.3491723543310228E-36d, 1.9418335126293247E21d);
        double double27 = weightHelper0.calculateBMI(2.6093178123163424E154d, 3.627125991980393d);
        double double30 = weightHelper0.calculateBMI(2.558349515079947E-23d, 3.49902062017473d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.5006249999999997E-9d + "'", double12 == 1.5006249999999997E-9d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 2.2196885480120773E-78d + "'", double21 == 2.2196885480120773E-78d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertTrue("'" + double27 + "' != '" + 5.327318760393474E-305d + "'", double27 == 5.327318760393474E-305d);
        org.junit.Assert.assertTrue("'" + double30 + "' != '" + 5.345972853145604E49d + "'", double30 == 5.345972853145604E49d);
    }

    @Test
    public void test1228() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1228");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory((double) '4', (double) (short) 0);
        double double9 = weightHelper0.calculateBMI((double) 1.0f, (double) '#');
        double double12 = weightHelper0.calculateBMI((double) '#', 0.9700000000000003d);
        double double15 = weightHelper0.calculateBMI(369.82248520710056d, 8.163265306122451d);
        double double18 = weightHelper0.calculateBMI((double) 10L, 8.163265306122455E-16d);
        java.lang.String str21 = weightHelper0.getCategory((double) 100L, 1.0380989243844746E15d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 350000.0d + "'", double9 == 350000.0d);
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 7.918367346938779d + "'", double12 == 7.918367346938779d);
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.5968666122448982d + "'", double15 == 0.5968666122448982d);
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 8.163265306122454E-14d + "'", double18 == 8.163265306122454E-14d);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
    }

    @Test
    public void test1229() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1229");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getBMICategory(320000.0d, (double) 10.0f);
        double double12 = weightHelper0.calculateBMI(9309.47576718555d, (double) '4');
        double double15 = weightHelper0.calculateBMI(1.5237821702778677E-40d, 1.2243145300407937E25d);
        java.lang.String str18 = weightHelper0.getCategory(976.5625d, 0.0d);
        java.lang.Class<?> wildcardClass19 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 0.006000022680560083d + "'", double12 == 0.006000022680560083d);
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 5.272871995220629E108d + "'", double15 == 5.272871995220629E108d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass19);
    }

    @Test
    public void test1230() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1230");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory(7.311616000000001E-6d, 3.4734145481057965E168d);
        java.lang.String str15 = weightHelper0.getCategory(4.66169646152438E32d, 4.877311543679556E167d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
    }

    @Test
    public void test1231() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1231");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 100L, (double) 0);
        java.lang.String str18 = weightHelper0.getCategory((double) (byte) 100, 0.0d);
        double double21 = weightHelper0.calculateBMI(0.10000000000000003d, 9309.47576718555d);
        java.lang.String str24 = weightHelper0.getBMICategory(1.9418335126293247E21d, 3.6982248520710025E14d);
        double double27 = weightHelper0.calculateBMI(5.540693623171629E-11d, 8.167835760036927E-22d);
        java.lang.String str30 = weightHelper0.getBMICategory(3.019700547273001E-48d, 55485.98803698586d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 9.309475767185547E9d + "'", double21 == 9.309475767185547E9d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Underweight" + "'", str24, "Underweight");
        org.junit.Assert.assertTrue("'" + double27 + "' != '" + 2660.594714277693d + "'", double27 == 2660.594714277693d);
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "Obese" + "'", str30, "Obese");
    }

    @Test
    public void test1232() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1232");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI((double) (short) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100L, 0.07311616000000003d);
        double double12 = weightHelper0.calculateBMI(0.0027722042974172643d, (double) 1);
        java.lang.String str15 = weightHelper0.getCategory(1.5006250000000007E-14d, 9309.47576718555d);
        double double18 = weightHelper0.calculateBMI(2.052384862662374E-5d, 7.490071650708798E-91d);
        java.lang.String str21 = weightHelper0.getBMICategory(1.1304130531239735E47d, 3.473414548105796E166d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.3012164204918623E9d + "'", double12 == 1.3012164204918623E9d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 1.778149886956718E-77d + "'", double18 == 1.778149886956718E-77d);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
    }

    @Test
    public void test1233() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1233");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getBMICategory(369822.4852071004d, 1.0741743412930342d);
        double double12 = weightHelper0.calculateBMI(2.264290939457275d, 7.467466806407135E-73d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.4564944810150303E-69d + "'", double12 == 1.4564944810150303E-69d);
    }

    @Test
    public void test1234() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1234");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getCategory((double) 1, (double) '4');
        java.lang.String str12 = weightHelper0.getCategory((double) (byte) 100, 0.07311616000000003d);
        java.lang.String str15 = weightHelper0.getBMICategory(1.0d, (double) 'a');
        java.lang.String str18 = weightHelper0.getCategory(3.4990206201747274E8d, 1870566.9248050777d);
        double double21 = weightHelper0.calculateBMI((double) '4', 9.999999999999992E13d);
        java.lang.String str24 = weightHelper0.getBMICategory(5.345972853145602E-7d, 0.007213214636551766d);
        java.lang.String str27 = weightHelper0.getBMICategory(1.5538251515789195E34d, 2.3384545449153162E-7d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 3.6982248520710025E14d + "'", double21 == 3.6982248520710025E14d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Underweight" + "'", str27, "Underweight");
    }

    @Test
    public void test1235() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1235");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(10.0d, (double) (byte) 100);
        double double15 = weightHelper0.calculateBMI(0.07311616000000003d, (double) (byte) 0);
        java.lang.String str18 = weightHelper0.getCategory(8163265.30612245d, (double) 100);
        java.lang.String str21 = weightHelper0.getCategory((double) 10.0f, 1.0000000000000003E-4d);
        java.lang.String str24 = weightHelper0.getBMICategory((double) 1, 369.82248520710056d);
        java.lang.String str27 = weightHelper0.getCategory((double) 10, 3.1564317474469215E253d);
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
    public void test1236() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1236");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory((double) '4', (double) (short) 0);
        double double9 = weightHelper0.calculateBMI((double) 1.0f, (double) '#');
        java.lang.String str12 = weightHelper0.getBMICategory((double) 100, (double) 100.0f);
        java.lang.String str15 = weightHelper0.getBMICategory(0.7311616000000002d, (double) (byte) 0);
        double double18 = weightHelper0.calculateBMI(0.005345972853145605d, 841.5737428992218d);
        java.lang.String str21 = weightHelper0.getBMICategory(2.7683721890332596E24d, (double) (short) 0);
        double double24 = weightHelper0.calculateBMI(1.3048213212910569E-37d, 2.3740091815923527E7d);
        java.lang.Class<?> wildcardClass25 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 350000.0d + "'", double9 == 350000.0d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 2.944683879801998E11d + "'", double18 == 2.944683879801998E11d);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 1.3943773032839636E85d + "'", double24 == 1.3943773032839636E85d);
        org.junit.Assert.assertNotNull(wildcardClass25);
    }

    @Test
    public void test1237() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1237");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(10.0d, (double) (byte) 100);
        double double15 = weightHelper0.calculateBMI(0.07311616000000003d, (double) (byte) 0);
        double double18 = weightHelper0.calculateBMI((double) (byte) 1, 816.326530612245d);
        double double21 = weightHelper0.calculateBMI(9999.999999999998d, (double) ' ');
        java.lang.String str24 = weightHelper0.getCategory(1.0E-4d, 3.4990206201747237E24d);
        double double27 = weightHelper0.calculateBMI(5.689630136226775E-10d, 1.8705669248050792E15d);
        java.lang.Class<?> wildcardClass28 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.0d + "'", double15 == 0.0d);
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 8163265.30612245d + "'", double18 == 8163265.30612245d);
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.003200000000000001d + "'", double21 == 0.003200000000000001d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertTrue("'" + double27 + "' != '" + 5.778367781401578E37d + "'", double27 == 5.778367781401578E37d);
        org.junit.Assert.assertNotNull(wildcardClass28);
    }

    @Test
    public void test1238() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1238");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI(1870566.9248050784d, 1.0d);
        double double9 = weightHelper0.calculateBMI((double) '#', 220734.6938775509d);
        double double12 = weightHelper0.calculateBMI(152699.34080041456d, 2.7683721890332596E24d);
        java.lang.String str15 = weightHelper0.getBMICategory(2.7683721890332596E24d, 1.3607209853708393E103d);
        double double18 = weightHelper0.calculateBMI(5.327318760393474E-305d, 4.758526579379141E109d);
        java.lang.Class<?> wildcardClass19 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 2.857942574656973E-9d + "'", double6 == 2.857942574656973E-9d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 1801915.8683881708d + "'", double9 == 1801915.8683881708d);
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.187271801776517E18d + "'", double12 == 1.187271801776517E18d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + Double.POSITIVE_INFINITY + "'", double18 == Double.POSITIVE_INFINITY);
        org.junit.Assert.assertNotNull(wildcardClass19);
    }

    @Test
    public void test1239() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1239");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(320000.0d, (double) (byte) 1);
        java.lang.String str15 = weightHelper0.getCategory(3.4990206201747274E8d, (double) 100);
        java.lang.String str18 = weightHelper0.getCategory(0.0027722042974172643d, 0.6343571179135915d);
        double double21 = weightHelper0.calculateBMI(816.326530612245d, 1.0000000000000003E-4d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 1.5006249999999997E-6d + "'", double21 == 1.5006249999999997E-6d);
    }

    @Test
    public void test1240() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1240");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI((double) (short) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100L, 0.07311616000000003d);
        double double12 = weightHelper0.calculateBMI((double) 10, 7.918367346938779d);
        java.lang.String str15 = weightHelper0.getCategory(1.0E-4d, 1.670284497292224E60d);
        java.lang.Class<?> wildcardClass16 = weightHelper0.getClass();
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 791.8367346938777d + "'", double12 == 791.8367346938777d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass16);
    }

    @Test
    public void test1241() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1241");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory((double) '4', (double) (short) 0);
        java.lang.String str9 = weightHelper0.getCategory((double) 100L, (double) 10);
        java.lang.String str12 = weightHelper0.getCategory((double) 10L, 0.0d);
        java.lang.String str15 = weightHelper0.getCategory((double) (short) 1, (double) (byte) 0);
        double double18 = weightHelper0.calculateBMI(9.765625E-6d, 350000.0d);
        double double21 = weightHelper0.calculateBMI(36982.248520710054d, 9.765625E-6d);
        double double24 = weightHelper0.calculateBMI(1.870566924805078E8d, 2.2073469387755106E-7d);
        java.lang.String str27 = weightHelper0.getCategory(9999.999999999998d, 1.792881952134275E18d);
        java.lang.String str30 = weightHelper0.getBMICategory(3.1537766753615086E-18d, 2.249355943996306E42d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 3.670016E19d + "'", double18 == 3.670016E19d);
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 7.140250000000002E-11d + "'", double21 == 7.140250000000002E-11d);
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 6.308470793365274E-20d + "'", double24 == 6.308470793365274E-20d);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Obese" + "'", str27, "Obese");
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "Obese" + "'", str30, "Obese");
    }

    @Test
    public void test1242() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1242");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI((double) (short) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) (byte) 100, (double) (short) 10);
        java.lang.String str12 = weightHelper0.getCategory(369.82248520710056d, (double) 10L);
        java.lang.String str15 = weightHelper0.getCategory(2.5583495150799443E23d, 152699.34080041456d);
        java.lang.String str18 = weightHelper0.getBMICategory(1.778310617253202E110d, 2.2301240395692026E-5d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
    }

    @Test
    public void test1243() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1243");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 1, (double) 10);
        java.lang.String str15 = weightHelper0.getCategory(1.0E-4d, (double) 10.0f);
        java.lang.String str18 = weightHelper0.getCategory(1.9418335126293247E21d, 9.765625E-6d);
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
    public void test1244() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1244");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        java.lang.String str6 = weightHelper0.getCategory((double) '4', (double) (short) 0);
        double double9 = weightHelper0.calculateBMI((double) '4', 1.0d);
        double double12 = weightHelper0.calculateBMI(2.857942574656973E-9d, (double) 1);
        double double15 = weightHelper0.calculateBMI(5.754638688565151E27d, (double) (byte) 100);
        java.lang.String str18 = weightHelper0.getBMICategory(1.0546931338535656E-26d, 1.8019158683881721E-6d);
        java.lang.String str21 = weightHelper0.getBMICategory(3.2515588680152725E47d, 5.1784254523558475E22d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 3.6982248520710055d + "'", double9 == 3.6982248520710055d);
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.2243145300407938E21d + "'", double12 == 1.2243145300407938E21d);
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 3.0197005472730016E-50d + "'", double15 == 3.0197005472730016E-50d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
    }

    @Test
    public void test1245() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1245");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI((double) (short) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100L, 0.07311616000000003d);
        java.lang.String str12 = weightHelper0.getBMICategory((double) 1, (double) 100.0f);
        java.lang.String str15 = weightHelper0.getCategory(369.82248520710056d, 1.0000000000000003E-4d);
        java.lang.String str18 = weightHelper0.getBMICategory(187.05669248050785d, (double) 100.0f);
        double double21 = weightHelper0.calculateBMI(1.187271801776517E18d, 1.855838939961853E176d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Overweight" + "'", str18, "Overweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 1.3165579398293132E144d + "'", double21 == 1.3165579398293132E144d);
    }

    @Test
    public void test1246() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1246");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        double double9 = weightHelper0.calculateBMI((double) '4', (double) 100);
        java.lang.String str12 = weightHelper0.getBMICategory(100000.0d, (double) 0L);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 1, (double) 10);
        double double18 = weightHelper0.calculateBMI(1.0E12d, 3.6982248520710025E14d);
        java.lang.String str21 = weightHelper0.getCategory(1.3026738800515895E-15d, 0.7311616000000002d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 369.82248520710056d + "'", double9 == 369.82248520710056d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 3.6982248520710025E-6d + "'", double18 == 3.6982248520710025E-6d);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
    }

    @Test
    public void test1247() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1247");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        java.lang.String str6 = weightHelper0.getBMICategory((double) 10L, (double) 100.0f);
        double double9 = weightHelper0.calculateBMI(976.5625d, 2.2301240395692026E-5d);
        java.lang.Class<?> wildcardClass10 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Obese" + "'", str6, "Obese");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 2.3384545449153162E-7d + "'", double9 == 2.3384545449153162E-7d);
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test1248() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1248");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        double double12 = weightHelper0.calculateBMI(100.0d, (double) 1L);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 'a', 0.0d);
        java.lang.String str18 = weightHelper0.getCategory(3.4990206201747237E24d, 0.003200000000000001d);
        double double21 = weightHelper0.calculateBMI((double) 100L, 2.2073469387755106E-7d);
        java.lang.String str24 = weightHelper0.getCategory(3.1999999999999993E7d, 1.9418335126293247E21d);
        java.lang.String str27 = weightHelper0.getBMICategory(6.308470793365274E-20d, 953674.3164062491d);
        double double30 = weightHelper0.calculateBMI(2.2894429358597828E-74d, 1367.686705647561d);
        java.lang.String str33 = weightHelper0.getCategory(3.473414548105796E166d, 1.823791965755949E159d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.0d + "'", double12 == 1.0d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 2.2073469387755106E-7d + "'", double21 == 2.2073469387755106E-7d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Obese" + "'", str27, "Obese");
        org.junit.Assert.assertTrue("'" + double30 + "' != '" + 2.6093178123163424E154d + "'", double30 == 2.6093178123163424E154d);
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "Underweight" + "'", str33, "Underweight");
    }

    @Test
    public void test1249() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1249");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI((double) (short) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory((double) 1L, 0.5200000000000001d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100, (double) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str15 = weightHelper0.getCategory(0.0d, 36982.24852071004d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
    }

    @Test
    public void test1250() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1250");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getCategory((double) 1, (double) '4');
        java.lang.String str12 = weightHelper0.getCategory((double) 1, (double) 100);
        java.lang.String str15 = weightHelper0.getBMICategory(100.0d, 0.0d);
        double double18 = weightHelper0.calculateBMI(2.7040000000000006d, 2.857942574656973E-9d);
        java.lang.String str21 = weightHelper0.getCategory(0.13864479285553924d, 7.750441846009895E183d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 3.9087700648625036E-6d + "'", double18 == 3.9087700648625036E-6d);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
    }

    @Test
    public void test1251() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1251");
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
        double double30 = weightHelper0.calculateBMI(4.141862773394946E-61d, 2.8377071035381596E10d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 816.326530612245d + "'", double15 == 816.326530612245d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Underweight" + "'", str27, "Underweight");
        org.junit.Assert.assertTrue("'" + double30 + "' != '" + 1.6541548228932165E135d + "'", double30 == 1.6541548228932165E135d);
    }

    @Test
    public void test1252() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1252");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(10.0d, (double) (byte) 100);
        java.lang.String str15 = weightHelper0.getBMICategory(1.8029247261338664E-20d, 1.1130592235183502E42d);
        java.lang.String str18 = weightHelper0.getCategory(5.778367781401578E37d, 0.0d);
        java.lang.String str21 = weightHelper0.getBMICategory(3199.9999999999995d, 2.3740091815923527E7d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str24 = weightHelper0.getBMICategory((double) 0.0f, 2.3740091815923526E-5d);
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
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
    }

    @Test
    public void test1253() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1253");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        java.lang.String str9 = weightHelper0.getCategory((double) (byte) 1, (double) 0L);
        java.lang.String str12 = weightHelper0.getBMICategory(1870566.9248050784d, (double) 0.0f);
        java.lang.String str15 = weightHelper0.getBMICategory((double) (short) 1, (double) '#');
        java.lang.String str18 = weightHelper0.getBMICategory(3.670016E19d, 9.999999999999994E7d);
        double double21 = weightHelper0.calculateBMI(9.527164509652061E72d, 999999.9999999997d);
        java.lang.Class<?> wildcardClass22 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 1.1017236471597017E-136d + "'", double21 == 1.1017236471597017E-136d);
        org.junit.Assert.assertNotNull(wildcardClass22);
    }

    @Test
    public void test1254() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1254");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        java.lang.String str6 = weightHelper0.getBMICategory((double) 10L, (double) 100.0f);
        java.lang.String str9 = weightHelper0.getCategory((double) (short) 10, (double) 0);
        java.lang.String str12 = weightHelper0.getBMICategory(3.4990206201747237E24d, 1870566.9248050782d);
        java.lang.String str15 = weightHelper0.getBMICategory(1.5913157778326414E102d, 3.668989045820334E32d);
        java.lang.String str18 = weightHelper0.getBMICategory(3.2753992455819896E-96d, 3.6308293324678805E162d);
        java.lang.String str21 = weightHelper0.getCategory(5.1784254523558475E26d, 1.0721980881908124E177d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Obese" + "'", str6, "Obese");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
    }

    @Test
    public void test1255() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1255");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI((double) (short) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getBMICategory(999.9999999999998d, (double) (byte) 100);
        java.lang.String str12 = weightHelper0.getBMICategory((double) 10L, 0.7311616000000002d);
        double double15 = weightHelper0.calculateBMI(1.8019158683881702E12d, 909494.7017729285d);
        java.lang.String str18 = weightHelper0.getBMICategory(1.8029247261338664E-20d, 9.765625E-6d);
        java.lang.String str21 = weightHelper0.getBMICategory(2.7070286819221148E-36d, 0.0d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 2.8011163836097028E-15d + "'", double15 == 2.8011163836097028E-15d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
    }

    @Test
    public void test1256() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1256");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 1.0f, 0.0d);
        java.lang.String str18 = weightHelper0.getCategory((double) 'a', (double) 1L);
        double double21 = weightHelper0.calculateBMI(4.583928089681262E199d, 7.066624487560918E99d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.0d + "'", double21 == 0.0d);
    }

    @Test
    public void test1257() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1257");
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
        java.lang.String str30 = weightHelper0.getCategory(2.743090284920927E114d, 1.6541548228932165E135d);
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
    }

    @Test
    public void test1258() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1258");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory(999.9999999999998d, (double) (short) 100);
        java.lang.String str12 = weightHelper0.getCategory((double) (byte) 10, 1.0d);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 10, 0.07311616000000003d);
        java.lang.String str18 = weightHelper0.getBMICategory(1.870566924805078E8d, (double) (byte) 1);
        java.lang.String str21 = weightHelper0.getCategory(2.857942574656973E-9d, 4.7735771766009655E39d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
    }

    @Test
    public void test1259() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1259");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        double double12 = weightHelper0.calculateBMI(100.0d, (double) 1L);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 'a', 0.0d);
        java.lang.String str18 = weightHelper0.getCategory(3.4990206201747237E24d, 0.003200000000000001d);
        java.lang.String str21 = weightHelper0.getCategory(1.0E12d, 0.3200000000000002d);
        double double24 = weightHelper0.calculateBMI(3.9221947319697356E-26d, 5.689630136226775E-10d);
        java.lang.String str27 = weightHelper0.getCategory(1526.993408004146d, 1.7357843516277518E11d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.0d + "'", double12 == 1.0d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 3.6985009212546566E45d + "'", double24 == 3.6985009212546566E45d);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Obese" + "'", str27, "Obese");
    }

    @Test
    public void test1260() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1260");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getBMICategory(320000.0d, (double) 10.0f);
        double double12 = weightHelper0.calculateBMI(9309.47576718555d, (double) '4');
        double double15 = weightHelper0.calculateBMI(0.005345972853145605d, 2.770653062505704E9d);
        java.lang.String str18 = weightHelper0.getBMICategory(3.499020620174729d, 1.778149886956718E-77d);
        java.lang.String str21 = weightHelper0.getCategory(8666.633905981493d, 2.868457631968686E-84d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 0.006000022680560083d + "'", double12 == 0.006000022680560083d);
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 9.694572197057706E17d + "'", double15 == 9.694572197057706E17d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
    }

    @Test
    public void test1261() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1261");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(10.0d, 18705.66924805078d);
        java.lang.String str12 = weightHelper0.getBMICategory((double) 1L, 350000.0d);
        java.lang.String str15 = weightHelper0.getBMICategory(10.0d, (double) (short) 100);
        double double18 = weightHelper0.calculateBMI(3.499020620174729d, 0.0011538505154923236d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 0.9424461502175238d + "'", double18 == 0.9424461502175238d);
    }

    @Test
    public void test1262() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1262");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory((double) 1L, (double) 10L);
        double double6 = weightHelper0.calculateBMI(100.0d, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(1.0d, 3.49902062017473d);
        java.lang.String str12 = weightHelper0.getBMICategory(4.288700076094618E-7d, 100.0d);
        java.lang.String str15 = weightHelper0.getBMICategory(5.0271271159007254E110d, 0.0d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
    }

    @Test
    public void test1263() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1263");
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
        double double30 = weightHelper0.calculateBMI(1870566.9248050777d, 1.2153549126237057E173d);
        java.lang.String str33 = weightHelper0.getBMICategory(5.580526961579016E8d, 2.944683879801998E11d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 350000.0d + "'", double9 == 350000.0d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 1870566.9248050784d + "'", double18 == 1870566.9248050784d);
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.0d + "'", double21 == 0.0d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Underweight" + "'", str24, "Underweight");
        org.junit.Assert.assertTrue("'" + double27 + "' != '" + 3.391600700013331E-44d + "'", double27 == 3.391600700013331E-44d);
        org.junit.Assert.assertTrue("'" + double30 + "' != '" + 3.4734145481057967E164d + "'", double30 == 3.4734145481057967E164d);
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "Underweight" + "'", str33, "Underweight");
    }

    @Test
    public void test1264() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1264");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(320000.0d, (double) (byte) 1);
        java.lang.String str15 = weightHelper0.getBMICategory(320000.0d, (double) (short) 10);
        java.lang.String str18 = weightHelper0.getBMICategory(8163265.30612245d, 0.07577933008478051d);
        double double21 = weightHelper0.calculateBMI(1.187271801776517E18d, 2.6787991063680925E115d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 1.900377320873047E83d + "'", double21 == 1.900377320873047E83d);
    }

    @Test
    public void test1265() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1265");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI((double) (short) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100L, 0.07311616000000003d);
        double double12 = weightHelper0.calculateBMI((double) 10, 7.918367346938779d);
        java.lang.String str15 = weightHelper0.getCategory(1.0E-4d, 1.670284497292224E60d);
        java.lang.String str18 = weightHelper0.getBMICategory(1.8019158683881702E12d, 0.5968666122448982d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 791.8367346938777d + "'", double12 == 791.8367346938777d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
    }

    @Test
    public void test1266() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1266");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI(1870566.9248050784d, 1.0d);
        java.lang.String str9 = weightHelper0.getBMICategory(791.8367346938777d, 3.6982248520710055d);
        java.lang.String str12 = weightHelper0.getBMICategory(1.0E9d, 1.2153549126237057E173d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 2.857942574656973E-9d + "'", double6 == 2.857942574656973E-9d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
    }

    @Test
    public void test1267() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1267");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory(320000.0d, (double) '4');
        java.lang.String str15 = weightHelper0.getBMICategory(976.5625d, 0.0d);
        java.lang.String str18 = weightHelper0.getBMICategory(350000.0d, 0.003200000000000001d);
        double double21 = weightHelper0.calculateBMI(1.3491723543310228E-36d, (double) (byte) 0);
        double double24 = weightHelper0.calculateBMI(7.944811378381919E-18d, (double) (byte) 100);
        java.lang.String str27 = weightHelper0.getBMICategory(1.823791965755949E159d, 1.870566924805078E23d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.0d + "'", double21 == 0.0d);
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 1.5842832049527613E40d + "'", double24 == 1.5842832049527613E40d);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Underweight" + "'", str27, "Underweight");
    }

    @Test
    public void test1268() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1268");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory(320000.0d, (double) (short) 0);
        java.lang.String str12 = weightHelper0.getCategory((double) 1, (double) '4');
        java.lang.String str15 = weightHelper0.getBMICategory(350000.0d, (double) 0L);
        java.lang.String str18 = weightHelper0.getCategory(81632.65306122448d, 2.5583495150799464E7d);
        double double21 = weightHelper0.calculateBMI(976.5625d, 5.272871995220629E108d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 5.529007025260466E106d + "'", double21 == 5.529007025260466E106d);
    }

    @Test
    public void test1269() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1269");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getCategory((double) 1, (double) '4');
        double double12 = weightHelper0.calculateBMI(9999.999999999998d, (double) 1);
        java.lang.String str15 = weightHelper0.getCategory(4.28870007609462E-7d, 3.6982248520710055d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.0000000000000003E-4d + "'", double12 == 1.0000000000000003E-4d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
    }

    @Test
    public void test1270() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1270");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory((double) (byte) 100, (double) 'a');
        java.lang.String str15 = weightHelper0.getCategory(8.163265306122451d, (double) (byte) 1);
        java.lang.String str18 = weightHelper0.getCategory(4.288700076094618E-7d, 0.6343571179135915d);
        double double21 = weightHelper0.calculateBMI(1.5538251515789195E34d, 9999.999999999998d);
        double double24 = weightHelper0.calculateBMI(2.0896178655943136E-43d, 4.160039073811791E-17d);
        double double27 = weightHelper0.calculateBMI(2.0884485837387323E8d, 1.0380989243844737E19d);
        java.lang.Class<?> wildcardClass28 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 4.141862773394946E-61d + "'", double21 == 4.141862773394946E-61d);
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 9.527164509652061E72d + "'", double24 == 9.527164509652061E72d);
        org.junit.Assert.assertTrue("'" + double27 + "' != '" + 2380077.866749068d + "'", double27 == 2380077.866749068d);
        org.junit.Assert.assertNotNull(wildcardClass28);
    }

    @Test
    public void test1271() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1271");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory(320000.0d, (double) (short) 0);
        java.lang.String str12 = weightHelper0.getCategory(8.01332499036465E15d, 3.1999999999999993E7d);
        double double15 = weightHelper0.calculateBMI(187.0566924805079d, (double) 10L);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 2.857942574656971d + "'", double15 == 2.857942574656971d);
    }

    @Test
    public void test1272() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1272");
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
        java.lang.String str30 = weightHelper0.getBMICategory(413.1301916758596d, (double) 1);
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
    public void test1273() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1273");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        double double9 = weightHelper0.calculateBMI((double) '4', (double) 100);
        java.lang.String str12 = weightHelper0.getBMICategory(100000.0d, (double) 0L);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 1, (double) 10);
        java.lang.String str18 = weightHelper0.getBMICategory(1500.624999999999d, 0.0d);
        java.lang.String str21 = weightHelper0.getBMICategory(3.4990206201747266E12d, 3.908770064862507E-6d);
        double double24 = weightHelper0.calculateBMI(3.8979705925618926E161d, 9999999.999999998d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str27 = weightHelper0.getBMICategory(0.0d, 0.5968666122448982d);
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
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 0.0d + "'", double24 == 0.0d);
    }

    @Test
    public void test1274() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1274");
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
        java.lang.String str36 = weightHelper0.getBMICategory(1.4733291283212282E21d, 1.3048213212910569E-37d);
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
        org.junit.Assert.assertEquals("'" + str36 + "' != '" + "Underweight" + "'", str36, "Underweight");
    }

    @Test
    public void test1275() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1275");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory((double) (byte) 100, (double) 'a');
        java.lang.String str15 = weightHelper0.getCategory(8.163265306122451d, (double) (byte) 1);
        java.lang.String str18 = weightHelper0.getCategory((double) 10, 4.299663290009387E-46d);
        double double21 = weightHelper0.calculateBMI(2.7040000000000006d, 1.5006249999999997E-9d);
        java.lang.String str24 = weightHelper0.getCategory(3.499020620174724E10d, 0.0d);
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
    public void test1276() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1276");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory(320000.0d, (double) '4');
        java.lang.String str15 = weightHelper0.getBMICategory(976.5625d, 0.0d);
        double double18 = weightHelper0.calculateBMI(1.2653824099406382E100d, 9.890737833830879E138d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 6.1771067177200626E-58d + "'", double18 == 6.1771067177200626E-58d);
    }

    @Test
    public void test1277() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1277");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI(1870566.9248050784d, 1.0d);
        double double9 = weightHelper0.calculateBMI((double) '#', 220734.6938775509d);
        double double12 = weightHelper0.calculateBMI(152699.34080041456d, 2.7683721890332596E24d);
        java.lang.String str15 = weightHelper0.getCategory(1.5006250000000007E-14d, 2.5583495150799464E7d);
        java.lang.String str18 = weightHelper0.getCategory(106281.22010840676d, 2.6787991063680925E115d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 2.857942574656973E-9d + "'", double6 == 2.857942574656973E-9d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 1801915.8683881708d + "'", double9 == 1801915.8683881708d);
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.187271801776517E18d + "'", double12 == 1.187271801776517E18d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
    }

    @Test
    public void test1278() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1278");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getCategory((double) 1, (double) '4');
        java.lang.String str12 = weightHelper0.getCategory((double) 1, (double) 100);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 100, 187.05669248050785d);
        java.lang.String str18 = weightHelper0.getBMICategory(399800.50503395044d, 2.0093149942970325E14d);
        java.lang.String str21 = weightHelper0.getCategory(37893.85359550752d, 2.0093149942970325E14d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
    }

    @Test
    public void test1279() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1279");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getCategory((double) 1, (double) '4');
        java.lang.String str12 = weightHelper0.getCategory((double) 1, (double) 100);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 100, 187.05669248050785d);
        java.lang.String str18 = weightHelper0.getBMICategory(399800.50503395044d, 2.0093149942970325E14d);
        java.lang.String str21 = weightHelper0.getBMICategory(1.3943773032839636E85d, (double) (byte) 100);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
    }

    @Test
    public void test1280() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1280");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        double double9 = weightHelper0.calculateBMI((double) '4', (double) 100);
        java.lang.String str12 = weightHelper0.getBMICategory(100000.0d, (double) 0L);
        double double15 = weightHelper0.calculateBMI(0.005058012964672932d, (double) (short) 100);
        java.lang.String str18 = weightHelper0.getCategory(220734.6938775509d, 3.246900796749102E20d);
        java.lang.String str21 = weightHelper0.getBMICategory(2.944683879801998E11d, 9999.999999999998d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 369.82248520710056d + "'", double9 == 369.82248520710056d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 3.908770064862504E10d + "'", double15 == 3.908770064862504E10d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
    }

    @Test
    public void test1281() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1281");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 100, (double) '#');
        java.lang.String str18 = weightHelper0.getCategory(350000.0d, 0.07311616000000003d);
        java.lang.String str21 = weightHelper0.getCategory(4.160039073811791E-17d, 5.345972853145602E-7d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str24 = weightHelper0.getCategory((double) 0.0f, 3.1999999999999993E7d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
    }

    @Test
    public void test1282() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1282");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getCategory((double) 1, (double) '4');
        java.lang.String str12 = weightHelper0.getCategory((double) 1, (double) 100);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 100, 187.05669248050785d);
        java.lang.String str18 = weightHelper0.getBMICategory(399800.50503395044d, 2.0093149942970325E14d);
        java.lang.String str21 = weightHelper0.getBMICategory(3.8979705925618926E161d, 0.9700000000000003d);
        java.lang.String str24 = weightHelper0.getCategory(5.999230786685234E-111d, 1526.993408004146d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
    }

    @Test
    public void test1283() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1283");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        double double9 = weightHelper0.calculateBMI((double) '4', (double) 100);
        java.lang.String str12 = weightHelper0.getBMICategory(100000.0d, (double) 0L);
        double double15 = weightHelper0.calculateBMI((double) 10, 187.05669248050785d);
        double double18 = weightHelper0.calculateBMI(1.5006250000000012E-15d, (double) (byte) 100);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 369.82248520710056d + "'", double9 == 369.82248520710056d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 18705.66924805078d + "'", double15 == 18705.66924805078d);
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 4.44074305427021E35d + "'", double18 == 4.44074305427021E35d);
    }

    @Test
    public void test1284() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1284");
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
        double double33 = weightHelper0.calculateBMI(0.010000000000000004d, 1.8705669248050792E15d);
        java.lang.String str36 = weightHelper0.getCategory(5.09426524416116E183d, 36982.24852071004d);
        java.lang.String str39 = weightHelper0.getBMICategory(1.3066375964685249E44d, 1.8029247261338664E-20d);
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
        org.junit.Assert.assertTrue("'" + double33 + "' != '" + 1.870566924805078E23d + "'", double33 == 1.870566924805078E23d);
        org.junit.Assert.assertEquals("'" + str36 + "' != '" + "Underweight" + "'", str36, "Underweight");
        org.junit.Assert.assertEquals("'" + str39 + "' != '" + "Underweight" + "'", str39, "Underweight");
    }

    @Test
    public void test1285() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1285");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        double double9 = weightHelper0.calculateBMI((double) '4', 0.7311616000000002d);
        double double12 = weightHelper0.calculateBMI(2.5583495150799464E7d, 2.7039999999999984E13d);
        java.lang.String str15 = weightHelper0.getCategory(27040.000000000004d, 8.49480391105691E9d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 2.7040000000000006d + "'", double9 == 2.7040000000000006d);
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 413.1301916758596d + "'", double12 == 413.1301916758596d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
    }

    @Test
    public void test1286() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1286");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        java.lang.String str6 = weightHelper0.getBMICategory(9536.743164062493d, 1.0E-4d);
        double double9 = weightHelper0.calculateBMI(8.163265306122454E-14d, 1735784.3516277557d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 2.6047613926613976E36d + "'", double9 == 2.6047613926613976E36d);
    }

    @Test
    public void test1287() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1287");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI((double) (short) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100L, 0.07311616000000003d);
        double double12 = weightHelper0.calculateBMI(0.0027722042974172643d, (double) 1);
        double double15 = weightHelper0.calculateBMI(100000.0d, 1.5278483419965221E50d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.3012164204918623E9d + "'", double12 == 1.3012164204918623E9d);
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 1.527848341996522E44d + "'", double15 == 1.527848341996522E44d);
    }

    @Test
    public void test1288() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1288");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(369.82248520710056d, (double) (short) 0);
        java.lang.String str6 = weightHelper0.getBMICategory((double) 100L, 0.0d);
        java.lang.String str9 = weightHelper0.getCategory(9999.999999999998d, 3.337860107421876E25d);
        java.lang.String str12 = weightHelper0.getBMICategory(2.7044457970007723E-38d, 1.2382668868122613E-199d);
        java.lang.Class<?> wildcardClass13 = weightHelper0.getClass();
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 0.0d + "'", double3 == 0.0d);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test1289() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1289");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI((double) (short) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100L, 0.07311616000000003d);
        java.lang.String str12 = weightHelper0.getBMICategory(816.326530612245d, 1.0000000000000003E-4d);
        double double15 = weightHelper0.calculateBMI(8.163265306122447E8d, (double) 1.0f);
        java.lang.String str18 = weightHelper0.getCategory(791.8367346938777d, 6.545152241309803E-19d);
        java.lang.String str21 = weightHelper0.getCategory(5.873512680977473E79d, 1.736441278395842E-8d);
        java.lang.String str24 = weightHelper0.getBMICategory(6.0890393242098075E-71d, 1.5237821702778677E-40d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 1.5006250000000007E-14d + "'", double15 == 1.5006250000000007E-14d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
    }

    @Test
    public void test1290() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1290");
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
        java.lang.String str33 = weightHelper0.getCategory(4.306795244066032E83d, 4.160039073811791E-17d);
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
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "Underweight" + "'", str33, "Underweight");
    }

    @Test
    public void test1291() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1291");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory((double) '4', (double) (short) 0);
        double double9 = weightHelper0.calculateBMI((double) 1.0f, (double) '#');
        double double12 = weightHelper0.calculateBMI((double) '#', 0.9700000000000003d);
        double double15 = weightHelper0.calculateBMI(369.82248520710056d, 8.163265306122451d);
        java.lang.String str18 = weightHelper0.getBMICategory(8163265.30612245d, 2.857942574656973E-9d);
        double double21 = weightHelper0.calculateBMI(999999.9999999997d, 3.1999999999999993E7d);
        double double24 = weightHelper0.calculateBMI(9.282967935385618E-15d, 7.311616000000002d);
        java.lang.String str27 = weightHelper0.getBMICategory(2.633350300462211E8d, 3.1564317474469215E253d);
        java.lang.Class<?> wildcardClass28 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 350000.0d + "'", double9 == 350000.0d);
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 7.918367346938779d + "'", double12 == 7.918367346938779d);
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.5968666122448982d + "'", double15 == 0.5968666122448982d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.3200000000000002d + "'", double21 == 0.3200000000000002d);
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 8.484762177977701E32d + "'", double24 == 8.484762177977701E32d);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Obese" + "'", str27, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass28);
    }

    @Test
    public void test1292() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1292");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getCategory((double) 1, (double) '4');
        java.lang.String str12 = weightHelper0.getCategory((double) (byte) 100, 0.07311616000000003d);
        java.lang.String str15 = weightHelper0.getBMICategory(1.0d, (double) 'a');
        java.lang.String str18 = weightHelper0.getCategory(3.4990206201747274E8d, 1870566.9248050777d);
        double double21 = weightHelper0.calculateBMI((double) '4', 9.999999999999992E13d);
        java.lang.String str24 = weightHelper0.getBMICategory(5.345972853145602E-7d, 0.007213214636551766d);
        java.lang.String str27 = weightHelper0.getCategory(1.117104038291527E-44d, 4.2656728951799765E-46d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 3.6982248520710025E14d + "'", double21 == 3.6982248520710025E14d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Obese" + "'", str27, "Obese");
    }

    @Test
    public void test1293() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1293");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        double double12 = weightHelper0.calculateBMI((double) 100, (double) '4');
        java.lang.String str15 = weightHelper0.getCategory(9.765625E-6d, 0.003200000000000001d);
        java.lang.String str18 = weightHelper0.getBMICategory(1.5006250000000007E-14d, 3.1999999999999993E7d);
        double double21 = weightHelper0.calculateBMI(3.6982248520710025E14d, 3.246900796749102E20d);
        java.lang.String str24 = weightHelper0.getCategory(8.163265306122455E-16d, 1.1397726448827905E49d);
        double double27 = weightHelper0.calculateBMI((double) 100.0f, 7.066624487560918E99d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 52.0d + "'", double12 == 52.0d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 2.3740091815923526E-5d + "'", double21 == 2.3740091815923526E-5d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertTrue("'" + double27 + "' != '" + 7.066624487560918E99d + "'", double27 == 7.066624487560918E99d);
    }

    @Test
    public void test1294() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1294");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        double double12 = weightHelper0.calculateBMI(100.0d, (double) 1L);
        double double15 = weightHelper0.calculateBMI(0.5200000000000001d, (double) (short) 10);
        java.lang.String str18 = weightHelper0.getBMICategory(0.7311616000000002d, 816.326530612245d);
        java.lang.String str21 = weightHelper0.getBMICategory(52.0d, 100000.0d);
        java.lang.String str24 = weightHelper0.getCategory(1526.993408004146d, 17.60668677865101d);
        java.lang.String str27 = weightHelper0.getBMICategory(1.670284497292224E60d, 1.5006250000000007E-14d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.0d + "'", double12 == 1.0d);
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 369822.4852071004d + "'", double15 == 369822.4852071004d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Underweight" + "'", str24, "Underweight");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Underweight" + "'", str27, "Underweight");
    }

    @Test
    public void test1295() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1295");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(10.0d, (double) (byte) 100);
        java.lang.String str15 = weightHelper0.getCategory((double) 'a', (double) (short) 100);
        java.lang.String str18 = weightHelper0.getCategory(7230926.271621583d, 1.5006250000000007E-14d);
        java.lang.String str21 = weightHelper0.getBMICategory(5.689630136226787E-40d, 5.754638688565151E27d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
    }

    @Test
    public void test1296() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1296");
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
        double double30 = weightHelper0.calculateBMI(0.003200000000000001d, 1.802924726133865E-8d);
        java.lang.String str33 = weightHelper0.getBMICategory(791.8367346938777d, 0.0d);
        java.lang.String str36 = weightHelper0.getCategory(2.249355943996306E42d, 2.5583495150799464E7d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.7311616000000002d + "'", double21 == 0.7311616000000002d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Obese" + "'", str27, "Obese");
        org.junit.Assert.assertTrue("'" + double30 + "' != '" + 17.60668677865101d + "'", double30 == 17.60668677865101d);
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "Underweight" + "'", str33, "Underweight");
        org.junit.Assert.assertEquals("'" + str36 + "' != '" + "Underweight" + "'", str36, "Underweight");
    }

    @Test
    public void test1297() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1297");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(10.0d, (double) (byte) 100);
        double double15 = weightHelper0.calculateBMI(0.07311616000000003d, (double) (byte) 0);
        java.lang.String str18 = weightHelper0.getCategory(8163265.30612245d, (double) 100);
        java.lang.String str21 = weightHelper0.getCategory((double) 10.0f, 1.0000000000000003E-4d);
        double double24 = weightHelper0.calculateBMI(0.1048576d, (double) 1);
        double double27 = weightHelper0.calculateBMI(0.6343571179135915d, 1.0E12d);
        double double30 = weightHelper0.calculateBMI((double) 100, 36982.248520710054d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.0d + "'", double15 == 0.0d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 909494.7017729285d + "'", double24 == 909494.7017729285d);
        org.junit.Assert.assertTrue("'" + double27 + "' != '" + 2.485034173386339E16d + "'", double27 == 2.485034173386339E16d);
        org.junit.Assert.assertTrue("'" + double30 + "' != '" + 36982.248520710054d + "'", double30 == 36982.248520710054d);
    }

    @Test
    public void test1298() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1298");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        double double15 = weightHelper0.calculateBMI(3.391600700013331E-44d, 5.272871995220629E108d);
        java.lang.String str18 = weightHelper0.getCategory(4.49702797099099E-9d, 7230926.271621583d);
        java.lang.String str21 = weightHelper0.getCategory(2.052384862662374E-5d, 909494.7017729285d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 4.583928089681262E199d + "'", double15 == 4.583928089681262E199d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
    }

    @Test
    public void test1299() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1299");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        java.lang.String str9 = weightHelper0.getCategory((double) (byte) 1, (double) 0L);
        double double12 = weightHelper0.calculateBMI(999999.9999999997d, 8.16326530612245E-8d);
        double double15 = weightHelper0.calculateBMI(369.82248520710056d, 4.761190786117038E111d);
        java.lang.String str18 = weightHelper0.getCategory(999.9999999999998d, 350000.0d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 8.163265306122455E-16d + "'", double12 == 8.163265306122455E-16d);
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 3.481199873082593E110d + "'", double15 == 3.481199873082593E110d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
    }

    @Test
    public void test1300() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1300");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI((double) (short) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100L, 0.07311616000000003d);
        java.lang.String str12 = weightHelper0.getBMICategory((double) 1, (double) 100.0f);
        java.lang.String str15 = weightHelper0.getCategory(8.163265306122451d, (double) 10L);
        java.lang.String str18 = weightHelper0.getCategory(6.308470793365274E-20d, 0.0027722042974172643d);
        double double21 = weightHelper0.calculateBMI(1.0380989243844746E15d, 6.612334853033735E-178d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 6.135887047620478E-204d + "'", double21 == 6.135887047620478E-204d);
    }

    @Test
    public void test1301() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1301");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        java.lang.String str9 = weightHelper0.getCategory((double) (byte) 1, (double) 0L);
        java.lang.String str12 = weightHelper0.getCategory((double) 100, (double) 10);
        java.lang.String str15 = weightHelper0.getBMICategory((double) '#', (double) (short) 10);
        java.lang.String str18 = weightHelper0.getCategory(9309.47576718555d, 999.9999999999998d);
        java.lang.String str21 = weightHelper0.getBMICategory(106281.22010840676d, (double) 1L);
        java.lang.Class<?> wildcardClass22 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass22);
    }

    @Test
    public void test1302() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1302");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(10.0d, (double) (byte) 100);
        java.lang.String str15 = weightHelper0.getCategory(999999.9999999997d, 2.7040000000000006d);
        double double18 = weightHelper0.calculateBMI(106281.22010840676d, 6.307326953817051E15d);
        double double21 = weightHelper0.calculateBMI(1.870566924805078E23d, 0.7311616000000002d);
        double double24 = weightHelper0.calculateBMI(1870566.9248050777d, 1.3723840243502785E-17d);
        java.lang.String str27 = weightHelper0.getBMICategory(2.2894429358597828E-74d, 841.5737428992218d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 5.583831202533444E9d + "'", double18 == 5.583831202533444E9d);
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 2.0896178655943136E-43d + "'", double21 == 2.0896178655943136E-43d);
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 3.9221947319697356E-26d + "'", double24 == 3.9221947319697356E-26d);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Obese" + "'", str27, "Obese");
    }

    @Test
    public void test1303() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1303");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        double double9 = weightHelper0.calculateBMI((double) '4', (double) 100);
        java.lang.String str12 = weightHelper0.getBMICategory(100000.0d, (double) 0L);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 1, (double) 10);
        java.lang.String str18 = weightHelper0.getBMICategory(1500.624999999999d, 0.0d);
        java.lang.String str21 = weightHelper0.getCategory(1.5237821702778677E-40d, 9.999999999999994E7d);
        double double24 = weightHelper0.calculateBMI(1367.686705647561d, 5.1784254523558475E26d);
        java.lang.Class<?> wildcardClass25 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 369.82248520710056d + "'", double9 == 369.82248520710056d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 2.7683721890332596E24d + "'", double24 == 2.7683721890332596E24d);
        org.junit.Assert.assertNotNull(wildcardClass25);
    }

    @Test
    public void test1304() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1304");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        java.lang.String str9 = weightHelper0.getCategory((double) (byte) 1, (double) 0L);
        java.lang.String str12 = weightHelper0.getCategory((double) 100, (double) 10);
        java.lang.String str15 = weightHelper0.getCategory(7.311616000000002d, 4.720781887973928E-16d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
    }

    @Test
    public void test1305() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1305");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory((double) ' ', (double) 10);
        java.lang.String str6 = weightHelper0.getCategory((double) 1.0f, (double) 100L);
        java.lang.String str9 = weightHelper0.getBMICategory(1.8029247261338664E-20d, 1.8019158683881721E-6d);
        double double12 = weightHelper0.calculateBMI(3.6982248520710055d, 7.311616000000001E-6d);
        java.lang.String str15 = weightHelper0.getBMICategory(1.0721980881908124E177d, 3.6982248520710025E-6d);
        java.lang.String str18 = weightHelper0.getCategory(5.50822826956431E17d, 362.71259919803975d);
        java.lang.String str21 = weightHelper0.getCategory(1.2243145300407938E21d, 3.473414548105796E166d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Obese" + "'", str6, "Obese");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 0.005345972853145603d + "'", double12 == 0.005345972853145603d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
    }

    @Test
    public void test1306() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1306");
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
        java.lang.String str36 = weightHelper0.getCategory(3.246900796749102E20d, 4.364059471955597E-12d);
        java.lang.String str39 = weightHelper0.getCategory(8163265.30612245d, 7.750441846009895E183d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str42 = weightHelper0.getCategory(0.0d, 1.3012164204918623E9d);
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
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "Underweight" + "'", str30, "Underweight");
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "Obese" + "'", str33, "Obese");
        org.junit.Assert.assertEquals("'" + str36 + "' != '" + "Underweight" + "'", str36, "Underweight");
        org.junit.Assert.assertEquals("'" + str39 + "' != '" + "Obese" + "'", str39, "Obese");
    }

    @Test
    public void test1307() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1307");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        double double9 = weightHelper0.calculateBMI((double) '4', 0.7311616000000002d);
        java.lang.String str12 = weightHelper0.getBMICategory(1.0E12d, 1.0E-4d);
        double double15 = weightHelper0.calculateBMI(3.4990206201747274E8d, 2.2073469387755106E-7d);
        java.lang.String str18 = weightHelper0.getBMICategory(1.0380989243844746E15d, 36982.248520710054d);
        java.lang.String str21 = weightHelper0.getCategory(1.0d, 1.0741743412930342d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str24 = weightHelper0.getCategory(0.0d, 0.007213214636551766d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 2.7040000000000006d + "'", double9 == 2.7040000000000006d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 1.8029247261338664E-20d + "'", double15 == 1.8029247261338664E-20d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
    }

    @Test
    public void test1308() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1308");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        double double15 = weightHelper0.calculateBMI((double) '#', (double) (byte) 100);
        java.lang.String str18 = weightHelper0.getCategory((double) 1, (double) 100L);
        java.lang.String str21 = weightHelper0.getBMICategory((double) (byte) 10, (double) 10.0f);
        java.lang.String str24 = weightHelper0.getBMICategory(18705.66924805078d, 1.0E12d);
        java.lang.String str27 = weightHelper0.getCategory(1.5913157778326414E102d, 0.003200000000000001d);
        java.lang.String str30 = weightHelper0.getBMICategory(6.671354100293804E-41d, 187.0566924805079d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 816.326530612245d + "'", double15 == 816.326530612245d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Underweight" + "'", str27, "Underweight");
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "Obese" + "'", str30, "Obese");
    }

    @Test
    public void test1309() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1309");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory((double) '4', (double) (short) 0);
        java.lang.String str9 = weightHelper0.getCategory((double) 100L, (double) 10);
        java.lang.String str12 = weightHelper0.getCategory((double) 10L, 0.0d);
        java.lang.String str15 = weightHelper0.getCategory((double) (short) 1, (double) (byte) 0);
        double double18 = weightHelper0.calculateBMI(9.765625E-6d, 350000.0d);
        double double21 = weightHelper0.calculateBMI(36982.248520710054d, 9.765625E-6d);
        double double24 = weightHelper0.calculateBMI(1.870566924805078E8d, 2.2073469387755106E-7d);
        java.lang.String str27 = weightHelper0.getCategory(9999.999999999998d, 1.792881952134275E18d);
        java.lang.String str30 = weightHelper0.getBMICategory(0.7311616000000002d, 1.3066375964685249E44d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 3.670016E19d + "'", double18 == 3.670016E19d);
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 7.140250000000002E-11d + "'", double21 == 7.140250000000002E-11d);
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 6.308470793365274E-20d + "'", double24 == 6.308470793365274E-20d);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Obese" + "'", str27, "Obese");
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "Obese" + "'", str30, "Obese");
    }

    @Test
    public void test1310() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1310");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory(320000.0d, (double) '4');
        java.lang.String str15 = weightHelper0.getCategory(0.6343571179135915d, 8.251674381089638E-216d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
    }

    @Test
    public void test1311() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1311");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(369.82248520710056d, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI(2.0093149942970325E14d, 4.7611907861170415E103d);
        java.lang.Class<?> wildcardClass7 = weightHelper0.getClass();
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 0.0d + "'", double3 == 0.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 1.1792870628395458E79d + "'", double6 == 1.1792870628395458E79d);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test1312() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1312");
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
        double double33 = weightHelper0.calculateBMI(0.010000000000000004d, 1.8705669248050792E15d);
        java.lang.String str36 = weightHelper0.getCategory(5.09426524416116E183d, 36982.24852071004d);
        java.lang.String str39 = weightHelper0.getCategory(399800.50503395044d, 1.095971805735511E-85d);
        java.lang.Class<?> wildcardClass40 = weightHelper0.getClass();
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
        org.junit.Assert.assertTrue("'" + double33 + "' != '" + 1.870566924805078E23d + "'", double33 == 1.870566924805078E23d);
        org.junit.Assert.assertEquals("'" + str36 + "' != '" + "Underweight" + "'", str36, "Underweight");
        org.junit.Assert.assertEquals("'" + str39 + "' != '" + "Underweight" + "'", str39, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass40);
    }

    @Test
    public void test1313() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1313");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        java.lang.String str9 = weightHelper0.getCategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory(8.163265306122447E8d, 7.918367346938779d);
        double double15 = weightHelper0.calculateBMI(3.481199873082593E110d, 100.0d);
        java.lang.String str18 = weightHelper0.getCategory((double) 10, 3.337860107421876E25d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 8.251674381089638E-216d + "'", double15 == 8.251674381089638E-216d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
    }

    @Test
    public void test1314() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1314");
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
        java.lang.String str30 = weightHelper0.getCategory(350000.0d, 1.2153549126237057E173d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.0d + "'", double15 == 0.0d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Underweight" + "'", str24, "Underweight");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Underweight" + "'", str27, "Underweight");
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "Obese" + "'", str30, "Obese");
    }

    @Test
    public void test1315() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1315");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        java.lang.String str9 = weightHelper0.getCategory(1.5006249999999997E-9d, (double) (byte) 1);
        java.lang.String str12 = weightHelper0.getCategory((double) 10L, (double) 0L);
        java.lang.String str15 = weightHelper0.getBMICategory(1.2243145300407937E25d, (double) 1);
        java.lang.String str18 = weightHelper0.getBMICategory(55485.98803698586d, (double) '4');
        java.lang.String str21 = weightHelper0.getBMICategory(14119.380624999989d, 100.0d);
        double double24 = weightHelper0.calculateBMI(3.4734145481057967E164d, 7.588744818790516E7d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 0.0d + "'", double24 == 0.0d);
    }

    @Test
    public void test1316() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1316");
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
        java.lang.Class<?> wildcardClass31 = weightHelper0.getClass();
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
        org.junit.Assert.assertNotNull(wildcardClass31);
    }

    @Test
    public void test1317() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1317");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI((double) (short) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getBMICategory(999.9999999999998d, (double) (byte) 100);
        java.lang.String str12 = weightHelper0.getBMICategory((double) 10L, 0.7311616000000002d);
        double double15 = weightHelper0.calculateBMI(1.8019158683881702E12d, 909494.7017729285d);
        double double18 = weightHelper0.calculateBMI(2.6787991063680925E115d, 2.2518753906249978E19d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 2.8011163836097028E-15d + "'", double15 == 2.8011163836097028E-15d);
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 3.138080383255496E-208d + "'", double18 == 3.138080383255496E-208d);
    }

    @Test
    public void test1318() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1318");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        java.lang.String str6 = weightHelper0.getCategory((double) '#', (double) 1L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 10.0f, (double) 10.0f);
        java.lang.String str12 = weightHelper0.getBMICategory(2.8011163836097028E-15d, 3.2753992455819896E-96d);
        java.lang.Class<?> wildcardClass13 = weightHelper0.getClass();
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test1319() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1319");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory(999.9999999999998d, (double) (short) 100);
        java.lang.String str12 = weightHelper0.getCategory(1.5913157778326414E102d, 8.167835760036927E-22d);
        java.lang.Class<?> wildcardClass13 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test1320() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1320");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getCategory((double) 1, (double) '4');
        java.lang.String str12 = weightHelper0.getCategory((double) 1, (double) 100);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 100, 187.05669248050785d);
        double double18 = weightHelper0.calculateBMI(1.0379025401211599E7d, (double) 0.0f);
        java.lang.String str21 = weightHelper0.getCategory(1870566.9248050784d, 1367.686705647561d);
        java.lang.String str24 = weightHelper0.getCategory(28070.194915356184d, 9536.743164062493d);
        java.lang.Class<?> wildcardClass25 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 0.0d + "'", double18 == 0.0d);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Underweight" + "'", str24, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass25);
    }

    @Test
    public void test1321() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1321");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 1.0f, 0.0d);
        java.lang.String str18 = weightHelper0.getBMICategory((double) 100L, (double) 100);
        java.lang.String str21 = weightHelper0.getCategory(0.07311616000000003d, (double) 10.0f);
        double double24 = weightHelper0.calculateBMI(5.9016959171314085E-86d, 2.0896178655943136E-43d);
        java.lang.String str27 = weightHelper0.getBMICategory(2.0093149942970325E14d, 2660.594714277693d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 5.999474544284852E131d + "'", double24 == 5.999474544284852E131d);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Underweight" + "'", str27, "Underweight");
    }

    @Test
    public void test1322() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1322");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 1, (double) 10);
        double double15 = weightHelper0.calculateBMI(27040.000000000004d, 369.82248520710056d);
        double double18 = weightHelper0.calculateBMI(8.163265306122447E8d, 0.10000000000000003d);
        java.lang.String str21 = weightHelper0.getBMICategory(8.167835760036927E-22d, 1.2653824099406382E100d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.005058012964672932d + "'", double15 == 0.005058012964672932d);
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 1.5006250000000012E-15d + "'", double18 == 1.5006250000000012E-15d);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
    }

    @Test
    public void test1323() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1323");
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
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "Obese" + "'", str30, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass31);
    }

    @Test
    public void test1324() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1324");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        java.lang.String str6 = weightHelper0.getCategory((double) '#', (double) 1L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 10.0f, (double) 10.0f);
        double double12 = weightHelper0.calculateBMI(0.7311616000000002d, (double) 100);
        java.lang.String str15 = weightHelper0.getCategory(0.6343571179135915d, 816.326530612245d);
        java.lang.String str18 = weightHelper0.getBMICategory(1526.993408004146d, 3.138080383255496E-208d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1870566.9248050782d + "'", double12 == 1870566.9248050782d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
    }

    @Test
    public void test1325() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1325");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI(9999999.999999998d, 1526.993408004146d);
        java.lang.String str9 = weightHelper0.getCategory(1.5006249999999997E-9d, 0.0d);
        double double12 = weightHelper0.calculateBMI(4.761190786117038E111d, 3.6982248520710025E14d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 1.5269934080041466E-7d + "'", double6 == 1.5269934080041466E-7d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.6314063326295201E-205d + "'", double12 == 1.6314063326295201E-205d);
    }

    @Test
    public void test1326() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1326");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory((double) (byte) 100, (double) 'a');
        double double15 = weightHelper0.calculateBMI(8.16326530612245E-8d, 2.485034173386339E16d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 3.729104406437875E34d + "'", double15 == 3.729104406437875E34d);
    }

    @Test
    public void test1327() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1327");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI((double) (short) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100L, 0.07311616000000003d);
        java.lang.String str12 = weightHelper0.getBMICategory((double) 10L, (double) (byte) 100);
        double double15 = weightHelper0.calculateBMI(9.765625E-6d, 2.4950656940623443E159d);
        java.lang.Class<?> wildcardClass16 = weightHelper0.getClass();
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 2.6162660052171167E173d + "'", double15 == 2.6162660052171167E173d);
        org.junit.Assert.assertNotNull(wildcardClass16);
    }

    @Test
    public void test1328() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1328");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 1, (double) 10);
        double double15 = weightHelper0.calculateBMI(27040.000000000004d, 369.82248520710056d);
        double double18 = weightHelper0.calculateBMI(8.163265306122447E8d, 0.10000000000000003d);
        java.lang.String str21 = weightHelper0.getCategory(0.1048576d, 0.7311616000000002d);
        java.lang.String str24 = weightHelper0.getCategory(2.2073469387755106E-7d, 2.052384862662371E-6d);
        java.lang.String str27 = weightHelper0.getBMICategory((double) (byte) 10, 3.1999999999999993E7d);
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
    public void test1329() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1329");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getBMICategory(8.163265306122451d, 999.9999999999998d);
        double double15 = weightHelper0.calculateBMI(27040.000000000004d, (double) 0);
        java.lang.String str18 = weightHelper0.getBMICategory(1526.993408004146d, 0.5200000000000001d);
        java.lang.String str21 = weightHelper0.getCategory(0.3200000000000002d, 841.5737428992218d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str24 = weightHelper0.getBMICategory(0.0d, 1.1800416812167905E7d);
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
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
    }

    @Test
    public void test1330() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1330");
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
        java.lang.String str36 = weightHelper0.getBMICategory(14119.380624999989d, 8.01332499036465E15d);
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
        org.junit.Assert.assertTrue("'" + double30 + "' != '" + 0.0d + "'", double30 == 0.0d);
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "Underweight" + "'", str33, "Underweight");
        org.junit.Assert.assertEquals("'" + str36 + "' != '" + "Obese" + "'", str36, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass37);
    }

    @Test
    public void test1331() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1331");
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
        double double30 = weightHelper0.calculateBMI(8.163265306122455E-16d, 4.801999999999999E-9d);
        double double33 = weightHelper0.calculateBMI((double) 100, 4.306795244066032E83d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.7311616000000002d + "'", double21 == 0.7311616000000002d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertTrue("'" + double27 + "' != '" + 8.163265306122447E8d + "'", double27 == 8.163265306122447E8d);
        org.junit.Assert.assertTrue("'" + double30 + "' != '" + 7.206001249999986E25d + "'", double30 == 7.206001249999986E25d);
        org.junit.Assert.assertTrue("'" + double33 + "' != '" + 4.306795244066032E83d + "'", double33 == 4.306795244066032E83d);
    }

    @Test
    public void test1332() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1332");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        java.lang.String str6 = weightHelper0.getCategory((double) '4', (double) (short) 0);
        double double9 = weightHelper0.calculateBMI((double) '4', 1.0d);
        java.lang.String str12 = weightHelper0.getCategory(100000.0d, 18705.66924805078d);
        double double15 = weightHelper0.calculateBMI(0.005345972853145603d, 7.918367346938779d);
        java.lang.String str18 = weightHelper0.getBMICategory(2.944683879801998E11d, 3.8049818981501697E-13d);
        java.lang.Class<?> wildcardClass19 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 3.6982248520710055d + "'", double9 == 3.6982248520710055d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 2.770653062505704E9d + "'", double15 == 2.770653062505704E9d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass19);
    }

    @Test
    public void test1333() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1333");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory((double) '4', (double) (short) 0);
        double double9 = weightHelper0.calculateBMI((double) 1.0f, (double) '#');
        java.lang.String str12 = weightHelper0.getBMICategory((double) 100, (double) 100.0f);
        java.lang.String str15 = weightHelper0.getBMICategory(52.0d, 976.5625d);
        double double18 = weightHelper0.calculateBMI(2.7040000000000006d, 1.0d);
        java.lang.String str21 = weightHelper0.getCategory(4.62171496432066E18d, 6.0890393242098075E-71d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 350000.0d + "'", double9 == 350000.0d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 1367.686705647561d + "'", double18 == 1367.686705647561d);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
    }

    @Test
    public void test1334() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1334");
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
        double double30 = weightHelper0.calculateBMI(5.583831202533444E9d, 1.5913157778326414E102d);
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
        org.junit.Assert.assertTrue("'" + double30 + "' != '" + 5.103778362223902E86d + "'", double30 == 5.103778362223902E86d);
        org.junit.Assert.assertNotNull(wildcardClass31);
    }

    @Test
    public void test1335() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1335");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        double double12 = weightHelper0.calculateBMI(100.0d, (double) 1L);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 'a', 0.0d);
        java.lang.String str18 = weightHelper0.getBMICategory((double) 10L, 0.7311616000000002d);
        java.lang.String str21 = weightHelper0.getBMICategory((double) '4', 2.7040000000000006d);
        double double24 = weightHelper0.calculateBMI(1.601459013197872E-57d, 14119.380624999989d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.0d + "'", double12 == 1.0d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 5.505338027729554E121d + "'", double24 == 5.505338027729554E121d);
    }

    @Test
    public void test1336() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1336");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory((double) '4', (double) (short) 0);
        double double9 = weightHelper0.calculateBMI((double) 1.0f, (double) '#');
        java.lang.String str12 = weightHelper0.getBMICategory((double) 100, (double) 100.0f);
        java.lang.String str15 = weightHelper0.getBMICategory(0.7311616000000002d, (double) (byte) 0);
        java.lang.String str18 = weightHelper0.getBMICategory(0.0027722042974172643d, 1.1130592235183502E42d);
        java.lang.String str21 = weightHelper0.getBMICategory(0.003200000000000001d, 0.0d);
        double double24 = weightHelper0.calculateBMI(1.8449887838818836E125d, 9.890737833830879E138d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 350000.0d + "'", double9 == 350000.0d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 2.905636148503983E-108d + "'", double24 == 2.905636148503983E-108d);
    }

    @Test
    public void test1337() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1337");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        double double15 = weightHelper0.calculateBMI((double) '#', (double) (byte) 100);
        java.lang.String str18 = weightHelper0.getCategory((double) 1, (double) 100L);
        java.lang.String str21 = weightHelper0.getBMICategory((double) (byte) 10, (double) 10.0f);
        java.lang.String str24 = weightHelper0.getBMICategory(3.49902062017473d, 2.944683879801998E11d);
        java.lang.String str27 = weightHelper0.getBMICategory(5.9686661224489855E-15d, 9.999999999999992E13d);
        java.lang.String str30 = weightHelper0.getBMICategory(5.1784254523558475E22d, 2.6715656027021497E-23d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 816.326530612245d + "'", double15 == 816.326530612245d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Obese" + "'", str27, "Obese");
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "Underweight" + "'", str30, "Underweight");
    }

    @Test
    public void test1338() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1338");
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
        java.lang.String str30 = weightHelper0.getBMICategory(2.0896178655943136E-43d, 7.30343560673393E59d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 816.326530612245d + "'", double15 == 816.326530612245d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertTrue("'" + double27 + "' != '" + 2.7040000000000006d + "'", double27 == 2.7040000000000006d);
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "Obese" + "'", str30, "Obese");
    }

    @Test
    public void test1339() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1339");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 1.0f, 0.0d);
        java.lang.String str18 = weightHelper0.getBMICategory((double) 100L, (double) 100);
        java.lang.String str21 = weightHelper0.getBMICategory(3.6982248520710025E14d, 1.736441278395842E-8d);
        java.lang.String str24 = weightHelper0.getCategory(1870566.9248050782d, 369822.4852071004d);
        java.lang.Class<?> wildcardClass25 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Underweight" + "'", str24, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass25);
    }

    @Test
    public void test1340() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1340");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        double double12 = weightHelper0.calculateBMI(100.0d, (double) 1L);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 'a', 0.0d);
        java.lang.String str18 = weightHelper0.getCategory(3.4990206201747237E24d, 0.003200000000000001d);
        java.lang.String str21 = weightHelper0.getCategory(1.0E12d, 0.3200000000000002d);
        java.lang.String str24 = weightHelper0.getBMICategory(999.9999999999998d, (double) 100.0f);
        java.lang.String str27 = weightHelper0.getCategory(4.32506921330877E-83d, 0.0d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.0d + "'", double12 == 1.0d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Underweight" + "'", str24, "Underweight");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Underweight" + "'", str27, "Underweight");
    }

    @Test
    public void test1341() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1341");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        java.lang.String str6 = weightHelper0.getCategory((double) '#', (double) 1L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 10.0f, (double) 10.0f);
        double double12 = weightHelper0.calculateBMI(18705.66924805078d, (double) 'a');
        java.lang.String str15 = weightHelper0.getCategory(2.7040000000000006d, (double) (short) 0);
        java.lang.String str18 = weightHelper0.getCategory(1.802924726133865E-8d, 2.2405110922187E117d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 0.0027722042974172643d + "'", double12 == 0.0027722042974172643d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
    }

    @Test
    public void test1342() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1342");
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
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "Underweight" + "'", str30, "Underweight");
        org.junit.Assert.assertTrue("'" + double33 + "' != '" + 1.0E9d + "'", double33 == 1.0E9d);
        org.junit.Assert.assertNotNull(wildcardClass34);
    }

    @Test
    public void test1343() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1343");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 'a', (double) (byte) 1);
        double double18 = weightHelper0.calculateBMI(1.0E12d, (double) (byte) 0);
        java.lang.String str21 = weightHelper0.getCategory(0.003200000000000001d, 0.006000022680560083d);
        java.lang.String str24 = weightHelper0.getCategory(9.309475767185547E9d, 8.167835760036932E-22d);
        java.lang.String str27 = weightHelper0.getCategory(1.1377271526897437E48d, (double) (short) 1);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 0.0d + "'", double18 == 0.0d);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Underweight" + "'", str24, "Underweight");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Underweight" + "'", str27, "Underweight");
    }

    @Test
    public void test1344() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1344");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        double double15 = weightHelper0.calculateBMI((double) '#', (double) (byte) 100);
        java.lang.String str18 = weightHelper0.getCategory((double) (byte) 1, 0.7311616000000002d);
        double double21 = weightHelper0.calculateBMI(1500.624999999999d, 1.5913157778326414E102d);
        java.lang.String str24 = weightHelper0.getCategory(4.912015054012797E13d, 1.5006249999999997E-9d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 816.326530612245d + "'", double15 == 816.326530612245d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 7.066624487560918E99d + "'", double21 == 7.066624487560918E99d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Underweight" + "'", str24, "Underweight");
    }

    @Test
    public void test1345() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1345");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        double double9 = weightHelper0.calculateBMI((double) '4', 0.7311616000000002d);
        java.lang.String str12 = weightHelper0.getBMICategory(1.0E12d, 1.0E-4d);
        double double15 = weightHelper0.calculateBMI(3.4990206201747274E8d, 2.2073469387755106E-7d);
        java.lang.String str18 = weightHelper0.getBMICategory(1.0380989243844746E15d, 36982.248520710054d);
        java.lang.String str21 = weightHelper0.getBMICategory((double) 10.0f, 7.918367346938779d);
        java.lang.String str24 = weightHelper0.getBMICategory(1.792881952134275E18d, 2.7070286819221148E-36d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 2.7040000000000006d + "'", double9 == 2.7040000000000006d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 1.8029247261338664E-20d + "'", double15 == 1.8029247261338664E-20d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Underweight" + "'", str24, "Underweight");
    }

    @Test
    public void test1346() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1346");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        java.lang.String str6 = weightHelper0.getBMICategory(9536.743164062493d, 1.0E-4d);
        java.lang.String str9 = weightHelper0.getBMICategory(4.288700076094618E-7d, 1.8029247261338664E-20d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str12 = weightHelper0.getBMICategory(0.0d, 4.306795244066032E83d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
    }

    @Test
    public void test1347() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1347");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(10.0d, (double) (byte) 100);
        java.lang.String str15 = weightHelper0.getBMICategory(1.8029247261338664E-20d, 1.1130592235183502E42d);
        java.lang.String str18 = weightHelper0.getCategory(5.778367781401578E37d, 0.0d);
        java.lang.String str21 = weightHelper0.getBMICategory(6.868344582818765E-63d, 1.802924726133865E-8d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
    }

    @Test
    public void test1348() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1348");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        double double9 = weightHelper0.calculateBMI((double) '4', (double) 100);
        java.lang.String str12 = weightHelper0.getBMICategory((double) 10L, 1500.624999999999d);
        java.lang.String str15 = weightHelper0.getBMICategory(3.391600700013331E-44d, 1.921130572185557E-43d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 369.82248520710056d + "'", double9 == 369.82248520710056d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
    }

    @Test
    public void test1349() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1349");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        java.lang.String str6 = weightHelper0.getCategory((double) '#', (double) 1L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 10.0f, (double) 10.0f);
        double double12 = weightHelper0.calculateBMI(0.7311616000000002d, (double) 100);
        java.lang.String str15 = weightHelper0.getCategory(2.2073469387755106E-7d, 0.0027722042974172643d);
        double double18 = weightHelper0.calculateBMI(1.5006249999999997E-9d, 8.167835760036932E-22d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str21 = weightHelper0.getCategory(0.0d, 7.311616000000001E-6d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1870566.9248050782d + "'", double12 == 1870566.9248050782d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 3.627125991980393d + "'", double18 == 3.627125991980393d);
    }

    @Test
    public void test1350() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1350");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getCategory((double) 1, (double) '4');
        java.lang.String str12 = weightHelper0.getCategory((double) (byte) 100, 0.07311616000000003d);
        java.lang.String str15 = weightHelper0.getBMICategory(1.0d, (double) 'a');
        double double18 = weightHelper0.calculateBMI(39725.382444268995d, 1367.686705647561d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 0.008666633905981502d + "'", double18 == 0.008666633905981502d);
    }

    @Test
    public void test1351() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1351");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        double double15 = weightHelper0.calculateBMI((double) '#', (double) (byte) 100);
        java.lang.String str18 = weightHelper0.getBMICategory(0.5200000000000001d, (double) 0);
        java.lang.String str21 = weightHelper0.getCategory(2125.146002715296d, 1.5006249999999997E-9d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str24 = weightHelper0.getBMICategory(0.0d, 4.32506921330877E-83d);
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
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
    }

    @Test
    public void test1352() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1352");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(320000.0d, (double) (byte) 1);
        java.lang.String str15 = weightHelper0.getBMICategory(320000.0d, (double) (short) 10);
        java.lang.String str18 = weightHelper0.getBMICategory(1.3012164204918623E9d, 28070.194915356184d);
        java.lang.String str21 = weightHelper0.getBMICategory(2.857942574656973E-9d, 7.490071650708798E-91d);
        java.lang.String str24 = weightHelper0.getCategory(7.066624487560918E99d, 1.0546931338535656E-26d);
        java.lang.String str27 = weightHelper0.getCategory(5.873512680977473E79d, 3.6982248520710025E-6d);
        java.lang.String str30 = weightHelper0.getBMICategory(2.6162660052171167E173d, 2.633350300462211E8d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Underweight" + "'", str24, "Underweight");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Underweight" + "'", str27, "Underweight");
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "Underweight" + "'", str30, "Underweight");
    }

    @Test
    public void test1353() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1353");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        java.lang.String str6 = weightHelper0.getCategory((double) '#', (double) 1L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 10.0f, (double) 10.0f);
        double double12 = weightHelper0.calculateBMI(18705.66924805078d, (double) 'a');
        java.lang.String str15 = weightHelper0.getCategory(2.7040000000000006d, (double) (short) 0);
        java.lang.String str18 = weightHelper0.getCategory(9999999.999999998d, 9999.999999999998d);
        java.lang.String str21 = weightHelper0.getBMICategory(2.2518753906249978E19d, 0.9700000000000003d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 0.0027722042974172643d + "'", double12 == 0.0027722042974172643d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
    }

    @Test
    public void test1354() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1354");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        double double12 = weightHelper0.calculateBMI(100.0d, (double) 1L);
        double double15 = weightHelper0.calculateBMI(0.5200000000000001d, (double) (short) 10);
        java.lang.String str18 = weightHelper0.getBMICategory(0.7311616000000002d, 816.326530612245d);
        java.lang.String str21 = weightHelper0.getBMICategory((double) ' ', (double) (byte) 10);
        double double24 = weightHelper0.calculateBMI((double) 1.0f, (double) (short) 0);
        java.lang.String str27 = weightHelper0.getCategory(6.953009496727057E-101d, 0.0d);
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
    public void test1355() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1355");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        double double9 = weightHelper0.calculateBMI(3.908770064862504E10d, 3.246900796749102E20d);
        java.lang.String str12 = weightHelper0.getCategory(2.5583495150799463E11d, 7.22553206322641E-65d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 2125.146002715296d + "'", double9 == 2125.146002715296d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
    }

    @Test
    public void test1356() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1356");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        java.lang.String str6 = weightHelper0.getCategory((double) '4', (double) (short) 0);
        java.lang.String str9 = weightHelper0.getBMICategory(9.765625E-6d, 7.918367346938779d);
        double double12 = weightHelper0.calculateBMI(2.5583495150799464E7d, 100.0d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.5278483419965231E-9d + "'", double12 == 1.5278483419965231E-9d);
    }

    @Test
    public void test1357() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1357");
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
        java.lang.String str30 = weightHelper0.getBMICategory(0.1048576d, 1.2022116190208758E18d);
        java.lang.String str33 = weightHelper0.getBMICategory(1.870566924805078E8d, 3.391600700013331E-44d);
        java.lang.String str36 = weightHelper0.getBMICategory(0.0015278483419965225d, 3.698224852071007E-4d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertTrue("'" + double27 + "' != '" + 5.9016959171314085E-86d + "'", double27 == 5.9016959171314085E-86d);
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "Obese" + "'", str30, "Obese");
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "Underweight" + "'", str33, "Underweight");
        org.junit.Assert.assertEquals("'" + str36 + "' != '" + "Obese" + "'", str36, "Obese");
    }

    @Test
    public void test1358() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1358");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 1, (double) 10);
        java.lang.String str15 = weightHelper0.getCategory(1.0E-4d, (double) 10.0f);
        double double18 = weightHelper0.calculateBMI(14119.380624999989d, 7230926.271621583d);
        double double21 = weightHelper0.calculateBMI(4.62171496432066E18d, 3.473414548105796E166d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 362.71259919803975d + "'", double18 == 362.71259919803975d);
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 1.626111434246693E133d + "'", double21 == 1.626111434246693E133d);
    }

    @Test
    public void test1359() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1359");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(10.0d, 18705.66924805078d);
        java.lang.String str12 = weightHelper0.getBMICategory((double) 1L, 350000.0d);
        java.lang.String str15 = weightHelper0.getCategory(0.7311616000000002d, 8.16326530612245E-8d);
        double double18 = weightHelper0.calculateBMI(55485.98803698586d, 1.9418335126293247E21d);
        java.lang.String str21 = weightHelper0.getCategory(4.28563822001047E29d, 1.178894265244995E171d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 6.307326953817051E15d + "'", double18 == 6.307326953817051E15d);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
    }

    @Test
    public void test1360() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1360");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI((double) (short) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) (byte) 100, (double) (short) 10);
        java.lang.String str12 = weightHelper0.getCategory(369.82248520710056d, (double) 10L);
        double double15 = weightHelper0.calculateBMI(976.5625d, (double) (byte) 10);
        java.lang.String str18 = weightHelper0.getBMICategory(2.944683879801998E11d, 1.3048213212910569E-37d);
        java.lang.String str21 = weightHelper0.getBMICategory(2.7683721890332596E24d, 8.16326530612245E-8d);
        java.lang.String str24 = weightHelper0.getBMICategory(5.345972853145602E-7d, 27040.000000000004d);
        double double27 = weightHelper0.calculateBMI(5.50822826956431E17d, 3.6308293324678805E162d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.1048576d + "'", double15 == 0.1048576d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertTrue("'" + double27 + "' != '" + 1.1966908647337494E131d + "'", double27 == 1.1966908647337494E131d);
    }

    @Test
    public void test1361() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1361");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory((double) '4', (double) (short) 0);
        double double9 = weightHelper0.calculateBMI((double) 1.0f, (double) '#');
        java.lang.String str12 = weightHelper0.getBMICategory((double) 1, 8.163265306122451d);
        java.lang.String str15 = weightHelper0.getCategory(3.670016E19d, (double) 0);
        java.lang.String str18 = weightHelper0.getBMICategory(1.0E-4d, 5.038746955216611E-151d);
        java.lang.Class<?> wildcardClass19 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 350000.0d + "'", double9 == 350000.0d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass19);
    }

    @Test
    public void test1362() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1362");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        java.lang.String str6 = weightHelper0.getBMICategory((double) 10L, (double) 100.0f);
        double double9 = weightHelper0.calculateBMI(1.0d, (double) 10.0f);
        double double12 = weightHelper0.calculateBMI(5.1784254523558475E26d, 3.4990206201747266E12d);
        java.lang.String str15 = weightHelper0.getBMICategory(2.1473619654141693E70d, 2.485034173386339E16d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Obese" + "'", str6, "Obese");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 100000.0d + "'", double9 == 100000.0d);
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.3048213212910569E-37d + "'", double12 == 1.3048213212910569E-37d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
    }

    @Test
    public void test1363() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1363");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getCategory((double) 1, (double) '4');
        java.lang.String str12 = weightHelper0.getCategory((double) (byte) 100, 0.07311616000000003d);
        double double15 = weightHelper0.calculateBMI((double) ' ', (double) 100L);
        java.lang.String str18 = weightHelper0.getBMICategory(52.0d, (double) 100L);
        java.lang.String str21 = weightHelper0.getCategory(3.908770064862507E-6d, 27040.000000000004d);
        java.lang.String str24 = weightHelper0.getBMICategory(0.5968666122448982d, 1.0E-4d);
        java.lang.String str27 = weightHelper0.getBMICategory(1.778149886956718E-77d, 1.1017236471597017E-136d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 976.5625d + "'", double15 == 976.5625d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Underweight" + "'", str24, "Underweight");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Obese" + "'", str27, "Obese");
    }

    @Test
    public void test1364() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1364");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        java.lang.String str9 = weightHelper0.getCategory((double) (byte) 1, (double) 0L);
        java.lang.String str12 = weightHelper0.getCategory((double) 1.0f, 1870566.9248050782d);
        java.lang.String str15 = weightHelper0.getBMICategory(0.7311616000000002d, 7.588744818790516E7d);
        double double18 = weightHelper0.calculateBMI(1.0741743412930342d, (double) (short) 1);
        java.lang.String str21 = weightHelper0.getBMICategory(1.8029247261338664E-20d, 0.010000000000000004d);
        double double24 = weightHelper0.calculateBMI(1.3048213212910569E-37d, (double) 100.0f);
        java.lang.String str27 = weightHelper0.getCategory(5.230526080057757E-13d, 0.0027722042974172643d);
        java.lang.String str30 = weightHelper0.getCategory(2125.146002715296d, 1.1397726448827905E49d);
        java.lang.Class<?> wildcardClass31 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 8666.633905981493d + "'", double18 == 8666.633905981493d);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 5.873512680977473E79d + "'", double24 == 5.873512680977473E79d);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Obese" + "'", str27, "Obese");
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "Obese" + "'", str30, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass31);
    }

    @Test
    public void test1365() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1365");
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
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str42 = weightHelper0.getBMICategory((double) 0.0f, 0.0d);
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
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.003200000000000001d + "'", double21 == 0.003200000000000001d);
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 3.4990206201747274E8d + "'", double24 == 3.4990206201747274E8d);
        org.junit.Assert.assertTrue("'" + double27 + "' != '" + 1.8029247261338664E-20d + "'", double27 == 1.8029247261338664E-20d);
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "Underweight" + "'", str30, "Underweight");
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "Underweight" + "'", str33, "Underweight");
        org.junit.Assert.assertEquals("'" + str36 + "' != '" + "Obese" + "'", str36, "Obese");
        org.junit.Assert.assertEquals("'" + str39 + "' != '" + "Underweight" + "'", str39, "Underweight");
    }

    @Test
    public void test1366() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1366");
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
        double double30 = weightHelper0.calculateBMI(1.0303509615323316E8d, 52.0d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 7.490071650708798E-91d + "'", double24 == 7.490071650708798E-91d);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Underweight" + "'", str27, "Underweight");
        org.junit.Assert.assertTrue("'" + double30 + "' != '" + 4.8981601669625416E-11d + "'", double30 == 4.8981601669625416E-11d);
    }

    @Test
    public void test1367() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1367");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 1, (double) 10);
        java.lang.String str15 = weightHelper0.getCategory(9309.47576718555d, (double) 100);
        double double18 = weightHelper0.calculateBMI(8.2960798258809655E183d, 3.2290024579909136E-213d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 0.0d + "'", double18 == 0.0d);
    }

    @Test
    public void test1368() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1368");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        java.lang.String str6 = weightHelper0.getCategory(5.689630136226775E-10d, 3.8049818981501697E-13d);
        double double9 = weightHelper0.calculateBMI(1.3066375964685249E44d, 152699.34080041456d);
        java.lang.String str12 = weightHelper0.getBMICategory(3.908770064862507E-6d, 0.0d);
        double double15 = weightHelper0.calculateBMI(1.3165579398293132E144d, 0.0d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Obese" + "'", str6, "Obese");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 8.943898497602011E-80d + "'", double9 == 8.943898497602011E-80d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.0d + "'", double15 == 0.0d);
    }

    @Test
    public void test1369() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1369");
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
        double double39 = weightHelper0.calculateBMI(1.2022116190208758E18d, 5.778367781401578E37d);
        double double42 = weightHelper0.calculateBMI(1.802924726133865E-8d, 1.870566924805078E8d);
        double double45 = weightHelper0.calculateBMI(3.246900796749102E20d, 5.999230786685234E-111d);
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
        org.junit.Assert.assertTrue("'" + double39 + "' != '" + 399800.50503395044d + "'", double39 == 399800.50503395044d);
        org.junit.Assert.assertTrue("'" + double42 + "' != '" + 5.754638688565151E27d + "'", double42 == 5.754638688565151E27d);
        org.junit.Assert.assertTrue("'" + double45 + "' != '" + 5.6905930591872946E-148d + "'", double45 == 5.6905930591872946E-148d);
    }

    @Test
    public void test1370() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1370");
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
        double double39 = weightHelper0.calculateBMI(1.2022116190208758E18d, 5.778367781401578E37d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str42 = weightHelper0.getCategory(0.0d, 1.4733291283212282E21d);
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
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.003200000000000001d + "'", double21 == 0.003200000000000001d);
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 3.4990206201747274E8d + "'", double24 == 3.4990206201747274E8d);
        org.junit.Assert.assertTrue("'" + double27 + "' != '" + 1.8029247261338664E-20d + "'", double27 == 1.8029247261338664E-20d);
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "Underweight" + "'", str30, "Underweight");
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "Underweight" + "'", str33, "Underweight");
        org.junit.Assert.assertEquals("'" + str36 + "' != '" + "Obese" + "'", str36, "Obese");
        org.junit.Assert.assertTrue("'" + double39 + "' != '" + 399800.50503395044d + "'", double39 == 399800.50503395044d);
    }

    @Test
    public void test1371() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1371");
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
        java.lang.String str30 = weightHelper0.getBMICategory(3.6982248520710055d, 1.117104038291527E-44d);
        java.lang.String str33 = weightHelper0.getBMICategory((double) 1, 0.07311616000000003d);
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
    public void test1372() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1372");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory(100.0d, 369.82248520710056d);
        java.lang.String str6 = weightHelper0.getCategory(1870566.9248050777d, 5.583831202533444E9d);
        double double9 = weightHelper0.calculateBMI(841.5737428992218d, 999999.9999999997d);
        java.lang.String str12 = weightHelper0.getCategory(187.0566924805079d, 0.0d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 14119.380624999989d + "'", double9 == 14119.380624999989d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
    }

    @Test
    public void test1373() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1373");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        java.lang.String str6 = weightHelper0.getBMICategory(1.0d, (double) (short) 10);
        java.lang.String str9 = weightHelper0.getCategory(0.9700000000000003d, (double) 100);
        java.lang.String str12 = weightHelper0.getCategory(3.4990206201747266E12d, 3.4990206201747266E12d);
        java.lang.String str15 = weightHelper0.getBMICategory(187.05669248050785d, 1.6314063326295201E-205d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Obese" + "'", str6, "Obese");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
    }

    @Test
    public void test1374() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1374");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 1.0f, 0.0d);
        java.lang.String str18 = weightHelper0.getCategory(999.9999999999998d, (double) 0);
        double double21 = weightHelper0.calculateBMI((double) (byte) 100, (double) 10);
        java.lang.String str24 = weightHelper0.getCategory(1.0380989243844737E19d, 3.1999999999999993E7d);
        java.lang.String str27 = weightHelper0.getCategory(1.5269934080041466E-7d, 9.22358759700933E-47d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 10.0d + "'", double21 == 10.0d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Underweight" + "'", str24, "Underweight");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Underweight" + "'", str27, "Underweight");
    }

    @Test
    public void test1375() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1375");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        java.lang.String str6 = weightHelper0.getCategory((double) '4', (double) (short) 0);
        java.lang.String str9 = weightHelper0.getBMICategory(9.765625E-6d, 7.918367346938779d);
        java.lang.String str12 = weightHelper0.getBMICategory(1.1130592235183502E42d, 2.5583495150799443E23d);
        double double15 = weightHelper0.calculateBMI(6.671354100293804E-41d, 0.10000000000000003d);
        java.lang.String str18 = weightHelper0.getCategory(187.05669248050785d, 1.5669569695048045E83d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 2.2468393161786995E83d + "'", double15 == 2.2468393161786995E83d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
    }

    @Test
    public void test1376() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1376");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        java.lang.String str6 = weightHelper0.getCategory((double) '#', (double) 1L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 10.0f, (double) 10.0f);
        double double12 = weightHelper0.calculateBMI(0.7311616000000002d, (double) 100);
        java.lang.String str15 = weightHelper0.getCategory(0.6343571179135915d, 816.326530612245d);
        double double18 = weightHelper0.calculateBMI(220734.6938775509d, 1870566.9248050777d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1870566.9248050782d + "'", double12 == 1870566.9248050782d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 0.38391232410668485d + "'", double18 == 0.38391232410668485d);
    }

    @Test
    public void test1377() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1377");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory((double) '4', (double) (short) 0);
        double double9 = weightHelper0.calculateBMI((double) 1.0f, (double) '#');
        java.lang.String str12 = weightHelper0.getBMICategory((double) 100, (double) 100.0f);
        java.lang.String str15 = weightHelper0.getBMICategory(52.0d, 976.5625d);
        double double18 = weightHelper0.calculateBMI(2.7040000000000006d, 1.0d);
        java.lang.String str21 = weightHelper0.getBMICategory(6.953009496727057E-101d, 5.345972853145602E-7d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 350000.0d + "'", double9 == 350000.0d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 1367.686705647561d + "'", double18 == 1367.686705647561d);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
    }

    @Test
    public void test1378() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1378");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        double double15 = weightHelper0.calculateBMI((double) '#', (double) (byte) 100);
        java.lang.String str18 = weightHelper0.getCategory((double) 1, (double) 100L);
        double double21 = weightHelper0.calculateBMI(4.141862773394946E-61d, 8.167835760036927E-22d);
        java.lang.String str24 = weightHelper0.getCategory(1.131431856107825E96d, (double) ' ');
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
    public void test1379() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1379");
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
        java.lang.Class<?> wildcardClass28 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.0d + "'", double15 == 0.0d);
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 8163265.30612245d + "'", double18 == 8163265.30612245d);
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 1.117104038291527E-48d + "'", double21 == 1.117104038291527E-48d);
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 1.2153549126237057E173d + "'", double24 == 1.2153549126237057E173d);
        org.junit.Assert.assertTrue("'" + double27 + "' != '" + 5.038746955216611E-151d + "'", double27 == 5.038746955216611E-151d);
        org.junit.Assert.assertNotNull(wildcardClass28);
    }

    @Test
    public void test1380() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1380");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 1.0f, 3.6982248520710055d);
        java.lang.String str9 = weightHelper0.getCategory(3.4990206201747266E12d, 5.1784254523558475E22d);
        java.lang.String str12 = weightHelper0.getCategory(3.246900796749102E20d, 909494.7017729285d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 36982.248520710054d + "'", double6 == 36982.248520710054d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
    }

    @Test
    public void test1381() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1381");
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
        java.lang.String str30 = weightHelper0.getCategory(1.8019158683881702E12d, 1.9418335126293247E21d);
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
    public void test1382() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1382");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        java.lang.String str6 = weightHelper0.getBMICategory((double) 10L, (double) 100.0f);
        double double9 = weightHelper0.calculateBMI(0.9700000000000003d, 976.5625d);
        java.lang.String str12 = weightHelper0.getCategory(1.8705669248050792E15d, 1.2243145300407937E25d);
        double double15 = weightHelper0.calculateBMI(2.9578301709822802E-291d, 173827.4543881453d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Obese" + "'", str6, "Obese");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 1.0379025401211599E7d + "'", double9 == 1.0379025401211599E7d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + Double.POSITIVE_INFINITY + "'", double15 == Double.POSITIVE_INFINITY);
    }

    @Test
    public void test1383() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1383");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory((double) '4', (double) (short) 0);
        double double9 = weightHelper0.calculateBMI((double) 1.0f, (double) '#');
        double double12 = weightHelper0.calculateBMI((double) '#', 0.9700000000000003d);
        double double15 = weightHelper0.calculateBMI(369.82248520710056d, 8.163265306122451d);
        java.lang.String str18 = weightHelper0.getBMICategory(8163265.30612245d, 2.857942574656973E-9d);
        double double21 = weightHelper0.calculateBMI(999999.9999999997d, 3.1999999999999993E7d);
        double double24 = weightHelper0.calculateBMI(1.8019158683881702E12d, 4.2656728951799765E-46d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 350000.0d + "'", double9 == 350000.0d);
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 7.918367346938779d + "'", double12 == 7.918367346938779d);
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.5968666122448982d + "'", double15 == 0.5968666122448982d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.3200000000000002d + "'", double21 == 0.3200000000000002d);
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 1.3137675470254314E-66d + "'", double24 == 1.3137675470254314E-66d);
    }

    @Test
    public void test1384() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1384");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory(999.9999999999998d, (double) (short) 100);
        java.lang.String str12 = weightHelper0.getBMICategory(5.230526080057757E-13d, 100000.0d);
        java.lang.String str15 = weightHelper0.getCategory(9999.999999999998d, 2.2301240395692026E-5d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
    }

    @Test
    public void test1385() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1385");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        double double9 = weightHelper0.calculateBMI((double) '4', 0.7311616000000002d);
        java.lang.String str12 = weightHelper0.getBMICategory(1.0E12d, 1.0E-4d);
        java.lang.String str15 = weightHelper0.getCategory(369822.4852071004d, (double) 'a');
        java.lang.String str18 = weightHelper0.getBMICategory(976.5625d, 2.7040000000000006d);
        java.lang.String str21 = weightHelper0.getCategory(8.993710407750416E43d, 1.0E9d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 2.7040000000000006d + "'", double9 == 2.7040000000000006d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
    }

    @Test
    public void test1386() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1386");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        double double12 = weightHelper0.calculateBMI(100.0d, (double) 1L);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 'a', 0.0d);
        java.lang.String str18 = weightHelper0.getCategory(3.4990206201747237E24d, 0.003200000000000001d);
        java.lang.String str21 = weightHelper0.getCategory(1.3066375964685249E44d, 4.177403013214351E18d);
        java.lang.String str24 = weightHelper0.getCategory(81632.65306122448d, 1.5538251515789195E34d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.0d + "'", double12 == 1.0d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
    }

    @Test
    public void test1387() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1387");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        java.lang.String str6 = weightHelper0.getCategory((double) '#', (double) 1L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 10.0f, (double) 10.0f);
        double double12 = weightHelper0.calculateBMI(8163265.30612245d, (double) 10.0f);
        java.lang.String str15 = weightHelper0.getBMICategory(0.7311616000000002d, 3.6982248520710055d);
        java.lang.String str18 = weightHelper0.getBMICategory((double) 100.0f, (double) '#');
        java.lang.String str21 = weightHelper0.getBMICategory(1526.993408004146d, 791.8367346938777d);
        java.lang.String str24 = weightHelper0.getBMICategory(9.890737833830879E138d, 1.2153549126237056E177d);
        java.lang.String str27 = weightHelper0.getCategory(999.9999999999998d, 4.912015054012797E13d);
        double double30 = weightHelper0.calculateBMI(2.7683721890332596E24d, 2.1473619654141693E70d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.5006249999999997E-9d + "'", double12 == 1.5006249999999997E-9d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Underweight" + "'", str24, "Underweight");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Obese" + "'", str27, "Obese");
        org.junit.Assert.assertTrue("'" + double30 + "' != '" + 2.8019236770018786E25d + "'", double30 == 2.8019236770018786E25d);
    }

    @Test
    public void test1388() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1388");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory(320000.0d, (double) '4');
        java.lang.String str15 = weightHelper0.getBMICategory(976.5625d, 0.0d);
        java.lang.String str18 = weightHelper0.getBMICategory(350000.0d, 0.003200000000000001d);
        double double21 = weightHelper0.calculateBMI(1.3491723543310228E-36d, (double) (byte) 0);
        double double24 = weightHelper0.calculateBMI(7.944811378381919E-18d, (double) (byte) 100);
        java.lang.String str27 = weightHelper0.getCategory(0.6343571179135915d, 1.1390014920609174E-34d);
        java.lang.String str30 = weightHelper0.getCategory(0.5968666122448982d, 2.2301240395692026E-5d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.0d + "'", double21 == 0.0d);
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 1.5842832049527613E40d + "'", double24 == 1.5842832049527613E40d);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Underweight" + "'", str27, "Underweight");
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "Underweight" + "'", str30, "Underweight");
    }

    @Test
    public void test1389() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1389");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        java.lang.String str9 = weightHelper0.getCategory(1.5006249999999997E-9d, (double) (byte) 1);
        java.lang.String str12 = weightHelper0.getCategory((double) 10L, (double) 0L);
        java.lang.String str15 = weightHelper0.getBMICategory(2.402076039814884E92d, 2.485034173386339E16d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
    }

    @Test
    public void test1390() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1390");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(10.0d, (double) (byte) 100);
        java.lang.String str15 = weightHelper0.getCategory((double) 'a', (double) (short) 100);
        double double18 = weightHelper0.calculateBMI(1.5006249999999997E-9d, 0.07311616000000003d);
        double double21 = weightHelper0.calculateBMI(1367.686705647561d, 1367.686705647561d);
        java.lang.String str24 = weightHelper0.getCategory(2.8011163836097028E-15d, 5.272871995220629E108d);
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
    public void test1391() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1391");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory(999.9999999999998d, (double) (short) 100);
        java.lang.String str12 = weightHelper0.getCategory((double) (byte) 10, 1.0d);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 10, 0.07311616000000003d);
        double double18 = weightHelper0.calculateBMI((double) 10L, (double) 10.0f);
        java.lang.String str21 = weightHelper0.getCategory(4.801999999999999E-9d, 0.0027722042974172643d);
        java.lang.String str24 = weightHelper0.getCategory(7.588744818790516E7d, 9.309475767185547E9d);
        java.lang.String str27 = weightHelper0.getCategory(5.873512680977473E79d, 4.62171496432066E18d);
        java.lang.String str30 = weightHelper0.getCategory(3.670016E19d, 9.999999999999994E7d);
        java.lang.String str33 = weightHelper0.getCategory(2.2405110922187E117d, 10628.122010840676d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 999.9999999999998d + "'", double18 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Underweight" + "'", str24, "Underweight");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Underweight" + "'", str27, "Underweight");
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "Underweight" + "'", str30, "Underweight");
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "Underweight" + "'", str33, "Underweight");
    }

    @Test
    public void test1392() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1392");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 1, (double) 10);
        double double15 = weightHelper0.calculateBMI(27040.000000000004d, 369.82248520710056d);
        double double18 = weightHelper0.calculateBMI(8.163265306122447E8d, 0.10000000000000003d);
        double double21 = weightHelper0.calculateBMI(1.0000000000000003E-4d, (double) 100L);
        java.lang.String str24 = weightHelper0.getBMICategory(2.868457631968686E-84d, 1.1377271526897437E48d);
        double double27 = weightHelper0.calculateBMI(5.543439602326208E40d, (double) 'a');
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.005058012964672932d + "'", double15 == 0.005058012964672932d);
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 1.5006250000000012E-15d + "'", double18 == 1.5006250000000012E-15d);
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 9.999999999999992E13d + "'", double21 == 9.999999999999992E13d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertTrue("'" + double27 + "' != '" + 3.156553060528673E-76d + "'", double27 == 3.156553060528673E-76d);
    }

    @Test
    public void test1393() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1393");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        double double9 = weightHelper0.calculateBMI(1.0000000000000003E-4d, 1.8029247261338664E-20d);
        java.lang.String str12 = weightHelper0.getCategory(100.0d, 7.918367346938779d);
        java.lang.String str15 = weightHelper0.getBMICategory(2.3740091815923476E16d, 2.770653062505704E9d);
        java.lang.Class<?> wildcardClass16 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 1.802924726133865E-8d + "'", double9 == 1.802924726133865E-8d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass16);
    }

    @Test
    public void test1394() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1394");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.1161282624074647E-107d, 0.0d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 0.0d + "'", double3 == 0.0d);
    }

    @Test
    public void test1395() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1395");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        java.lang.String str6 = weightHelper0.getBMICategory((double) 10L, (double) 100.0f);
        java.lang.String str9 = weightHelper0.getCategory((double) (short) 10, (double) 0);
        java.lang.String str12 = weightHelper0.getCategory(187.05669248050785d, (double) (byte) 0);
        double double15 = weightHelper0.calculateBMI(0.003200000000000001d, 9.765625E-6d);
        double double18 = weightHelper0.calculateBMI(1.2066295650465105E34d, 1.0721980881908124E177d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Obese" + "'", str6, "Obese");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 9536.743164062493d + "'", double15 == 9536.743164062493d);
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 7.364225930734003E112d + "'", double18 == 7.364225930734003E112d);
    }

    @Test
    public void test1396() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1396");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory(320000.0d, (double) (short) 0);
        java.lang.String str12 = weightHelper0.getCategory((double) 1, (double) '4');
        java.lang.String str15 = weightHelper0.getBMICategory(350000.0d, (double) 0L);
        double double18 = weightHelper0.calculateBMI(0.07311616000000003d, 1.0000000000000003E-4d);
        java.lang.String str21 = weightHelper0.getCategory(0.0027722042974172643d, 1526.993408004146d);
        java.lang.String str24 = weightHelper0.getCategory(1.8029247261338664E-20d, 1.1377271526897437E48d);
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
    public void test1397() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1397");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        double double15 = weightHelper0.calculateBMI((double) '#', (double) (byte) 100);
        java.lang.String str18 = weightHelper0.getBMICategory(0.5200000000000001d, (double) 0);
        java.lang.String str21 = weightHelper0.getCategory(2125.146002715296d, 1.5006249999999997E-9d);
        java.lang.String str24 = weightHelper0.getCategory(1.2243145300407937E25d, 0.5200000000000001d);
        double double27 = weightHelper0.calculateBMI(0.09765625d, 2.850336528329479E-36d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 816.326530612245d + "'", double15 == 816.326530612245d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Underweight" + "'", str24, "Underweight");
        org.junit.Assert.assertTrue("'" + double27 + "' != '" + 2.988794475529612E-30d + "'", double27 == 2.988794475529612E-30d);
    }

    @Test
    public void test1398() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1398");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory((double) '4', (double) (short) 0);
        double double9 = weightHelper0.calculateBMI((double) 1.0f, (double) '#');
        java.lang.String str12 = weightHelper0.getBMICategory((double) 1, 8.163265306122451d);
        java.lang.String str15 = weightHelper0.getBMICategory(4.525256818225476E33d, 1.1015238847893782E-12d);
        java.lang.String str18 = weightHelper0.getCategory(5.6905930591872946E-148d, 1.5006249999999997E-6d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 350000.0d + "'", double9 == 350000.0d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
    }

    @Test
    public void test1399() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1399");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI((double) (short) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getBMICategory(999.9999999999998d, (double) (byte) 100);
        java.lang.String str12 = weightHelper0.getBMICategory((double) 10L, 0.7311616000000002d);
        double double15 = weightHelper0.calculateBMI((double) 100.0f, 7.918367346938779d);
        java.lang.Class<?> wildcardClass16 = weightHelper0.getClass();
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 7.918367346938779d + "'", double15 == 7.918367346938779d);
        org.junit.Assert.assertNotNull(wildcardClass16);
    }

    @Test
    public void test1400() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1400");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        java.lang.String str6 = weightHelper0.getBMICategory((double) (byte) 10, 100000.0d);
        java.lang.String str9 = weightHelper0.getCategory((double) (byte) 10, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory(1.1409156779083211E-83d, 4.306795244066032E83d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Obese" + "'", str6, "Obese");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
    }

    @Test
    public void test1401() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1401");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(10.0d, (double) (byte) 100);
        double double15 = weightHelper0.calculateBMI(0.07311616000000003d, (double) (byte) 0);
        double double18 = weightHelper0.calculateBMI((double) (byte) 1, 816.326530612245d);
        double double21 = weightHelper0.calculateBMI(2.5583495150799443E23d, 7.311616000000001E-6d);
        double double24 = weightHelper0.calculateBMI(1.0d, 3.337860107421876E25d);
        java.lang.Class<?> wildcardClass25 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.0d + "'", double15 == 0.0d);
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 8163265.30612245d + "'", double18 == 8163265.30612245d);
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 1.117104038291527E-48d + "'", double21 == 1.117104038291527E-48d);
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 3.337860107421876E29d + "'", double24 == 3.337860107421876E29d);
        org.junit.Assert.assertNotNull(wildcardClass25);
    }

    @Test
    public void test1402() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1402");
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
        double double36 = weightHelper0.calculateBMI(1.095971805735511E-85d, 9.309475767185547E9d);
        java.lang.String str39 = weightHelper0.getBMICategory(1.8705669248050792E15d, 1.0E9d);
        double double42 = weightHelper0.calculateBMI(3.2515588680152725E47d, 4.66169646152438E32d);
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
        org.junit.Assert.assertTrue("'" + double36 + "' != '" + 7.750441846009895E183d + "'", double36 == 7.750441846009895E183d);
        org.junit.Assert.assertEquals("'" + str39 + "' != '" + "Underweight" + "'", str39, "Underweight");
        org.junit.Assert.assertTrue("'" + double42 + "' != '" + 4.409209652753226E-59d + "'", double42 == 4.409209652753226E-59d);
    }

    @Test
    public void test1403() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1403");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getCategory((double) ' ', (double) 100);
        java.lang.String str18 = weightHelper0.getCategory(8.163265306122455E-16d, 4.7139706849105386E-76d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
    }

    @Test
    public void test1404() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1404");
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
        java.lang.String str30 = weightHelper0.getBMICategory(1.8449887838818836E125d, 7.467466806407135E-73d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.0d + "'", double15 == 0.0d);
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 8163265.30612245d + "'", double18 == 8163265.30612245d);
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.003200000000000001d + "'", double21 == 0.003200000000000001d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Underweight" + "'", str27, "Underweight");
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "Underweight" + "'", str30, "Underweight");
    }

    @Test
    public void test1405() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1405");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getCategory((double) 1, (double) '4');
        java.lang.String str12 = weightHelper0.getCategory((double) (byte) 100, 0.07311616000000003d);
        java.lang.String str15 = weightHelper0.getBMICategory(1.0d, (double) 'a');
        java.lang.String str18 = weightHelper0.getBMICategory(7.467466806407135E-73d, 8.251674381089638E-216d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
    }

    @Test
    public void test1406() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1406");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        double double9 = weightHelper0.calculateBMI((double) '4', 0.7311616000000002d);
        java.lang.String str12 = weightHelper0.getBMICategory(1.0E12d, 1.0E-4d);
        double double15 = weightHelper0.calculateBMI(3.4990206201747274E8d, 2.2073469387755106E-7d);
        java.lang.String str18 = weightHelper0.getBMICategory(1.0380989243844746E15d, 36982.248520710054d);
        java.lang.String str21 = weightHelper0.getBMICategory(0.7311616000000002d, 9309.47576718555d);
        java.lang.String str24 = weightHelper0.getBMICategory(7.213214636551769E8d, 2660.594714277693d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 2.7040000000000006d + "'", double9 == 2.7040000000000006d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 1.8029247261338664E-20d + "'", double15 == 1.8029247261338664E-20d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Underweight" + "'", str24, "Underweight");
    }

    @Test
    public void test1407() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1407");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(320000.0d, (double) (byte) 1);
        double double15 = weightHelper0.calculateBMI(1.0d, 2.5583495150799464E7d);
        double double18 = weightHelper0.calculateBMI(1.2153549126237057E173d, (double) 100L);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 2.5583495150799463E11d + "'", double15 == 2.5583495150799463E11d);
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 0.0d + "'", double18 == 0.0d);
    }

    @Test
    public void test1408() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1408");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(369.82248520710056d, (double) (short) 0);
        java.lang.String str6 = weightHelper0.getBMICategory((double) 100L, 0.0d);
        java.lang.String str9 = weightHelper0.getBMICategory(1.242326622058476E-11d, 100.0d);
        double double12 = weightHelper0.calculateBMI(3.391600700013331E-44d, 0.0d);
        java.lang.String str15 = weightHelper0.getBMICategory(5.272871995220629E108d, 2.743090284920927E114d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 0.0d + "'", double3 == 0.0d);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 0.0d + "'", double12 == 0.0d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
    }

    @Test
    public void test1409() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1409");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        double double9 = weightHelper0.calculateBMI(1.0000000000000003E-4d, 1.8029247261338664E-20d);
        double double12 = weightHelper0.calculateBMI(7.311616000000001E-6d, 1.0741743412930342d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str15 = weightHelper0.getCategory(0.0d, (double) 'a');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 1.802924726133865E-8d + "'", double9 == 1.802924726133865E-8d);
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 2.0093149942970325E14d + "'", double12 == 2.0093149942970325E14d);
    }

    @Test
    public void test1410() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1410");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory((double) 1L, (double) 10L);
        double double6 = weightHelper0.calculateBMI(100.0d, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(1.0d, 3.49902062017473d);
        java.lang.String str12 = weightHelper0.getBMICategory(4.288700076094618E-7d, 100.0d);
        java.lang.String str15 = weightHelper0.getCategory(1.3066375964685249E44d, 5.873512680977473E79d);
        java.lang.String str18 = weightHelper0.getBMICategory(36982.248520710054d, (double) '4');
        double double21 = weightHelper0.calculateBMI(1.3491723543310228E-36d, 0.0d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.0d + "'", double21 == 0.0d);
    }

    @Test
    public void test1411() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1411");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        double double9 = weightHelper0.calculateBMI(1.0000000000000003E-4d, 1.8029247261338664E-20d);
        java.lang.String str12 = weightHelper0.getCategory(100.0d, 7.918367346938779d);
        java.lang.String str15 = weightHelper0.getBMICategory(2.3740091815923476E16d, 2.770653062505704E9d);
        java.lang.String str18 = weightHelper0.getCategory(2.1473619654141693E70d, 1.0602770337881857E-33d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 1.802924726133865E-8d + "'", double9 == 1.802924726133865E-8d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
    }

    @Test
    public void test1412() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1412");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        double double12 = weightHelper0.calculateBMI(100.0d, (double) 1L);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 'a', 0.0d);
        java.lang.String str18 = weightHelper0.getCategory(3.4990206201747237E24d, 0.003200000000000001d);
        double double21 = weightHelper0.calculateBMI((double) 100L, 2.2073469387755106E-7d);
        java.lang.String str24 = weightHelper0.getCategory(3.1999999999999993E7d, 1.9418335126293247E21d);
        double double27 = weightHelper0.calculateBMI(5.6905930591872946E-148d, 2.7683721890332596E24d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.0d + "'", double12 == 1.0d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 2.2073469387755106E-7d + "'", double21 == 2.2073469387755106E-7d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertTrue("'" + double27 + "' != '" + Double.POSITIVE_INFINITY + "'", double27 == Double.POSITIVE_INFINITY);
    }

    @Test
    public void test1413() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1413");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        double double9 = weightHelper0.calculateBMI((double) '4', (double) 100);
        java.lang.String str12 = weightHelper0.getBMICategory(100000.0d, (double) 0L);
        double double15 = weightHelper0.calculateBMI(0.005058012964672932d, (double) (short) 100);
        java.lang.String str18 = weightHelper0.getCategory(4.7611907861170415E103d, 0.0d);
        java.lang.Class<?> wildcardClass19 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 369.82248520710056d + "'", double9 == 369.82248520710056d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 3.908770064862504E10d + "'", double15 == 3.908770064862504E10d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass19);
    }

    @Test
    public void test1414() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1414");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        double double12 = weightHelper0.calculateBMI(100.0d, (double) 1L);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 'a', 0.0d);
        java.lang.String str18 = weightHelper0.getCategory(3.4990206201747237E24d, 0.003200000000000001d);
        java.lang.String str21 = weightHelper0.getCategory(1.0E12d, 0.3200000000000002d);
        double double24 = weightHelper0.calculateBMI(2.944683879801998E11d, 1.2022116190208758E18d);
        java.lang.String str27 = weightHelper0.getBMICategory(3.2753992455819896E-96d, 3.473414548105796E166d);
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
    public void test1415() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1415");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        java.lang.String str6 = weightHelper0.getCategory((double) '#', (double) 1L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 10.0f, (double) 10.0f);
        double double12 = weightHelper0.calculateBMI(18705.66924805078d, (double) 'a');
        java.lang.String str15 = weightHelper0.getBMICategory((double) 1.0f, 791.8367346938777d);
        java.lang.String str18 = weightHelper0.getCategory(1801915.8683881708d, 6.308470793365274E-20d);
        java.lang.String str21 = weightHelper0.getCategory((double) (short) 100, 1870566.9248050777d);
        java.lang.Class<?> wildcardClass22 = weightHelper0.getClass();
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 0.0027722042974172643d + "'", double12 == 0.0027722042974172643d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass22);
    }

    @Test
    public void test1416() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1416");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        java.lang.String str9 = weightHelper0.getCategory((double) (byte) 1, (double) 0L);
        java.lang.String str12 = weightHelper0.getCategory((double) 1.0f, 1870566.9248050782d);
        java.lang.String str15 = weightHelper0.getBMICategory(0.7311616000000002d, 7.588744818790516E7d);
        java.lang.String str18 = weightHelper0.getCategory(3.908770064862504E10d, 8.163265306122451d);
        double double21 = weightHelper0.calculateBMI(731.1615999999997d, 1.3165579398293132E144d);
        java.lang.String str24 = weightHelper0.getBMICategory(9.309475767185547E9d, 39725.382444268995d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 2.462709736834231E142d + "'", double21 == 2.462709736834231E142d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Underweight" + "'", str24, "Underweight");
    }

    @Test
    public void test1417() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1417");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        double double15 = weightHelper0.calculateBMI((double) '#', (double) (byte) 100);
        java.lang.String str18 = weightHelper0.getCategory((double) 1, (double) 100L);
        java.lang.String str21 = weightHelper0.getBMICategory((double) (byte) 10, (double) 10.0f);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str24 = weightHelper0.getBMICategory(0.0d, 9309.47576718555d);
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
    }

    @Test
    public void test1418() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1418");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory((double) 1L, (double) 10L);
        double double6 = weightHelper0.calculateBMI(100.0d, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(1.0d, 3.49902062017473d);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str12 = weightHelper0.getBMICategory(0.0d, 2.8827113601734603E300d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height must be > 0 to calculate BMI");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
    }

    @Test
    public void test1419() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1419");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 'a', (double) (byte) 1);
        double double18 = weightHelper0.calculateBMI((double) 10L, (double) 100L);
        double double21 = weightHelper0.calculateBMI((double) 1.0f, 2.7040000000000006d);
        java.lang.String str24 = weightHelper0.getCategory(8.163265306122451d, 2.857942574656973E-9d);
        java.lang.String str27 = weightHelper0.getBMICategory(9.999999999999992E13d, 2.052384862662374E-5d);
        double double30 = weightHelper0.calculateBMI(2.2301240395692026E-5d, 5.103778362223902E86d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 9999.999999999998d + "'", double18 == 9999.999999999998d);
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 27040.000000000004d + "'", double21 == 27040.000000000004d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Underweight" + "'", str24, "Underweight");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Underweight" + "'", str27, "Underweight");
        org.junit.Assert.assertTrue("'" + double30 + "' != '" + 1.0262041531876608E100d + "'", double30 == 1.0262041531876608E100d);
    }

    @Test
    public void test1420() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1420");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        double double12 = weightHelper0.calculateBMI((double) 10L, (double) (short) 10);
        java.lang.String str15 = weightHelper0.getBMICategory(9999.999999999998d, 0.0d);
        double double18 = weightHelper0.calculateBMI(350000.0d, 2.7040000000000006d);
        double double21 = weightHelper0.calculateBMI(0.13864479285553924d, 5.272871995220629E108d);
        double double24 = weightHelper0.calculateBMI((double) 10.0f, 3.4734145481057967E164d);
        double double27 = weightHelper0.calculateBMI(1.626111434246693E133d, 1.7357843516277518E11d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 999.9999999999998d + "'", double12 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 2.2073469387755106E-7d + "'", double18 == 2.2073469387755106E-7d);
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 2.743090284920927E114d + "'", double21 == 2.743090284920927E114d);
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 3.473414548105796E166d + "'", double24 == 3.473414548105796E166d);
        org.junit.Assert.assertTrue("'" + double27 + "' != '" + 6.564401885501823E-252d + "'", double27 == 6.564401885501823E-252d);
    }

    @Test
    public void test1421() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1421");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        java.lang.String str6 = weightHelper0.getBMICategory((double) 10L, (double) 100.0f);
        double double9 = weightHelper0.calculateBMI(7.30343560673393E59d, 320000.0d);
        java.lang.String str12 = weightHelper0.getCategory(6.1771067177200626E-58d, 1.5538251515789195E34d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Obese" + "'", str6, "Obese");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 5.999230786685234E-111d + "'", double9 == 5.999230786685234E-111d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
    }

    @Test
    public void test1422() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1422");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory(320000.0d, (double) (short) 0);
        java.lang.String str12 = weightHelper0.getCategory((double) 1, (double) '4');
        java.lang.String str15 = weightHelper0.getCategory(0.5200000000000001d, (double) 1.0f);
        java.lang.String str18 = weightHelper0.getBMICategory(9999.999999999998d, 27040.000000000004d);
        double double21 = weightHelper0.calculateBMI(2.005837838722136E-77d, 1.3171339644362867E-19d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 3.273695711319816E138d + "'", double21 == 3.273695711319816E138d);
    }

    @Test
    public void test1423() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1423");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getBMICategory(8.163265306122451d, 999.9999999999998d);
        double double15 = weightHelper0.calculateBMI(27040.000000000004d, (double) 0);
        java.lang.String str18 = weightHelper0.getBMICategory(1526.993408004146d, 0.5200000000000001d);
        java.lang.String str21 = weightHelper0.getCategory((double) (byte) 10, (double) 1.0f);
        java.lang.String str24 = weightHelper0.getBMICategory(7.066624487560918E99d, 2.633350300462211E8d);
        java.lang.Class<?> wildcardClass25 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.0d + "'", double15 == 0.0d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Underweight" + "'", str24, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass25);
    }

    @Test
    public void test1424() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1424");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        java.lang.String str6 = weightHelper0.getCategory((double) '#', (double) 1L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 10.0f, (double) 10.0f);
        double double12 = weightHelper0.calculateBMI(0.7311616000000002d, (double) 100);
        java.lang.String str15 = weightHelper0.getBMICategory((double) '#', 1.5006249999999997E-9d);
        double double18 = weightHelper0.calculateBMI(1.2153549126237057E173d, 2.3740091815923526E-5d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1870566.9248050782d + "'", double12 == 1870566.9248050782d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 0.0d + "'", double18 == 0.0d);
    }

    @Test
    public void test1425() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1425");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        double double12 = weightHelper0.calculateBMI(100.0d, (double) 1L);
        double double15 = weightHelper0.calculateBMI(0.5200000000000001d, (double) (short) 10);
        java.lang.String str18 = weightHelper0.getBMICategory(0.7311616000000002d, 816.326530612245d);
        java.lang.String str21 = weightHelper0.getBMICategory(4.160039073811791E-17d, 1.2243145300407937E25d);
        java.lang.String str24 = weightHelper0.getBMICategory(5.580526961579016E8d, 2.857942574656973E-9d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.0d + "'", double12 == 1.0d);
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 369822.4852071004d + "'", double15 == 369822.4852071004d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Underweight" + "'", str24, "Underweight");
    }

    @Test
    public void test1426() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1426");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        java.lang.String str9 = weightHelper0.getCategory((double) (byte) 1, (double) 0L);
        java.lang.String str12 = weightHelper0.getCategory((double) 1.0f, 1870566.9248050782d);
        java.lang.String str15 = weightHelper0.getBMICategory(0.7311616000000002d, 7.588744818790516E7d);
        double double18 = weightHelper0.calculateBMI(1.0741743412930342d, (double) (short) 1);
        java.lang.String str21 = weightHelper0.getBMICategory(1.8029247261338664E-20d, 0.010000000000000004d);
        java.lang.String str24 = weightHelper0.getBMICategory(261.9254307460818d, 0.0d);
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
    public void test1427() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1427");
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
        double double30 = weightHelper0.calculateBMI(731161.6000000001d, 1.0380989243844746E15d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.0d + "'", double15 == 0.0d);
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 8163265.30612245d + "'", double18 == 8163265.30612245d);
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.003200000000000001d + "'", double21 == 0.003200000000000001d);
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 3.4990206201747274E8d + "'", double24 == 3.4990206201747274E8d);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Underweight" + "'", str27, "Underweight");
        org.junit.Assert.assertTrue("'" + double30 + "' != '" + 1.9418335126293264E7d + "'", double30 == 1.9418335126293264E7d);
    }

    @Test
    public void test1428() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1428");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI((double) (short) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100L, 0.07311616000000003d);
        double double12 = weightHelper0.calculateBMI(2.052384862662374E-5d, (double) 0);
        double double15 = weightHelper0.calculateBMI(36982.248520710054d, 9.999999999999994E7d);
        java.lang.String str18 = weightHelper0.getBMICategory(2.092637148606185E50d, 3.6982248520710025E-6d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 0.0d + "'", double12 == 0.0d);
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 731.1615999999997d + "'", double15 == 731.1615999999997d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
    }

    @Test
    public void test1429() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1429");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        double double12 = weightHelper0.calculateBMI(100.0d, (double) 1L);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 'a', 0.0d);
        java.lang.String str18 = weightHelper0.getCategory(3.4990206201747237E24d, 0.003200000000000001d);
        double double21 = weightHelper0.calculateBMI(2.264290939457275d, 3.6982248520710025E-6d);
        java.lang.String str24 = weightHelper0.getBMICategory(2.558349515079947E-23d, 100.0d);
        java.lang.Class<?> wildcardClass25 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.0d + "'", double12 == 1.0d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.007213214636551766d + "'", double21 == 0.007213214636551766d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass25);
    }

    @Test
    public void test1430() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1430");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 100, (double) '#');
        java.lang.String str18 = weightHelper0.getCategory(350000.0d, 0.07311616000000003d);
        java.lang.String str21 = weightHelper0.getCategory(4.160039073811791E-17d, 5.345972853145602E-7d);
        double double24 = weightHelper0.calculateBMI(6.0890393242098075E-71d, 18705.66924805078d);
        java.lang.String str27 = weightHelper0.getBMICategory(3499020.620174727d, 4.306795244066032E83d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 5.045168706415107E148d + "'", double24 == 5.045168706415107E148d);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Obese" + "'", str27, "Obese");
    }

    @Test
    public void test1431() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1431");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory((double) '4', (double) (short) 0);
        java.lang.String str9 = weightHelper0.getCategory((double) 100L, (double) 10);
        java.lang.String str12 = weightHelper0.getCategory((double) 10L, 0.0d);
        java.lang.String str15 = weightHelper0.getCategory((double) (short) 1, (double) (byte) 0);
        double double18 = weightHelper0.calculateBMI(9.765625E-6d, 350000.0d);
        double double21 = weightHelper0.calculateBMI(36982.248520710054d, 9.765625E-6d);
        double double24 = weightHelper0.calculateBMI(1.870566924805078E8d, 2.2073469387755106E-7d);
        // The following exception was thrown during execution in test generation
        try {
            double double27 = weightHelper0.calculateBMI((-1.0d), 8.167835760036932E-22d);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Height and weight must be >= 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 3.670016E19d + "'", double18 == 3.670016E19d);
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 7.140250000000002E-11d + "'", double21 == 7.140250000000002E-11d);
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 6.308470793365274E-20d + "'", double24 == 6.308470793365274E-20d);
    }

    @Test
    public void test1432() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1432");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 'a', (double) (byte) 1);
        double double18 = weightHelper0.calculateBMI((double) 10L, (double) 100L);
        java.lang.String str21 = weightHelper0.getCategory(2.264290939457275d, 1.0721980881908124E177d);
        java.lang.String str24 = weightHelper0.getBMICategory(0.003200000000000001d, 0.0d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 9999.999999999998d + "'", double18 == 9999.999999999998d);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Underweight" + "'", str24, "Underweight");
    }

    @Test
    public void test1433() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1433");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 'a', (double) (byte) 1);
        double double18 = weightHelper0.calculateBMI((double) 10L, (double) 100L);
        java.lang.String str21 = weightHelper0.getCategory((double) ' ', 0.0d);
        java.lang.String str24 = weightHelper0.getBMICategory(4.62171496432066E18d, 1.802924726133865E-8d);
        java.lang.String str27 = weightHelper0.getCategory(3.838396967903697E7d, 287.223608245714d);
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
    public void test1434() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1434");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI((double) (short) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) (byte) 100, (double) (short) 10);
        java.lang.String str12 = weightHelper0.getCategory(369.82248520710056d, (double) 10L);
        java.lang.String str15 = weightHelper0.getBMICategory((double) '4', 8.163265306122447E8d);
        java.lang.String str18 = weightHelper0.getCategory(4.49702797099099E-9d, 9.765625E-6d);
        double double21 = weightHelper0.calculateBMI(1.178894265244995E171d, 28070.194915356184d);
        java.lang.String str24 = weightHelper0.getCategory(3.6982248520710025E-6d, 1.5006249999999997E-9d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.0d + "'", double21 == 0.0d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
    }

    @Test
    public void test1435() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1435");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getBMICategory(369822.4852071004d, 1.0741743412930342d);
        java.lang.String str12 = weightHelper0.getCategory(3.6982248520710025E-6d, 9.309475767185547E9d);
        java.lang.String str15 = weightHelper0.getCategory(5.143270786671406E-165d, 5.778367781401578E37d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
    }

    @Test
    public void test1436() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1436");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI((double) (short) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) (byte) 100, (double) (short) 10);
        java.lang.String str12 = weightHelper0.getCategory(369.82248520710056d, (double) 10L);
        double double15 = weightHelper0.calculateBMI(976.5625d, (double) (byte) 10);
        java.lang.String str18 = weightHelper0.getBMICategory(2.944683879801998E11d, 1.3048213212910569E-37d);
        java.lang.String str21 = weightHelper0.getCategory(791.8367346938777d, 0.005058012964672932d);
        java.lang.String str24 = weightHelper0.getCategory(1.0E12d, 9309.47576718555d);
        java.lang.String str27 = weightHelper0.getCategory(9.999999999999994E7d, 3.6271259919803945E-4d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.1048576d + "'", double15 == 0.1048576d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Underweight" + "'", str24, "Underweight");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Underweight" + "'", str27, "Underweight");
    }

    @Test
    public void test1437() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1437");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getBMICategory(320000.0d, (double) 10.0f);
        double double12 = weightHelper0.calculateBMI(9309.47576718555d, (double) '4');
        double double15 = weightHelper0.calculateBMI(8666.633905981493d, 4.7139706849105386E-76d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 0.006000022680560083d + "'", double12 == 0.006000022680560083d);
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 6.27604392178804E-80d + "'", double15 == 6.27604392178804E-80d);
    }

    @Test
    public void test1438() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1438");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory(7.311616000000001E-6d, 3.4734145481057965E168d);
        java.lang.String str15 = weightHelper0.getBMICategory(9999999.999999998d, 0.0d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
    }

    @Test
    public void test1439() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1439");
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
        java.lang.String str33 = weightHelper0.getCategory(2.2301240395692026E-5d, 1.0000000000000003E-4d);
        java.lang.String str36 = weightHelper0.getCategory(1.5913157778326414E102d, 9999.999999999998d);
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
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "Obese" + "'", str33, "Obese");
        org.junit.Assert.assertEquals("'" + str36 + "' != '" + "Underweight" + "'", str36, "Underweight");
    }

    @Test
    public void test1440() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1440");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI(1870566.9248050784d, 1.0d);
        double double9 = weightHelper0.calculateBMI((double) 100.0f, 350000.0d);
        java.lang.String str12 = weightHelper0.getBMICategory(3.391600700013331E-44d, 5.540693623171629E-11d);
        double double15 = weightHelper0.calculateBMI(816.326530612245d, 1.8019158683881702E12d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 2.857942574656973E-9d + "'", double6 == 2.857942574656973E-9d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 350000.0d + "'", double9 == 350000.0d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 2.7039999999999966E10d + "'", double15 == 2.7039999999999966E10d);
    }

    @Test
    public void test1441() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1441");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        double double9 = weightHelper0.calculateBMI((double) '4', (double) 100);
        java.lang.String str12 = weightHelper0.getCategory((double) '4', 320000.0d);
        double double15 = weightHelper0.calculateBMI(1.855838939961853E176d, 2.857942574656973E-9d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 369.82248520710056d + "'", double9 == 369.82248520710056d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.0d + "'", double15 == 0.0d);
    }

    @Test
    public void test1442() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1442");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(10.0d, (double) (byte) 100);
        double double15 = weightHelper0.calculateBMI(0.07311616000000003d, (double) (byte) 0);
        double double18 = weightHelper0.calculateBMI((double) (byte) 1, 816.326530612245d);
        java.lang.String str21 = weightHelper0.getCategory(3.4990206201747266E12d, 0.006000022680560083d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.0d + "'", double15 == 0.0d);
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 8163265.30612245d + "'", double18 == 8163265.30612245d);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
    }

    @Test
    public void test1443() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1443");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        double double9 = weightHelper0.calculateBMI((double) (short) 100, (double) 0.0f);
        double double12 = weightHelper0.calculateBMI(3.670016E19d, 2.052384862662374E-5d);
        double double15 = weightHelper0.calculateBMI(1.5269934080041466E-7d, 8.163265306122454E-14d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 0.0d + "'", double9 == 0.0d);
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.5237821702778677E-40d + "'", double12 == 1.5237821702778677E-40d);
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 35009.7965395479d + "'", double15 == 35009.7965395479d);
    }

    @Test
    public void test1444() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1444");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(320000.0d, (double) (byte) 1);
        java.lang.String str15 = weightHelper0.getCategory(3.4990206201747274E8d, (double) 100);
        java.lang.String str18 = weightHelper0.getCategory(1.0E-4d, 10.0d);
        double double21 = weightHelper0.calculateBMI(1.0d, 1.117104038291527E-48d);
        java.lang.String str24 = weightHelper0.getCategory((double) (byte) 100, 2.2468393161786995E83d);
        java.lang.String str27 = weightHelper0.getCategory(0.005345972853145605d, 5.778367781401578E37d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 1.117104038291527E-44d + "'", double21 == 1.117104038291527E-44d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Obese" + "'", str27, "Obese");
    }

    @Test
    public void test1445() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1445");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        double double12 = weightHelper0.calculateBMI(100.0d, (double) 1L);
        double double15 = weightHelper0.calculateBMI(0.5200000000000001d, (double) (short) 10);
        java.lang.String str18 = weightHelper0.getBMICategory(0.7311616000000002d, 816.326530612245d);
        java.lang.String str21 = weightHelper0.getBMICategory((double) ' ', (double) (byte) 10);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str24 = weightHelper0.getBMICategory(0.0d, 7.311616000000001E-6d);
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
    }

    @Test
    public void test1446() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1446");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        java.lang.String str6 = weightHelper0.getCategory((double) '#', (double) 1L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 10.0f, (double) 10.0f);
        double double12 = weightHelper0.calculateBMI(8163265.30612245d, (double) 10.0f);
        java.lang.String str15 = weightHelper0.getBMICategory(0.7311616000000002d, 3.6982248520710055d);
        java.lang.String str18 = weightHelper0.getBMICategory((double) 100.0f, (double) '#');
        java.lang.String str21 = weightHelper0.getBMICategory(1526.993408004146d, 791.8367346938777d);
        java.lang.String str24 = weightHelper0.getBMICategory(9.890737833830879E138d, 1.2153549126237056E177d);
        java.lang.String str27 = weightHelper0.getCategory(1.8048281821935056E14d, 5.038746955216611E-151d);
        double double30 = weightHelper0.calculateBMI(1.5913157778326414E102d, 7.206001249999986E25d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.5006249999999997E-9d + "'", double12 == 1.5006249999999997E-9d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Underweight" + "'", str21, "Underweight");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Underweight" + "'", str24, "Underweight");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Underweight" + "'", str27, "Underweight");
        org.junit.Assert.assertTrue("'" + double30 + "' != '" + 2.8456507365145154E-175d + "'", double30 == 2.8456507365145154E-175d);
    }

    @Test
    public void test1447() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1447");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        java.lang.String str9 = weightHelper0.getCategory((double) (byte) 1, (double) 0L);
        double double12 = weightHelper0.calculateBMI(999999.9999999997d, 8.16326530612245E-8d);
        double double15 = weightHelper0.calculateBMI(369.82248520710056d, 4.761190786117038E111d);
        java.lang.String str18 = weightHelper0.getCategory(8.732872643376933E156d, 3.810968853561786E-60d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 8.163265306122455E-16d + "'", double12 == 8.163265306122455E-16d);
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 3.481199873082593E110d + "'", double15 == 3.481199873082593E110d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
    }

    @Test
    public void test1448() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1448");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI((double) 10L, 0.0d);
        java.lang.String str9 = weightHelper0.getCategory(1.5006249999999997E-9d, (double) (byte) 1);
        java.lang.String str12 = weightHelper0.getCategory((double) 10L, (double) 0L);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 10.0f, 8.163265306122451d);
        java.lang.String str18 = weightHelper0.getBMICategory((double) 'a', (double) '#');
        double double21 = weightHelper0.calculateBMI(Double.POSITIVE_INFINITY, 1.802924726133865E-8d);
        java.lang.Class<?> wildcardClass22 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 0.0d + "'", double6 == 0.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.0d + "'", double21 == 0.0d);
        org.junit.Assert.assertNotNull(wildcardClass22);
    }

    @Test
    public void test1449() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1449");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        double double9 = weightHelper0.calculateBMI((double) '4', (double) 100);
        java.lang.String str12 = weightHelper0.getBMICategory(100000.0d, (double) 0L);
        double double15 = weightHelper0.calculateBMI(0.005058012964672932d, (double) (short) 100);
        java.lang.String str18 = weightHelper0.getCategory(4.7611907861170415E103d, 0.0d);
        double double21 = weightHelper0.calculateBMI(3.0197005472730016E-50d, (double) '#');
        java.lang.String str24 = weightHelper0.getCategory(1.1130592235183502E42d, Double.POSITIVE_INFINITY);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 369.82248520710056d + "'", double9 == 369.82248520710056d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 3.908770064862504E10d + "'", double15 == 3.908770064862504E10d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 3.838312134308439E104d + "'", double21 == 3.838312134308439E104d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
    }

    @Test
    public void test1450() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1450");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory(320000.0d, (double) '4');
        java.lang.String str15 = weightHelper0.getBMICategory(976.5625d, 0.0d);
        java.lang.String str18 = weightHelper0.getBMICategory(350000.0d, 0.003200000000000001d);
        java.lang.String str21 = weightHelper0.getBMICategory(1.5006249999999997E-9d, 2.770653062505704E9d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
    }

    @Test
    public void test1451() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1451");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 1.0f, 0.0d);
        java.lang.String str18 = weightHelper0.getCategory(999.9999999999998d, (double) 0);
        double double21 = weightHelper0.calculateBMI(369.82248520710056d, 10.0d);
        double double24 = weightHelper0.calculateBMI(1.178894265244995E171d, 4.8960774286086514E-208d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.7311616000000002d + "'", double21 == 0.7311616000000002d);
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 0.0d + "'", double24 == 0.0d);
    }

    @Test
    public void test1452() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1452");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory(999.9999999999998d, (double) (short) 100);
        java.lang.String str12 = weightHelper0.getBMICategory(4.49702797099099E-9d, (double) (short) 1);
        double double15 = weightHelper0.calculateBMI(3.908770064862507E-6d, 8.2960798258809655E183d);
        java.lang.String str18 = weightHelper0.getBMICategory(2.7040000000000006d, 2.005837838722136E-77d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 5.429910546644973E198d + "'", double15 == 5.429910546644973E198d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
    }

    @Test
    public void test1453() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1453");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        java.lang.String str6 = weightHelper0.getCategory((double) '4', (double) (short) 0);
        double double9 = weightHelper0.calculateBMI((double) '4', 1.0d);
        double double12 = weightHelper0.calculateBMI(2.857942574656973E-9d, (double) 1);
        double double15 = weightHelper0.calculateBMI(5.754638688565151E27d, (double) (byte) 100);
        java.lang.String str18 = weightHelper0.getBMICategory(1.0546931338535656E-26d, 1.8019158683881721E-6d);
        double double21 = weightHelper0.calculateBMI(1.1390014920609174E-34d, 3.273695711319816E138d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 3.6982248520710055d + "'", double9 == 3.6982248520710055d);
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 1.2243145300407938E21d + "'", double12 == 1.2243145300407938E21d);
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 3.0197005472730016E-50d + "'", double15 == 3.0197005472730016E-50d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 2.523421061110615E210d + "'", double21 == 2.523421061110615E210d);
    }

    @Test
    public void test1454() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1454");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getCategory(369.82248520710056d, (double) 100.0f);
        double double6 = weightHelper0.calculateBMI(1870566.9248050784d, 1.0d);
        double double9 = weightHelper0.calculateBMI((double) '#', 220734.6938775509d);
        java.lang.String str12 = weightHelper0.getCategory((double) (byte) 1, (double) (byte) 10);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 2.857942574656973E-9d + "'", double6 == 2.857942574656973E-9d);
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 1801915.8683881708d + "'", double9 == 1801915.8683881708d);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
    }

    @Test
    public void test1455() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1455");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory((double) '4', (double) (short) 0);
        double double9 = weightHelper0.calculateBMI(976.5625d, 4.288700076094618E-7d);
        double double12 = weightHelper0.calculateBMI(1526.993408004146d, 1.3066375964685249E44d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 4.49702797099099E-9d + "'", double9 == 4.49702797099099E-9d);
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 5.6037767594026526E41d + "'", double12 == 5.6037767594026526E41d);
    }

    @Test
    public void test1456() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1456");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(10.0d, (double) (byte) 100);
        double double15 = weightHelper0.calculateBMI(0.07311616000000003d, (double) (byte) 0);
        java.lang.String str18 = weightHelper0.getCategory(8163265.30612245d, (double) 100);
        java.lang.String str21 = weightHelper0.getCategory(100000.0d, (double) (short) 0);
        java.lang.String str24 = weightHelper0.getCategory(2.558349515079947E-23d, 100000.0d);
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
    public void test1457() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1457");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(320000.0d, (double) (byte) 1);
        java.lang.String str15 = weightHelper0.getCategory(3.4990206201747274E8d, (double) 100);
        java.lang.String str18 = weightHelper0.getBMICategory(5.345972853145602E-7d, (double) 100.0f);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
    }

    @Test
    public void test1458() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1458");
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
        double double30 = weightHelper0.calculateBMI(1.0000000000000003E-4d, 9.765625E-6d);
        java.lang.String str33 = weightHelper0.getCategory(4.525256818225476E33d, 81632.65306122448d);
        java.lang.String str36 = weightHelper0.getBMICategory(173827.4543881453d, 3.698224852071007E-4d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 816.326530612245d + "'", double15 == 816.326530612245d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertTrue("'" + double27 + "' != '" + 2.7040000000000006d + "'", double27 == 2.7040000000000006d);
        org.junit.Assert.assertTrue("'" + double30 + "' != '" + 9765624.999999993d + "'", double30 == 9765624.999999993d);
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "Underweight" + "'", str33, "Underweight");
        org.junit.Assert.assertEquals("'" + str36 + "' != '" + "Underweight" + "'", str36, "Underweight");
    }

    @Test
    public void test1459() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1459");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory((double) '4', (double) (short) 0);
        double double9 = weightHelper0.calculateBMI((double) 1.0f, (double) '#');
        double double12 = weightHelper0.calculateBMI((double) '#', 0.9700000000000003d);
        double double15 = weightHelper0.calculateBMI(369.82248520710056d, 8.163265306122451d);
        java.lang.String str18 = weightHelper0.getBMICategory(8163265.30612245d, 2.857942574656973E-9d);
        double double21 = weightHelper0.calculateBMI(999999.9999999997d, 3.1999999999999993E7d);
        java.lang.String str24 = weightHelper0.getCategory(3.908770064862507E-6d, 3.6982248520710025E-6d);
        java.lang.Class<?> wildcardClass25 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 350000.0d + "'", double9 == 350000.0d);
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 7.918367346938779d + "'", double12 == 7.918367346938779d);
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 0.5968666122448982d + "'", double15 == 0.5968666122448982d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 0.3200000000000002d + "'", double21 == 0.3200000000000002d);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "Obese" + "'", str24, "Obese");
        org.junit.Assert.assertNotNull(wildcardClass25);
    }

    @Test
    public void test1460() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1460");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        java.lang.String str6 = weightHelper0.getBMICategory((double) 10L, (double) 100.0f);
        java.lang.String str9 = weightHelper0.getCategory((double) (short) 10, (double) 0);
        java.lang.String str12 = weightHelper0.getBMICategory(5.1784254523558475E22d, 2.5583495150799464E7d);
        java.lang.Class<?> wildcardClass13 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Obese" + "'", str6, "Obese");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test1461() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1461");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        java.lang.String str6 = weightHelper0.getCategory((double) ' ', (double) 10L);
        double double9 = weightHelper0.calculateBMI(1.870566924805078E8d, 1.0E12d);
        java.lang.Class<?> wildcardClass10 = weightHelper0.getClass();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Obese" + "'", str6, "Obese");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 0.2857942574656974d + "'", double9 == 0.2857942574656974d);
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test1462() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1462");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getCategory((double) 1, (double) '4');
        java.lang.String str12 = weightHelper0.getCategory((double) 1, (double) 100);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 100, 187.05669248050785d);
        java.lang.String str18 = weightHelper0.getBMICategory(3.1564317474469215E253d, 4.66169646152438E32d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Obese" + "'", str9, "Obese");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Obese" + "'", str12, "Obese");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Underweight" + "'", str18, "Underweight");
    }

    @Test
    public void test1463() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1463");
        WeightHelper weightHelper0 = new WeightHelper();
        double double3 = weightHelper0.calculateBMI(1.0d, (double) ' ');
        double double6 = weightHelper0.calculateBMI((double) (short) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getBMICategory((double) (byte) 100, (double) (short) 10);
        java.lang.String str12 = weightHelper0.getCategory(369.82248520710056d, (double) 10L);
        java.lang.String str15 = weightHelper0.getCategory(2.5583495150799443E23d, 152699.34080041456d);
        double double18 = weightHelper0.calculateBMI((double) (byte) 10, 55485.98803698586d);
        org.junit.Assert.assertTrue("'" + double3 + "' != '" + 320000.0d + "'", double3 == 320000.0d);
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Underweight" + "'", str15, "Underweight");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 5548598.803698584d + "'", double18 == 5548598.803698584d);
    }

    @Test
    public void test1464() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1464");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory((double) 100, 0.0d);
        java.lang.String str12 = weightHelper0.getCategory((double) 100L, (double) (short) 0);
        java.lang.String str15 = weightHelper0.getBMICategory((double) 100L, (double) 0);
        java.lang.String str18 = weightHelper0.getCategory((double) (byte) 100, 0.0d);
        java.lang.String str21 = weightHelper0.getCategory(791.8367346938777d, 2.2468393161786995E83d);
        java.lang.String str24 = weightHelper0.getCategory(3.156553060528673E-76d, 4.160039073811791E-17d);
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
    public void test1465() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1465");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) '4', (double) 100L);
        java.lang.String str6 = weightHelper0.getBMICategory((double) '4', (double) (short) 0);
        double double9 = weightHelper0.calculateBMI((double) 1.0f, (double) '#');
        double double12 = weightHelper0.calculateBMI((double) '#', 0.9700000000000003d);
        double double15 = weightHelper0.calculateBMI(5.540693623171629E-11d, 5.540693623171629E-11d);
        java.lang.String str18 = weightHelper0.getBMICategory((double) (short) 100, 4.761190786117038E111d);
        double double21 = weightHelper0.calculateBMI(6.308470793365274E-20d, 2.5583495150799464E7d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Obese" + "'", str3, "Obese");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "Underweight" + "'", str6, "Underweight");
        org.junit.Assert.assertTrue("'" + double9 + "' != '" + 350000.0d + "'", double9 == 350000.0d);
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 7.918367346938779d + "'", double12 == 7.918367346938779d);
        org.junit.Assert.assertTrue("'" + double15 + "' != '" + 1.8048281821935056E14d + "'", double15 == 1.8048281821935056E14d);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "Obese" + "'", str18, "Obese");
        org.junit.Assert.assertTrue("'" + double21 + "' != '" + 6.428530117904764E49d + "'", double21 == 6.428530117904764E49d);
    }

    @Test
    public void test1466() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1466");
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
        double double33 = weightHelper0.calculateBMI(1.0602770337881857E-33d, 3.019700547273001E-48d);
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
        org.junit.Assert.assertTrue("'" + double33 + "' != '" + 2.6861185052325448E22d + "'", double33 == 2.6861185052325448E22d);
    }

    @Test
    public void test1467() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1467");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 100, (double) 10L);
        java.lang.String str9 = weightHelper0.getCategory(320000.0d, (double) '#');
        java.lang.String str12 = weightHelper0.getCategory(320000.0d, (double) (byte) 1);
        java.lang.String str15 = weightHelper0.getCategory(0.10000000000000003d, 0.07577933008478051d);
        double double18 = weightHelper0.calculateBMI(3.668989045820334E32d, 220734.6938775509d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 10.0d + "'", double6 == 10.0d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "Underweight" + "'", str12, "Underweight");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 1.6397504861141588E-56d + "'", double18 == 1.6397504861141588E-56d);
    }

    @Test
    public void test1468() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest2.test1468");
        WeightHelper weightHelper0 = new WeightHelper();
        java.lang.String str3 = weightHelper0.getBMICategory((double) 100.0f, (double) (short) 0);
        double double6 = weightHelper0.calculateBMI((double) 10, (double) 10.0f);
        java.lang.String str9 = weightHelper0.getBMICategory(999.9999999999998d, (double) (short) 100);
        double double12 = weightHelper0.calculateBMI(369.82248520710056d, 0.0d);
        java.lang.String str15 = weightHelper0.getCategory((double) 10, 0.5200000000000001d);
        double double18 = weightHelper0.calculateBMI((double) (byte) 100, (double) (byte) 0);
        java.lang.String str21 = weightHelper0.getBMICategory((double) 'a', 27040.000000000004d);
        double double24 = weightHelper0.calculateBMI((double) 1.0f, 7.490071650708798E-91d);
        java.lang.String str27 = weightHelper0.getCategory(1.3137675470254314E-66d, 9.999999999999994E7d);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "Underweight" + "'", str3, "Underweight");
        org.junit.Assert.assertTrue("'" + double6 + "' != '" + 999.9999999999998d + "'", double6 == 999.9999999999998d);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "Underweight" + "'", str9, "Underweight");
        org.junit.Assert.assertTrue("'" + double12 + "' != '" + 0.0d + "'", double12 == 0.0d);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "Obese" + "'", str15, "Obese");
        org.junit.Assert.assertTrue("'" + double18 + "' != '" + 0.0d + "'", double18 == 0.0d);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "Obese" + "'", str21, "Obese");
        org.junit.Assert.assertTrue("'" + double24 + "' != '" + 7.4900716507087975E-87d + "'", double24 == 7.4900716507087975E-87d);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "Obese" + "'", str27, "Obese");
    }
}

