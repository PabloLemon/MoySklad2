package Test;


import Pages.LoginPage;
import Pages.MenuPage;
import Models.UserInfo;
import org.testng.Assert;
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
        UserInfo testUser = UserInfo.builder()
                .name("Pablo")
                .secondName("Non")
                .lastName("Escobar")
                .phone("55-555-555")
                .position("QA Engineer")
                .build();
        settingUser.fillUserForm(testUser);
        String actualNameField = settingUser.getNameValue();

        Assert.assertEquals(actualNameField,"Pablo","Поле осталось пустым");
    }
}
