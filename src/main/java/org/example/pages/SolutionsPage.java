package org.example.pages;

import org.openqa.selenium.By;

public class SolutionsPage extends BasePage {

    private final By pageBody = By.tagName("body");
    private final By anyCheckbox = By.xpath("//input[@type='checkbox']");
    private final By anyCardLink = By.xpath("//a[contains(@href,'/catalog/')]");

    public boolean isSolutionsPageOpened() {
        return getCurrentUrl().contains("catalog");
    }

    public boolean isAnyFilterVisible() {
        return driver.getPageSource().contains("Industries")
                || driver.getPageSource().contains("INDUSTRIES");
    }

    public boolean isAnySolutionCardVisible() {
        return driver.getPageSource().contains("solution")
                || driver.getPageSource().contains("Solution");
    }

    public boolean isPageLoaded() {
        return isDisplayed(pageBody);
    }
}