package com.imdb.automation.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;

/**
 * Page Object for Movie Details Page
 */
public class MovieDetailsPage {
    
    // Locators
    private final SelenideElement pageTitle = $("h1[data-testid='hero__pageTitle']");
    private final SelenideElement topCastSection = $("[data-testid='title-cast']");
    private final ElementsCollection castMembers = $$("[data-testid='title-cast'] .titlecast-item");
    private final ElementsCollection castMemberLinks = $$("[data-testid='title-cast'] .titlecast-item a");

    @Step("Get page title")
    public String getPageTitle() {
        pageTitle.shouldBe(visible);
        String title = pageTitle.getText().trim();
        System.out.println("Movie page title: " + title);
        return title;
    }

    @Step("Verify page title matches expected title: '{expectedTitle}'")
    public MovieDetailsPage verifyPageTitle(String expectedTitle) {
        String actualTitle = getPageTitle();
        
        // Clean up both titles for comparison (remove extra whitespace, special characters)
        String cleanExpected = expectedTitle.replaceAll("[^a-zA-Z0-9\\s]", "").trim().toLowerCase();
        String cleanActual = actualTitle.replaceAll("[^a-zA-Z0-9\\s]", "").trim().toLowerCase();
        
        if (!cleanActual.contains(cleanExpected) && !cleanExpected.contains(cleanActual)) {
            throw new AssertionError(String.format(
                "Page title mismatch. Expected: '%s', Actual: '%s'", 
                expectedTitle, actualTitle));
        }
        
        System.out.println("Page title verification passed");
        return this;
    }

    @Step("Verify there are more than 3 members in top cast section")
    public MovieDetailsPage verifyTopCastHasMoreThanThreeMembers() {
        topCastSection.shouldBe(visible);
        
        // Wait for cast members to load and check count
        castMembers.shouldHave(sizeGreaterThan(3));
        
        int castCount = castMembers.size();
        System.out.println("Number of cast members found: " + castCount);
        
        if (castCount <= 3) {
            throw new AssertionError(String.format(
                "Expected more than 3 cast members, but found: %d", castCount));
        }
        
        return this;
    }

    @Step("Click on the 3rd profile in top cast section")
    public ActorProfilePage clickThirdCastMember() {
        // Ensure we have at least 3 cast members
        castMemberLinks.shouldHave(sizeGreaterThanOrEqual(3));
        
        // Get the 3rd cast member (index 2)
        SelenideElement thirdCastMember = castMemberLinks.get(2);
        thirdCastMember.shouldBe(visible);
        
        // Get the actor name before clicking for verification
        String actorName = getThirdCastMemberName();
        System.out.println("Clicking on 3rd cast member: " + actorName);
        
        thirdCastMember.click();
        
        return new ActorProfilePage(actorName);
    }

    @Step("Get the name of the 3rd cast member")
    public String getThirdCastMemberName() {
        SelenideElement thirdCastMember = castMembers.get(2);
        
        // Try different selectors for actor name
        SelenideElement nameElement = thirdCastMember.$(".titlecast-item__actor");
        if (!nameElement.exists()) {
            nameElement = thirdCastMember.$("a");
        }
        if (!nameElement.exists()) {
            nameElement = thirdCastMember;
        }
        
        String actorName = nameElement.getText().trim();
        System.out.println("3rd cast member name: " + actorName);
        return actorName;
    }
}
