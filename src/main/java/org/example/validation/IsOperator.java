package org.example.validation;
import lombok.RequiredArgsConstructor;
import org.example.operators.OperatorManager;

@RequiredArgsConstructor
public class IsOperator implements Validation {

    private final OperatorManager operatorManager=new OperatorManager();

    @Override
    public boolean validate(String text) {
        return operatorManager.getOperators().containsKey(text);
    }
}

