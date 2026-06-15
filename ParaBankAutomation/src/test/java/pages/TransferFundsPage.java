package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TransferFundsPage {

    WebDriver driver;

    public TransferFundsPage(WebDriver driver) {
        this.driver = driver;
    }

    By transferFundsLink = By.linkText("Transfer Funds");
    By amount = By.id("amount");
    By transferBtn = By.xpath("//input[@value='Transfer']");

    public void transferAmount(String amt) {

        WebDriverWait wait =
                new WebDriverWait(driver,
                        Duration.ofSeconds(15));

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                transferFundsLink));

        driver.findElement(transferFundsLink).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                amount));

        driver.findElement(amount).clear();
        driver.findElement(amount).sendKeys(amt);

        driver.findElement(transferBtn).click();
    }
}