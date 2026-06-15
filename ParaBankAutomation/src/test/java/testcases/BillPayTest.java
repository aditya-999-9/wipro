package testcases;

import org.testng.annotations.Test;

import base.BaseTest;
import pages.BillPayPage;
import pages.LoginPage;
import utilities.ScreenshotUtil;
import utilities.UserData;

public class BillPayTest extends BaseTest {

    @Test(priority = 3)
    public void verifyBillPayment() throws Exception {

        String username =
                UserData.username;

        String password =
                UserData.password;

        LoginPage login =
                new LoginPage(driver);

        login.login(
                username,
                password);

        BillPayPage billPay =
                new BillPayPage(driver);

        billPay.payBill();

        Thread.sleep(3000);

        ScreenshotUtil.captureScreenshot(
                driver,
                "BillPayPassed");

        System.out.println(
                "Bill Payment Completed");
    }
}