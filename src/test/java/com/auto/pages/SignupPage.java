package com.auto.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SignupPage extends BasePage {

	private By password = By.cssSelector("input#password");
	private By day = By.id("days");
	private By month = By.id("months");
	private By year = By.id("years");
	private By firstname= By.id("first_name");
	private By lastname= By.id("last_name");
	private By address = By.id("address1");
	private By country = By.id("country");
	private By state = By.id("state");
	private By city = By.id("city");
	private By zipCode = By.id("zipcode");
	private By mobNumber = By.id("mobile_number");
	private By createAc = By.xpath("//button[@data-qa=\"create-account\"]");
	private By AccCreateMessage = By.xpath("//h2[@data-qa=\"account-created\"]");
	
	public SignupPage(WebDriver driver){
		super(driver);
	}
	
	private void enterFirstName(String fname) {
		enterText(firstname, fname);
	}
	
	private void enterLastName(String lname) {
		enterText(lastname, lname);
	}
	
	private void enterAddress(String addres) {
		enterText(address, addres);
	}
	
	private void enterCountry(String cuntry) {
		enterText(country, cuntry);
	}
	
	private void enterState(String sname) {
		enterText(state, sname);
	}
	
	private void enterCity(String cty) {
		enterText(city, cty);
	}
	
	private void enterZipCode(String zip) {
		enterText(zipCode,zip);
	}
	
	private void enterMobileNumber(String number) {
		enterText(mobNumber, number);
	}
	
	private void selectDay(String dday) {
		SelectByValue(day, dday);
	}
	
	private void selectMonth(String mmonth) {
		SelctByVisibleText(month, mmonth);
	}
	
	private void selectYear(String yyear) {
		SelectByValue(year, yyear);
	}
	
	private void enterpassword(String paswd) {
		ScrollToElement(password);
		enterText(password,paswd);
	}
	
	private void enterDateOfBirth(String date) {
		String[] data = date.split("/");		
		selectDay(data[0]);
		selectMonth(data[1]);
		selectYear(data[2]);
	}
	
	private void clickonCreateAccount()
	{
		click(createAc);
	}
	
	public void createUserAccount(String pswd,String dob,String fisname, String lasname,
			String adrs, String cntry, String st, String city, String zip, String mobile) {
		enterpassword(pswd);
		enterDateOfBirth(dob);
		enterFirstName(fisname);
		enterLastName(lasname);
		enterAddress(adrs);
		enterCountry(cntry);
		enterState(st);
		enterCity(city);
		enterZipCode(zip);
		enterMobileNumber(mobile);
		clickonCreateAccount();
	}
	public boolean checkCreateAccountMessage() {
		return isElementDisplayed(AccCreateMessage);
	}
	
}
