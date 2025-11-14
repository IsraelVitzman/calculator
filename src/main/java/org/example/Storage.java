package org.example;

import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

@Getter
public class Storage {
    private final List<String> items = new ArrayList<>();
}