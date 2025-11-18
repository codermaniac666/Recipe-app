package com.example.recipeapi.loader;

import com.example.recipeapi.model.Recipe;
import com.example.recipeapi.repository.RecipeRepository;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@Component
public class DataLoader {

    @Autowired
    private RecipeRepository recipeRepository;

    private static final String DATA_PATH = "/data/recipe.json";

    @PostConstruct
    public void load() {
        try {
            ObjectMapper mapper = new ObjectMapper();
            InputStream is = getClass().getResourceAsStream(DATA_PATH);
            if (is == null) {
                System.out.println("No data file found at " + DATA_PATH);
                return;
            }
            JsonNode root = mapper.readTree(is);
            List<Recipe> toSave = new ArrayList<>();
            Iterator<JsonNode> it = root.elements();
            while (it.hasNext()) {
                JsonNode node = it.next();
                Recipe r = new Recipe();
                r.setCuisine(node.path("cuisine").asText(null));
                r.setTitle(node.path("title").asText(null));

                String ratingStr = node.path("rating").asText(null);
                r.setRating(ratingStr != null && !ratingStr.equalsIgnoreCase("NaN") ? Float.parseFloat(ratingStr) : null);
                r.setPrepTime(parseIntOrNull(node.path("prep_time")));
                r.setCookTime(parseIntOrNull(node.path("cook_time")));
                r.setTotalTime(parseIntOrNull(node.path("total_time")));
                r.setDescription(node.path("description").asText(null));
                r.setNutrients(node.path("nutrients").toString());
                r.setServes(node.path("serves").asText(null));

                toSave.add(r);
            }
            recipeRepository.saveAll(toSave);
            System.out.println("Loaded " + toSave.size() + " recipes from JSON.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private Integer parseIntOrNull(JsonNode node) {
        if (node.isInt()) return node.asInt();
        return null;
    }
}