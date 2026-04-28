package org.example.tutorial_rest_demo.dto;

import lombok.*;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PizzaDto {
    private int id;
    private String name;
    private float price;
    private List<IngredientDto> ingredients;
}
