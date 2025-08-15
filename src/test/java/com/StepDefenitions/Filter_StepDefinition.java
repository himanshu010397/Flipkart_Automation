package com.StepDefenitions;

import org.openqa.selenium.By;

import com.Baseclass.Library;
import com.Pages.Filter_Page;
import com.Pages.SearchPage;
import com.ResuableFunctions.SeleniumResuable;

import io.cucumber.java.en.Then;

public class Filter_StepDefinition extends Library {
	Filter_Page fp;
	SeleniumResuable se;
	@Then("Select Minimum and Maximum Amount")
	public void select_minimum_and_maximum_amount() throws InterruptedException {
		fp=new Filter_Page(driver);
		se=new SeleniumResuable(driver);
		
		String beforeFilterString = driver.findElement(By.xpath("(//div[@class=\"col col-7-12\"])[1]")).getText();
		System.out.println("BEFORE FILTER : "+beforeFilterString);
	    fp.setMinimumValue("10000");
	    //driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	    
	    se.waits();
	    fp.setMaximumValue("20000");
	    se.waits();
	}

	@Then("Select the Brand")
	public void select_the_brand() throws InterruptedException {
		fp.setBrandName();
		se.waits();
	}

	@Then("Select the Ram")
	public void select_the_ram() throws InterruptedException {
	    fp.setRam();
	    se.waits();
	}

	@Then("Select the Battery Capacity")
	public void select_the_battery_capacity() throws InterruptedException {
	    fp.clickBattery();
	    se.waits();
	}

	@Then("It should displayed the Filtered Result")
	public void it_should_displayed_the_filtered_result() {
		System.out.println("**********************************************************");
		String afterFilterString = driver.findElement(By.xpath("(//div[@class=\"col col-7-12\"])[1]")).getText();
		System.out.println("After FILTER : "+afterFilterString);
	}
}
