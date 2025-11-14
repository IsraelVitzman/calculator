package org.example.operators;

import lombok.Getter;

import java.util.HashMap;
import java.util.Map;

@Getter
public class OperatorManager {

    private final Map<String, Operation> operators = new HashMap<>();

    public OperatorManager() {
        operators.put("+", new Addition());
        operators.put("-", new Subtraction());
    }

    public Operation get(String op) {
        return operators.get(op);
    }

}
