import React from 'react';
import { format } from 'date-fns';

const MealList = ({ meals, onEdit, onDelete }) => {
  const getMealTypeColor = (mealType) => {
    switch (mealType) {
      case 'BREAKFAST':
        return '#FF6B6B';
      case 'LUNCH':
        return '#4ECDC4';
      case 'DINNER':
        return '#45B7D1';
      case 'SNACK':
        return '#96CEB4';
      default:
        return '#95A5A6';
    }
  };

  if (meals.length === 0) {
    return (
      <div className="no-meals">
        <p>No meals planned for this date.</p>
        <p>Click "Add Meal" to start planning!</p>
      </div>
    );
  }

  return (
    <div className="meal-list">
      {meals.map(meal => (
        <div key={meal.id} className="meal-card">
          <div className="meal-header">
            <div className="meal-type" style={{ backgroundColor: getMealTypeColor(meal.mealType) }}>
              {meal.mealType}
            </div>
            <div className="meal-actions">
              <button 
                onClick={() => onEdit(meal)} 
                className="edit-button"
                title="Edit meal"
              >
                ✏️
              </button>
              <button 
                onClick={() => onDelete(meal.id)} 
                className="delete-button"
                title="Delete meal"
              >
                🗑️
              </button>
            </div>
          </div>
          
          <div className="meal-content">
            <h3 className="meal-name">{meal.name}</h3>
            {meal.description && (
              <p className="meal-description">{meal.description}</p>
            )}
            <div className="meal-meta">
              <span className="meal-date">
                {format(new Date(meal.mealDate), 'MMM dd, yyyy')}
              </span>
              <span className="meal-time">
                {format(new Date(meal.createdAt), 'HH:mm')}
              </span>
            </div>
          </div>
        </div>
      ))}
    </div>
  );
};

export default MealList; 