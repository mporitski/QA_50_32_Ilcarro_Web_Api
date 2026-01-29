package ui_tests;

import dto.User;
import manager.AppManager;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import pages.HomePage;
import pages.PopUpPage;
import pages.RegistrationPage;

import java.util.Random;
import static utils.UserFactory.*;


public class RegistrationTests extends AppManager {
    SoftAssert softAssert = new SoftAssert();
    RegistrationPage registrationPage;

    @BeforeMethod
    public void goToRegistrationPage() {
        new HomePage(getDriver()).clickBtnSignUp();
        registrationPage = new RegistrationPage(getDriver());
    }

    @Test
    public void registrationPositiveTest() {
        int i = new Random().nextInt(1000);
        User user = User.builder()
                .firstName("UUU")
                .lastName("PPP")
                .email("lmkjiu"+i+"@defrt.bhy")
                .password("Pqwerty453!")
                .build();
        registrationPage.typeRegistrationForm(user);
        registrationPage.clickCheckBoxWithActions();
        registrationPage.clickBtnYalla();
        Assert.assertTrue(new PopUpPage(getDriver())
                .isTextInPopUpMessagePresent("You are logged in success"));
    }

    @Test
    public void registrationPositiveTest_WithFaker() {
        User user = positiveUser();
        registrationPage.typeRegistrationForm(user);
        registrationPage.clickCheckBoxWithActions();
        registrationPage.clickBtnYalla();
        Assert.assertTrue(new PopUpPage(getDriver())
                .isTextInPopUpMessagePresent("You are logged in success"));
    }
//-------------------------negative tests-----------------------------
    @Test
    public void registrationNegativeTest_InvalidEmail_WithoutAtSymbol() {
        User user = User.builder()
                .firstName("Molly")
                .lastName("Snow")
                .email("margotestgmail.com")
                .password("Password123!")
                .build();
        registrationPage.typeRegistrationForm(user);
        registrationPage.clickCheckBoxWithActions();
        registrationPage.clickBtnYalla();
        Assert.assertTrue(
                registrationPage.isTextInErrorPresent("Wrong email format"),
                "validate field email");
    }

    @Test
    public void registrationNegativeTest_InvalidEmail_WithoutDomain() {
        User user = User.builder()
                .firstName("Molly")
                .lastName("Snow")
                .email("margotest@gmail.")
                .password("Password123!")
                .build();
        registrationPage.typeRegistrationForm(user);
        registrationPage.clickCheckBoxWithActions();
        registrationPage.clickBtnYalla();
        Assert.assertTrue(
                registrationPage.isTextInErrorPresent("Wrong email format"),
                "validate field email");
    }

    @Test
    public void registrationNegativeTest_InvalidEmail_WithSpaces() {
        User user = User.builder()
                .firstName("Molly")
                .lastName("Snow")
                .email("margo test@gmail.com")
                .password("Password123!")
                .build();
        registrationPage.typeRegistrationForm(user);
        registrationPage.clickCheckBoxWithActions();
        registrationPage.clickBtnYalla();
        Assert.assertTrue(
                registrationPage.isTextInErrorPresent("Wrong email format"),
                "validate field email");
    }

    @Test
    public void registrationNegativeTest_WeakPassword_NoSpecialCharacters() {
        User user = User.builder()
                .firstName("Molly")
                .lastName("Snow")
                .email("margotest@gmail.com")
                .password("Password123")
                .build();
        registrationPage.typeRegistrationForm(user);
        registrationPage.clickCheckBoxWithActions();
        registrationPage.clickBtnYalla();
        registrationPage.pause(1);

        Assert.assertTrue(
                registrationPage.isTextInErrorPresent("Password must contain 1 uppercase letter," +
                        " 1 lowercase letter, 1 number and one special symbol of [@$#^&*!]"));
           }

    @Test
    public void registrationNegativeTest_WeakPassword_NoUpperCase(){
        User user = User.builder()
                .firstName("Molly")
                .lastName("Snow")
                .email("margotest@gmail.com")
                .password("password123!")
                .build();
        registrationPage.typeRegistrationForm(user);
        registrationPage.clickCheckBoxWithActions();
        registrationPage.clickBtnYalla();
        Assert.assertTrue(
                registrationPage.isTextInErrorPresent("Password must contain 1 uppercase letter," +
                        " 1 lowercase letter, 1 number and one special symbol of [@$#^&*!]"));
    }

    @Test
    public void registrationNegativeTest_WeakPassword_NoDigits(){
        User user = User.builder()
                .firstName("Molly")
                .lastName("Snow")
                .email("margotest@gmail.com")
                .password("Passwordtest!")
                .build();
        registrationPage.typeRegistrationForm(user);
        registrationPage.clickCheckBoxWithActions();
        registrationPage.clickBtnYalla();
        Assert.assertTrue(
                registrationPage.isTextInErrorPresent("Password must contain 1 uppercase letter," +
                        " 1 lowercase letter, 1 number and one special symbol of [@$#^&*!]"));

    }

    @Test
    public void registrationNegativeTest_EmptyFields(){
        User user = User.builder()
                .firstName("")
                .lastName("")
                .email("")
                .password("")
                .build();
        registrationPage.typeRegistrationForm(user);
        registrationPage.clickCheckBoxWithActions();
        registrationPage.clickBtnYalla();
        softAssert.assertTrue(registrationPage.isTextInErrorPresent("Name is required"),
                "Empty field Name");
        softAssert.assertTrue(registrationPage.isTextInErrorPresent("Last name is required"),
                "Empty field Last name");
        softAssert.assertTrue(registrationPage.isTextInErrorPresent("Email is required"),
                "Empty field Email");
        softAssert.assertTrue(registrationPage.isTextInErrorPresent("Password is required"),
                "Empty field Password");
        softAssert.assertAll();
    }

}




