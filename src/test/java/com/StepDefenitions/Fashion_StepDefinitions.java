package com.StepDefenitions;

import com.Baseclass.Library;
import com.Pages.Fashion_Page;
import com.Pages.Filter_Page;
import com.ResuableFunctions.SeleniumResuable;

import io.cucumber.java.en.*;

public class Fashion_StepDefinitions extends Library{
	Fashion_Page fPage=new Fashion_Page(driver);;
	SeleniumResuable se=new SeleniumResuable(driver);;
	
	@Given("User to move to the Fashion link and click")
	public void user_to_move_to_the_fashion_link_and_click() throws InterruptedException {
		System.out.println("Before Clicking Fashion Link");
		se.getTitle();
		fPage.click_fashion_icon();
	}

	@When("Curson to move to the Kids link")
	public void curson_to_move_to_the_kids_link() {
	    fPage.move_To_Kids_Link();
	}

	@When("Move to Girls dress and click")
	public void move_to_girls_dress_and_click() {
	    fPage.click_dress_and_skirts();
	}

	@When("Click the price high to low link")
	public void click_the_price_high_to_low_link() {
	    fPage.sort_Price_Low_To_High();
	}

	@Then("It should display the relevent details and get the title")
	public void it_should_display_the_relevent_details_and_get_the_title() {
		System.out.println("After Clicking Fashion Link");
		se.getTitle();
	}
}
