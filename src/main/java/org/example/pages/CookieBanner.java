package org.example.pages;

import org.openqa.selenium.By;

public class CookieBanner extends BasePage {

    private final By acceptButton = By.id("onetrust-accept-btn-handler");

    public void acceptCookiesIfVisible() {
        try {
            if (isDisplayed(acceptButton)) {
                click(acceptButton);
            }
        } catch (Exception ignored) {
        }
    }

    public boolean isCookieButtonDisplayed() {
        return isDisplayed(acceptButton);
    }
}