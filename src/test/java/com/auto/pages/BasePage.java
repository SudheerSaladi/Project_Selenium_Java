package com.auto.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BasePage {

	protected WebDriver driver;
	protected Select select;
	protected WebDriverWait wait;
	
	public BasePage(WebDriver driver) {
		this.driver=driver;
	}
	
	public WebElement getElement(By locator) {
		return driver.findElement(locator);
	}
	
	public void click(By locator) {
		getElement(locator).click();
	}
	
	public void enterText(By locator,String data) {
		getElement(locator).sendKeys(data);
	}
	
	public boolean isElementDisplayed(By locator) {
		waitforElementoDisplay(locator);
		return getElement(locator).isDisplayed();
	}
	
	public void SelectByValue(By locator, String value) {
		select = new Select(getElement(locator));
		select.selectByValue(value);
	}
	
	public void SelctByVisibleText(By locator, String text) {
		select = new Select(getElement(locator));
		select.selectByVisibleText(text);
	}
	
	public void selectByIndex(By locator, int index){
		select = new Select(getElement(locator)) ;
		select.selectByIndex(index);
	}
	
	public void SelectAllByPartialText(By locator, String text) {
		select = new Select(getElement(locator));
		select.selectByContainsVisibleText(text);
	}
	
	public void waitforElementoDisplay(By locator) {
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    wait.until(
            ExpectedConditions.visibilityOf(getElement(locator))
          );
	}
	
	public void ScrollToElement(By locator) {
		Actions action = new Actions(driver);
		action.scrollToElement(getElement(locator)).build().perform();
			    
	}
}
