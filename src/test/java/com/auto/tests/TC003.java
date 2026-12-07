package com.auto.tests;

import static org.testng.Assert.*;
import org.testng.annotations.Test;
import com.auto.pages.LoginPage;

public class TC003 extends BaseTest{

	@Test(description ="Test Case 3: Login User with incorrect email and password")
	public void TC003_InvalidLogin() {
		
		LoginPage loginpage = new LoginPage(driver);
	
		loginpage.Login("Sudheer123@gmail.com", "Abc123");
		
		//Validation.
		assertTrue(loginpage.checkForLoginErrorMsg(),"Login Successful");
		System.out.println("Login Failed with invalid details");
		
	}
}
