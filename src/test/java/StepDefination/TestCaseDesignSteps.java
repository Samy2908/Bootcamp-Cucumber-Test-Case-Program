package StepDefination;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import library.Reusability;
import utility.HelperClass;

@SuppressWarnings("deprecation")
public class TestCaseDesignSteps {
	
	public WebDriver driver;
	
	@Given("User opens Chrome browser")
	public void user_opens_chrome_browser() {
		driver = HelperClass.startBrowser("chrome");
		
	}

	@When("User enters URL in browser")
	public void user_enters_url_in_browser() {
		driver.navigate().to("https://www.saucedemo.com/");
	}

	@When("User navigates to Home Page")
	public void user_navigates_to_home_page() {
		String HomePage = driver.getTitle();
		System.out.println("Title of HomePage is " + HomePage);
		Assert.assertEquals("Swag Labs", HomePage);
	}

	@When("User enters username and password in edit boxes")
	public void user_enters_username_and_password_in_edit_boxes() {
		driver.findElement(By.xpath("//input[@id='user-name']")).sendKeys("standard_user");
		driver.findElement(By.xpath("//input[@id='password']")).sendKeys("secret_sauce");
	}

	@When("User clicks on Login button")
	public void user_clicks_on_login_button() {
		driver.findElement(By.xpath("//input[@id='login-button']")).click();
	}

	@Then("Swag Labs home page should be displayed")
	public void swag_labs_home_page_should_be_displayed() {
		Reusability.capturedScreenshots(driver, "Home Page Displayed");
	}

	@Then("User clicks on Sauce Labs Backpack item")
	public void user_clicks_on_sauce_labs_backpack_item() {
		driver.findElement(By.xpath("//div[normalize-space()='Sauce Labs Backpack']")).click();
	}

	@Then("User clicks on Add to Cart button")
	public void user_clicks_on_add_to_cart_button() {
		driver.findElement(By.xpath("//button[@id='add-to-cart']")).click();
	}

	@Then("User clicks on Continue Shopping button")
	public void user_clicks_on_continue_shopping_button() {
		driver.findElement(By.xpath("//button[@id='back-to-products']")).click();

	}

	@Then("User clicks on Sauce Labs Bike Light item")
	public void user_clicks_on_sauce_labs_bike_light_item() {
		driver.findElement(By.xpath("//div[normalize-space()='Sauce Labs Bike Light']")).click();
	}

	@Then("User clicks on Add to Cart button for Bike Light")
	public void user_clicks_on_add_to_cart_button_for_bike_light() {
		driver.findElement(By.xpath("//button[@id='add-to-cart']")).click();
	}

	@Then("User clicks on Checkout button")
	public void user_clicks_on_checkout_button() {
		driver.findElement(By.xpath("//a[@class='shopping_cart_link']")).click();
	}

	@Then("User quits Swag Labs application")
	public void user_quits_swag_labs_application() {
		driver.quit();
	}
}
