package com.imdb.automation.tests;

import com.imdb.automation.config.BaseTest;
import com.imdb.automation.pages.ActorProfilePage;
import com.imdb.automation.pages.ImdbHomePage;
import com.imdb.automation.pages.MovieDetailsPage;
import io.qameta.allure.*;
import org.testng.annotations.Test;

/**
 * IMDB Search and Navigation Test
 * 
 * Test Steps:
 * 1. Open imdb.com
 * 2. Search for "QA" with the search bar
 * 3. When dropdown opens, save the name of the first title
 * 4. Click on the first title
 * 5. Verify that page title matches the one saved from the dropdown
 * 6. Verify there are more than 3 members in the "top cast section"
 * 7. Click on the 3rd profile in the "top cast section"
 * 8. Verify that correct profile have opened
 */
@Epic("IMDB Automation")
@Feature("Search and Navigation")
public class ImdbSearchTest extends BaseTest {

    @Test(description = "IMDB Search QA and Navigate to Movie and Actor Profile")
    @Story("Search for QA, navigate to movie details and actor profile")
    @Severity(SeverityLevel.CRITICAL)
    @Description("This test verifies the complete flow of searching for 'QA' on IMDB, " +
                "navigating to movie details, verifying cast information, and accessing actor profiles")
    public void testImdbSearchAndNavigation() {
        
        // Step 1: Open imdb.com
        ImdbHomePage homePage = new ImdbHomePage();
        homePage.openHomePage();
        
        // Step 2: Search for "QA" with the search bar
        homePage.searchFor("QA");
        
        // Step 3: When dropdown opens, save the name of the first title
        homePage.waitForDropdown();
        String firstTitleFromDropdown = homePage.getFirstTitleFromDropdown();
        
        // Step 4: Click on the first title
        MovieDetailsPage moviePage = homePage.clickFirstTitle();
        
        // Step 5: Verify that page title matches the one saved from the dropdown
        moviePage.verifyPageTitle(firstTitleFromDropdown);
        
        // Step 6: Verify there are more than 3 members in the "top cast section"
        moviePage.verifyTopCastHasMoreThanThreeMembers();
        
        // Step 7: Click on the 3rd profile in the "top cast section"
        ActorProfilePage actorPage = moviePage.clickThirdCastMember();
        
        // Step 8: Verify that correct profile have opened
        actorPage.verifyCorrectProfileOpened();
    }

    @Test(description = "IMDB Search QA Movie and Navigate to Movie and Actor Profile")
    @Story("Search for QA movie, navigate to cast section and actor profile")
    @Severity(SeverityLevel.CRITICAL)
    @Description("This test verifies the complete flow of searching for 'QA movie' on IMDB, " +
                "navigating to Cast & Crew section, verifying cast information, and accessing Javier Bardem's profile")
    public void testImdbSearchQAMovieAndNavigation() {
        
        // Step 1: Open imdb.com
        ImdbHomePage homePage = new ImdbHomePage();
        homePage.openHomePage();
        
        // Step 2: Search for "QA movie" with the search bar
        homePage.searchFor("QA movie");
        
        // Step 3: When dropdown opens, save the name of the first title
        homePage.waitForDropdown();
        String firstTitleFromDropdown = homePage.getFirstTitleFromDropdown();
        
        // Step 4: Click on the first title
        MovieDetailsPage moviePage = homePage.clickFirstTitle();
        
        // Step 5: Verify that page title matches the one saved from the dropdown
        moviePage.verifyPageTitle(firstTitleFromDropdown);
        
        // Step 6: Click on Cast & Crew tab and wait for page to load
        moviePage.clickCastAndCrewTab();
        
        // Step 7: Verify there are more than 3 members in the cast section
        moviePage.verifyTopCastHasMoreThanThreeMembers();
        
        // Step 8: Click on the 3rd profile in the cast section (should be Javier Bardem)
        ActorProfilePage actorPage = moviePage.clickThirdCastMember();
        
        // Step 9: Verify that correct profile (Javier Bardem) is opened
        actorPage.verifyCorrectProfileOpened();
    }
}
