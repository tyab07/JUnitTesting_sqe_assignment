package com.example.mvp;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DivisionTest {

    @Test
    void divide_twoPositiveNumbers_returnsQuotient() {
        CalculatorModel model = new CalculatorModel();
        assertEquals(2.0, model.divide(10, 5));
    }

    @Test
    void divide_negativeByPositive_returnsNegative() {
        CalculatorModel model = new CalculatorModel();
        assertEquals(-2.0, model.divide(-10, 5));
    }

    @Test
    void divide_twoNegativeNumbers_returnsPositive() {
        CalculatorModel model = new CalculatorModel();
        assertEquals(2.0, model.divide(-10, -5));
    }

    @Test
    void divide_numberByOne_returnsSameNumber() {
        CalculatorModel model = new CalculatorModel();
        assertEquals(7.0, model.divide(7, 1));
    }

    @Test
    void divide_byZero_throwsException() {
        CalculatorModel model = new CalculatorModel();
        Exception exception = assertThrows(ArithmeticException.class, () -> model.divide(10, 0));
        assertEquals("Division by zero", exception.getMessage());
    }
}
