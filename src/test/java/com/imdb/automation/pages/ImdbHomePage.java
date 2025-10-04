package com.imdb.automation.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.CollectionCondition.*;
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
    
    // Cookie consent locators
    private final SelenideElement cookieAcceptButton = $("button[data-testid='accept-button']");
    private final SelenideElement cookieAcceptButtonAlt = $("button:contains('Accept')");
    private final SelenideElement cookieAcceptButtonAlt2 = $(".sp_choice_type_11");
    private final SelenideElement cookieBanner = $("[data-testid='consent-banner']");

    @Step("Open IMDB home page")
    public ImdbHomePage openHomePage() {
        open("https://www.imdb.com");
        handleCookieConsent();
        return this;
    }

    @Step("Handle cookie consent banner")
    public ImdbHomePage handleCookieConsent() {
        // Wait a bit for the cookie banner to appear 
        sleep(2000);
        
        // Try different selectors for the accept button
        if (cookieAcceptButton.exists()) {
            System.out.println("Found cookie accept button with data-testid");
            cookieAcceptButton.click();
        } else if (cookieAcceptButtonAlt.exists()) {
            System.out.println("Found cookie accept button with text 'Accept'");
            cookieAcceptButtonAlt.click();
        } else if (cookieAcceptButtonAlt2.exists()) {
            System.out.println("Found cookie accept button with class sp_choice_type_11");
            cookieAcceptButtonAlt2.click();
        } else {
            System.out.println("No cookie consent banner found or already accepted");
        }
        
        // Wait a bit after clicking to ensure the banner disappears
        sleep(1000);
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
