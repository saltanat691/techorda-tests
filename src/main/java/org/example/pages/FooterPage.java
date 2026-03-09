package org.example.pages;

import org.openqa.selenium.By;

public class FooterPage extends BasePage {

    private final By footer = By.tagName("footer");

    public boolean isFooterDisplayed() {
        return isDisplayed(footer);
    }
}