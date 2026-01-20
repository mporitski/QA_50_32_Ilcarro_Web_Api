package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginPage extends BasePage{
    public LoginPage(WebDriver driver) {
        setDriver(driver);
        PageFactory.initElements(new AjaxElementLocatorFactory(driver,
                10), this);
    }

    @FindBy(xpath = "//*[@type='email']")
    WebElement emailInput;
    @FindBy(xpath = "//*[@type='password']")
    WebElement passwordInput;
    @FindBy(xpath = "//button[@type='submit']")
    WebElement btnYalla;
    @FindBy(xpath = "//button[@class='positive-button ng-star-inserted']")
    WebElement btnOk;
    @FindBy(xpath = "//a[contains(text(), 'logout')]")
    WebElement btnLogOut;

    public void login(){
        emailInput.sendKeys("margotest@gmail.com");
        pause(2);
        passwordInput.sendKeys("Password123!");
        pause(2);
        btnYalla.click();
        pause(2);
        btnOk.click();
        pause(2);

    }

}
