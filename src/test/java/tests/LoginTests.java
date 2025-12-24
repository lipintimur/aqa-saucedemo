package tests;

import base.BaseTest;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import pages.InventoryPage;
import pages.LoginPage;

public class LoginTests extends BaseTest {

    @Test
    void successfulLogin() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");

        InventoryPage inventoryPage = new InventoryPage(driver);
        Assertions.assertTrue(inventoryPage.isOpened());
    }

    @Test
    void invalidPasswordLogin() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "wrong_password");

        Assertions.assertTrue(
                loginPage.getErrorText().contains("Username and password do not match"),
                "Ожидалась ошибка про неверный пароль"
        );
    }

    @Test
    void lockedUserLogin() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("locked_out_user", "secret_sauce");

        Assertions.assertTrue(
                loginPage.getErrorText().contains("locked out"),
                "Ожидалась ошибка про заблокированного пользователя"
        );
    }

    @Test
    void emptyFieldsLogin() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("", "");

        Assertions.assertTrue(
                loginPage.getErrorText().contains("Username is required"),
                "Ожидалась ошибка про пустые поля"
        );
    }

    @Test
    void performanceGlitchUserLogin() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("performance_glitch_user", "secret_sauce");

        InventoryPage inventoryPage = new InventoryPage(driver);
        Assertions.assertTrue(inventoryPage.isOpened(), "Страница инвентаря не открылась");
    }
}
