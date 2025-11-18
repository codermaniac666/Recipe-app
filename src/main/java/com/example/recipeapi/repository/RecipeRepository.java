package com.example.recipeapi.repository;

import com.example.recipeapi.model.Recipe;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RecipeRepository extends JpaRepository<Recipe, Long> {
    Page<Recipe> findAllByOrderByRatingDesc(Pageable pageable);
}