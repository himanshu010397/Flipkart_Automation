package com.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.Baseclass.Library;
import com.ResuableFunctions.SeleniumResuable;



public class Fashion_Page extends Library{
	SeleniumResuable se= new SeleniumResuable(driver);
	public Fashion_Page(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
		
	@FindBy(xpath = "//span[text()='Fashion']")
	WebElement fashion_icon;
	
	@FindBy(xpath = "//span[text()='Baby & Kids']")
	WebElement kidsAndBabyHeader;
	
	
	@FindBy(xpath = "//a[@title='Dresses & Skirts']")
	WebElement dressAndSkirts;
	
	
	@FindBy(xpath = "//div[text()='Price -- Low to High']")
	WebElement lowToHighSortElement;
	
	public void click_fashion_icon() throws InterruptedException {
		se.click(fashion_icon);
		se.waits();
	}
	public void move_To_Kids_Link() {
		se.mouseHover(kidsAndBabyHeader);
	}
	public void click_dress_and_skirts() {
		se.moveToElement(dressAndSkirts);
		
	}
	
	public void sort_Price_Low_To_High() {
		se.click(lowToHighSortElement);
		}
}
