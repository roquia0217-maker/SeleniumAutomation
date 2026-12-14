package Selenium;

import java.time.Duration;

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

public class CategoryFilterTest {

	// Logger declaration
	private static final Logger log = LogManager.getLogger(CategoryFilterTest.class);


	// Reusable method using Varargs
	public void verifyCategoryFilter(WebDriver driver, WebDriverWait wait,
									 String categoryName, String... productNames) {

		// Step 1: Locate category checkbox label
		log.info("Locating category: " + categoryName);

		By category = By.xpath("//label[contains(normalize-space(.),'" + categoryName + "')]");

		WebElement categoryElement = wait.until(ExpectedConditions.elementToBeClickable(category));


		// Step 2: Select category
		categoryElement.click();

		log.info("Selected Category: " + categoryName);


		// Step 3: Verify expected products
		for (String productName : productNames) {

			log.info("Verifying product: " + productName);

			By product = By.xpath("//*[@data-test='product-name' and normalize-space()='"
					+ productName + "']");

			WebElement productElement = wait.until(ExpectedConditions.visibilityOfElementLocated(product));

			Assert.assertTrue(productElement.isDisplayed(), productName + " is not displayed");

			log.info("Product Found: " + productName);
		}

		log.info("Category filter verification completed successfully");
	}


	@Test
	public void verifyHandToolsCategory() {

		WebDriver driver = null;

		try {

			// Step 1: Launch browser
			log.info("Starting Chrome browser");

			driver = new ChromeDriver();

			driver.manage().window().maximize();

			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

			driver.get("https://practicesoftwaretesting.com/");

			log.info("Opened Practice Software Testing website");

			// Step 2: Apply category filter
			// Passing ONE product using Varargs
			verifyCategoryFilter(driver, wait, "Hand Tools", "Combination Pliers");
		}

		finally {
			// Step 3: Close browser
			if (driver != null) {

				log.info("Closing browser");

				driver.quit();

				log.info("Browser closed successfully");
			}
		}
	}
}
