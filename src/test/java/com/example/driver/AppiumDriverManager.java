package com.example.driver;

import com.example.config.ConfigReader;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

import java.net.MalformedURLException;
import java.net.URI;
import java.time.Duration;

public class AppiumDriverManager {

    private static final ThreadLocal<AppiumDriver> DRIVER = new ThreadLocal<>();

    private AppiumDriverManager() {
    }

    public static void initDriver() {
        if (DRIVER.get() != null) {
            return;
        }
        UiAutomator2Options options = new UiAutomator2Options()
                .setPlatformName(ConfigReader.get("platform.name"))
                .setAutomationName(ConfigReader.get("automation.name"))
                .setDeviceName(ConfigReader.get("device.name"))
                .setAppPackage(ConfigReader.get("app.package"))
                .setAppActivity(ConfigReader.get("app.activity"))
                .setNoReset(true)
                .setNewCommandTimeout(Duration.ofSeconds(120));

        try {
            AppiumDriver driver = new AndroidDriver(
                    URI.create(ConfigReader.get("appium.server.url")).toURL(),
                    options
            );
            DRIVER.set(driver);
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException("Invalid appium.server.url", e);
        }
    }

    public static AppiumDriver getDriver() {
        AppiumDriver driver = DRIVER.get();
        if (driver == null) {
            throw new IllegalStateException("AppiumDriver is not initialized for the current thread.");
        }
        return driver;
    }

    public static void quitDriver() {
        AppiumDriver driver = DRIVER.get();
        if (driver != null) {
            try {
                driver.quit();
            } finally {
                DRIVER.remove();
            }
        }
    }
}
