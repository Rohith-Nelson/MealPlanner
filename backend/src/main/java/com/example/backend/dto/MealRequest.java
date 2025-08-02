package com.example.backend.dto;

import com.example.backend.entity.Meal;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public class MealRequest {
    
    @NotBlank(message = "Meal name is required")
    @Size(max = 100, message = "Meal name must be less than 100 characters")
    private String name;
    
    @Size(max = 500, message = "Description must be less than 500 characters")
    private String description;
    
    @NotNull(message = "Meal date is required")
    private LocalDate mealDate;
    
    @NotNull(message = "Meal type is required")
    private Meal.MealType mealType;
    
    public MealRequest() {}
    
    public MealRequest(String name, String description, LocalDate mealDate, Meal.MealType mealType) {
        this.name = name;
        this.description = description;
        this.mealDate = mealDate;
        this.mealType = mealType;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public LocalDate getMealDate() {
        return mealDate;
    }
    
    public void setMealDate(LocalDate mealDate) {
        this.mealDate = mealDate;
    }
    
    public Meal.MealType getMealType() {
        return mealType;
    }
    
    public void setMealType(Meal.MealType mealType) {
        this.mealType = mealType;
    }
} 