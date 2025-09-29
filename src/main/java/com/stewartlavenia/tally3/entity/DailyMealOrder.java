package com.stewartlavenia.tally3.entity;


public class DailyMealOrder {
	private int dailyMealOrder_id;
	private String mealDate;
	private int user_fk;
	private float portionSize;
	private float quantity;
	private int eachMealCalories;
	private int eachMealCarbs;
	private String meal_type;
//	private enum MealType {BREAKFAST, LUNCH, DINNER, SNACK_1, SNACK_2};
	// private enum Type {RESEARCH, COURSEWORK}
	//private meal_type ('BREAKFAST' 'LUNCH' 'DINNER' 'SNACK_1' 'SNACK_2');
//	private ENUM meal_type ('BREAKFAST' 'LUNCH' 'DINNER' 'SNACK_1' 'SNACK_2');
	// private enum MealType {BREAKFAST, LUNCH, DINNER, SNACK_1, SNACK_2};
	//private enum ENUM;
	
	
	public DailyMealOrder(int dailyMealOrder_id, String mealDate, int user_fk, int portionSize, int quantity, int eachMealCalories, int eachMealCarbs, String meal_type) {
		// TODO Auto-generated constructor stub
	}
	
	
	public DailyMealOrder() {};
	public int getDailyMealOrder_id() {
		return dailyMealOrder_id;
	}

	public void setDailyMealOrder_id(int dailyMealOrder_id) {
		this.dailyMealOrder_id = dailyMealOrder_id;
	}

	public String getMealDate() {
		return mealDate;
	}

	public void setMealDate(String mealDate) {
		this.mealDate = mealDate;
	}

	public int getUser_fk() {
		return user_fk;
	}

	public void setUser_fk(int user_fk) {
		this.user_fk = user_fk;
	}

	public float getPortionSize() {
		return portionSize;
	}

	public void setPortionSize(float portionSize) {
		this.portionSize = portionSize;
	}

	public float getQuantity() {
		return quantity;
	}

	public void setQuantity(float quantity) {
		this.quantity = quantity;
	}

	public int getEachMealCalories() {
		return eachMealCalories;
	}

	public void setEachMealCalories(int eachMealCalories) {
		this.eachMealCalories = eachMealCalories;
	}

	public int getEachMealCarbs() {
		return eachMealCarbs;
	}

	public void setEachMealCarbs(int eachMealCarbs) {
		this.eachMealCarbs = eachMealCarbs;
	}

	public String getMeal_type() {
		return meal_type;
	}

	public void setMeal_type(String meal_type) {
		this.meal_type = meal_type;
	}


	@Override
	public String toString() {
		return "DailyMealOrder [dailyMealOrder_id=" + dailyMealOrder_id + ", mealDate=" + mealDate + ", user_fk="
				+ user_fk + ", portionSize=" + portionSize + ", quantity=" + quantity + ", eachMealCalories="
				+ eachMealCalories + ", eachMealCarbs=" + eachMealCarbs + ", meal_type=" + meal_type + "]";
	}
	

}
