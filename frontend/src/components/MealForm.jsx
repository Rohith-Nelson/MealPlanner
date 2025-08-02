import React from 'react';
import { useForm } from 'react-hook-form';

const MealForm = ({ onSubmit, onCancel, meal }) => {
  const { register, handleSubmit, formState: { errors } } = useForm({
    defaultValues: meal ? {
      name: meal.name,
      description: meal.description,
      mealType: meal.mealType
    } : {}
  });

  const mealTypes = ['BREAKFAST', 'LUNCH', 'DINNER', 'SNACK'];

  return (
    <div className="meal-form-overlay">
      <div className="meal-form">
        <h3>{meal ? 'Edit Meal' : 'Add New Meal'}</h3>
        <form onSubmit={handleSubmit(onSubmit)}>
          <div className="form-group">
            <label htmlFor="name">Meal Name</label>
            <input
              type="text"
              id="name"
              {...register('name', { required: 'Meal name is required' })}
              className={errors.name ? 'error' : ''}
            />
            {errors.name && <span className="error-message">{errors.name.message}</span>}
          </div>

          <div className="form-group">
            <label htmlFor="description">Description</label>
            <textarea
              id="description"
              {...register('description')}
              rows="3"
              placeholder="Optional description..."
            />
          </div>

          <div className="form-group">
            <label htmlFor="mealType">Meal Type</label>
            <select
              id="mealType"
              {...register('mealType', { required: 'Meal type is required' })}
              className={errors.mealType ? 'error' : ''}
            >
              <option value="">Select meal type</option>
              {mealTypes.map(type => (
                <option key={type} value={type}>{type}</option>
              ))}
            </select>
            {errors.mealType && <span className="error-message">{errors.mealType.message}</span>}
          </div>

          <div className="form-actions">
            <button type="submit" className="submit-button">
              {meal ? 'Update Meal' : 'Add Meal'}
            </button>
            <button type="button" onClick={onCancel} className="cancel-button">
              Cancel
            </button>
          </div>
        </form>
      </div>
    </div>
  );
};

export default MealForm; 