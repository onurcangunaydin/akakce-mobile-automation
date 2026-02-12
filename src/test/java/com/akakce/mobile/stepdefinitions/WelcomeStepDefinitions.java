package com.akakce.mobile.stepdefinitions;

import com.akakce.mobile.context.TestContext;
import com.akakce.mobile.pages.WelcomePage;
import io.cucumber.java.en.Given;

public class WelcomeStepDefinitions {

    private final TestContext testContext;
    private final WelcomePage welcomePage;

    public WelcomeStepDefinitions(TestContext testContext) {
        this.testContext = testContext;
        this.welcomePage = new WelcomePage(testContext);
    }

    @Given("uygulama açılır")
    public void uygulamaAcilir() {
        // Uygulama driver oluşturulurken otomatik açılır
    }

    @Given("kullanıcı üye olmadan devam eder")
    public void kullaniciUyeOlmadanDevamEder() {
        welcomePage.continueWithoutRegister();
    }
}
