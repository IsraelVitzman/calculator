package org.example.operators;

public class Addition implements Operation, jdk.dynalink.Operation {
    @Override
    public double operator(double number1, double number2) {
        return number1 + number2;
    }
}
