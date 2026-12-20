package com.Hospital.MediCareAutomation;




import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class AppointmentManagementTest extends BaseTest {

    @BeforeClass
    public void openAppointmentsPage() {
        driver.get("https://jstestingacademy.co.in/qa-apps/medicare/appointments.html");
    }

    @Test(priority = 1)
    public void verifyAppointmentSearchField() {

        WebElement search = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.id("appt-search"))
        );

        Assert.assertTrue(search.isDisplayed());
        System.out.println("TC23: Appointment search field is displayed");
    }

    @Test(priority = 2)
    public void verifyAppointmentFilter() {

        WebElement filter = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.id("appt-filter"))
        );

        Assert.assertTrue(filter.isDisplayed());
        System.out.println("TC24: Appointment filter is displayed");
    }

    @Test(priority = 3)
    public void verifyFilterOptions() {

        Select select = new Select(driver.findElement(By.id("appt-filter")));

        Assert.assertEquals(select.getOptions().size(), 4);
        System.out.println("TC25: All four filter options are available");
    }

    @Test(priority = 4)
    public void selectUpcomingAppointments() {

        Select select = new Select(
            wait.until(ExpectedConditions.elementToBeClickable(By.id("appt-filter")))
        );

        select.selectByVisibleText("Upcoming");

        Assert.assertEquals(
            select.getFirstSelectedOption().getText(), "Upcoming"
        );

        System.out.println("TC26: Upcoming filter selected successfully");
    }

    @Test(priority = 5)
    public void selectCompletedAndCancelledAppointments() {

        Select select = new Select(driver.findElement(By.id("appt-filter")));

        select.selectByVisibleText("Completed");
        Assert.assertEquals(select.getFirstSelectedOption().getText(), "Completed");

        select.selectByVisibleText("Cancelled");
        Assert.assertEquals(select.getFirstSelectedOption().getText(), "Cancelled");

        System.out.println("TC27: Completed and Cancelled filters verified");
    }
}
