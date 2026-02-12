package com.akakce.mobile.stepdefinitions;

import com.akakce.mobile.context.TestContext;
import com.akakce.mobile.pages.ProductDetailPage;
import com.akakce.mobile.pages.SearchResultPage;
import io.cucumber.java.en.When;

public class ProductStepDefinitions {

    private final SearchResultPage searchResultPage;
    private final ProductDetailPage productDetailPage;

    public ProductStepDefinitions(TestContext testContext) {
        this.searchResultPage = new SearchResultPage(testContext);
        this.productDetailPage = new ProductDetailPage(testContext);
    }

    @When("{int}. ürüne tıklanır")
    public void uruneTiklanir(int index) {
        searchResultPage.tapProductAtIndex(index);
    }

    @When("Ürüne Git butonuna tıklanır")
    public void uruneGitButonunaTiklanir() {
        productDetailPage.tapGoToProduct();
    }
}
