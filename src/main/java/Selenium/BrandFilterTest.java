package Selenium;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import org.testng.Assert;
import org.testng.annotations.Test;

public class BrandFilterTest {

	WebDriver driver;
	WebDriverWait wait;

	// Log4j Logger
	private static final Logger log = LogManager.getLogger(BrandFilterTest.class);

	// Reusable method using Varargs
	public void verifyBrandFilter(String... brandNames) {

		// Step 1: Loop through brand names
		for (String brandName : brandNames) {

			// Step 2: Locate brand checkbox label
			By brand = By.xpath("//label[contains(normalize-space(.),'" + brandName + "')]");

			WebElement brandElement = wait.until(ExpectedConditions.elementToBeClickable(brand));

			// Step 3: Select brand
			brandElement.click();

			log.info("Selected Brand: " + brandName);

			// Step 4: Wait for product results
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".card")));

			// Step 5: Get displayed product cards
			List<WebElement> products = driver.findElements(By.cssSelector(".card"));

			// Step 6: Verify products are displayed
			Assert.assertTrue(products.size() > 0, "No products found for brand: " + brandName);

			log.info("Products displayed: " + products.size());

			log.info("Brand filter test passed for: " + brandName);
		}
	}

	@Test
	public void verifyForgeFlexBrand() {

		log.info("Starting Brand Filter Test");

		// Initialize browser
		driver = new ChromeDriver();

		driver.manage().window().maximize();

		wait = new WebDriverWait(driver, Duration.ofSeconds(15));

		driver.get("https://practicesoftwaretesting.com/");

		log.info("Application opened successfully");

		// Passing ONE brand using Varargs
		verifyBrandFilter("ForgeFlex Tools");

		log.info("Brand Filter Test Completed");

		// Close browser
		driver.quit();
	}
}