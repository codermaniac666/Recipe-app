package com.example.recipeapi.dto;

import lombok.Data;
import java.util.List;

@Data
public class PaginationResponse<T> {
    private int page;
    private int limit;
    private long total;
    private List<T> data;
}