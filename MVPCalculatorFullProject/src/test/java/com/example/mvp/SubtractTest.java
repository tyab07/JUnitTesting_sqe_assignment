package com.example.mvp;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SubtractTest {

    @Test
    void subtract_twoPositiveNumbers_returnsDifference() {
        CalculatorModel model = new CalculatorModel();
        assertEquals(5.0, model.subtract(10, 5));
    }

    @Test
    void subtract_negativeNumbers_returnsCorrectValue() {
        CalculatorModel model = new CalculatorModel();
        assertEquals(2.0, model.subtract(-3, -5));
    }

    @Test
    void subtract_largerMinusSmaller_returnsPositive() {
        CalculatorModel model = new CalculatorModel();
        assertEquals(7.0, model.subtract(12, 5));
    }

    @Test
    void subtract_smallerMinusLarger_returnsNegative() {
        CalculatorModel model = new CalculatorModel();
        assertEquals(-7.0, model.subtract(5, 12));
    }

    @Test
    void subtract_numberFromItself_returnsZero() {
        CalculatorModel model = new CalculatorModel();
        assertEquals(0.0, model.subtract(9, 9));
    }
}
