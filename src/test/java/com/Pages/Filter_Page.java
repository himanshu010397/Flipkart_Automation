package com.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import com.Baseclass.Library;
import com.ResuableFunctions.SeleniumResuable;

public class Filter_Page extends Library{
	
	SeleniumResuable se;
	
	public Filter_Page(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(xpath = "//div[@class='suthUA']/select")
	WebElement MinimumAmountSelect;
	
	@FindBy(xpath = "//div[@class='tKgS7w']//select")
	WebElement MaximumAmountSelect;
	
	@FindBy(xpath = "//div[contains(text(),'OPPO)]/preceding-sibling::div")
	WebElement brand_Name;
	
	@FindBy(xpath = "//div[contains(text(),'3 GB')]/preceding-sibling::div")
	WebElement ram;
	
	@FindBy(xpath = "//div[contains(text(),'Battery Capacity')]/..")
	WebElement battery_Arrow;
	
	@FindBy(xpath = "//div[text() = '4000 - 4999 mAh']//preceding-sibling::div")
	WebElement battery_Capacity;
	
	public void setMinimumValue(String min_amt) {
		
		se = new SeleniumResuable(driver);
		se.dropdown(MinimumAmountSelect, min_amt);
		}
	
	public void setMaximumValue(String max_amt) {
		
		se = new SeleniumResuable(driver);
		se.dropdown(MaximumAmountSelect, max_amt);
	}
	
	public void setBrandName() {
		se.click(brand_Name);
	}
	
	public void setRam() {
		se.scrollDown(ram);
		se.click(ram);
	}
	
	public void clickBattery() {
		se.scrollDown(battery_Arrow);
		se.click(battery_Capacity);
		
	}
}
