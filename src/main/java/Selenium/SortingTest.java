// Automate the Sorting option.  - Use switch & Select
package Selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import org.testng.Assert;
import org.testng.annotations.Test;

public class SortingTest {

	WebDriver driver;
	WebDriverWait wait;
	Select select;

	private static final Logger log = LogManager.getLogger(SortingTest.class);

	// Sorting dropdown locator
	By sortingDropdown = By.cssSelector("[data-test='sort']");

	// Reusable method using Switch and Select
	public void selectSortingOption(String sortingOption) {

		// Step 1: Locate dropdown
		WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(sortingDropdown));

		// Step 2: Create Select object
		select = new Select(dropdown);

		// Step 3: Use switch to select sorting option
		switch (sortingOption) {

			case "Name (A - Z)":
				select.selectByVisibleText("Name (A - Z)");
				break;

			case "Name (Z - A)":
				select.selectByVisibleText("Name (Z - A)");
				break;

			case "Price (Low - High)":
				select.selectByVisibleText("Price (Low - High)");
				break;

			case "Price (High - Low)":
				select.selectByVisibleText("Price (High - Low)");
				break;

			default:
				throw new IllegalArgumentException("Invalid sorting option: " + sortingOption);
		}

		// Step 4: Verify selected sorting option
		String selectedOption = select.getFirstSelectedOption().getText().trim();

		Assert.assertEquals(selectedOption, sortingOption, "Sorting option was not selected correctly");

		log.info("Selected Sorting: " + selectedOption);
	}

	@Test
	public void verifySortingOptions() {

		try {
			// Browser setup
			driver = new ChromeDriver();

			driver.manage().window().maximize();

			wait = new WebDriverWait(driver, Duration.ofSeconds(15));

			driver.get("https://practicesoftwaretesting.com/");

			log.info("Application opened successfully");

			// Test 1: Name ascending
			selectSortingOption("Name (A - Z)");

			// Test 2: Name descending
			selectSortingOption("Name (Z - A)");

			// Test 3: Price ascending
			selectSortingOption("Price (Low - High)");

			// Test 4: Price descending
			selectSortingOption("Price (High - Low)");

			log.info("All sorting options verified successfully!");

		} finally {

			// Close browser
			if (driver != null) {
				driver.quit();
				log.info("Browser closed successfully");
			}
		}
	}
}

