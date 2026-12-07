package com.auto.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {
	
	private By loginLink= By.xpath("//a[text()=' Signup / Login']");
	private By username= By.xpath("//input[@data-qa=\"login-email\"]");
	private By password= By.xpath("//input[@data-qa=\"login-password\"]");
	private By loginBtn= By.xpath("//button[@data-qa=\"login-button\"]");
	private By loginErrorMsg = By.xpath("//p[text()='Your email or password is incorrect!']");
	private By signupEmail= By.xpath("//input[@data-qa=\"signup-email\"]");
	private By signupName= By.xpath("//input[@data-qa=\"signup-name\"]");
	private By signUpLink=  By.xpath("//button[@data-qa=\"signup-button\"]");
	
	
	
	public LoginPage(WebDriver driver) {
		super(driver);
	}
	
	private void clickOnLoginLink() {
		click(loginLink);
	}
	
	private void enterEmailAddress(String email) {
		enterText(username, email);
	}
	
    private void enterPassword(String pswd) {
		enterText(password, pswd);
	}
    
    private void clickOnLogin() {
    	click(loginBtn);
    }
    
    private void enterSignUpEmail(String email)
    {
            enterText(signupEmail, email);
    }
    
    private void enterSignUpName(String name) {
    	enterText(signupName, name);
    }
    
    private void clickOnSignUp() {
    	click(signUpLink);
    }
    
    public void SignUp(String name, String email) {
    	clickOnLoginLink();
    	enterSignUpName(name);
    	enterSignUpEmail(email);
    	clickOnSignUp();
    }
    
    public void Login(String username, String Password) {
    	clickOnLoginLink();
    	enterEmailAddress(username);
    	enterPassword(Password);
    	clickOnLogin();	
    }
    
    public boolean checkForLoginErrorMsg() {
    	return isElementDisplayed(loginErrorMsg);
    }

}
