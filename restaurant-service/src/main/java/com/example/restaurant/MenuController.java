package com.example.restaurant;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

/** Restaurant team: owns the menu and its prices (its own data). */
@RestController
public class MenuController {

    private final Map<String, Double> menuPrices =
            new HashMap<>(Map.of("pizza", 120.0, "burger", 90.0));

    @GetMapping("/menu/price")
    public Double price(@RequestParam String item) {
        return menuPrices.get(item); // null -> empty 200, same as the original app
    }
}
