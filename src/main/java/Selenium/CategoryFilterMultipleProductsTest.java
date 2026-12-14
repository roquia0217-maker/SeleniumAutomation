package Selenium;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import org.testng.Assert;
import org.testng.annotations.Test;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class CategoryFilterMultipleProductsTest {

	// Logger declaration
	private static final Logger log = LogManager.getLogger(CategoryFilterMultipleProductsTest.class);


	// Reusable method using Varargs
	public void verifyCategoryFilter(WebDriver driver, WebDriverWait wait,
									 String categoryName, String... productNames) {

		// Step 1: Validate more than one product
		log.info("Validating product count");

		Assert.assertTrue(productNames.length > 1, "Please provide more than one product");


		// Step 2: Locate category
		log.info("Locating category: " + categoryName);

		By category = By.xpath("//label[contains(normalize-space(.),'" + categoryName + "')]");


		// Step 3: Wait and click category
		WebElement categoryElement = wait.until(ExpectedConditions.elementToBeClickable(category));

		categoryElement.click();

		log.info("Selected Category: " + categoryName);


		// Step 4: Wait for product area to update
		log.info("Waiting for filtered products to load");

		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("[data-test='product-name']")));


		// Step 5: Print all visible product card text
		List<WebElement> cards = driver.findElements(By.cssSelector(".card"));

		log.info("Total cards found: " + cards.size());

		for (WebElement card : cards) {

			if (card.isDisplayed()) {
				log.info("CARD TEXT: " + card.getText());
			}
		}

		// Step 6: Verify products one by one
		for (String productName : productNames) {

			log.info("Searching for: " + productName);

			// Locate product title
			By product = By.xpath("//*[@data-test='product-name' and normalize-space()='"
					+ productName + "']");

			// Wait until product is displayed
			WebElement productElement = wait.until(ExpectedConditions.visibilityOfElementLocated(product));

			Assert.assertTrue(productElement.isDisplayed(), productName + " is not displayed");

			log.info("Product Found: " + productName);
		}

		log.info("All products verified successfully");
	}


	@Test
	public void verifyHandToolsCategory() {

		WebDriver driver = null;

		try {

			// Step 1: Launch browser
			log.info("Starting Chrome browser");

			driver = new ChromeDriver();

			driver.manage().window().maximize();

			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

			driver.get("https://practicesoftwaretesting.com/");

			log.info("Application opened successfully");

			// Step 2: Wait for category filter to load
			By category = By.xpath("//label[contains(normalize-space(.),'Hand Tools')]");

			wait.until(ExpectedConditions.elementToBeClickable(category));

			log.info("Hand Tools category is ready");

			// Step 3: Apply category filter
			verifyCategoryFilter(driver, wait, "Hand Tools", "Pliers",
					"Bolt Cutters",
					"Long Nose Pliers");

		}

		finally {
			// Step 4: Close browser
			if (driver != null) {

				log.info("Closing browser");

				driver.quit();

				log.info("Browser closed successfully");
			}
		}
	}
}
