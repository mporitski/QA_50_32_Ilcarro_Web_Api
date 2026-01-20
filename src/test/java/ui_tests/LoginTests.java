package ui_tests;

import manager.AppManager;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;

public class LoginTests extends AppManager {

    @Test
    public void loginPositiveTest(){
        HomePage homePage = new HomePage(getDriver());
        LoginPage loginPage = new LoginPage(getDriver());
        homePage.clickBtnLogin();
        loginPage.login();
        Assert.assertFalse(
                getDriver().findElements(By.xpath("//a[normalize-space()='Log in']")).size() > 0,
                "Button 'Log in' is present"
        );
    }
}
