package com.example.mvp;

public class Main {
    public static void main(String[] args) {
        CalculatorModel model = new CalculatorModel();
        CalculatorView view = new CalculatorView();
        CalculatorPresenter presenter = new CalculatorPresenter(model, view);

        presenter.onAdd(10, 5);
        presenter.onSubtract(10,5);
        presenter.onMultiply(10, 5);
        presenter.onDivide(10, 0);
    }
}