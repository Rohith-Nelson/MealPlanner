package com.example.backend.repository;

import com.example.backend.entity.Meal;
import com.example.backend.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface MealRepository extends JpaRepository<Meal, Long> {
    List<Meal> findByUserOrderByMealDateDesc(User user);
    List<Meal> findByUserAndMealDateOrderByMealType(User user, LocalDate mealDate);
    List<Meal> findByUserAndMealDateBetweenOrderByMealDateDesc(User user, LocalDate startDate, LocalDate endDate);
    
    @Query("SELECT m FROM Meal m WHERE m.user = :user AND m.mealDate = :date AND m.mealType = :mealType")
    List<Meal> findByUserAndDateAndMealType(@Param("user") User user, @Param("date") LocalDate date, @Param("mealType") Meal.MealType mealType);
} 