package com.auto.tests;

import static org.testng.Assert.assertTrue;

import org.testng.annotations.Test;

import com.auto.pages.LoginPage;
import com.auto.pages.SignupPage;

public class TC001  extends BaseTest{
	
	@Test(description ="Test Case 1: Register User")
	public void Registeration() throws InterruptedException {
		
		LoginPage loginpage = new LoginPage(driver);		
		loginpage.SignUp("Sudheer", "hjyg@gmail.com");
		
		SignupPage signuppage = new SignupPage(driver);
		signuppage.createUserAccount("poiuy@134", "21/June/2020", "Siddu", "Saladi", "ABC colony, Main Street, XYZ", "India", "Andhra Pradesh", "Vizag", "5333099", "7098765432");
		
		//Validation.
	    assertTrue(signuppage.checkCreateAccountMessage(),"Account is not created!!");
		System.out.println("Account is Created Successfully !");
	}

}
