package com.example.recipeapi.dto;

import lombok.Data;

@Data
public class RecipeResponse {
    private Long id;
    private String title;
    private String cuisine;
    private Float rating;
    private Integer prepTime;
    private Integer cookTime;
    private Integer totalTime;
    private Integer maxCalories;
    private String description;
    private String nutrients; // JSON string
    private String serves;
}