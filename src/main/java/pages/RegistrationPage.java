package pages;

import dto.User;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;

public class RegistrationPage extends BasePage {
    public RegistrationPage(WebDriver driver) {
        setDriver(driver);
        PageFactory.initElements(new AjaxElementLocatorFactory(driver,
                10), this);
    }

    @FindBy(xpath = "//*[@id='name']")
    WebElement inputFirstName;
    @FindBy(xpath = "//*[@id='lastName']")
    WebElement inputLastName;
    @FindBy(xpath = "//*[@type='email']")
    WebElement inputEmail;
    @FindBy(xpath = "//*[@id='password']")
    WebElement inputPassword;
//    @FindBy(xpath = "//label[@for='terms-of-use']")
//    WebElement labelCheckboxTermsOfUse;
    @FindBy(xpath = "//button[@type='submit']")
    WebElement btnYallaSubmit;


    public void typeRegistrationForm(User user) {
        inputFirstName.sendKeys(user.getFirstName());
        inputLastName.sendKeys(user.getLastName());
        inputEmail.sendKeys(user.getEmail());
        inputPassword.sendKeys(user.getPassword());
    }

    public void clickCheckboxTermsOfUse() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("document.getElementById('terms-of-use').click();");
    }

    public void clickBtnYallaSubmit() {
        btnYallaSubmit.click();

    }
//    public boolean isRegistrationSuccessful(){
//        return isElementDisplayed(popUpSuccessfulLogin);
//    }
}