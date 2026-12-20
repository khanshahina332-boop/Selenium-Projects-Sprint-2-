
package com.Hospital.MediCareAutomation;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.AfterSuite;

public class BaseTest {

    protected static WebDriver driver;
    protected static WebDriverWait wait;

    @BeforeSuite
    public void setUp() {

        if (driver == null) {

            driver = new ChromeDriver();

            wait = new WebDriverWait(
                driver, Duration.ofSeconds(15)
            );

            driver.manage().window().maximize();

            driver.get(
                "https://jstestingacademy.co.in/qa-apps/medicare/index.html"
            );
        }
    }

    @AfterSuite
    public void tearDown() {

        if (driver != null) {
            driver.quit();
            driver = null;
            wait = null;
        }
    }
}
