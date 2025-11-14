package org.example.operators;

public class Subtraction implements Operation {
    @Override
    public double operator(double number1, double number2) {
        return number1 - number2;
    }
}
