package Authorisation.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BasePage {
    protected WebDriver driver;
    protected WebDriverWait waitDriver;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.waitDriver = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
}
