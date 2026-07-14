package Step_definition;

import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ValidLogin {

    public static WebDriver driver;

    @Given("I open a browser")
    public void iOpenABrowser() {
        System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @And("I put application URL")
    public void iPutApplicationURL() {
        driver.navigate().to("https://sauce-demo.myshopify.com");
    }

    @Then("I click on the login button")
    public void iClickOnTheLoginButton() {
      driver.findElement(By.linkText("Log In")).click();
    }

    @When("I enter valid username and password")
    public void iEnterValidUsernameAndPassword() {
      driver.findElement(By.name("customer[email]")).sendKeys("emyle40@gmail.com");
      driver.findElement(By.name("customer[password]")).sendKeys("Testing@97");
    }

    @And("I click on the sign in button")
    public void iClickOnTheSignInButton() throws InterruptedException {
        Thread.sleep(5000);
       driver.findElement(By.xpath("//*[@id=\"customer_login\"]/div[5]/input")).click();
        Thread.sleep(5000);
    }

    @Then("I should be logged in successfully")
    public void iShouldBeLoggedInSuccessfully() {
     String ExpectedLoggedInUser = "Emmanuel Agbai";
     String ActualLoggedInUser = driver.findElement(By.xpath("//*[@id=\"page-content\"]/div[2]/div[2]/section/p[1]/b/span")).getText();
     Assertions.assertEquals(ExpectedLoggedInUser, ActualLoggedInUser);
     System.out.println(ActualLoggedInUser);
     driver.quit();
    }

}
