import React, { useState, useEffect } from 'react';
import { format } from 'date-fns';
import axios from 'axios';
import toast from 'react-hot-toast';
import MealForm from './MealForm';
import MealList from './MealList';

const Dashboard = () => {
  const [meals, setMeals] = useState([]);
  const [selectedDate, setSelectedDate] = useState(format(new Date(), 'yyyy-MM-dd'));
  const [showForm, setShowForm] = useState(false);
  const [editingMeal, setEditingMeal] = useState(null);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    fetchMeals();
  }, [selectedDate]);

  const fetchMeals = async () => {
    try {
      setLoading(true);
      const response = await axios.get(`http://localhost:8080/api/meals/date/${selectedDate}`);
      setMeals(response.data);
    } catch (error) {
      toast.error('Failed to fetch meals');
    } finally {
      setLoading(false);
    }
  };

  const handleAddMeal = async (mealData) => {
    try {
      const response = await axios.post('http://localhost:8080/api/meals', {
        ...mealData,
        mealDate: selectedDate
      });
      setMeals([...meals, response.data]);
      setShowForm(false);
      toast.success('Meal added successfully!');
    } catch (error) {
      toast.error('Failed to add meal');
    }
  };

  const handleUpdateMeal = async (mealData) => {
    try {
      const response = await axios.put(`http://localhost:8080/api/meals/${editingMeal.id}`, {
        ...mealData,
        mealDate: selectedDate
      });
      setMeals(meals.map(meal => meal.id === editingMeal.id ? response.data : meal));
      setEditingMeal(null);
      setShowForm(false);
      toast.success('Meal updated successfully!');
    } catch (error) {
      toast.error('Failed to update meal');
    }
  };

  const handleDeleteMeal = async (mealId) => {
    try {
      await axios.delete(`http://localhost:8080/api/meals/${mealId}`);
      setMeals(meals.filter(meal => meal.id !== mealId));
      toast.success('Meal deleted successfully!');
    } catch (error) {
      toast.error('Failed to delete meal');
    }
  };

  const handleEditMeal = (meal) => {
    setEditingMeal(meal);
    setShowForm(true);
  };

  const handleCancelForm = () => {
    setShowForm(false);
    setEditingMeal(null);
  };

  return (
    <div className="dashboard">
      <div className="dashboard-header">
        <h1>Meal Planner</h1>
        <div className="date-selector">
          <label htmlFor="date">Select Date:</label>
          <input
            type="date"
            id="date"
            value={selectedDate}
            onChange={(e) => setSelectedDate(e.target.value)}
            className="date-input"
          />
        </div>
        <button 
          onClick={() => setShowForm(true)} 
          className="add-meal-button"
        >
          Add Meal
        </button>
      </div>

      {showForm && (
        <MealForm
          onSubmit={editingMeal ? handleUpdateMeal : handleAddMeal}
          onCancel={handleCancelForm}
          meal={editingMeal}
        />
      )}

      {loading ? (
        <div className="loading">Loading meals...</div>
      ) : (
        <MealList
          meals={meals}
          onEdit={handleEditMeal}
          onDelete={handleDeleteMeal}
        />
      )}
    </div>
  );
};

export default Dashboard; 