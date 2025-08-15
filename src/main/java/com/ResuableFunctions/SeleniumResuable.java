package com.ResuableFunctions;

import java.io.File;
import java.io.FileInputStream;
import java.util.List;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.apache.commons.io.FileUtils;

import com.Baseclass.Library;

public class SeleniumResuable extends Library {
	Actions act;
	public SeleniumResuable(WebDriver driver) {
		this.driver = driver;
	}
	
	//Enter Text of Element
	public void EnterValue(WebElement element, String Text) {
		try {
			element.sendKeys(Text);
		}catch (Exception e) {
			System.out.println("No such Element Exception");
		}
	}
	
	//Click on a Element
	public void click(WebElement element) {
		try {
			element.click();
		}catch (Exception e) {
			System.out.println("No such Element Exception");
		}
	}
	
	//Gets title of the page
	public void getTitle() {
		try {
			System.out.println(driver.getTitle());
		}
		catch (Exception e) {
			System.out.println("Title not found");
		}
	}
	
	//Takes the Screenshot of the testcase
	public void screenshot(String path) {
		TakesScreenshot ts = (TakesScreenshot)driver;
		File source = ts.getScreenshotAs(OutputType.FILE);
		
		try {
			FileUtils.copyFile(source, new File(path));
		} catch (Exception e) {
			System.out.println("Screenshot not found");
		}
	}
	
	public void MultipleGetText(List<WebElement> element) {
		List<WebElement> text = element;
		System.out.println(text.size());
		for(WebElement textCount:text) {
			String totalList = textCount.getText();
			System.out.println("********************************");
			System.out.println(totalList);
		}
	}
	public void Getvalue(WebElement element) {
		String text = element.getText();
		System.out.println(text);
		
	}
	
	public void dropdown(WebElement element, String Text) {
		Select drp = new Select(element);
		drp.selectByValue(Text);
	}
	
	public void scrollDown(WebElement element) {
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].click()", element);
		
	}
	
	public void waits() throws InterruptedException {
		Thread.sleep(2000);
	}
	
	public void mouseHover(WebElement element) {
		act = new Actions(driver);
		act.moveToElement(element).build().perform();
	}
	
	public void moveToElement(WebElement element) {
		act.moveToElement(element).click().build().perform();
	}
	
}
