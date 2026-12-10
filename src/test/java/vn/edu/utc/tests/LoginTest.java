package vn.edu.utc.tests;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIf;
import vn.edu.utc.config.TestConfig;
import vn.edu.utc.pages.HomePage;
import vn.edu.utc.pages.LoginPage;

import static org.junit.jupiter.api.Assertions.*;

class LoginTest extends BaseTest {
    static boolean credentialsAvailable() { return TestConfig.hasCredentials(); }

    @Test
    @EnabledIf(value = "credentialsAvailable", disabledReason = "Cần UTC_USER và UTC_PASS hợp lệ trong môi trường hoặc .env")
    @DisplayName("TC01 - Đăng nhập thành công bằng tài khoản UTC hợp lệ")
    void loginWithValidCredentials() {
        LoginPage loginPage = new LoginPage(driver).open();
        HomePage homePage = loginPage.loginAs(TestConfig.username(), TestConfig.password());

        assertAll(
                () -> assertEquals("vanphongdientu.utc.edu.vn", homePage.host()),
                () -> assertFalse(homePage.path().toLowerCase().startsWith("/login")),
                () -> assertFalse(loginPage.isLoginFormVisible()),
                () -> assertTrue(homePage.waitForLogoutLink(), "Trang đã đăng nhập phải có liên kết đăng xuất")
        );
    }

    @Test
    @DisplayName("TC02 - Bỏ trống mật khẩu hiển thị lỗi validation")
    void emptyPasswordShowsValidationError() {
        LoginPage loginPage = new LoginPage(driver).open();
        loginPage.submitCredentials("utc_buoi8_validation_test", "");

        assertEquals("Bạn chưa nhập mật khẩu", loginPage.waitForValidationError());
        assertTrue(loginPage.isOnLoginPage());
        assertTrue(loginPage.isLoginFormVisible());
    }
}
