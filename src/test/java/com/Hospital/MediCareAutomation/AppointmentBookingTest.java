
package com.Hospital.MediCareAutomation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AppointmentBookingTest extends BaseTest {

    @Test
    public void bookAppointmentAndVerifyDetails() {

        System.out.println("TC19: STARTING APPOINTMENT BOOKING");

        driver.get("https://jstestingacademy.co.in/qa-apps/medicare/doctor.html?id=D003");

        System.out.println(" Doctor page opened");

        // Select appointment date
        By date = By.cssSelector("[data-testid='date-1']");

        wait.until(ExpectedConditions.elementToBeClickable(date)).click();

        System.out.println(" Date selected");

        // Select appointment time
        By slot = By.cssSelector("[data-testid='slot-1030']");

        wait.until(ExpectedConditions.elementToBeClickable(slot)).click();

        System.out.println(" Time slot selected");

        // Click Book Slot
        By bookSlot = By.id("book-slot");

        wait.until(ExpectedConditions.elementToBeClickable(bookSlot)).click();

        // Wait for booking form
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("patient-name")));

       // System.out.println("TC23: Booking form opened");

        // Fill patient details
        driver.findElement(By.id("patient-name")).sendKeys("Test Patient");
        driver.findElement(By.id("patient-age")).sendKeys("25");
        driver.findElement(By.id("patient-mobile")).sendKeys("9876543210");
        driver.findElement(By.id("patient-email")).sendKeys("test@gmail.com");

        // Confirm appointment
        By confirm = By.id("confirm-appointment");

        wait.until(ExpectedConditions.elementToBeClickable(confirm)).click();

        System.out.println(" Appointment booking submitted");
    }


    // TEST CASE 2: Invalid mobile number

    @Test
    public void verifyInvalidMobileNumber() {

        driver.get("https://jstestingacademy.co.in/qa-apps/medicare/doctor.html?id=D003");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("[data-testid='date-1']"))).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("[data-testid='slot-1100']"))).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.id("book-slot"))).click();

        WebElement mobile = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("patient-mobile")));

        mobile.sendKeys("12345");

        boolean valid = (Boolean) ((JavascriptExecutor) driver)
                .executeScript("return arguments[0].checkValidity();", mobile);

        Assert.assertFalse(valid,
                "TC20: Invalid mobile number was accepted by the form");
    }


    // TEST CASE 3: Invalid email address

    @Test
    public void verifyInvalidEmailAddress() {

        driver.get("https://jstestingacademy.co.in/qa-apps/medicare/doctor.html?id=D003");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("[data-testid='date-1']"))).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("[data-testid='slot-1100']"))).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.id("book-slot"))).click();

        WebElement email = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("patient-email")));

        email.sendKeys("shahina@");

        boolean valid = (Boolean) ((JavascriptExecutor) driver)
                .executeScript("return arguments[0].checkValidity();", email);

        Assert.assertFalse(valid,
                "TC21: Invalid email address was accepted by the form");
    }


    // TEST CASE 4: Empty patient name

    @Test
    public void verifyEmptyPatientName() {

        driver.get("https://jstestingacademy.co.in/qa-apps/medicare/doctor.html?id=D003");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("[data-testid='date-1']"))).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("[data-testid='slot-1100']"))).click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.id("book-slot"))).click();

        WebElement name = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("patient-name")));

        name.clear();

        boolean valid = (Boolean) ((JavascriptExecutor) driver)
                .executeScript("return arguments[0].checkValidity();", name);

        Assert.assertFalse(valid,
                "TC22: Empty patient name was accepted by the form");
    }
}
