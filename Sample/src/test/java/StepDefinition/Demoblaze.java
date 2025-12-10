package StepDefinition;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;

public class Demoblaze {
	WebDriver driver;

	@Given("user on home page")
	public void user_on_home_page() {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		driver.get("https://www.demoblaze.com/");
	}

	// Sign Up Feature

	@And("user navigates to Signup page")
	public void user_navigates_to_signup_page() {
		driver.findElement(By.id("signin2")).click();
	}

	@When("user fill the Adhi and {int} in signup page")
	public void user_fill_the_adhi_and_in_signup_page(Integer int1) {
		driver.findElement(By.id("sign-username")).sendKeys("Adhi");
		driver.findElement(By.id("sign-password")).sendKeys("123459");
	}

	@And("user click on sign up button")
	public void user_click_on_sign_up_button() throws InterruptedException {
		driver.findElement(By.xpath("//button[@onclick='register()']")).click();
		Thread.sleep(2000);
	}

	@Then("Sign up successful message popup should be displayed")
	public void sign_up_successful_message_popup_should_be_displayed() throws InterruptedException {
		Alert a = driver.switchTo().alert();
		a.accept();
//		String text = a.getText();
//		Assert.assertEquals(text, "Sign up successful");
//		System.out.println(text);
		Thread.sleep(2000);
		driver.quit();

	}

	@When("user fill the Adheera and {int} in signup page")
	public void user_fill_the_adheera_and_in_signup_page(Integer int1) {
		driver.findElement(By.id("sign-username")).sendKeys("Adheera");
		driver.findElement(By.id("sign-password")).sendKeys("123457");
	}

	@When("user fill the Agastya and {int} in signup page")
	public void user_fill_the_agastya_and_in_signup_page(Integer int1) {
		driver.findElement(By.id("sign-username")).sendKeys("Agastya");
		driver.findElement(By.id("sign-password")).sendKeys("123458");
	}

	// Login Feature

	@And("user navigates to Login page")
	public void user_navigates_to_login_page() {
		driver.findElement(By.id("login2")).click();
	}

	@When("user fill the Adhi and {int} in login page")
	public void user_fill_the_adhi_and_in_login_page(Integer int1) {
		driver.findElement(By.id("loginusername")).sendKeys("Adhi");
		driver.findElement(By.id("loginpassword")).sendKeys("123459");
	}

	@And("user click on login button")
	public void user_click_on_login_button() throws InterruptedException {
		driver.findElement(By.xpath("//button[@onclick='logIn()']")).click();
		Thread.sleep(2000);
	}

	@Then("Welcome Adhi should be displayed in top-right side of the page")
	public void welcome_adhi_should_be_displayed_in_top_right_side_of_the_page() throws InterruptedException {
		WebElement UN = driver.findElement(By.xpath("//a[text()='Welcome Adhi']"));
		String Text = UN.getText();
		Assert.assertEquals(Text, "Welcome Adhi");
		System.out.println(Text);
		Thread.sleep(2000);
		driver.quit();
	}

	@When("user fill the Adheera and {int} in login page")
	public void user_fill_the_adheera_and_in_login_page(Integer int1) {
		driver.findElement(By.id("loginusername")).sendKeys("Adheera");
		driver.findElement(By.id("loginpassword")).sendKeys("123457");
	}

	@Then("Welcome Adheera should be displayed in top-right side of the page")
	public void welcome_adheera_should_be_displayed_in_top_right_side_of_the_page() throws InterruptedException {
		WebElement UN = driver.findElement(By.xpath("//a[text()='Welcome Adheera']"));
		String Text = UN.getText();
		Assert.assertEquals(Text, "Welcome Adheera");
		System.out.println(Text);
		Thread.sleep(2000);
		driver.quit();
	}

	@When("user fill the Agastya and {int} in login page")
	public void user_fill_the_agastya_and_in_login_page(Integer int1) {
		driver.findElement(By.id("loginusername")).sendKeys("Agastya");
		driver.findElement(By.id("loginpassword")).sendKeys("123458");
	}

	@Then("Welcome Agastya should be displayed in top-right side of the page")
	public void welcome_agastya_should_be_displayed_in_top_right_side_of_the_page() throws InterruptedException {
		WebElement UN = driver.findElement(By.xpath("//a[text()='Welcome Agastya']"));
		String Text = UN.getText();
		Assert.assertEquals(Text, "Welcome Agastya");
		System.out.println(Text);
		Thread.sleep(2000);
		driver.quit();
	}

	// Add product to cart

	@When("user click laptop tab")
	public void user_click_laptop_tab() {
		driver.findElement(By.xpath("//a[text()='Laptops']")).click();
	}

	@And("click on one product and add that product to cart")
	public void click_on_one_product_and_add_that_product_to_cart() throws InterruptedException {
		driver.findElement(By.xpath("//a[@href='prod.html?idp_=8' and text()='Sony vaio i5']")).click();
		driver.findElement(By.xpath("//a[text()='Add to cart']")).click();
		Thread.sleep(1000);
	}

	@Then("product added pop up should be displayed")
	public void product_added_pop_up_should_be_displayed() throws InterruptedException {
		Alert a = driver.switchTo().alert();
		a.accept();
		Thread.sleep(1000);
	}

	@And("Product sholud be displayed in cart page")
	public void product_sholud_be_displayed_in_cart_page() throws InterruptedException {
		driver.findElement(By.xpath("//a[text()='Cart']")).click();
		WebElement ele = driver.findElement(By.xpath("//img[@src='imgs/sony_vaio_5.jpg']"));
		boolean b = ele.isDisplayed();
		if (b) {
			System.out.println("Product present in cart");
		}
		driver.findElement(By.xpath("//table[@class='table table-bordered table-hover table-striped']//tbody//td[4]/a"))
				.click();
		Thread.sleep(3000);
		driver.quit();
	}

	// Place Order

	@Given("user navigates to cart page")
	public void user_navigates_to_cart_page() throws InterruptedException {
		Alert a = driver.switchTo().alert();
		a.accept();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//a[text()='Cart']")).click();
		Thread.sleep(2000);
	}

	@When("user click on place order button")
	public void user_click_on_place_order_button() throws InterruptedException {
		driver.findElement(By.xpath("//button[@class='btn btn-success']")).click();
		Thread.sleep(1000);
	}

	@And("fill the required details")
	public void fill_the_required_details() {
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		driver.findElement(By.id("name")).sendKeys("name");
		driver.findElement(By.id("country")).sendKeys("Mars");
		driver.findElement(By.id("city")).sendKeys("IN");
		driver.findElement(By.id("card")).sendKeys("card");
		driver.findElement(By.id("month")).sendKeys("month");
		driver.findElement(By.id("year")).sendKeys("2050");
	}

	@And("click on purchase button")
	public void click_on_purchase_button() {
		driver.findElement(By.xpath("//button[@class='btn btn-primary' and text()='Purchase' ]")).click();
	}

	@Then("Thank you for your purchase message should be displayed")
	public void thank_you_for_your_purchase_message_should_be_displayed() throws InterruptedException {
		WebElement message = driver.findElement(By.xpath("//h2[text()='Thank you for your purchase!']"));
		boolean b = message.isDisplayed();
		if (b) {
			System.out.println("Message is displayed");
		}
		driver.findElement(By.xpath("//button[@class='confirm btn btn-lg btn-primary']")).click();
		Thread.sleep(3000);
		driver.quit();
	}
	
	//Click Actions
	
	@When("user click on laptop tab")
	public void user_click_on_laptop_tab() throws InterruptedException {
		driver.findElement(By.xpath("//a[text()='Laptops']")).click();
		Thread.sleep(2000);
	}

	@Then("laptops page should be displayed")
	public void laptops_page_should_be_displayed() {
		WebElement laptop = driver.findElement(By.xpath("(//a[@href='prod.html?idp_=9'])[2]"));
		boolean b = laptop.isDisplayed();
		if (b) {
			System.out.println("Laptops page is displayed");
		}
	}

	@When("user click on monitors tab")
	public void user_click_on_monitors_tab() throws InterruptedException {
		driver.findElement(By.xpath("//a[@class='list-group-item' and text()='Monitors']")).click();
		Thread.sleep(2000);
	}

	@Then("monitors page should be displayed")
	public void monitors_page_should_be_displayed() {
		WebElement monitor = driver.findElement(By.xpath("//a[@href='prod.html?idp_=10' and text()='Apple monitor 24']"));
		boolean b = monitor.isDisplayed();
		if (b) {
			System.out.println("monitors page is displayed");
		}
	}

	@When("user click on phones tab")
	public void user_click_on_phones_tab() throws InterruptedException {
		driver.findElement(By.xpath("//a[@class='list-group-item' and text()='Phones']")).click();
		Thread.sleep(2000);
	}

	@Then("phones page should be displayed")
	public void phones_page_should_be_displayed() {
		WebElement phone = driver.findElement(By.xpath("//a[@href='prod.html?idp_=1' and text()='Samsung galaxy s6']"));
		boolean b = phone.isDisplayed();
		if (b) {
			System.out.println("phones page is displayed");
		}
	}

	@When("user scroll down and click on next button")
	public void user_scroll_down_and_click_on_next_button() throws InterruptedException {
	    JavascriptExecutor js=(JavascriptExecutor) driver;
	    js.executeScript("window.scrollBy(0,1200)");
	    driver.findElement(By.xpath("//button[text()='Next']")).click();
	    Thread.sleep(2000);
	}

	@Then("next page products are display")
	public void next_page_products_are_display() {
		WebElement next = driver.findElement(By.id("tbodyid"));
		boolean b = next.isDisplayed();
		if (b) {
			System.out.println("next page is displayed");
		}
	}

	@When("user scroll up and click on home tab")
	public void user_scroll_up_and_click_on_home_tab() throws InterruptedException {
		 JavascriptExecutor js=(JavascriptExecutor) driver;
		    js.executeScript("window.scrollBy(0,-1200)");
		    driver.findElement(By.xpath("//a[@href='index.html' and @class='nav-link' ]")).click();
		    Thread.sleep(2000);
	}

	@Then("first page products are display")
	public void first_page_products_are_display() {
		WebElement home = driver.findElement(By.id("nava"));
		boolean b = home.isDisplayed();
		if (b) {
			System.out.println("home page is displayed");
		}
	}
	
	@When("user click on next icon")
	public void user_click_on_next_icon() throws InterruptedException {
		 driver.findElement(By.xpath("//span[@class='carousel-control-next-icon']")).click();
		 Thread.sleep(2000);
	}

	@Then("next image should be displayed")
	public void next_image_should_be_displayed() {
		WebElement img = driver.findElement(By.xpath("//div[@class='carousel-inner']//div"));
		boolean b = img.isDisplayed();
		if (b) {
			System.out.println("next img is displayed");
		}
	}

	@When("user click on previous icon")
	public void user_click_on_previous_icon() throws InterruptedException {
		 driver.findElement(By.xpath("//span[@class='carousel-control-prev-icon']")).click();
		Thread.sleep(2000);
	}

	@Then("previous image should be displayed")
	public void previous_image_should_be_displayed() throws InterruptedException {
		WebElement img = driver.findElement(By.xpath("//div[@class='carousel-inner']//div"));
		boolean b = img.isDisplayed();
		if (b) {
			System.out.println("previous img is displayed");
		}
		Thread.sleep(2000);
		driver.quit();
	}
}
