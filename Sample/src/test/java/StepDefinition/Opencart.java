package StepDefinition;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;

public class Opencart {
	WebDriver driver;

	@Given("user on opencart home page")
	public void user_on_opencart_home_page() {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		driver.get("https://demo.opencart.com/");
	}

	@When("user navigate to register page")
	public void user_navigate_to_register_page() {
		driver.findElement(By.xpath("//i[@class='fas fa-user']")).click();
		driver.findElement(By.xpath("//a[text()='Register']")).click();
	}

	@And("user enters the valid credential to required fields")
	public void user_enters_the_valid_credential_to_required_fields() throws InterruptedException {
		driver.findElement(By.name("firstname")).sendKeys("Yash");
		driver.findElement(By.name("lastname")).sendKeys("Naruto");
		driver.findElement(By.name("email")).sendKeys("yash@gmail.com");
		driver.findElement(By.name("password")).sendKeys("12345678");
		Thread.sleep(2000);
	}

	@And("user checked the policy check box and click on continue")
	public void user_checked_the_policy_check_box_and_click_on_continue() throws InterruptedException {
		JavascriptExecutor js=(JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0, 500)");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@type='checkbox']")).click();
	    driver.findElement(By.xpath("//button[@type='submit']")).click();
	}

	@Then("confirmation message is displayed")
	public void confirmation_message_is_displayed() throws InterruptedException {
		System.out.println("Do some Validation");
		Thread.sleep(2000);
		driver.quit();
	}
}
