package com.example.screens;

import com.example.config.ConfigReader;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SampleAppHomeScreen {

    private final WebDriverWait wait;

    // Generic Android Settings header / list locator as a safe out-of-the-box example
    private final By homeContainer = AppiumBy.className("android.widget.TextView");

    public SampleAppHomeScreen(AppiumDriver driver) {
        int timeoutSeconds = ConfigReader.getInt("explicit.wait.seconds");
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
    }

    public boolean isHomeHeaderVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(homeContainer)).isDisplayed();
    }
}
