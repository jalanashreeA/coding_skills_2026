package com.jalana.coding_skills.controller;

import com.jalana.coding_skills.service.AlphabetService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class AlphabetController {

    private final AlphabetService alphabetService;

    public AlphabetController(AlphabetService alphabetService) {
        this.alphabetService = alphabetService;
    }

        @GetMapping
        public String home() {
            return "Application is running successfully";
        }


    @GetMapping("/unique")
    public List<Character> getUniqueAlphabets(@RequestParam String input,
                                              @RequestParam(defaultValue = "asc") String sortOrder) {

        return alphabetService.getUniqueAlphabets(input, sortOrder);
    }



}
