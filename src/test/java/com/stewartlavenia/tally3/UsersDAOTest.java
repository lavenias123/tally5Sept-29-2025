package com.stewartlavenia.tally3;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.CoreMatchers.is;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.sql.ResultSet;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

import com.stewartlavenia.tally3.entity.DailyMealOrder;
import com.stewartlavenia.tally3.entity.Users; 
import com.stewartlavenia.tally3.entity.UserGoals;


class UsersDAOTest {

	private Tally3Dao dao;
	
	@BeforeEach
	void setUpBeforeClass() throws Exception {
		DriverManagerDataSource datasource = new DriverManagerDataSource();
		datasource.setUrl("jdbc:mysql://localhost:3306/tallyCalCarbsDaily");
		datasource.setUsername("calCalc");
		datasource.setPassword("calCalc");
		datasource.setDriverClassName("com.mysql.cj.jdbc.Driver");
	
		dao = new Tally3Dao(new JdbcTemplate(datasource));
	}
	

	@AfterEach
	void tearDownAfterClass() throws Exception {
	}

	@Test
	void testList() {
		List<Users> listUsers = dao.list();
		assertFalse(listUsers.isEmpty());

	}
	/*
	 * It keeps creating multiple copies of this user. That's why it's commented out
	@Test
	void testSave() { // works
		Users users = new Users(36, "Jeff", "Simpson", "jSimpson@gmail.com", "000-010-8989");
		dao.save(users);
	}
	*/
	@Test
	void testGet() { // works
		int user_id = 1;
		Users user = dao.get(user_id);
//		System.out.println(user_id);
		assertNotNull(user);
	}
	
	@Test
	void testUpdate() { 
		Users user = new Users();
		
		user.setUserId(2);
		user.setFirstName("Shelly");
		user.setLastName("Peterson");
		user.setEmail("sPeterson.gmail.com");
		user.setPhone("333-111-7777");
		
		dao.update(user);
		//System.out.println(user);
	}
	
	@Test
	void testDelete() { // works
		int user_id = 23;
		dao.delete(user_id);
	}



	// ************************ Testing Daily Meal Order ************************
	
	//--------------------------------------
	// dailyMealOrder is empty?
	//--------------------------------------

	@Test
	void testOrderList() {
		List<DailyMealOrder> listMeals = dao.orderList();
		assertThat(listMeals.isEmpty());
	}
	
		
	//---------------------------------------------------------
		// Determine if userId is a customer with goals 4-25-25
	//---------------------------------------------------------
	
	@Test
	void shouldFindCustomer_whenIdExists() {
		int user_id = 3; 
		// when
		boolean isValid = dao.getCustomerId(user_id);
		System.out.println("From @Test UserId " + user_id + " " + isValid);
		// then
			assertThat(isValid);
	}
	
	


	//-------------------------------------------------------
		// Given a user_id get their calorie & carb goals -- One Table
	//-------------------------------------------------------

//################################## 09-15 using previous code	
	
//************************ Testing 6-05 | 5-31 code ************************	
	
	@Test
	void shouldFindUserGoals_whenIdExists() {
		int user_id = 4; 
		// when
		List<UserGoals> isValid = dao.getCustomerGoals(user_id);
		// System.out.println("From @Test UserId " + user_id + " " + isValid);
		// then
		assertThat(isValid);
	}
// 9/26		
	@Test
	void shouldFindUserGoals_whenGivenId() {
		// given
		int user_id = 5;
//		String first_name;
//		int calorie_limit = 0;
		
		// when executed it retrieves first_name & calorie_limit
		List<List<Object>> retrieved = dao.pullInCustomerGoals(user_id, first_name, calorie_limit);
		
		// then validate what I expect vs actual
//		assertEquals(retrieved, "[Randall, [1525]], true");
//		assertEquals("[[Randall], [1525]]", retrieved);
		//assertTrue(first_name, "Sigfloyd"); Output: True
		//assert(calorie_limit, 1625); Output: True
		
		assertThat(first_name).startsWith("J");

	}



	
	
	
////################################	
////################################	
	
} // usersDaoTest class end	

//##################################
////################################
	
	//--------------------------------------
		// Unused CODE goes below
	//--------------------------------------

	//##################################
	
	
	/*
	//##################################
	 
	
	//##################################
		//-------------------------------------------------------
			// Given a user_id get their calorie & carb goals USING TWO TABLES
		//-------------------------------------------------------
	
	//##################################
	
	
	/*
	@Test
	void shouldFindUserGoals_whenIdExists() {
		int user_id = 4; 
		// when
		// 6-5 I commented out this (m) DAO line 341 2 classes
		List<UserGoals> isValid = dao.getCustomerGoals(user_id);
		// System.out.println("From @Test UserId " + user_id + " " + isValid);
		// then
		assertThat(isValid);
	}
	*/

	/*
////################################## 9/12 new @Test
	@Test
	void shouldFindUserGoals_whenGivenId() {
		// given
		int user_id = 5;
		String first_name = "";
		int calorie_limit = 0;
		
		// when executed it retrieves first_name & calorie_limit
		List<List<Object>> retrieved = dao.pullInCustomerGoals(user_id, first_name, calorie_limit);
		
		// then validate what I expect vs actual
		assertEquals(retrieved, "[Randall, [1525]], true");
		

	}
*/	
	
/*		
////################################## 9/11 new @Test
// should modeling src: given-when-then
	@Test
	void shouldFindUserGoals_whenGivenId() {
		// given
		int user_id = 5;
		String first_name = null;
		int calorie_limit = 0;
		
		/* 
		
		first_name = retrieveName.dao.pullCustomerFName
		calorie_limit = retrieveCalorieLimit.dao
		then create a (m) to call both these sep (m)s I've got these sep (m)s already created. Or Mike said I can create a (c)
		
		
		
		// when executed it retrieves first_name & calorie_limit
		List<List<Object>> retrieved = dao.pullInCustomerGoals(user_id, first_name, calorie_limit);
		
		// then validate what I expect vs actual
		
		// err change <Type> to String
		String[] should = {"Randall", "1525", "true"};
		
		// data type for actual??? C
		String [] actual = Arrays.asList(retrieved);
//		List<Object> actual = Arrays.asList(retrieved); // deepToString still err
		assertThat(actual, is(should)); // added import for is()
		
	}
	*/
	////################################## 9/11 end should model	
/*	
	@Test
	void shouldFindUserGoals_forGivenId() {
		int user_id = 4; 
		// when
		List<List<Object>> isValid = dao.getCustomerGoals(user_id);
//		7/30 changes from toStr() to deepToString()
		
		System.out.println("From @Test UserId " + user_id);
		System.out.println(Arrays.asList(isValid));
//		System.out.println("From @Test UserId " + isValid);
		//		System.out.println("From @Test UserId " + user_id + " " + isValid);
		
		// then
		assertThat(isValid);
		
		// modeling e.g.
		assertEquals(Arrays.toString(isValid.get(0).toArray()), "[4, Lisa]");
		//assertEquals(Arrays.deepToString(arrayOfObjects), "[John, 2, [We, Are, Inside]]");
//	assertEquals(Arrays.toString(isValid.get(1).toArray()), "[5, Randall]");
		//assertEquals(List.valueOf(List<List<Object>>, isValid), "[5, Randall]");
		
			
	} */
//	@Test
//	void shouldFindUserGoals_forGivenId() {
//		int user_id = 5; 
//		// when
//		List<UserGoals> isValid = dao.getCustomerUserGoals(user_id);
////		System.out.println("From @Test UserId " + user_id + " " + isValid);
//		// then
//			assertThat(isValid);
//	}

	/*
	//##################################
			//-------------------------------------------------------
				// Given a user_id get their calorie & carb goals 5-5 Test Failed bad SQL grammar
			//-------------------------------------------------------
	@Test
	void shouldJoinUserGoals_forGivenId() {
		int user_id = 1; 
		// when
		List<Users> isValid = dao.joinUsersAndUserGoals(user_id);
		// System.out.println("From @Test UserId " + user_id + " " + isValid);
		// then
			assertThat(isValid);
	}
	
	*/
	
	
	//--------------------------------------
		// Get customer goals 4-24-25 
		// 4/24 test failed when id wasn't found in DB 4/25 fixed w/try/catch
		
	//--------------------------------------
	/*
		@Test
		void shouldFindUserGoals_whenIdExists() {
			int user_id = 13; // test fails when id isn't found
			
			// when
			boolean isValid = dao.getCustomerGoals(user_id);
			System.out.println("From @Test " + isValid);
			// then
			if (isValid) {
				assertThat(isValid);
				System.out.println("User Id " + user_id + " is valid");
			} else {
				assertFalse(!isValid);
				System.out.println("User Id" + user_id + " is not valid");
			}
//			assertThat(isValid);
//			assertFalse(isValid);
		}
		*/
	/*
		@Test
		void whenUserIdDoesNotExists() {
			// given an ID
			int user_id = 16;
			
			// when DB is checked
			boolean isNotValid = dao.getCustomerGoalsFailed(user_id);
			
			// then return ID isn't found
			assertThat(isNotValid);
			System.out.println("From the test, this userId: " + user_id + "wasn't found ." + isNotValid);
		}
		
		*/
		/**/
	// ************************ Testing shouldFindUserGoals Ends ************************
	
	
	
	/*
	//----------------------------------------------------------------------
	//	Given a valid mealType, and eles a meal will be created 4-2
	//----------------------------------------------------------------------
	@Test
	void testCreateMeal() {
		
		DailyMealOrder dmo = new DailyMealOrder();
		dmo.setDailyMealOrder_id(9);
//		dmo.setMealDate(LocalDate.now());
		dmo.setMealDate("2025-04-2");
		dmo.setUser_fk(22);
		dmo.setPortionSize(2);
		dmo.setQuantity(1);
		dmo.setEachMealCalories(157);
		dmo.setEachMealCarbs(18);
		dmo.setMeal_type("SNACK_2");
		
		assertThat((dmo != null));
		
		dao.createMeal(dmo);
		System.out.println("This meal consist of: " + dmo);
			
	} // testCreateMeal end 
	*/
	// ************************  ************************

	
	
	
	// ************************ Testing shouldFindUserGoals Ends ************************
//} // usersDaoTest class end


//--------------------------------------
// copy to fix goes below
//--------------------------------------

/*
 * 
//--------------------------------------
//Login code isn't working yet
//--------------------------------------
// January 2025 userLogin Tests
@Test
void testLogin() {
	List<Users> listUserLogin = dao.userLogin();
	assertNull(listUserLogin);
//	assertNotNull(listUserLogin);
	//assertTrue(listUserLogin.isEmpty());
	//System.out.println("Should be Empty because Where first_name = ? and phone = ?");
	
	//String first_name = "Jackie O";
	//String phone = "355-626-2888";
	//assertNotNull(listUserLogin);
	System.out.println(listUserLogin); //output []Jackie O355-626-2888
}
*/

	/*
	@Test
	public void returnResults() {
		List<Users> searchResults = dao.acquireFNorLN("Boogie", "?");
		for (Users user:searchResults) {
			System.out.println("UName: "+ first_name(),
					"LName: "+ last_Name());
			
		}
		assertEquals(2, searchResults.size());
	}
*/


	

