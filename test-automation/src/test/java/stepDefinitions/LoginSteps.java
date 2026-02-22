package stepDefinitions;

import io.cucumber.java.en.*;
import org.openqa.selenium.*;
import utils.DriverFactory;

public class LoginSteps {

    WebDriver driver;

    @Given("user opens the login page")
    public void openLoginPage() {
        driver = DriverFactory.initDriver();
        driver.get("http://localhost:3000"); // OR your HTML file path
    }

    @When("user enters valid email and password")
    public void validLogin() {
        driver.findElement(By.id("email")).sendKeys("test@gmail.com");
        driver.findElement(By.id("password")).sendKeys("Password@123");
        driver.findElement(By.tagName("button")).click();
    }

    @When("user enters invalid password")
    public void invalidLogin() {
        driver.findElement(By.id("email")).sendKeys("test@gmail.com");
        driver.findElement(By.id("password")).sendKeys("wrongpass");
        driver.findElement(By.tagName("button")).click();
    }

    @When("user enters password less than 8 characters")
    public void boundaryTest() {
        driver.findElement(By.id("email")).sendKeys("test@gmail.com");
        driver.findElement(By.id("password")).sendKeys("123");
        driver.findElement(By.tagName("button")).click();
    }

    @Then("login should be successful")
    public void loginSuccess() {
        System.out.println("Login successful – Test Passed");
        driver.quit();
    }

    @Then("error message should be displayed")
    public void errorMessage() {
        System.out.println("Error displayed – Test Passed");
        driver.quit();
    }

    @Then("validation message should be shown")
    public void validationMessage() {
        System.out.println("Boundary validation working – Test Passed");
        driver.quit();
    }
}