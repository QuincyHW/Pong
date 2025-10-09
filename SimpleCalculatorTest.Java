import org.junit.juniper.api.test

class SimpleCalculatorTest {

    @Test 
    void twoPlusTwo() {
        SimpleCalculator calc = new SimpleCalculator();
        assertEquals(4,calc.add(2,2));
    }
}