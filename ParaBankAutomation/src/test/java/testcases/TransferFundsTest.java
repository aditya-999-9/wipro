package testcases;

import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import pages.TransferFundsPage;
import utilities.ScreenshotUtil;
import utilities.UserData;

public class TransferFundsTest extends BaseTest {

    @Test(priority = 2)
    public void verifyTransferFunds() throws Exception {

        String username =
                UserData.username;

        String password =
                UserData.password;

        LoginPage login =
                new LoginPage(driver);

        login.login(
                username,
                password);

        TransferFundsPage transfer =
                new TransferFundsPage(driver);

        transfer.transferAmount("1000");

        Thread.sleep(3000);

        ScreenshotUtil.captureScreenshot(
                driver,
                "TransferFundsPassed");

        System.out.println(
                "Funds Transfer Successful");
    }
}