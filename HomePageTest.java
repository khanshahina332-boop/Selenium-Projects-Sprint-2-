package com.Hospital.MediCareAutomation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class HomePageTest extends BaseTest{
	 @Test(priority = 1)
	    public void verifyHomePageTitle() {
		    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

		    wait.until(ExpectedConditions.titleContains("MediCare"));
		    
			

	        String actualTitle = driver.getTitle();

	        System.out.println("Page Title: " + actualTitle);

	        Assert.assertTrue(
	            actualTitle.contains("MediCare Hospital"),
	            "Homepage title is incorrect"
	        );
	    }

	    // TC02: Verify website URL
	    @Test(priority = 2)
	    public void verifyHomePageURL() {
	    	

	        String actualURL = driver.getCurrentUrl();

	        System.out.println("Current URL: " + actualURL);

	        Assert.assertTrue(
	            actualURL.contains("/qa-apps/medicare/"),
	            "Incorrect homepage URL"
	        );
	    }

	    // TC03: Verify doctor search field
	    @Test(priority = 3)
	    public void verifyDoctorSearchField() {

	    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

	        WebElement searchBox = wait.until(
	            ExpectedConditions.visibilityOfElementLocated(
	                By.cssSelector("input[placeholder='Search doctors by name or speciality']")
	            )
	        );


	        Assert.assertTrue(
	            searchBox.isDisplayed(),
	            "Doctor search field is not displayed"
	        );
	    }

	    // TC04: Verify doctor search functionality
	    @Test(priority = 5)
	    public void verifyDoctorSearch() {

	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	        By searchBox = By.cssSelector(
	            "input[placeholder='Search doctors by name or speciality']"
	        );

	        WebElement search = wait.until(
	            ExpectedConditions.visibilityOfElementLocated(searchBox)
	        );

	        search.sendKeys("Cardiology");

	        wait.until(ExpectedConditions.attributeToBe(
	            searchBox, "value", "Cardiology"
	        ));

	        String enteredText = driver.findElement(searchBox)
	                                   .getAttribute("value");

	        Assert.assertEquals(enteredText, "Cardiology");

	        System.out.println("Doctor search functionality verified successfully");
	    }
	    // TC05: Verify navigation links
	    @Test(priority = 5)
	    public void verifyNavigationLinks() {
	    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

	        WebElement homeLink = wait.until(
	            ExpectedConditions.visibilityOfElementLocated(
	                By.linkText("Home")
	            )
	        );


	        Assert.assertTrue(
	            driver.findElement(By.linkText("Home")).isDisplayed()
	        );

	        Assert.assertTrue(
	            driver.findElement(By.linkText("Find a Doctor")).isDisplayed()
	        );

	        Assert.assertTrue(
	            driver.findElement(By.linkText("My Appointments")).isDisplayed()
	        );

	        Assert.assertTrue(
	            driver.findElement(By.linkText("Lab Reports")).isDisplayed()
	        );

	        System.out.println("All navigation links are displayed");
	    }
	}