package com.imdb.automation.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;

/**
 * Page Object for IMDB Home Page
 */
public class ImdbHomePage {
    
    // Locators
    private final SelenideElement searchInput = $("#suggestion-search");
    private final SelenideElement searchButton = $("#suggestion-search-button");
    private final ElementsCollection searchDropdownItems = $$(".react-autosuggest__suggestions-list li");
    private final SelenideElement searchDropdown = $(".react-autosuggest__suggestions-container");

    @Step("Open IMDB home page")
    public ImdbHomePage openHomePage() {
        open("https://www.imdb.com");
        return this;
    }

    @Step("Search for '{searchTerm}' in the search bar")
    public ImdbHomePage searchFor(String searchTerm) {
        searchInput.shouldBe(visible).clear();
        searchInput.setValue(searchTerm);
        return this;
    }

    @Step("Wait for search dropdown to appear")
    public ImdbHomePage waitForDropdown() {
        searchDropdown.shouldBe(visible);
        searchDropdownItems.shouldHave(sizeGreaterThan(0));
        return this;
    }

    @Step("Get the name of the first title from dropdown")
    public String getFirstTitleFromDropdown() {
        SelenideElement firstItem = searchDropdownItems.first();
        firstItem.shouldBe(visible);
        
        // Extract the title text (usually in a specific element within the dropdown item)
        SelenideElement titleElement = firstItem.$(".ipc-metadata-list-summary-item__t");
        if (!titleElement.exists()) {
            // Fallback to getting text from the main element
            titleElement = firstItem;
        }
        
        String titleText = titleElement.getText().trim();
        System.out.println("First title from dropdown: " + titleText);
        return titleText;
    }

    @Step("Click on the first title in dropdown")
    public MovieDetailsPage clickFirstTitle() {
        SelenideElement firstItem = searchDropdownItems.first();
        firstItem.shouldBe(visible).click();
        return new MovieDetailsPage();
    }
}
