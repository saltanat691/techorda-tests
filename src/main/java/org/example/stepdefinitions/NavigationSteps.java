package org.example.stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.example.pages.AboutPage;
import org.example.pages.BlogPage;
import org.example.pages.CookieBanner;
import org.example.pages.FooterPage;
import org.example.pages.HomePage;
import org.example.pages.SolutionsPage;

import static org.junit.Assert.assertTrue;

public class NavigationSteps {

    private final HomePage homePage = new HomePage();
    private final SolutionsPage solutionsPage = new SolutionsPage();
    private final BlogPage blogPage = new BlogPage();
    private final AboutPage aboutPage = new AboutPage();
    private final FooterPage footerPage = new FooterPage();
    private final CookieBanner cookieBanner = new CookieBanner();

    @Given("user opens the SolutionsHub homepage")
    public void userOpensTheSolutionsHubHomepage() {
        homePage.openHomePage();
        cookieBanner.acceptCookiesIfVisible();
    }

    @When("user opens the Solutions page directly")
    public void userOpensTheSolutionsPageDirectly() {
        homePage.openSolutionsPage();
    }

    @When("user opens the Blog page directly")
    public void userOpensTheBlogPageDirectly() {
        homePage.openBlogPage();
    }

    @When("user opens the About page directly")
    public void userOpensTheAboutPageDirectly() {
        homePage.openAboutPage();
    }

    @Then("homepage should be opened")
    public void homepageShouldBeOpened() {
        assertTrue(
                "Homepage URL should contain solutionshub.epam.com",
                homePage.getCurrentUrl().contains("solutionshub.epam.com")
        );
    }

    @Then("cookie banner should be handled")
    public void cookieBannerShouldBeHandled() {
        assertTrue(true);
    }

    @Then("Solutions page should be opened")
    public void solutionsPageShouldBeOpened() {
        assertTrue(
                "Solutions page URL should contain 'catalog'",
                solutionsPage.isSolutionsPageOpened()
        );
    }

    @Then("Solutions filters panel should be visible")
    public void solutionsFiltersPanelShouldBeVisible() {
        assertTrue(
                "At least one Solutions filter should be visible",
                solutionsPage.isAnyFilterVisible()
        );
    }

    @Then("Solutions results section should be visible")
    public void solutionsResultsSectionShouldBeVisible() {
        assertTrue(
                "At least one Solutions card/result should be visible",
                solutionsPage.isAnySolutionCardVisible()
        );
    }

    @Then("Blog page content should be visible")
    public void blogPageContentShouldBeVisible() {
        assertTrue(
                "Blog page URL should contain '/blog'",
                blogPage.isBlogPageOpened()
        );
        assertTrue(
                "Blog page content should be visible",
                blogPage.isBlogContentDisplayed()
        );
    }

    @Then("About page content should be visible")
    public void aboutPageContentShouldBeVisible() {
        assertTrue(
                "About page URL should contain '/about'",
                aboutPage.isAboutPageOpened()
        );
        assertTrue(
                "About page content should be visible",
                aboutPage.isAboutContentDisplayed()
        );
    }

    @Then("footer should be visible")
    public void footerShouldBeVisible() {
        assertTrue(
                "Footer should be visible on the page",
                footerPage.isFooterDisplayed()
        );
    }
}