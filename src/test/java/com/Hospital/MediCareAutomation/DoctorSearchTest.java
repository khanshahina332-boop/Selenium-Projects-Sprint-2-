package com.Hospital.MediCareAutomation;


import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class DoctorSearchTest extends BaseTest{
	
	@BeforeMethod
	public void openDoctorPage() {
	    driver.get("https://jstestingacademy.co.in/qa-apps/medicare/doctors.html");
	}
	
	 // TC06: Verify speciality dropdown
    @Test(priority = 1)
    public void verifySpecialityDropdown() {

        WebElement speciality = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.id("filter-speciality")
            )
        );

        Assert.assertTrue(
            speciality.isDisplayed(),
            "TC05: Speciality dropdown is not displayed"
        );

        System.out.println("TC05: Speciality dropdown is displayed");
    }

    // TC07: Verify speciality options
    @Test(priority = 2)
    public void verifySpecialityOptions() {

        WebElement dropdown = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.id("filter-speciality")
            )
        );

        Select select = new Select(dropdown);

        Assert.assertTrue(
            select.getOptions().size() > 1,
            "TC06: No speciality options available"
        );

        System.out.println(
            "TC06: Total specialities: " + select.getOptions().size()
        );
    }

    // TC08: Select Cardiology
    @Test(priority = 3)
    public void selectCardiology() {

        WebElement dropdown = wait.until(
            ExpectedConditions.elementToBeClickable(
                By.id("filter-speciality")
            )
        );

        Select select = new Select(dropdown);

        select.selectByVisibleText("Cardiology");

        Assert.assertEquals(
            select.getFirstSelectedOption().getText(),
            "Cardiology"
        );

        System.out.println("TC07: Cardiology selected successfully");
    }

    // TC09: Select Dermatology
    @Test(priority = 4)
    public void selectDermatology() {

        WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(
                By.id("filter-speciality")
            )
        );

        Select select = new Select(dropdown);

        select.selectByVisibleText("Dermatology");

        Assert.assertEquals(
            select.getFirstSelectedOption().getText(),
            "Dermatology"
        );

        System.out.println("TC08: Dermatology selected successfully");
    }

    // TC10: Reset speciality filter
    @Test(priority = 5)
    public void resetSpecialityFilter() {

        WebElement dropdown = wait.until(
            ExpectedConditions.elementToBeClickable(
                By.id("filter-speciality")
            )
        );

        Select select = new Select(dropdown);

        select.selectByVisibleText("Cardiology");

        select.selectByVisibleText("All specialities");

        Assert.assertEquals(
            select.getFirstSelectedOption().getText(),
            "All specialities"
        );

        System.out.println("TC09: Speciality filter reset successfully");
    }

    // TC11: Verify doctor search
    @Test(priority = 6)
    public void verifyDoctorSearch() {

        WebElement searchBox = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector(
                    "input[placeholder='Search doctors by name or speciality']"
                )
            )
        );

        searchBox.sendKeys("Cardiology");

        Assert.assertEquals(
            searchBox.getAttribute("value"),
            "Cardiology"
        );

        System.out.println("TC10: Doctor search input verified");
    }
}