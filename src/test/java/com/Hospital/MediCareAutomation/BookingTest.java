
package com.Hospital.MediCareAutomation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
//import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class BookingTest extends BaseTest {

    @BeforeClass
    public void openBookingPage() {

        // Step 1: Open doctor profile
        driver.get(
            "https://jstestingacademy.co.in/qa-apps/medicare/doctor.html?id=D003"
        );

        // Step 2: Select appointment date
        By date = By.cssSelector("[data-testid='date-1']");

        wait.until(
            ExpectedConditions.elementToBeClickable(date)
        ).click();

        // Step 3: Select time slot
        By timeSlot = By.cssSelector("[data-testid='slot-1100']");

        wait.until(
            ExpectedConditions.elementToBeClickable(timeSlot)
        ).click();

        // Step 4: Click Book this slot
        By bookButton = By.id("book-slot");

        wait.until(
            ExpectedConditions.elementToBeClickable(bookButton)
        ).click();

        // Step 5: Wait for booking form
        wait.until(
            ExpectedConditions.urlContains("book.html")
        );

        wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.id("patient-name")
            )
        );

        System.out.println("==Booking form loaded successfully==");
    }

    // TC01: Verify booking page URL
    @Test(priority = 1)
    public void verifyBookingPage() {

        Assert.assertTrue(
            driver.getCurrentUrl().contains("book.html")
        );

        System.out.println("TC11: Booking page URL Verified!");
    }

    // TC02: Verify patient name field
    @Test(priority = 2)
    public void verifyPatientNameField() {

        WebElement name = driver.findElement(
            By.id("patient-name")
        );

        Assert.assertTrue(name.isDisplayed());

        System.out.println("TC12: Patient name field verified");
    }

    // TC03: Verify age field
    @Test(priority = 3)
    public void verifyPatientAgeField() {

        WebElement age = driver.findElement(
            By.id("patient-age")
        );

        Assert.assertTrue(age.isDisplayed());
        Assert.assertEquals(age.getAttribute("min"), "0");
        Assert.assertEquals(age.getAttribute("max"), "120");

        System.out.println("TC13: Patient age field verified");
    }

    // TC04: Verify gender options
    @Test(priority = 4)
    public void verifyGenderOptions() {

        Assert.assertTrue(
            driver.findElement(By.id("gender-female")).isDisplayed()
        );

        Assert.assertTrue(
            driver.findElement(By.id("gender-male")).isDisplayed()
        );

        Assert.assertTrue(
            driver.findElement(By.id("gender-other")).isDisplayed()
        );

        System.out.println("TC14: Gender options verified");
    }

    // TC05: Verify mobile number field
    @Test(priority = 5)
    public void verifyMobileNumberField() {

        WebElement mobile = driver.findElement(
            By.id("patient-mobile")
        );

        Assert.assertTrue(mobile.isDisplayed());

        Assert.assertEquals(
            mobile.getAttribute("maxlength"), "10"
        );

        System.out.println("TC15: Mobile number field verified");
    }

    // TC06: Verify email field
    @Test(priority = 6)
    public void verifyEmailField() {

        WebElement email = driver.findElement(
            By.id("patient-email")
        );

        Assert.assertTrue(email.isDisplayed());

        System.out.println("TC16: Email field verified");
    }

    // TC07: Verify visit type options
    @Test(priority = 7)
    public void verifyVisitTypeOptions() {

        Select visitType = new Select(
            driver.findElement(By.id("visit-type"))
        );

        Assert.assertEquals(
            visitType.getOptions().size(), 4
        );

        visitType.selectByVisibleText("New consultation");

        Assert.assertEquals(
            visitType.getFirstSelectedOption().getText(),
            "New consultation"
        );

        System.out.println("TC17: Visit type options verified");
    }

    // TC08: Verify booking controls
    @Test(priority = 8)
    public void verifyBookingControls() {

        Assert.assertTrue(
            driver.findElement(By.id("symptoms")).isDisplayed()
        );

        Assert.assertTrue(
            driver.findElement(By.id("pay-online")).isDisplayed()
        );

        Assert.assertTrue(
            driver.findElement(By.id("confirm-appointment")).isDisplayed()
        );

        System.out.println("TC18: Booking controls verified");
    }
}
