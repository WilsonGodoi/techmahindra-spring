package com.example.techmahindra_spring.controller;

import com.example.techmahindra_spring.model.Country;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/api/countries")
public class CountryController {

    @GetMapping
    public List<Country> getCountries() {
        return Arrays.asList(
                new Country("BR", "Brazil", "Brasilia", 215000000),
                new Country("US", "United States", "Washington, D.C.", 331000000),
                new Country("PT", "Portugal", "Lisbon", 10300000),
                new Country("AR", "Argentina", "Buenos Aires", 45500000),
                new Country("MX", "Mexico", "Mexico City", 128900000),
                new Country("FR", "France", "Paris", 67500000),
                new Country("DE", "Germany", "Berlin", 83200000),
                new Country("IN", "India", "New Delhi", 1380000000),
                new Country("CN", "China", "Beijing", 1440000000),
                new Country("JP", "Japan", "Tokyo", 125800000)
        );
    }
}
