package com.auto.tests;

import static org.testng.Assert.assertTrue;

import org.testng.annotations.Test;

import com.auto.pages.HomePage;
import com.auto.pages.LoginPage;

public class TC002 extends BaseTest{

	@Test(description ="Test Case 2: Login User with correct email and password")
	public void TC002_ValidLogin() {

		LoginPage loginpage = new LoginPage(driver);
		HomePage homepage = new HomePage(driver);

		loginpage.Login("hjyg@gmail.com", "poiuy@134");

		//Validation.
		assertTrue(homepage.CheckforLogoutBtn(),"Failed to Login");
		System.out.println("User Successfully LoggedIn");

	}

}
