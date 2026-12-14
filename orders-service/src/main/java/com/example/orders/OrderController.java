package com.example.orders;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;

import java.util.ArrayList;
import java.util.List;

/** Orders team: owns the orders (its own data). Asks the restaurant service for prices over HTTP. */
@RestController
public class OrderController {

    private final List<String> orders = new ArrayList<>();
    private final RestClient restaurantClient;

    public OrderController(RestClient restaurantClient) {
        this.restaurantClient = restaurantClient;
    }

    @PostMapping("/orders")
    public String order(@RequestParam String customer, @RequestParam String item) {
        Double price = restaurantClient.get()
                .uri("/menu/price?item={item}", item)
                .retrieve()
                .body(Double.class);

        if (price == null) return "Error: not on the menu";
        orders.add(customer + ":" + item);
        return "Order for " + item + " costs " + price + " EGP";
    }
}
