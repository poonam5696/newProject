package stepDefinitions;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
public class LoginSteps {
	 WebDriver driver;

     @Given("User is on the login page")
     public void userIsOnTheLoginPage() {
         System.setProperty("webdriver.chrome.driver", System.getProperty("user.dir")+"\\src\\test\\resources\\chromedriver.exe"); // Set your chromedriver path
         driver = new ChromeDriver();
         driver.manage().window().maximize();
         driver.get("https://opensource-demo.orangehrmlive.com/");// Replace with your login page URL
         driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

     }

     @When("User enters {string} and {string}")
     public void userEntersCredentials(String username, String password) throws Exception {
         // Implement Selenium code to find username and password fields and enter values
    	 driver.findElement(By.name("username")).sendKeys(username);
    	 Thread.sleep(1000);
         driver.findElement(By.name("password")).sendKeys(password);   
     }

     @When("Clicks on the Login button")
     public void clicksOnTheLoginButton() throws Exception{
    	 Thread.sleep(1000);
         // Implement Selenium code to find and click the login button
    	 driver.findElement(By.xpath("//div[@class='orangehrm-login-form']/form/div[3]/button")).click();
    	 Thread.sleep(3000);

     }

     @Then("User should be redirected to the dashboard")
     public void userShouldBeRedirectedToTheDashboard() throws Exception {
         // Implement Selenium code to verify redirection to dashboard
    	 String homePageHeading = driver.findElement(By.xpath("//h6[contains(text(),Dashboard)]")).getText();
        //Verify new page - HomePage
         Assert.assertEquals(homePageHeading,"Dashboard");
         Thread.sleep(3000);
         }
     @Then("User should be able to see error message {string}")
     public void verifyErrorMessage(String expectedErrorMessage) {
   
         String actualErrorMessage = driver.findElement(By.xpath("//div[@class='orangehrm-login-error']/div[1]/div[1]/p")).getText();
          
         // Verify Error Message
         Assert.assertEquals(actualErrorMessage,expectedErrorMessage);
   
     }
     @And("Close browser")
     public void teardown() {
    	  
         driver.quit();
     }

}
