package Step_definition;

import org.openqa.selenium.By;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class assertLogoAndCartButtonOnHomepage {


    public WebDriver driver;

    @Given("I launch a browser")
    public void i_launch_a_browser() {
        System.setProperty("webdriver.chrome.driver", "C:\\chromedriver.exe");
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @Given("I enter application URL")
    public void i_enter_application_url() {

    }

    @When("I wait for {int} seconds")
    public void iWaitForSeconds(Integer int1) throws InterruptedException {
    Thread.sleep(5000);
    }

    @Then("I should see application logo and add to cart button")
    public void i_should_see_application_logo_and_add_to_cart_button()  {
        driver.findElement(By.xpath("//*[@id=\"logo\"]/a/img")).isDisplayed();
    driver.findElement(By.xpath("//*[@id=\"minicart\"]/a[1]")).isDisplayed();

    driver.quit();
    }

}

