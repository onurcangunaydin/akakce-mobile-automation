package com.akakce.mobile.stepdefinitions;

import com.akakce.mobile.context.TestContext;
import com.akakce.mobile.pages.SellerPage;
import io.cucumber.java.en.Then;
import org.testng.Assert;

public class VerificationStepDefinitions {

    private final SellerPage sellerPage;

    public VerificationStepDefinitions(TestContext testContext) {
        this.sellerPage = new SellerPage(testContext);
    }

    @Then("Satıcıya Git butonu görüntülenir")
    public void saticiyaGitButonuGoruntulenir() {
        Assert.assertEquals(sellerPage.getGoToSellerButtonContentDesc(), "Satıcıya Git",
                "Buton content-desc beklenenle eşleşmiyor");
        Assert.assertTrue(sellerPage.isGoToSellerButtonClickable(),
                "Satıcıya Git butonu clickable değil");
    }
}
