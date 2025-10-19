package com.example.mvp;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import static org.junit.jupiter.api.Assertions.*;

public class CalculatorModelDataDrivenTest {

    private final CalculatorModel model = new CalculatorModel();

    @ParameterizedTest
    @CsvFileSource(resources = "/valid_inputs.csv", numLinesToSkip = 1)
    void testValidInputs(double a, double b, String operation, double expected) {
        double result = 0;
        switch (operation) {
            case "add" -> result = model.add(a, b);
            case "subtract" -> result = model.subtract(a, b);
            case "multiply" -> result = model.multiply(a, b);
            case "divide" -> result = model.divide(a, b);
        }
        assertEquals(expected, result, 0.0001);
    }

    @ParameterizedTest
    @CsvFileSource(resources = "/invalid_inputs.csv", numLinesToSkip = 1)
    void testInvalidInputs(String aStr, String bStr, String operation, String expectedError) {
        try {
            double a = Double.parseDouble(aStr);
            double b = Double.parseDouble(bStr);
            if ("divide".equals(operation)) model.divide(a, b);
            else if ("add".equals(operation)) model.add(a, b);
            fail("Expected exception was not thrown");
        } catch (Exception e) {
            assertTrue(e.getMessage().contains(expectedError) || e.getClass().getSimpleName().equals(expectedError));
        }
    }
}