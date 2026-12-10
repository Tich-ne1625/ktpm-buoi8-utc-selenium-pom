package vn.edu.utc.pages;

import java.net.URI;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public final class LoginPage extends BasePage {
    public static final String URL = "https://vanphongdientu.utc.edu.vn/Login";
    private final By usernameField = By.name("username");
    private final By passwordField = By.name("userpwd");
    private final By loginButton = By.cssSelector("input.submit_login");
    private final By errorMessage = By.cssSelector("form .error");

    public LoginPage(WebDriver driver) { super(driver); }

    public LoginPage open() {
        driver.get(URL);
        visible(usernameField);
        visible(passwordField);
        visible(loginButton);
        return this;
    }

    public LoginPage submitCredentials(String username, String password) {
        type(usernameField, username);
        type(passwordField, password);
        click(loginButton);
        return this;
    }

    public HomePage loginAs(String username, String password) {
        submitCredentials(username, password);
        // Wait for the original form to disappear as well as the URL to change.
        wait.until(ExpectedConditions.not(ExpectedConditions.urlContains("/Login")));
        wait.until(ExpectedConditions.invisibilityOfElementLocated(loginButton));
        return new HomePage(driver);
    }

    public String waitForValidationError() {
        wait.until(ExpectedConditions.textToBePresentInElementLocated(
                errorMessage, "Bạn chưa nhập mật khẩu"));
        return visible(errorMessage).getText().trim();
    }

    public boolean isOnLoginPage() {
        return URI.create(driver.getCurrentUrl()).getPath().equalsIgnoreCase("/Login");
    }

    public boolean isLoginFormVisible() {
        return !driver.findElements(loginButton).isEmpty()
                && driver.findElement(loginButton).isDisplayed();
    }
}
