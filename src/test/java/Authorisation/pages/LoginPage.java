package Authorisation.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;


public class LoginPage extends BasePage {

    @FindBy(xpath = "//input[@name='j_username']")
    private WebElement LOGIN;

    @FindBy(xpath = "//input[@name='j_password']")
    private WebElement PASSWORD;

    @FindBy(xpath = "//button[text() = 'Войти']")
    private WebElement ButtonIn;

    @FindBy(xpath = "//div[text()='Pablo']")
    private WebElement AVATAR;

    public LoginPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver,this);
    }

    public void inUser(String login,String password) {
        waitDriver.until(ExpectedConditions.visibilityOf(LOGIN));
        LOGIN.sendKeys(login);
        PASSWORD.sendKeys(password);
    }
    public void EnterOnSklad(){
        ButtonIn.click();
    }
    public String getNameAvatar() {
        waitDriver.until(ExpectedConditions.visibilityOf(AVATAR));
        return AVATAR.getText();
    }

}
