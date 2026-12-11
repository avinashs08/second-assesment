
package com.vvce;

import static org.junit.Assert.*;
import org.junit.Test;

public class CalciTest {

    Calci calci = new Calci();

    @Test
    public void testAddition() {
        assertEquals(10, calci.add(5, 5));
    }

    @Test
    public void testSubtraction() {
        assertEquals(5, calci.subtract(10, 5));
    }

    @Test
    public void testMultiplication() {
        assertEquals(20, calci.multiply(4, 5));
    }

    @Test
    public void testDivision() {
        assertEquals(5.0, calci.divide(10, 2), 0.001);
    }

    @Test
    public void testPositive() {
        assertTrue(calci.isPositive(10));
    }

    @Test
    public void testNegative() {
        assertFalse(calci.isPositive(-5));
    }
}
