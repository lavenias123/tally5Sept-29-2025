package com.stewartlavenia.tally3.entity;

// import javax.validation.constraints;
//import javax.validation.constraints.NotNull;
//import javax.validation.constraints.Size;



public class Users {
	private int userId;
	
	private String firstName;
	
	private String lastName;
	
	private String email;
	private String phone;
	private UserGoals userGoals;

	private UserGoals UserGoals;
	// generate super class constructor
	public Users() {
	}
//	
	public Users(int userId, String firstName, String lastName, String email, String phone, UserGoals userGoals) {
		super();
		this.userId = userId;
		this.firstName = firstName;
		this.lastName = lastName;
		this.email = email;
		this.phone = phone;
		this.UserGoals = userGoals; 
		
	}
	public int getUserId() {
		return userId;
	}
	public void setUserId(int user_id) {
		this.userId = user_id;
	}
	public String getFirstName() {
		return firstName;
	}
	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}
	public String getLastName() {
		return lastName;
	}
	public void setLastName(String lastName) {
		this.lastName = lastName;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPhone() {
		return phone;
	}
	public void setPhone(String phone) {
		this.phone = phone;
	}
	public UserGoals getUserGoals() {
		return userGoals;
	}
	public void setUserGoals(UserGoals userGoals) {
		this.userGoals = userGoals;
	}
	// display details of entity
	// entity users add valueOf()
	@Override
		public String toString() {
			return "Users [userId=" + Integer.valueOf(userId) + ", firstName=" + String.valueOf(firstName) + ", lastName=" + String.valueOf(lastName) + ", email=" + String.valueOf(email)
					+ ", phone=" + String.valueOf(phone) + ", userGoals=" + String.valueOf(userGoals)+"]";
		}

	
	/*
	@Override
	public String toString() {
		return "Users [userId=" + userId + ", firstName=" + firstName + ", lastName=" + lastName + ", email=" + email
				+ ", phone=" + phone + ", userGoals=" + userGoals+"]";
	} */
	
}	
	

