# Shopify Automation

A simple Selenium WebDriver automation project built using Java and Maven.

This project automates a basic shopping flow on a Shopify demo website — searching for a product, opening the product, adding it to the cart, and verifying that the product was successfully added.

## 🚀 Automation Flow

The automation performs the following steps:

1. Launch Chrome browser
2. Open the Shopify website
3. Search for a product
4. Select the Grey Jacket product
5. Click **Add to Cart**
6. Verify that the cart contains the product
7. Close the browser

## 🛠️ Technologies Used

- Java
- Selenium WebDriver
- Maven
- ChromeDriver
- WebDriverWait
- ExpectedConditions
- CSS Selectors
- XPath

## 🔍 Selenium Concepts Covered

This project demonstrates:

- WebDriver initialization
- ChromeOptions
- Explicit Wait
- `WebDriverWait`
- `ExpectedConditions`
- CSS Selectors
- XPath
- `sendKeys()`
- Keyboard actions using `Keys.ENTER`
- Element click
- Dynamic element handling
- Exception handling
- Browser cleanup using `driver.quit()`

## 📂 Project Structure

```text
Shopify-repo
│
├── src
│   └── main
│       └── java
│           └── com.example.automation
│               ├── ShopifyAutomation.java
│               └── README.md
│
├── pom.xml
└── .gitignore
