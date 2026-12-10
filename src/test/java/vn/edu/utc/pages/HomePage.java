package vn.edu.utc.pages;

import java.net.URI;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public final class HomePage extends BasePage {
    private final By logoutLink = By.cssSelector("a[href*='/Logout'], a[href*='/logout'], a[href*='/LogOut']");

    public HomePage(WebDriver driver) { super(driver); }

    public String host() { return URI.create(driver.getCurrentUrl()).getHost(); }
    public String path() { return URI.create(driver.getCurrentUrl()).getPath(); }

    public boolean waitForLogoutLink() {
        // Positive evidence of an authenticated session; redirect alone is insufficient.
        return visible(logoutLink).isDisplayed();
    }
}
