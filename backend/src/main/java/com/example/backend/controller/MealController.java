package com.example.backend.controller;

import com.example.backend.dto.MealRequest;
import com.example.backend.entity.Meal;
import com.example.backend.service.MealService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/meals")
@CrossOrigin(origins = "http://localhost:5173")
public class MealController {
    
    @Autowired
    private MealService mealService;
    
    @GetMapping
    public ResponseEntity<List<Meal>> getAllMeals() {
        String username = getCurrentUsername();
        List<Meal> meals = mealService.getAllMealsByUser(username);
        return ResponseEntity.ok(meals);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Meal> getMealById(@PathVariable Long id) {
        String username = getCurrentUsername();
        Optional<Meal> meal = mealService.getMealById(username, id);
        return meal.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/date/{date}")
    public ResponseEntity<List<Meal>> getMealsByDate(@PathVariable String date) {
        String username = getCurrentUsername();
        LocalDate mealDate = LocalDate.parse(date);
        List<Meal> meals = mealService.getMealsByDate(username, mealDate);
        return ResponseEntity.ok(meals);
    }
    
    @GetMapping("/range")
    public ResponseEntity<List<Meal>> getMealsByDateRange(
            @RequestParam String startDate,
            @RequestParam String endDate) {
        String username = getCurrentUsername();
        LocalDate start = LocalDate.parse(startDate);
        LocalDate end = LocalDate.parse(endDate);
        List<Meal> meals = mealService.getMealsByDateRange(username, start, end);
        return ResponseEntity.ok(meals);
    }
    
    @PostMapping
    public ResponseEntity<Meal> createMeal(@Valid @RequestBody MealRequest request) {
        String username = getCurrentUsername();
        Meal meal = mealService.createMeal(username, request);
        return ResponseEntity.ok(meal);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Meal> updateMeal(@PathVariable Long id, @Valid @RequestBody MealRequest request) {
        String username = getCurrentUsername();
        try {
            Meal meal = mealService.updateMeal(username, id, request);
            return ResponseEntity.ok(meal);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMeal(@PathVariable Long id) {
        String username = getCurrentUsername();
        try {
            mealService.deleteMeal(username, id);
            return ResponseEntity.ok().build();
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    private String getCurrentUsername() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        return authentication.getName();
    }
} 