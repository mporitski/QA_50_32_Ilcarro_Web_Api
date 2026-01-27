package ui_tests;

import dto.User;
import manager.AppManager;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;
import pages.RegistrationPage;

import java.util.Random;

public class RegistrationTests extends AppManager {
    @Test
    public void registrationPositiveTest() {
        int i = new Random().nextInt(1000);
        User user = User.builder()
                .email("margotest" + i + "@gmail.com")
                .password("Password123!")
                .firstName("Margo")
                .lastName("Poritski")
                .build();
        HomePage homePage = new HomePage(getDriver());
        homePage.clickBtnSingUp();
        RegistrationPage registrationPage = new RegistrationPage(getDriver());
        registrationPage.typeRegistrationForm(user);
        registrationPage.clickCheckboxTermsOfUse();
        registrationPage.clickBtnYallaSubmit();
        //Assert.assertTrue(registrationPage.isRegistrationSuccessful(),
                //"Registration failed - success message not displayed");

    }
}