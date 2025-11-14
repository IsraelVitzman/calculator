package org.example.validation;

public class IsNumber implements Validation {
    @Override
    public boolean validate(String text) {
        try {
            Double.parseDouble(text);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
