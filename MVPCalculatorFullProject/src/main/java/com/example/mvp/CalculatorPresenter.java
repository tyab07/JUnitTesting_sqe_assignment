package com.example.mvp;

public class CalculatorPresenter {
    private CalculatorModel model;
    private CalculatorView view;

    public CalculatorPresenter(CalculatorModel model, CalculatorView view) {
        this.model = model;
        this.view = view;
    }

    public void onAdd(double a, double b) {
        double result = model.add(a, b);
        view.displayResult(result);
    }

    public void onSubtract(double a, double b) {
        double result = model.subtract(a, b);
        view.displayResult(result);
    }

    public void onMultiply(double a, double b) {
        double result = model.multiply(a, b);
        view.displayResult(result);
    }

    public void onDivide(double a, double b) {
        try {
            double result = model.divide(a, b);
            view.displayResult(result);
        } catch (IllegalArgumentException e) {
            view.displayError(e.getMessage());
        }
    }
}