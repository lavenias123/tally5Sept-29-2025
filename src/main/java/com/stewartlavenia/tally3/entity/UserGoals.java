package com.stewartlavenia.tally3.entity;

//import com.fasterxml.jackson.annotation.JsonIgnore;

public class UserGoals {

	private Long goalsPk;
	private int userId;
	private int calorieLimit;
	private int dailyCalorieTotal;
	private int carbsGramsLimit;
	
	// generate super class  above constructor
		public UserGoals() {
		}
	
	public UserGoals(Long goals_pk, int user_id, int calorie_limit, int daily_calorie_total, int carbs_grams_limit) {
		super();
		this.goalsPk = goals_pk;
		this.userId = user_id;
		this.calorieLimit = calorie_limit;
		this.dailyCalorieTotal = daily_calorie_total;
		this.carbsGramsLimit = carbs_grams_limit;
	}
	

	public Long getGoalsPk() {
		return goalsPk;
	}

	public void setGoalsPk(Long goalsPk) {
		this.goalsPk = goalsPk;
	}

	public int getUserId() {
		return userId;
	}

	public void setUserId(int userId) {
		this.userId = userId;
	}

	public int getCalorieLimit() {
		return calorieLimit;
	}

	public void setCalorieLimit(int calorieLimit) {
		this.calorieLimit = calorieLimit;
	}

	public int getDailyCalorieTotal() {
		return dailyCalorieTotal;
	}

	public void setDailyCalorieTotal(int dailyCalorieTotal) {
		this.dailyCalorieTotal = dailyCalorieTotal;
	}

	public int getCarbsGramsLimit() {
		return carbsGramsLimit;
	}

	public void setCarbsGramsLimit(int carbsGramsLimit) {
		this.carbsGramsLimit = carbsGramsLimit;
	}

	@Override
	// adding valueOf() to each field and its data <T> 9/04 compiler changed Long goalsPk
	public String toString() {
		return "UserGoals [goals_pk=" + String.valueOf(goalsPk) + ", user_id=" + Integer.valueOf(userId) + ", calorie_limit=" + Integer.valueOf(calorieLimit)
				+ ", daily_calorie_total=" + Integer.valueOf(dailyCalorieTotal) + ", carbs_grams_limit=" + Integer.valueOf(carbsGramsLimit) + "]";
	}
	/*
	@Override
	// adding valueOf() to each field and its data <T>
	public String toString() {
		return "UserGoals [goals_pk=" + goalsPk + ", user_id=" + userId + ", calorie_limit=" + calorieLimit
				+ ", daily_calorie_total=" + dailyCalorieTotal + ", carbs_grams_limit=" + carbsGramsLimit + "]";
	} */
//	public String toString() {
//		return "UserGoals [goals_pk=" + goalsPk + ", user_id=" + userId + ", calorie_limit=" + calorieLimit
//				+ ", daily_calorie_total=" + dailyCalorieTotal + ", carbs_grams_limit=" + carbsGramsLimit + "]";
//	}
	
	// unused code
	/* 
	 * 	
//	public Long getUser_fk() {
//		return userFk;
//	}
//	public void setUser_fk(Long user_fk) {
//		this.userFk = user_fk;
//	}
//	public int getCalorie_limit() {
//		return calorieLimit;
//	}
//	public void setCalorie_limit(int calorie_limit) {
//		this.calorieLimit = calorie_limit;
//	}
//	public int getDaily_calorie_total() {
//		return dailyCalorieTotal;
//	}
//	public void setDaily_calorie_total(int daily_calorie_total) {
//		this.dailyCalorieTotal = daily_calorie_total;
//	}
//	public int getCarbs_grams_limit() {
//		return carbsGramsLimit;
//	}
//	public void setCarbs_grams_limit(int carbs_grams_limit) {
//		this.carbsGramsLimit = carbs_grams_limit;
//	}
//	public Long getGoals_pk() {
//		return goalsPk;
//	}
//	public void setGoals_pk(Long goals_pk) {
//		this.goalsPk = goals_pk;
//	}

	 * */
	/* @JsonIgnore
	public Long getUserPK() {
		return goals_pk;	
	} 
	*/


}