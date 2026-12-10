package Authorisation.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class MenuPage extends BasePage {

    @FindBy(xpath = "//div[text()='Pablo']/../../../../../..//img[contains(@class,'arrow-img')]")
    private WebElement arrowButton;

    @FindBy(xpath = "//td[text()='Настройки пользователя']")
    private WebElement settingsUser;

    public  MenuPage(WebDriver driver){
        super(driver);
        PageFactory.initElements(driver,this);
    }

    public void pageMenu() {
        waitDriver.until(ExpectedConditions.elementToBeClickable(arrowButton)).click();
    }
    public void userSettingsIn(){
      waitDriver.until(ExpectedConditions.elementToBeClickable(settingsUser)).click();
    }
}
