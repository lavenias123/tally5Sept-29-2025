package com.stewartlavenia.tally3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.BeanPropertySqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.simple.SimpleJdbcInsert;
import org.springframework.stereotype.Repository;

import com.stewartlavenia.tally3.entity.DailyMealOrder;
import com.stewartlavenia.tally3.entity.UserGoals;
import com.stewartlavenia.tally3.entity.Users;

import java.sql.ResultSet;
import java.sql.SQLException;

import java.util.Collection;

@Repository
public class Tally3Dao {
	
	@Autowired
	private JdbcTemplate jdbcTemplate;
	
	// generate constructor using fields
	public Tally3Dao(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}

	// the entity list to return
	public List<Users> list() {
		String sql = "Select * from Users";
		
		List<Users> listUsers = jdbcTemplate.query(sql, BeanPropertyRowMapper.newInstance(Users.class));
		
		return listUsers;
	}
	
	// the customer list to return
	public List<Users> customerList() {
		
		
		String sql = "Select * from users "
				+ "join user_goals ON users.user_id = user_goals.user_id";
//				+ " where calorie_limit = 1300;"; returns carol's data
//				+ "join user_goals ON users.user_id = user_goals.user_id;";
//				+ "join user_goals using(user_id);";
		
		List<Users> listCustomers = jdbcTemplate.query(sql, BeanPropertyRowMapper.newInstance(Users.class));
		
		return listCustomers;
	}
	
	
	// insert a new row into DB
	public void save(Users users) {
		SimpleJdbcInsert insertActor = new SimpleJdbcInsert(jdbcTemplate);
		insertActor.withTableName("users").usingColumns("first_name", "last_name", "email", "phone");
		BeanPropertySqlParameterSource param = new BeanPropertySqlParameterSource(users);
		insertActor.execute(param);
	}
	
	// get a specific row from DB
	public Users get(int user_id) {
		String sql = "Select * from users where user_id = ?";
		Users user = jdbcTemplate.queryForObject(sql, BeanPropertyRowMapper.newInstance(Users.class), user_id);
		
		return user;
		
	}
	
	// create or update DB
	public void update(Users users) {
		String sql = "Update users SET first_name=:firstName, last_name=:lastName, email=:email, phone=:phone WHERE user_id =:userId";
		BeanPropertySqlParameterSource param = new BeanPropertySqlParameterSource(users);
		NamedParameterJdbcTemplate template = new NamedParameterJdbcTemplate(jdbcTemplate);
		template.update(sql, param);
	}
	
	// delete a user

	public void delete(int user_id) {
		
		String sql = "delete from users Where user_id = ?";
		
		jdbcTemplate.update(sql, user_id);
	}

	public List<Users> searchForUser(String first_name, String last_name) {	
		
		String sql = "Select * from users where first_name = ? or last_name = ?";
		List<Users> listResults = jdbcTemplate.query(sql, BeanPropertyRowMapper.newInstance(Users.class), first_name, last_name);
		//System.out.println("From the DAO " + listResults);
		//System.out.println("From the DAO This is the first name " + first_name);
		
		if (listResults.isEmpty()) {
			System.out.println("From the DAO: Sorry name not found");
			return null;
		} else {
			return listResults; 
		
		} 
		
		
	} // searchForUser end
	
	// search for first_name
	
public List<Users> searchByFirstName(String first_name) {	
		
		String sql = "Select * from users where first_name = ?";
		List<Users> firstNameListResults = jdbcTemplate.query(sql, BeanPropertyRowMapper.newInstance(Users.class), first_name);
		System.out.println("From the DAO " + firstNameListResults);
		System.out.println("From the DAO This is the first name " + first_name);
		
		if (firstNameListResults.isEmpty()) {
			System.out.println("From the DAO: Sorry first name: " + first_name + " was not found");
			return null;
		} else {
			return firstNameListResults; 
		
		} 
		
		
	} // searchForFirstName end

// search for last_name

public List<Users> searchByLastName(String last_name) {	
	
	String sql = "Select * from users where last_name = ?";
	List<Users> lastNameListResults = jdbcTemplate.query(sql, BeanPropertyRowMapper.newInstance(Users.class), last_name);
	System.out.println("From the DAO " + lastNameListResults);
	System.out.println("From the DAO This is the last name " + last_name);
	
	if (lastNameListResults.isEmpty()) {
		System.out.println("From the DAO: Sorry last name: " + last_name + " was not found");
		return null;
	} else {
		return lastNameListResults; 
	
	} 
	
	
} // searchForLastName end

// ------------------- create user login 01-10-25 -------------------

// search for user with this phone number
//public List<Users> userLoginResult(String first_name, String phone) {
	//String sql= "Select * from users Where first_name = ? And phone = ?";
	//List<Users> user = jdbcTemplate.query(sql, BeanPropertyRowMapper.newInstance(Users.class), first_name, phone);
//			 return user;
//}

//--------------------------------------
// --------------------------------------

//------------------- create user login 01-14-25  -------------------

//public List<Users> userLoginResult(String first_name, String phone) {
public List<Users> userLogin (String first_name, String phone) {
	String sql= "Select * from users Where first_name = ? And phone = ?";
	List<Users> userLoginResult = jdbcTemplate.query(sql, BeanPropertyRowMapper.newInstance(Users.class), first_name, phone);
	
	System.out.println("From the DAO " + userLoginResult);
	System.out.println("From the DAO This is the last name " + first_name + phone);
	
	if(userLoginResult.isEmpty()) {
		System.out.println("From the DAO: Sorry the name & phone doesn't match!");
		return null;
	} else {
		System.out.println("This is from the DAO: " + userLoginResult.size());
		//System.out.println();
		return userLoginResult;
	}
}

// empty constructor needed -- 1/24/25 w/out caused pkg err
//public List<Users> userLogin() {
//	return null;
//}

//--------------------------------------
// inserting DB data values into dailyMeals.html

public List<Users> gFname(String first_name) {
	String sql = "select * from users where user_id=3";
//	String sql = "select * from users where first_name = Dan And user_id= 29";
	List<Users> dMealcustomer = jdbcTemplate.query(sql, BeanPropertyRowMapper.newInstance(Users.class), first_name);
	System.out.println("This is the DAO " + dMealcustomer);
	return dMealcustomer;
}

//--------------------------------------
// dailyMealOrder is empty?
//--------------------------------------

public List <DailyMealOrder> orderList() {
	String sql= "Select * From dailyMealOrder";
	List<DailyMealOrder> listMeals = jdbcTemplate.query(sql, BeanPropertyRowMapper.newInstance(DailyMealOrder.class));
	return listMeals;
}

//--------------------------------------
// save a daily Meal Order
//--------------------------------------
public void createMeal(DailyMealOrder dmo) {
	SimpleJdbcInsert insertActor = new SimpleJdbcInsert(jdbcTemplate); 
	insertActor.withTableName("dailyMealOrder").usingColumns("dailyMealOrder_id", "mealDate", "user_id", "portionSize", "quantity", "eachMealCalories", "eachMealCarbs", "meal_type");
	BeanPropertySqlParameterSource param = new BeanPropertySqlParameterSource(dmo);
	insertActor.execute(param);
}
//##################################


//--------------------------------------------------
	//Determine if userId has goals 4-25-25
//--------------------------------------------------

public boolean getCustomerId(int user_id) {
	String sql = "SELECT distinct user_id "
			+ "FROM users u "
			+"JOIN user_goals ug USING user_id "
			+ "WHERE user_id = ?";
			
try {
	jdbcTemplate.queryForObject(sql, BeanPropertyRowMapper.newInstance(Users.class), user_id);
	
} catch (EmptyResultDataAccessException e){
		return false;
	}
return true;

}

//################################## 6/05 adapt to two class example
		//-------------------------------------------------------
			// Given a user_id get their calorie & carb goals from Users & UserGoals
		//-------------------------------------------------------	


public Users mapRow(ResultSet rs, int rowNum) throws SQLException {

	String sql = "select distinct u.user_id, u.first_name, u.last_name, ug.calorie_limit, ug.carbs_grams_limit "
			+ "from user_goals ug "
			+ "right join users u ON ug.user_id = u.user_id "
			+ "Where u.user_id = ?;";
	
	UserGoals userGoals = (new BeanPropertyRowMapper<>(UserGoals.class)).mapRow(rs, rowNum);

	Users user = (new BeanPropertyRowMapper<>(Users.class)).mapRow(rs, rowNum);
	
//	userGoals.setUserId(rowNum);
	user.setUserGoals(userGoals);
	
	System.out.println("From the DAO: " + user + rowNum);
	// Output for userGoal as well. From @Test UserId 5 null
	return user;
	//	return listCustomerGoalsResults listCustomerGoalsResultsFromUsers;	
	
}
	//################################## 6/5 end



////################################## 9/15 I'm MOVING ON FROM THIS CHALLENGE
// 9/15 go and find DAO (m) that retrieves a users goal

////################################## 9/11 new (m)
////------------------------------------------------------------------------
//// Given a user_id get their calorie & carb goals from Users & UserGoals
////------------------------------------------------------------------------	

////################################## 9/22 remove .addAll which is for making a copy of an existing ALisst
public List<List<Object>> pullInCustomerGoals(int user_id, String first_name, int calorie_limit){
	
	
	List<List<Object>> attainCustomerGoals = new ArrayList<List<Object>>();
	System.out.println("Outer list is empty after creation: " + attainCustomerGoals.isEmpty());
	
//	try {
//	attainCustomerGoals.isEmpty();
	attainCustomerGoals.add(new ArrayList<>());
	System.out.println("Outer list is empty after .add 0: " + attainCustomerGoals.isEmpty());
	// no code runs after this line except for catch{}
	
	attainCustomerGoals.add(new ArrayList<>());
	System.out.println("Outer list is empty .add 1: " + attainCustomerGoals.isEmpty());
//	try {
	// were these two list added?
	System.out.println("Outer list size after two inner are created: " + attainCustomerGoals.size());
//	attainCustomerGoals.size();
	try {
	// create my queries
	List<Object> captureCustomerFirstNameFromDB = jdbcTemplate.query("Select * From Users Where user_id=? AND first_name =?;", BeanPropertyRowMapper.newInstance(Object.class), user_id, first_name);
	
	List<Object> grabCustomerGoalsFromDB = jdbcTemplate.query("Select * From user_goals Where user_id=? AND calorie_limit =?;", BeanPropertyRowMapper.newInstance(Object.class), user_id, calorie_limit);
	
//	try {
	
		// did the qrys return anything?
		captureCustomerFirstNameFromDB.size();
		grabCustomerGoalsFromDB.size();
	
		
		// outer list set index
		attainCustomerGoals.set(0, captureCustomerFirstNameFromDB);
		attainCustomerGoals.set(1, grabCustomerGoalsFromDB);
		
		// traditional loop of inner list
	//	for(int i = 0; i<captureCustomerFirstNameFromDB.size(); i++) {
		for(int i = 0; i<captureCustomerFirstNameFromDB.size(); i++) {
			if(captureCustomerFirstNameFromDB.isEmpty()) {
				System.out.println("Sorry innerList is empty!");
			}
			Object current = captureCustomerFirstNameFromDB.get(i);
			System.out.println("From DAO captureCustomerFirstNameFromDB " + current);
		}
		
		for(int j = 0; j<grabCustomerGoalsFromDB.size(); j++) {
			Object current2 = grabCustomerGoalsFromDB.get(j);
			System.out.println("From DAO grabCustomerGoalsFromDB " + current2);
		}
	} catch (IndexOutOfBoundsException e) {
		System.out.println("DB returned no results for this ID? " + user_id);
		return null; // <[]> output
	}
		// outer list
		return attainCustomerGoals;
} // new (m) retrieve end



/* This ret an index out of bound err, which stopped the app. I should wrap all .qrys into try/catch statements as my SOP!!!
 *  9/16 I'm integrating (m) with try/catch

public List<List<Object>> pullInCustomerGoals(int user_id, String first_name, int calorie_limit){
	
	
	List<List<Object>> attainCustomerGoals = new ArrayList<List<Object>>();
	System.out.println("Outer list is empty after creation: " + attainCustomerGoals.isEmpty());
	
//	try {
//	attainCustomerGoals.isEmpty();
	attainCustomerGoals.addAll(0, new ArrayList<List<Object>>());
	System.out.println("Outer list is empty after .addAll 0: " + attainCustomerGoals.isEmpty());
	// no code runs after this line except for catch{}
	
	attainCustomerGoals.addAll(1, new ArrayList<List<Object>>());
	System.out.println("Outer list is empty .addAll 1: " + attainCustomerGoals.isEmpty());
//	try {
	// were these two list added?
	System.out.println("Outer list size after two inner are created " + attainCustomerGoals.size());
//	attainCustomerGoals.size();
	try {
	// create my queries
	List<Object> captureCustomerFirstNameFromDB = jdbcTemplate.query("Select * From Users Where user_id=?;", BeanPropertyRowMapper.newInstance(Object.class), user_id, first_name);
	
	List<Object> grabCustomerGoalsFromDB = jdbcTemplate.query("Select * From UserGoals Where user_id=?;", BeanPropertyRowMapper.newInstance(Object.class), user_id);
	
//	try {
	
		// did the qrys return anything?
		captureCustomerFirstNameFromDB.size();
		grabCustomerGoalsFromDB.size();
	
		
		// outer list set index
		attainCustomerGoals.set(0, captureCustomerFirstNameFromDB);
		attainCustomerGoals.set(1, grabCustomerGoalsFromDB);
		
		// traditional loop of inner list
	//	for(int i = 0; i<captureCustomerFirstNameFromDB.size(); i++) {
		for(int i = 0; i<captureCustomerFirstNameFromDB.size(); i++) {
			if(captureCustomerFirstNameFromDB.isEmpty()) {
				System.out.println("Sorry innerList is empty!");
			}
			Object current = captureCustomerFirstNameFromDB.get(i);
			System.out.println("From DAO captureCustomerFirstNameFromDB " + current);
		}
		
		for(int j = 0; j<grabCustomerGoalsFromDB.size(); j++) {
			Object current2 = grabCustomerGoalsFromDB.get(j);
			System.out.println("From DAO grabCustomerGoalsFromDB " + current2);
		}
	} catch (IndexOutOfBoundsException e) {
		System.out.println("DB returned no results for this ID? " + user_id);
		return null; // <[]> output
	}
		// outer list
		return attainCustomerGoals;
} // new (m) retrieve end

 */ 

/*
////################################## 8/21
////------------------------------------------------------------------------
//	// Given a user_id get their calorie & carb goals from Users & UserGoals
////------------------------------------------------------------------------	

public List<List<Object>> getCustomerGoals(int user_id) {

List<List<Object>> userGoalList = new ArrayList<List<Object>>();

userGoalList.add(new ArrayList<Object>());
userGoalList.add(new ArrayList<Object>());

int itsSizeIs = userGoalList.size();
boolean emptyOrNot = userGoalList.isEmpty();
System.out.println("DAO: After .add, is userGoalList empty? " + emptyOrNot + " " + itsSizeIs);

List<Object> listCustomerGoalsResults = jdbcTemplate.query("select ug.calorie_limit, ug.carbs_grams_limit FROM user_goals ug Where ug.user_id = ?;", BeanPropertyRowMapper.newInstance(Object.class), user_id);

List<Object> listCustomerGoalsResultsFromUsers = jdbcTemplate.query("select distinct u.user_id, u.first_name, u.last_name FROM users u Where u.user_id = ?;", BeanPropertyRowMapper.newInstance(Object.class), user_id);

userGoalList.isEmpty();
System.out.println("DAO: After .qry, is userGoalList empty? " + emptyOrNot  + " " + itsSizeIs);

userGoalList.set(0, listCustomerGoalsResults);
userGoalList.set(1, listCustomerGoalsResultsFromUsers);

/* This is only for working with Strings ""
StringBuilder sb = new StringBuilder();
Object objToString = sb.listCustomerGoalsResults.Arrays.deepToString();
System.out.println("This is objToString " + objToString);

//StringBuilder sb = new StringBuilder();
//Object objToString = sb.append(userGoalList);
//System.out.println("This is objToString " + objToString);

userGoalList.isEmpty();
System.out.println("DAO: After .set, is userGoalList empty? " + emptyOrNot + " " + itsSizeIs);

	//	System.out.println(result);
//	System.out.println();
	


System.out.println(Arrays.asList(listCustomerGoalsResults));
//System.out.println(Arrays.toString(listCustomerGoalsResults));
//System.out.println("From the DAO: " + userGoalList.get(0).toArray().toString() + userGoalList.get(1).toArray().toString());


// working with valueOf() 9/4
List<Object> x = List<Object>.valueOf(listCustomerGoalsResultsFromUsers);
return x;
//return Object.valueOf(listCustomerGoalsResultsFromUsers);
// Integer x =Integer.valueOf(9);

return userGoalList;



}


/* ////################################## 6/13
////------------------------------------------------------------------------
//	// Given a user_id get their calorie & carb goals from Users & UserGoals
////------------------------------------------------------------------------	

public List<List<Object>> getCustomerGoals(int user_id) {

List<List<Object>> userGoalList = new ArrayList<List<Object>>();

userGoalList.add(new ArrayList<Object>());
userGoalList.add(new ArrayList<Object>());

List<Object> listCustomerGoalsResults = jdbcTemplate.query("select ug.calorie_limit, ug.carbs_grams_limit FROM user_goals ug Where ug.user_id = ?;", BeanPropertyRowMapper.newInstance(Object.class), user_id);

List<Object> listCustomerGoalsResultsFromUsers = jdbcTemplate.query("select distinct u.user_id, u.first_name, u.last_name FROM users u Where u.user_id = ?;", BeanPropertyRowMapper.newInstance(Object.class), user_id);

userGoalList.set(0, listCustomerGoalsResults);
userGoalList.set(1, listCustomerGoalsResultsFromUsers);

/* traditional loop won't work
for(int i=0; i<listCustomerGoalsResults.parallelStream(); i++) {
	
}


// for(var result : listCustomerGoalsResults) {
	// System.out.println("Return from the DAO " + Arrays.asList(result));
	//	System.out.println(result);
//	System.out.println();
	
}


System.out.println(Arrays.asList(listCustomerGoalsResults));
//System.out.println(Arrays.toString(listCustomerGoalsResults));
//System.out.println("From the DAO: " + userGoalList.get(0).toArray().toString() + userGoalList.get(1).toArray().toString());


return userGoalList;
}
*/


/* 7/1 before I start trying out the print article solutions
 * System.out.println(Arrays.toString(userGoalList.get(0).toArray()));
System.out.println("From the DAO: " + userGoalList.get(0).toArray().toString() + userGoalList.get(1).toArray().toString());

 * ==================
 * Hard coded sql
String sql = "select distinct u.user_id, u.first_name, u.last_name, ug.calorie_limit, ug.carbs_grams_limit "
	+ "from user_goals ug "
	+ "right join users u ON ug.user_id = u.user_id "
	+ "Where u.user_id = ?;";
	
*/

//System.out.print(Arrays.toString(listCustomerGoalsResults.toArray()));
//PrintStream printStream = new PrintStream(29df4d43);
//printStream.print((Object@29df4d43));
//return listCustomerGoalsResults listCustomerGoalsResultsFromUsers;


////################################## 6/6

//##################
		//-------------------------------------------------------
			// Given a user_id get their calorie & carb goals from UserGoals 5-1
		//-------------------------------------------------------	

public List<UserGoals> getCustomerUserGoals(int user_id) {
	String sql = "SELECT distinct ug.user_id, ug.calorie_limit, ug.carbs_grams_limit, ug.daily_calorie_total "
			+ "FROM user_goals ug "
			+" WHERE ug.user_id = ?;"; // eliminated extra users list
		

//	List<Users> listCustomerGoalsResults = jdbcTemplate.query(sql, BeanPropertyRowMapper.newInstance(Users.class),(UserGoals.class), user_id);
List<UserGoals> listCustomerUserGoalsResults = jdbcTemplate.query(sql, BeanPropertyRowMapper.newInstance(UserGoals.class), user_id);
	if(listCustomerUserGoalsResults.isEmpty()) {
		System.out.println("From the DAO: Goals not found for this userId.");
		return null;
		
	}else {
		System.out.println("From the DAO: " + listCustomerUserGoalsResults);
		
		return listCustomerUserGoalsResults;
		
	}
	
}
//##################################
		//-------------------------------------------------------
			// Given a user_id get their calorie & carb goals from UserGoals 5-5
//			Modeling customerList()
		//-------- JOIN DIDN'T WORK bad SQL grammar
//the customer list to return
	public List<Users> joinUsersAndUserGoals(int user_id) {
		String sql = "Select * from Users "
				+ "join user_goals ON users.user_id = user_goals.user_id;";
//				+ "join user_goals using(user_id);";
		
		List<Users> usersAndUserGoalsList = jdbcTemplate.query(sql, BeanPropertyRowMapper.newInstance(Users.class));
		
		return usersAndUserGoalsList;
	}

	public List<UserGoals> mapRow(int user_id) {
		return null;
//		return jdbcTemplate.query(sql, mapRow);
	}


	///################################## 5/31
//	//-------------------------------------------------------
//		// Given a user_id get their calorie & carb goals from Users & UserGoals
//	//-------------------------------------------------------	


public List <UserGoals> getCustomerGoals(int user_id) {

String sql = "select distinct u.user_id, u.first_name, u.last_name, ug.calorie_limit, ug.carbs_grams_limit "
		+ "from user_goals ug "
		+ "right join users u ON ug.user_id = u.user_id "
		+ "Where u.user_id = ?;";

List <UserGoals> listCustomerGoalsResults = jdbcTemplate.query(sql, BeanPropertyRowMapper.newInstance(UserGoals.class), user_id);

List <Users> listCustomerGoalsResultsFromUsers = jdbcTemplate.query(sql, BeanPropertyRowMapper.newInstance(Users.class), user_id);

System.out.println("From the DAO: " + listCustomerGoalsResults + "/n" + listCustomerGoalsResultsFromUsers);
return listCustomerGoalsResults;
//	return listCustomerGoalsResults listCustomerGoalsResultsFromUsers;

/* Output:
 * From the DAO: [UserGoals [goals_pk=null, user_id=4, calorie_limit=1450, daily_calorie_total=0, carbs_grams_limit=435]]/n[Users [userId=4, firstName=Lisa, lastName=Twlight, email=null, phone=null, userGoals=null]]

 */

}
////################################## 5/31


	
	
	
//##################################
}					// Tally3Dao end
//##################################










//--------------------------------------
	// Unused CODE goes below
//--------------------------------------

//##################################



/*
* //public List <String> getCustomerGoals(int user_id) {
* //public boolean getCustomerGoals(int user_id) {

//List <UserGoals> listResult= jdbcTemplate.queryForObject
* 
* 	String sql = "select users.user_id, users.first_name, calorie_limit, carbs_grams_limit "
		+ " from users "
		+ "JOIN user_goals ON user_goals.user_id = users.user_id "
		+ " where user_goals.user_id = ?;";
*/



//################################## 5/31 end

//List <Users> listUsersNameResults = jdbcTemplate.queryForObject(sql, BeanPropertyRowMapper.newInstance(Users.class), user_id);
//System.out.println("From the DAO: " + listCustomerGoalsResults);
//return listCustomerGoalsResults;
//return listUsersNameResults;
/*
String sql = "select DISTINCT user_id, first_name, calorie_limit, carbs_grams_limit "
		+ "from user_goals JOIN users ON users.user_id = user_goals.user_id";


try {
	if(jdbcTemplate.queryForObject(sql, BeanPropertyRowMapper.newInstance(Users.class), user_id) != null) {
		System.out.println("From the DAO: Goals were found for this userId.");
		return true;
	}
	 else {
		System.out.println("From the DAO: Goals not found for this userId.");
		return false;
	}
	
} catch (EmptyResultDataAccessException e){
	System.out.println("From the DAO: Goals not found for this userId.");
	return false;
}

	
	/*
	try {
	} catch(TransientDataAccessResourceException e) {
	
	// Its catching all user_ids as false
	System.out.println(e);
	return false;
}

return true;
/*
if(listCustomerGoalsResults.isEmpty()) {
	System.out.println("From the DAO: Goals not found for this userId.");
	return null;
	
} else {
	System.out.println("From the DAO: " + listCustomerGoalsResults);
	
	return listCustomerGoalsResults;
	// System.out.println();
} */



/* 5/17

String sql = "select DISTINCT users.user_id, users.first_name, calorie_limit, carbs_grams_limit "
		+ "from users LEFT JOIN user_goals ON user_goals.user_id = users.user_id "
		+ "where user_id = ?;";
		*/
/*
5/16
String sql = "select DISTINCT user_id, first_name, calorie_limit, carbs_grams_limit "
	+ "from users u, user_goals ug "
	+ "where u.user_id = ug.user_id = ?";
//	+ "where u.user_id = ? AND ug.user_id = ?"; // bad syn
//	+ "where u.user_id = ug.user_id";	
//+ "where u.user_id AND ug.user_id = 3"; // test failed param err

//List <Users> listCustomerGoalsResults = jdbcTemplate.queryForObject(sql, BeanPropertyRowMapper.newInstance(Users.class), user_id);	
*/


//String sql = "select distinct user_id, first_name, last_name, calorie_limit, carbs_grams_limit\n"
//+ "from users u "
//+ " join user_goals ug ON ug.user_id = u.user_id;";
//copied from WorkBench doesn't return data from users Table

//String sql = "SELECT distinct u.user_id, u.first_name, ug.calorie_limit, ug.carbs_grams_limit, ug.daily_calorie_total "
//+ "FROM users u "
//+"LEFT JOIN user_goals ug ON ug.user_id = u.user_id "
//+ "WHERE u.user_id = ?;";


//List<Users> listCustomerGoalsResults = jdbcTemplate.query(sql, BeanPropertyRowMapper.newInstance(Users.class),(UserGoals.class), user_id);
//List <UserGoals> listCustomerGoalsResults = jdbcTemplate.query(sql, BeanPropertyRowMapper.newInstance(UserGoals.class), user_id);
//##################################


//--------------------------------------
	// Get customer goals 4-28-25
//--------------------------------------
// String sql = "SELECT distinct user_id, first_name, calorie_limit, carbs_grams_limit "


//##################################
//--------------------------------------
	// Get customer goals 4-24-25
//--------------------------------------
/*
* // output err Incorrect result size expected 1, actual 0
* The solution was adding the try/catch block and returning false;
public boolean getCustomerGoals(int user_id) {
	String sql = "SELECT distinct user_id, first_name, calorie_limit, carbs_grams_limit "
			+ "FROM users u "
			+"JOIN user_goals ug ON ug.user_id = u.user_id "
			+ "WHERE user_id = ?";
			//+ "WHERE user_id = given_user_id"; // returns user_id 1 row
	
	boolean customerGoalsExist = jdbcTemplate.queryForObject(sql, BeanPropertyRowMapper.newInstance(Users.class), user_id) != null;
	if(true) {
	System.out.println("From the DAO " + customerGoalsExist);
	} else {
		System.out.println("From the DAO userId isn't a customer" + customerGoalsExist);
	}
	return customerGoalsExist;
}

public boolean getCustomerGoalsFailed(int user_id) {
	String sql = "SELECT distinct user_id, first_name, calorie_limit, carbs_grams_limit "
			+ "FROM users u "
			+"JOIN user_goals ug ON ug.user_id = u.user_id "
			+ "WHERE user_id = ?";

	boolean customerGoalsDoesNotExist = jdbcTemplate.query(sql, BeanPropertyRowMapper.newInstance(Users.class)) == null;
System.out.println("From the DAO " + customerGoalsDoesNotExist);
return customerGoalsDoesNotExist;
}
*/
/*
 * //--------------------------------------
	// Get customer goals 4-11-25
//--------------------------------------

//public boolean getCustomerGoals(int given_user_id) {
public boolean getCustomerGoals(int user_id) {
	String sql = "SELECT user_id, first_name, calorie_limit, carbs_grams_limit "
			+ "FROM users u "
			+"JOIN user_goals ug ON ug.user_id = u.user_id "
			+ "WHERE user_id = 13";
			//+ "WHERE user_id = given_user_id"; // returns user_id 1 row
	
	boolean customerGoalsExist = jdbcTemplate.query(sql, BeanPropertyRowMapper.newInstance(Users.class)) != null;
	return customerGoalsExist;
} */

//##################################
// search test tutorial
//public List<Users> acquireFNorLN(String first_name, String last_name) {
//	String sql= "Select * from users Where first_name = ?, "
//			+ " OR last_name = ?";
//	List<Users> user = jdbcTemplate.query(sql, BeanPropertyRowMapper.newInstance(Users.class), first_name, last_name);
//			 return user;
//}
/*
// not being used
public List<Users> acquireFNorLN(String first_name, String last_name) {
	try {
		String sql= "Select * from users Where first_name = ?" 
				+ " OR last_name = ?";
		List<Users> user = jdbcTemplate.query(sql, BeanPropertyRowMapper.newInstance(Users.class), first_name, last_name);
				 return user;
				 
		}catch (EmptyResultDataAccessException e){
			System.out.println("Expected at least one row returned but zero results found.");
			return null;
		}catch (IncorrectResultSizeDataAccessException e){
			System.out.println("The result wasn't the expected size.");
			return null;
		}
}
*/




//##################################

/* 
public void save(Users users) {
	SimpleJdbcInsert insertActor = new SimpleJdbcInsert(jdbcTemplate);
	insertActor.withTableName("users").usingColumns("first_name", "last_name", "email", "phone");
	BeanPropertySqlParameterSource param = new BeanPropertySqlParameterSource(users);
	insertActor.execute(param);
}
* 
* 
* 
* */	
/*
	// search for a specific user in DB
//		public Users searchForUser(String first_name, String last_name, String email, String phone) {
	public String List<Users> searchForUser(String first_name) {
//			String sql = "Select * from users where user_id = ? "
//			String sql = "Select * from users where first_name = ?, "
			String sql = "Select * from users where last_name = ?";
//					+ "And first_name = ?, "
//					+ " OR last_name = ?, "
//					+ " OR email = ?, "
//					+ " OR phone = ?";
//			Users users = jdbcTemplate.queryForObject(sql, BeanPropertyRowMapper.newInstance(Users.class), first_name, last_name, email, phone);
			Users users = jdbcTemplate.query(sql, BeanPropertyRowMapper.newInstance(Users.class), first_name);
			System.out.println(users);
			return users;
			
		}
// 10-1 I'm adding try/catch block
	public List<Users> searchForUser(String first_name, String last_name) {
		String sql = "Select * from users where first_name = ? or last_name = ?";
		List<Users> listResults = jdbcTemplate.query(sql, BeanPropertyRowMapper.newInstance(Users.class), first_name, last_name);
		System.out.println("From the DAO " + listResults);
		System.out.println("This is the first name " + first_name);
		return listResults; // changed from users 7/30 how can I return nada!
	}

	
}
*/
