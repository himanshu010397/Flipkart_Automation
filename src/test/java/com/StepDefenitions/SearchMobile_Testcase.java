package com.StepDefenitions;

import java.io.IOException;
import java.time.Duration;
import java.util.concurrent.TimeUnit;

import com.Baseclass.Library;
import com.Pages.SearchPage;

import io.cucumber.java.en.*;

public class SearchMobile_Testcase extends Library{
	SearchPage sp;
	@Given("Launch the Flipkart Application")
	public void launch_the_flipkart_application() throws IOException {
		launchapplication();
	}
	
	@When("Close the popup")
	public void close_the_popup() {
	    System.out.println(driver.getTitle());
	}

	@Then("It should Navigate to the homepage")
	public void it_should_navigate_to_the_homepage() {
	    sp=new SearchPage(driver);
	    sp.homeScreen();
	}

	@Given("Enter the Text in the Search Field")
	public void enter_the_text_in_the_search_field() {
	    sp.Search("Mobile");
	}

	@When("Click the search button")
	public void click_the_search_button() {
	    sp.Clicksearch();
	}

	@Then("It should navigate to the search result page and display the relevent details")
	public void it_should_navigate_to_the_search_result_page_and_display_the_relevent_details() {
	    sp.Result();
	}
	
	@Then("Extract the result and print in console")
	public void extract_the_result_and_print_in_console() {
	    sp.printEntireResult();
	    System.out.println("*****************************");
	    
	}

	@Then("Print the Third result and keep it in the console")
	public void print_the_third_result_and_keep_it_in_the_console() {
	    sp.printThirdResult();
	}
	

}
