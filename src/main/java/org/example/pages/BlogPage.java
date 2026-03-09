package org.example.pages;

import org.openqa.selenium.By;

public class BlogPage extends BasePage {

    private final By pageBody = By.tagName("body");
    private final By articleLink = By.xpath("//a[contains(@href,'/blog/')]");
    private final By imageOrCard = By.xpath("//img | //article | //a[contains(@href,'/blog/')]");

    public boolean isBlogPageOpened() {
        return getCurrentUrl().contains("/blog");
    }

    public boolean isBlogContentDisplayed() {
        return isDisplayed(articleLink) || isDisplayed(imageOrCard) || isDisplayed(pageBody);
    }
}