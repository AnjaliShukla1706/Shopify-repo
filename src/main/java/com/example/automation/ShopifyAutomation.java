package com.example.automation;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.regex.Pattern;

public class ShopifyAutomation {
    private static final String BASE_URL = "https://sauce-demo.myshopify.com/";
    private static final String SEARCH_TERM = "Grey jacket";

    public static void main(String[] args) {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");

        WebDriver driver = new ChromeDriver(options);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        try {
            driver.get(BASE_URL);

            WebElement searchInput = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("input[type='search']")));
            searchInput.sendKeys(SEARCH_TERM);
            searchInput.sendKeys(Keys.ENTER);

            WebElement productLink = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("a[href*='grey-jacket']")));
            productLink.click();

            By addToCartButton = By.xpath("//button[contains(normalize-space(.), 'Add to Cart')]");
            WebElement addButton = wait.until(ExpectedConditions.elementToBeClickable(addToCartButton));
            addButton.click();

            wait.until(ExpectedConditions.or(
                    ExpectedConditions.urlContains("/cart"),
                    ExpectedConditions.textMatches(By.cssSelector("a[href='/cart']"), Pattern.compile(".*My Cart.*\\(1\\).*"))
            ));

            System.out.println("✅ Grey jacket was added to the cart.");
        } catch (Exception e) {
            System.err.println("Automation failed: " + e.getMessage());
            e.printStackTrace();
        } finally {
            driver.quit();
        }
    }
}
