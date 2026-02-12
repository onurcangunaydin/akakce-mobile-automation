package com.akakce.mobile.stepdefinitions;

import com.akakce.mobile.context.TestContext;
import com.akakce.mobile.pages.FilterPage;
import com.akakce.mobile.pages.SearchResultPage;
import io.cucumber.java.en.When;

public class FilterStepDefinitions {

    private final SearchResultPage searchResultPage;
    private final FilterPage filterPage;

    public FilterStepDefinitions(TestContext testContext) {
        this.searchResultPage = new SearchResultPage(testContext);
        this.filterPage = new FilterPage(testContext);
    }

    @When("Filtrele butonuna tıklanır")
    public void clickFilterButton() {
        searchResultPage.tapFilterButton();
    }

    @When("4K seçeneği seçilir")
    public void select4K() {
        filterPage.select4KOption();
    }

    @When("Ürünleri Gör butonuna tıklanır")
    public void seeProducts() {
        filterPage.tapShowProductsButton();
    }

    @When("En Yüksek Fiyat sıralaması seçilir")
    public void selectHighPrice() {
        searchResultPage.tapSortButton();
        searchResultPage.selectHighestPriceSort();
    }
}
