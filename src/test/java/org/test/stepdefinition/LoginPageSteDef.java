package org.test.stepdefinition;

import driverManager.DriverManager;
import hook.Hooks;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.test.pages.LoginPage;
import org.testng.Assert;

public class LoginPageSteDef  {

    WebDriver driver;
   // WebDriver driver = DriverManager.getDriver();
    LoginPage loginPage;

    @Given("I am on the login page")
    public void i_am_on_the_login_page() throws InterruptedException {
        driver = new ChromeDriver();
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        loginPage = new LoginPage(driver);
        Thread.sleep(2000);
    }
    @When("I have entered a valid username")
    public void i_have_entered_a_valid_username() throws InterruptedException {
        // Write code here that turns the phrase above into concrete actions
        Thread.sleep(4000);
        String userName = "Admin";
        loginPage.enterUsername(userName);
        System.out.println("Enter user name");
        //throw new io.cucumber.java.PendingException();
    }
    @When("I have entered a valid password")
    public void i_have_entered_a_valid_password() throws Exception{
        // Write code here that turns the phrase above into concrete actions
        String passWord = "admin123";
        loginPage.enterPassword(passWord);
        System.out.println("Enter pass");
    }
    @When("I click on the login button")
    public void i_click_on_the_login_button() throws InterruptedException {
        // Write code here that turns the phrase above into concrete actions
        loginPage.clickLoginButton();
        System.out.println("Login button is clicked..");
        Thread.sleep(5000);
    }

    @Then("User should be logged in successfully")
    public void user_should_be_logged_in_successfully() throws InterruptedException {
        // Write code here that turns the phrase above into concrete actions
        WebElement homePage = driver.findElement(By.xpath("//h6[text()='Dashboard']"));
        Thread.sleep(4000);
        Assert.assertTrue(homePage.isDisplayed(),"Home page is not displayed");
        System.out.println("Login success");
        //throw new io.cucumber.java.PendingException();
    }

    @When("I have entered invalid username as {string}")
    public void i_have_entered_invalid_username_as(String userName) throws InterruptedException {
        System.out.println("Invalid username block");
        loginPage.enterUsername(userName);
        System.out.println("Username is entered..");
    }
    @When("I have entered invalid password as {string}")
    public void i_have_entered_invalid_password_as(String passWord) {
        System.out.println("Invalid pass block");
        loginPage.enterPassword(passWord);
        System.out.println("Password is entered..");
    }

    @Then("I should see an error message indicating {string}")
    public void i_should_see_an_error_message_indicating(String expected_Error_msg) throws InterruptedException {
        Thread.sleep(6000);
        if(expected_Error_msg.equals("")){
            WebElement reqErrorMsg=driver.findElement(By.xpath("(//span[text()='Required'])[1]"));
            Assert.assertTrue(reqErrorMsg.isDisplayed(),"Required error msg is not displayed");
        }
        else {
            String actual_Error_msg = driver.findElement(By.xpath("//p[text()='Invalid credentials']")).getText();
            //String expectedError_msg = "Invalid credentials";
            Assert.assertEquals(actual_Error_msg, expected_Error_msg, "Error message is incorrect");
        }
    }
}
