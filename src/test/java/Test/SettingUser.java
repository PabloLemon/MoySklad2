package Test;

import Models.*;
import Pages.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class SettingUser extends BasePage {

    @FindBy(xpath = "//span[text()='Имя']/../../..//input[contains(@class,'gwt-TextBox field b-validation-field')]")
    private WebElement NAME;

    @FindBy(xpath = "//span[text()='Отчество']/../../..//input[contains(@class,'gwt-TextBox field b-validation-field')]")
    private WebElement SECONDNAME;

    @FindBy(xpath = "//span[text()='Фамилия']/../../..//input[contains(@class,'gwt-TextBox field b-validation-field')]")
    private WebElement LASTNAME;

    @FindBy(xpath = "//span[text()='Телефон']/../../..//input[contains(@class,'gwt-TextBox field b-validation-field')]")
    private WebElement PHONE;

    @FindBy(xpath = "//span[text()='Должность']/../../..//input[contains(@class,'gwt-TextBox field b-validation-field')]")
    private WebElement POSITION;


    public SettingUser(WebDriver driver){
        super(driver);
        PageFactory.initElements(driver,this);
    }

    public void namePut(String name) {
        waitDriver.until(ExpectedConditions.visibilityOf(NAME));
        NAME.sendKeys(name);
    }

    public String getNameValue() {
        return NAME.getAttribute("value");
    }

    public void secondNamePut(String secName) {
        SECONDNAME.sendKeys(secName);
    }
    public void lastNamePut(String lastName) {
        LASTNAME.sendKeys(lastName);
    }
    public void phonePut(String number) {
        PHONE.sendKeys(number);
    }
    public void positionPut(String position) {
        POSITION.sendKeys(position);
    }
    public void clearAllFields() {
        waitDriver.until(ExpectedConditions.visibilityOf(NAME));
        NAME.clear();
        SECONDNAME.clear();
        LASTNAME.clear();
        PHONE.clear();
        POSITION.clear();
    }

    public void fillUserForm(UserInfo user){
        namePut(user.getName());
        secondNamePut(user.getSecondName());
        lastNamePut(user.getLastName());
        phonePut(user.getPhone());
        positionPut(user.getPosition());
    }
}
