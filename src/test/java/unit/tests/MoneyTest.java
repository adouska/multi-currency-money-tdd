package unit.tests;


import money.Dollar;
import org.junit.Test;

import static org.junit.Assert.assertEquals;


public class MoneyTest {
    @Test
    public void testMultiplication() {
        Dollar dollar = new Dollar(5);
        dollar.times(2);

        assertEquals(10, dollar.amount);
    }
}