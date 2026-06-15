package testcases;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import pages.RegisterPage;
import utilities.ScreenshotUtil;
import utilities.UserData;

public class RegisterTest extends BaseTest {

    @Test(priority = 1)
    public void verifyRegistrationAndLogin() {

        try {

            String username =
                    "aditya" + System.currentTimeMillis();

            String password =
                    "Admin123";

            UserData.username = username;
            UserData.password = password;

            RegisterPage register =
                    new RegisterPage(driver);

            register.registerUser(username);

            Assert.assertTrue(
                    driver.findElement(
                            By.linkText("Log Out"))
                            .isDisplayed());

            System.out.println(
                    "Registration Successful");

            System.out.println(
                    "Username : " + username);

            driver.findElement(
                    By.linkText("Log Out"))
                    .click();

            LoginPage login =
                    new LoginPage(driver);

            login.login(username, password);

            Assert.assertTrue(
                    driver.getPageSource()
                            .contains(
                                    "Accounts Overview"));

            System.out.println(
                    "Login Successful");

            ScreenshotUtil.captureScreenshot(
                    driver,
                    "RegisterPassed");

        }

        catch (Exception e) {

            ScreenshotUtil.captureScreenshot(
                    driver,
                    "RegisterFailed");

            throw new RuntimeException(e);
        }
    }
}