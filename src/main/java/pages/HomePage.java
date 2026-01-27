package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;

public class HomePage extends BasePage{

    public HomePage(WebDriver driver) {
        setDriver(driver);
        driver.get("https://ilcarro.web.app/search");
        PageFactory.initElements(new AjaxElementLocatorFactory
                (driver, 10), this);
    }

    @FindBy(xpath = "//a[normalize-space()='Log in']")
    WebElement btnLogin;

    @FindBy(xpath = "//a[normalize-space()='Sign up']")
    WebElement btnSingUp;

    public void clickBtnLogin(){
        btnLogin.click();
    }

    public void clickBtnSingUp(){
       btnSingUp.click();
    }
}
