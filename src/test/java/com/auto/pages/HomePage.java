package com.auto.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage{

	private By logoutBtn= By.xpath("//a[text() =' Logout']");
	
	public HomePage(WebDriver driver) {
		super(driver);
	}
	
	
	public boolean CheckforLogoutBtn() {
		return isElementDisplayed(logoutBtn);
	}
}
