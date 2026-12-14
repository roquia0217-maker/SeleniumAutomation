package Selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import org.testng.Assert;
import org.testng.annotations.Test;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class mouseActions {

	private static final Logger log = LogManager.getLogger(mouseActions.class);

	@Test
	public void verifyPriceRangeSlider() {

		WebDriver driver = null;

		try {

			// Step 1: Launch browser
			log.info("Starting Chrome browser");

			driver = new ChromeDriver();

			driver.manage().window().maximize();

			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

			Actions actions = new Actions(driver);

			driver.get("https://practicesoftwaretesting.com/");

			log.info("Navigated to Practice Software Testing website");


			// Step 2: Define slider locators
			By slider = By.cssSelector("ngx-slider");

			By minSlider = By.cssSelector(
					"ngx-slider .ngx-slider-pointer-min");

			By maxSlider = By.cssSelector(
					"ngx-slider .ngx-slider-pointer-max");


			// Step 3: Wait for slider component
			log.info("Waiting for price slider component");

			WebElement sliderElement = wait.until(ExpectedConditions.visibilityOfElementLocated(slider));


			// Step 4: Scroll to slider
			log.info("Scrolling to price slider");

			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});",
					sliderElement);

			// Step 5: Wait for minimum and maximum handles
			log.info("Waiting for minimum and maximum slider handles");

			WebElement min = wait.until(ExpectedConditions.visibilityOfElementLocated(minSlider));

			WebElement max = wait.until(ExpectedConditions.visibilityOfElementLocated(maxSlider));


			// Step 6: Verify slider visibility
			Assert.assertTrue(min.isDisplayed(), "Minimum slider is not displayed");

			Assert.assertTrue(max.isDisplayed(), "Maximum slider is not displayed");

			log.info("Both slider handles are visible");


			// Step 7: Get initial slider values
			int initialMin = Integer.parseInt(min.getAttribute("aria-valuenow"));

			int initialMax = Integer.parseInt(max.getAttribute("aria-valuenow"));

			log.info("Initial Minimum Price: " + initialMin);

			log.info("Initial Maximum Price: " + initialMax);


			// Step 8: Drag minimum slider to the right
			log.info("Moving minimum slider to the right");

			actions.moveToElement(min).clickAndHold().moveByOffset(40, 0).release().perform();


			// Step 9: Wait for minimum value to change
			wait.until(d -> {
				String value = d.findElement(minSlider).getAttribute("aria-valuenow");

				return value != null && !value.equals(String.valueOf(initialMin));
			});

			min = wait.until(ExpectedConditions.visibilityOfElementLocated(minSlider));

			int updatedMin = Integer.parseInt(min.getAttribute("aria-valuenow"));

			log.info("Updated Minimum Price: " + updatedMin);

			Assert.assertTrue(updatedMin > initialMin,
					"Minimum slider did not move to the right");

			log.info("Minimum slider moved successfully");


			// Step 10: Drag maximum slider to the left
			log.info("Moving maximum slider to the left");

			max = wait.until(ExpectedConditions.visibilityOfElementLocated(maxSlider));

			actions.moveToElement(max).clickAndHold().moveByOffset(-40, 0).release().perform();


			// Step 11: Wait for maximum value to change
			wait.until(d -> {
				String value = d.findElement(maxSlider).getAttribute("aria-valuenow");

				return value != null && !value.equals(String.valueOf(initialMax));
			});

			max = wait.until(ExpectedConditions.visibilityOfElementLocated(maxSlider));

			int updatedMax = Integer.parseInt(max.getAttribute("aria-valuenow"));

			log.info("Updated Maximum Price: " + updatedMax);

			Assert.assertTrue(updatedMax < initialMax, "Maximum slider did not move to the left");

			log.info("Maximum slider moved successfully");


			// Step 12: Validate selected price range
			log.info("Validating selected price range");

			Assert.assertTrue(updatedMin <= updatedMax, "Minimum price cannot exceed maximum price");

			log.info("Final Minimum Price: " + updatedMin);

			log.info("Final Maximum Price: " + updatedMax);

			log.info("Price Range Slider Test Passed!");

		}

		finally {

			// Step 13: Close browser
			if (driver != null) {

				log.info("Closing browser");

				driver.quit();

				log.info("Browser closed successfully");
			}
		}
	}
}
