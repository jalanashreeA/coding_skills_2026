package com.jalana.coding_skills.service;

import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;

@Service
public class AlphabetService {

    public List<Character> getUniqueAlphabets(String input, String sortOrder) {
        if(input == null || input.isEmpty()) {
            throw new IllegalArgumentException("Input string cannot be null or empty");
        }

        Comparator<Character> comparator =
                sortOrder.equalsIgnoreCase("desc")
                        ? Comparator.reverseOrder() : Comparator.naturalOrder();

        return input.chars()
                .mapToObj(c -> (char) c)
                .filter(Character::isAlphabetic)
                .distinct()
                .sorted(comparator)
                .toList();
    }
}
