package com.Pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import com.Baseclass.Library;
import com.ResuableFunctions.SeleniumResuable;

public class SearchPage extends Library {
	
	public SearchPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		
	}
	
	SeleniumResuable se;
	@FindBy(xpath = "//input[@title = 'Search for Products, Brands and More']")
	WebElement Searchtext;
	
	@FindBy(xpath = "//html[@lang='en-IN']")
	WebElement homePage;
	
	WebElement Searchresult = driver.findElement(By.xpath("//input[@name='q']"));
	
	@FindBy(xpath = "//div[@class=\"_75nlfW\"]")
	List<WebElement> Entireresult;
	
	@FindBy(xpath = "(//div[@class='_75nlfW'])[3]")
	WebElement ThirdResult;
	
		
	
	public void Search(String Text) {
		
		se = new SeleniumResuable(driver);
		se.EnterValue(Searchtext, Text);
	}
	
	public void Clicksearch() {
		Searchtext.sendKeys(Keys.ENTER);
	}
	public void homeScreen() {
		System.out.println(homePage.isDisplayed());
	}
	public void Result() {
		//System.out.println(Searchresult.isDisplayed());
		System.out.println(driver.getTitle());
	}
	
	public void printEntireResult() {
		se.MultipleGetText(Entireresult);
		
	}
	
	public void printThirdResult() {
		se.Getvalue(ThirdResult);
	}
	
	
	
}
