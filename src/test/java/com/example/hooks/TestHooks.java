package com.example.hooks;

import com.example.driver.AppiumDriverManager;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

public class TestHooks {

    @Before("@mobile")
    public void setUpMobile() {
        AppiumDriverManager.initDriver();
    }

    @After("@mobile")
    public void tearDownMobile(Scenario scenario) {
        try {
            if (scenario.isFailed()) {
                byte[] screenshot = ((TakesScreenshot) AppiumDriverManager.getDriver())
                        .getScreenshotAs(OutputType.BYTES);
                scenario.attach(screenshot, "image/png", "mobile-failure-screenshot");
            }
        } finally {
            AppiumDriverManager.quitDriver();
        }
    }
}
