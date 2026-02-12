package com.akakce.mobile.stepdefinitions;

import com.akakce.mobile.context.TestContext;
import com.akakce.mobile.utils.DriverManager;
import com.akakce.mobile.utils.Platform;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

import java.util.HashMap;
import java.util.Map;

public class Hooks {

    private final TestContext testContext;

    public Hooks(TestContext testContext) {
        this.testContext = testContext;
    }

    @Before
    public void setUp(Scenario scenario) {
        String platformParam = System.getProperty("platform", "ANDROID");
        Platform platform = Platform.valueOf(platformParam.toUpperCase());
        testContext.setPlatform(platform);

        Map<String, String> params = new HashMap<>();
        params.put("deviceName", System.getProperty("deviceName", "Samsung"));
        params.put("udid", System.getProperty("udid", "R5CXB14QYGD"));
        params.put("platformVersion", System.getProperty("platformVersion", "13"));
        params.put("automationName", System.getProperty("automationName", "UiAutomator2"));

        if (platform == Platform.ANDROID) {
            params.put("appPackage", System.getProperty("appPackage", "com.akakce.akakce"));
            params.put("appActivity", System.getProperty("appActivity", "com.akakce.akakce.ui.splash.SplashActivity"));
            String androidAppPath = System.getProperty("appPath");
            if (androidAppPath != null) {
                params.put("appPath", androidAppPath);
            }
        } else {
            params.put("bundleId", System.getProperty("bundleId", "com.akakce.akakce"));
            String iosAppPath = System.getProperty("appPath");
            if (iosAppPath != null) {
                params.put("appPath", iosAppPath);
            }
        }

        testContext.setDriver(DriverManager.createDriver(platform, params));
    }

    @After
    public void tearDown(Scenario scenario) {
        DriverManager.quitDriver();
    }
}
