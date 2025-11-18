package com.example.recipeapi.controller;

import com.example.recipeapi.dto.PaginationResponse;
import com.example.recipeapi.dto.RecipeResponse;
import com.example.recipeapi.service.RecipeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/recipes")
public class RecipeController {

    @Autowired
    private RecipeService recipeService;

    @GetMapping
    public PaginationResponse<RecipeResponse> getAll(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int limit) {
        return recipeService.getAllRecipes(page, limit);
    }

    @GetMapping("/search")
    public List<RecipeResponse> search(
            @RequestParam(required = false) String title,
            @RequestParam(required = false) String cuisine,
            @RequestParam(required = false) Integer lessThanTotalTime,
            @RequestParam(required = false) Integer greaterThanTotalTime,
            @RequestParam(required = false) Integer equalsTotalTime,
            @RequestParam(required = false) Float minRating,
            @RequestParam(required = false) Float maxRating,
             @RequestParam(required = false) Integer maxCalories)
    {
        return recipeService.searchRecipes(title, cuisine, maxCalories,
                lessThanTotalTime, greaterThanTotalTime, equalsTotalTime,
                minRating, maxRating);
    }
}