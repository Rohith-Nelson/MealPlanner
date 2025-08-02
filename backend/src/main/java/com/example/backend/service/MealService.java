package com.example.backend.service;

import com.example.backend.dto.MealRequest;
import com.example.backend.entity.Meal;
import com.example.backend.entity.User;
import com.example.backend.repository.MealRepository;
import com.example.backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class MealService {
    
    @Autowired
    private MealRepository mealRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    public List<Meal> getAllMealsByUser(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));
        return mealRepository.findByUserOrderByMealDateDesc(user);
    }
    
    public List<Meal> getMealsByDate(String username, LocalDate date) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));
        return mealRepository.findByUserAndMealDateOrderByMealType(user, date);
    }
    
    public List<Meal> getMealsByDateRange(String username, LocalDate startDate, LocalDate endDate) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));
        return mealRepository.findByUserAndMealDateBetweenOrderByMealDateDesc(user, startDate, endDate);
    }
    
    public Meal createMeal(String username, MealRequest request) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));
        
        Meal meal = new Meal();
        meal.setName(request.getName());
        meal.setDescription(request.getDescription());
        meal.setMealDate(request.getMealDate());
        meal.setMealType(request.getMealType());
        meal.setUser(user);
        
        return mealRepository.save(meal);
    }
    
    public Meal updateMeal(String username, Long mealId, MealRequest request) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));
        
        Meal meal = mealRepository.findById(mealId)
                .orElseThrow(() -> new RuntimeException("Meal not found"));
        
        // Check if the meal belongs to the user
        if (!meal.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("You can only update your own meals");
        }
        
        meal.setName(request.getName());
        meal.setDescription(request.getDescription());
        meal.setMealDate(request.getMealDate());
        meal.setMealType(request.getMealType());
        
        return mealRepository.save(meal);
    }
    
    public void deleteMeal(String username, Long mealId) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));
        
        Meal meal = mealRepository.findById(mealId)
                .orElseThrow(() -> new RuntimeException("Meal not found"));
        
        // Check if the meal belongs to the user
        if (!meal.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("You can only delete your own meals");
        }
        
        mealRepository.delete(meal);
    }
    
    public Optional<Meal> getMealById(String username, Long mealId) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));
        
        Meal meal = mealRepository.findById(mealId)
                .orElseThrow(() -> new RuntimeException("Meal not found"));
        
        // Check if the meal belongs to the user
        if (!meal.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("You can only view your own meals");
        }
        
        return Optional.of(meal);
    }
} 