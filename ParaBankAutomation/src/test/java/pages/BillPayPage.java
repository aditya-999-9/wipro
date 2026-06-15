package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class BillPayPage {

    WebDriver driver;

    public BillPayPage(WebDriver driver) {
        this.driver = driver;
    }

    By billPayLink = By.linkText("Bill Pay");

    By payeeName = By.name("payee.name");
    By address = By.name("payee.address.street");
    By city = By.name("payee.address.city");
    By state = By.name("payee.address.state");
    By zipCode = By.name("payee.address.zipCode");
    By phone = By.name("payee.phoneNumber");
    By account = By.name("payee.accountNumber");
    By verifyAccount = By.name("verifyAccount");
    By amount = By.name("amount");

    By sendPaymentBtn = By.xpath("//input[@value='Send Payment']");

    public void payBill() {

        driver.findElement(billPayLink).click();

        driver.findElement(payeeName).sendKeys("Electricity Board");
        driver.findElement(address).sendKeys("Murari");
        driver.findElement(city).sendKeys("Murari");
        driver.findElement(state).sendKeys("Andhra pradesh");
        driver.findElement(zipCode).sendKeys("533297");
        driver.findElement(phone).sendKeys("6303082744");

        driver.findElement(account).sendKeys("456789");
        driver.findElement(verifyAccount).sendKeys("456789");

        driver.findElement(amount).sendKeys("1500");

        driver.findElement(sendPaymentBtn).click();
    }
}