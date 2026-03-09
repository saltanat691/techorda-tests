package org.example.pages;

import org.openqa.selenium.By;

public class AboutPage extends BasePage {

    private final By pageBody = By.tagName("body");
    private final By heroSection = By.xpath("//h1 | //h2 | //p");

    public boolean isAboutPageOpened() {
        return getCurrentUrl().contains("/about");
    }

    public boolean isAboutContentDisplayed() {
        return isDisplayed(heroSection) || isDisplayed(pageBody);
    }
}