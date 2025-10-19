package com.example.mvp;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import static org.junit.jupiter.api.Assertions.*;

public class CalculatorModelDataDrivenTest2 {

    private final CalculatorModel model = new CalculatorModel();

    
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