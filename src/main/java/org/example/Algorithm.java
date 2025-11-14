package org.example;

import lombok.RequiredArgsConstructor;
import org.example.operators.Operation;
import org.example.operators.OperatorManager;

@RequiredArgsConstructor
public class Algorithm {

    private final Storage storage=new Storage();
    private final OperatorManager operatorManager=new OperatorManager();

    public double calculateAlgorithm() {

        double result = Double.parseDouble(storage.getItems().get(0));
        for (int i = 0; i  < storage.getItems().size(); i++) {
            String operatorToken = storage.getItems().get(i);
            String nextNumber = storage.getItems().get(i + 1);
            Operation op = operatorManager.get(operatorToken);
            result = op.operator(result, Double.parseDouble(nextNumber));
        }
        return result;
    }
}

