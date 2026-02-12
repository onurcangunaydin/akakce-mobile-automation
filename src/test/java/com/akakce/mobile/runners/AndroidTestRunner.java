package com.akakce.mobile.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;

@CucumberOptions(
        features = "src/test/resources/features",
        glue = "com.akakce.mobile.stepdefinitions",
        plugin = {
                "pretty",
                "html:target/cucumber-reports/android-report.html",
                "json:target/cucumber-reports/android-report.json"
        }
)
public class AndroidTestRunner extends AbstractTestNGCucumberTests {


    @Parameters({
            "platform", "deviceName", "udid", "platformVersion",
            "appPackage", "appActivity", "automationName"
    })
    @BeforeClass(alwaysRun = true)
    public void setUpClass(String platform, String deviceName, String udid, String platformVersion,
                           String appPackage, String appActivity,
                           String automationName) {
        System.setProperty("platform", platform);
        System.setProperty("deviceName", deviceName);
        System.setProperty("udid", udid);
        System.setProperty("platformVersion", platformVersion);
        System.setProperty("appPackage", appPackage);
        System.setProperty("appActivity", appActivity);
        System.setProperty("automationName", automationName);
    }

    @Override
    @DataProvider(parallel = false)
    public Object[][] scenarios() {
        return super.scenarios();
    }
}
