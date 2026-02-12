package com.akakce.mobile.stepdefinitions;

import com.akakce.mobile.context.TestContext;
import com.akakce.mobile.pages.HomePage;
import io.cucumber.java.en.When;

public class SearchStepDefinitions {

    private final HomePage homePage;

    public SearchStepDefinitions(TestContext testContext) {
        this.homePage = new HomePage(testContext);
    }

    @When("arama kutusuna {string} yazılır")
    public void SearchBox(String searchQuery) {
        homePage.tapSearchBox();
        homePage.typeSearchQuery(searchQuery);
    }

    @When("arama yapılır")
    public void aramaYapilir() {
        homePage.tapSearchButton();
    }
}
