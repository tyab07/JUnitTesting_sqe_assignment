package com.example.mvp;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AdditionTest {

    @Test
    void add_twoPositiveNumbers_returnsCorrectSum() {
        CalculatorModel model = new CalculatorModel();
        assertEquals(15.0, model.add(10, 5));
    }

    @Test
    void add_negativeAndPositive_returnsCorrectSum() {
        CalculatorModel model = new CalculatorModel();
        assertEquals(5.0, model.add(10, -5));
    }

    @Test
    void add_twoNegativeNumbers_returnsCorrectSum() {
        CalculatorModel model = new CalculatorModel();
        assertEquals(-8.0, model.add(-3, -5));
    }

    @Test
    void add_zeroToNumber_returnsSameNumber() {
        CalculatorModel model = new CalculatorModel();
        assertEquals(7.0, model.add(7, 0));
    }

    @Test
    void add_largeNumbers_returnsSum() {
        CalculatorModel model = new CalculatorModel();
        assertEquals(2000000.0, model.add(1000000, 1000000));
    }
}
