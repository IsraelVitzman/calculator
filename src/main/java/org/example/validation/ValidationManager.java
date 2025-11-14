package org.example.validation;

import lombok.RequiredArgsConstructor;

import java.util.Arrays;
import java.util.List;

@RequiredArgsConstructor
public class ValidationManager {

    private final List<Validation> validations= Arrays.asList(new IsNumber(),new IsOperator());

    public boolean validate(String input) {
        for (Validation v : validations) {
            if (v.validate(input)) return true;
        }
        return false;
    }
}
