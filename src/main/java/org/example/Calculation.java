package org.example;

import lombok.RequiredArgsConstructor;
import org.example.validation.ValidationManager;

import java.util.Scanner;

@RequiredArgsConstructor
public class Calculation {
    private final ValidationManager validationManager=new ValidationManager();
    private final Scanner scanner = new Scanner(System.in);
    private final Storage storage = new Storage();
    private final Algorithm algorithm = new Algorithm();

    public void calculate() {
        int count = 0;
        while (count < 2) {
            String text = scanner.nextLine();

            count += (text.isEmpty()) ? 1 : 0;
            if (count == 1) {System.out.println(algorithm.calculateAlgorithm());}
            if (count == 2) {break;}

            if (validationManager.validate(text)) {
                storage.getItems().add(text);
            } else {
                System.out.println("invalid input");
            }
        }
    }
}

