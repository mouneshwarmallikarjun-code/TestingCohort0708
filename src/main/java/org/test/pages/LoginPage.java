package org.test.pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
    private WebDriver driver;

    public LoginPage(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver, this); // <-- here
    }

    @FindBy(xpath = "//input[@placeholder='Username']")
    public WebElement username;

    @FindBy(xpath="//input[@placeholder='Password']")
    public WebElement password;

    @FindBy(xpath = "//button[@type='submit']")
    public WebElement loginBtn;

    public void enterUsername(String userName) throws InterruptedException {
        Thread.sleep(4000);
        username.sendKeys(userName);
//        JavascriptExecutor js = (JavascriptExecutor) driver;
//        js.executeScript("arguments[0].value='"+userName+"';", username);
//        System.out.println("Entered username");
    }

    public void enterPassword(String passWord){
        password.sendKeys(passWord);
        //System.out.println("Entered password");
    }

    public void clickLoginButton(){
        loginBtn.click();
        System.out.println("clicked on login button");
    }
}

