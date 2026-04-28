package org.example.tutorial_rest_demo.service;

import org.example.tutorial_rest_demo.dto.CreateDeliveryResponseDto;
import org.example.tutorial_rest_demo.dto.IngredientDto;
import org.example.tutorial_rest_demo.dto.PizzaDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RestController
@RequestMapping("/api/pizzas")
public class BestPizzasRestService {

    private final Map<String, PizzaDto> pizzas = new HashMap<>();

    public BestPizzasRestService() {
        IngredientDto cheese = new IngredientDto("Cheese");
        IngredientDto tomato = new IngredientDto("Tomato");
        IngredientDto meat = new IngredientDto("Meat");

        PizzaDto margherita = new PizzaDto(1, "Margherita", 8.5f, List.of(cheese, tomato));
        PizzaDto prosciutto = new PizzaDto(2, "Prosciutto", 10.5f, List.of(cheese, tomato, meat));

        pizzas.put("Prosciutto", prosciutto);
        pizzas.put("Margherita", margherita);
    }

    @GetMapping("/{name}")
    public ResponseEntity<PizzaDto> getPizzaByName(@PathVariable String name) {
        PizzaDto pizza = pizzas.get(name);
        if (pizza == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(pizza);
    }

    @GetMapping("/{name}/ingredients")
    public ResponseEntity<List<IngredientDto>> getPizzasIngredientsByName(@PathVariable String name) {
        PizzaDto pizza = pizzas.get(name);
        if (pizza == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(pizza.getIngredients());
    }

    @PostMapping("/deliveries")
    public ResponseEntity<CreateDeliveryResponseDto> createDelivery() {
        long deliveryId = System.currentTimeMillis();
        return ResponseEntity.ok(new CreateDeliveryResponseDto(deliveryId, 30));
    }
}
