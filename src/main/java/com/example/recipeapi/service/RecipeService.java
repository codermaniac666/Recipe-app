package com.example.recipeapi.service;

import ch.qos.logback.classic.Logger;
import com.example.recipeapi.dto.RecipeResponse;
import com.example.recipeapi.dto.PaginationResponse;
import com.example.recipeapi.model.Recipe;
import com.example.recipeapi.repository.RecipeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class RecipeService {

    @Autowired
    private RecipeRepository recipeRepository;

    public PaginationResponse<RecipeResponse> getAllRecipes(int page, int limit)
    {
        if(page==0)
        {
            PaginationResponse<RecipeResponse> res = new PaginationResponse<>();
            return res;
        }
        Pageable pageable = PageRequest.of(page - 1, limit);
        Page<Recipe> pageRes = recipeRepository.findAll(pageable);

        List<RecipeResponse> data = pageRes.getContent().stream()
                .map(this::toDto)
                .collect(Collectors.toList());

        PaginationResponse<RecipeResponse> res = new PaginationResponse<>();
        res.setPage(page);
        res.setLimit(limit);
        res.setTotal(pageRes.getTotalElements());
        res.setData(data);
        return res;
    }

    public List<RecipeResponse> searchRecipes(String title, String cuisine, Integer maxCalories,
                                              Integer lessThanTotalTime, Integer greaterThanTotalTime, Integer equalsTotalTime,
                                              Float minRating, Float maxRating) {
        List<Recipe> allRecipes = recipeRepository.findAll();

        return allRecipes.stream()
                .filter(r -> title == null || (r.getTitle() != null && r.getTitle().toLowerCase().contains(title.toLowerCase())))
                .filter(r -> cuisine == null || (r.getCuisine() != null && r.getCuisine().equalsIgnoreCase(cuisine)))
                .filter(r -> lessThanTotalTime == null || (r.getTotalTime() != null && r.getTotalTime() <= lessThanTotalTime)) // Less than or equal
                .filter(r -> greaterThanTotalTime == null || (r.getTotalTime() != null && r.getTotalTime() >= greaterThanTotalTime)) // Greater than or equal
                .filter(r -> equalsTotalTime == null || (r.getTotalTime() != null && r.getTotalTime().equals(equalsTotalTime))) // Equals to
                .filter(r -> minRating == null || (r.getRating() != null && r.getRating() >= minRating)) // Greater than or equal
                .filter(r -> maxRating == null || (r.getRating() != null && r.getRating() <= maxRating)) // Less than or equal
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    private RecipeResponse toDto(Recipe recipe) {
        RecipeResponse response = new RecipeResponse();
        response.setId(recipe.getId());
        response.setTitle(recipe.getTitle());
        response.setCuisine(recipe.getCuisine());
        response.setRating(recipe.getRating());
        response.setPrepTime(recipe.getPrepTime());
        response.setCookTime(recipe.getCookTime());
        response.setTotalTime(recipe.getTotalTime());
        response.setDescription(recipe.getDescription());
        response.setNutrients(recipe.getNutrients());
        response.setServes(recipe.getServes());
        return response;
    }
}