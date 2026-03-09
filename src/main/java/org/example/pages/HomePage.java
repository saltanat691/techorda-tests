package org.example.pages;

import org.openqa.selenium.By;

public class HomePage extends BasePage {

    private final String baseUrl = "https://solutionshub.epam.com/";
    private final String solutionsUrl = "https://solutionshub.epam.com/catalog";
    private final String blogUrl = "https://solutionshub.epam.com/blog";
    private final String aboutUrl = "https://solutionshub.epam.com/about";

    private final By solutionsTab = By.xpath("//a[contains(@href,'catalog')]");

    public void openHomePage() {
        driver.get(baseUrl);
    }

    public void openSolutionsPage() {
        driver.get("https://solutionshub.epam.com/catalog");
    }

    public void openBlogPage() {
        driver.get(blogUrl);
    }

    public void openAboutPage() {
        driver.get(aboutUrl);
    }

    public void clickSolutions() {
        click(solutionsTab);
    }
}