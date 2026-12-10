package Authorisation;

import Authorisation.pages.LoginPage;
import Authorisation.pages.MenuPage;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Tests extends BaseTest {

    protected LoginPage input;
    protected MenuPage menuPage;
    protected SettingUser settingUser;

    @BeforeMethod
    public void goToSettingsPage(){
        input = new LoginPage(driver);
        input.inUser("admin@yxygs","Pablo123");
        input.EnterOnSklad();

        menuPage = new MenuPage(driver);
        menuPage.pageMenu();
        menuPage.userSettingsIn();

        settingUser = new SettingUser(driver);
        settingUser.clearAllFields();
    }

    @Test
    public void pageSettings(){

        settingUser.namePut("Pablo");
        settingUser.secondNamePut("Non");
        settingUser.lastNamePut("Escobar");
        settingUser.phonePut("12347676");
        settingUser.positionPut("Qa engineer");
    }
}
