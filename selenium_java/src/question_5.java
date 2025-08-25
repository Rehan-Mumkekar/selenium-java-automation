import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;
import java.time.LocalTime;
import java.util.Scanner;

public class question_5 {
    public static void main(String[] args) {
        // Check if current time is between 6 PM and 7 PM
        LocalTime now = LocalTime.now();
        if (now.getHour() >= 18 && now.getHour() < 19) {
            // Set the path to your ChromeDriver executable
            System.setProperty("webdriver.chrome.driver", "C:/selenium_java/selenium_java/chromedriver.exe");


            WebDriver driver = new ChromeDriver();
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
            driver.manage().window().maximize();

            try {
                // Navigate to Amazon India
                driver.get("https://www.amazon.in");

                // Click on 'Sign in' to log into your account
                WebElement signInButton = wait.until(ExpectedConditions.elementToBeClickable(By.id("nav-link-accountList")));
                signInButton.click();

                // Enter email
                WebElement emailField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("ap_email_login")));
                emailField.sendKeys("rehanhafiz645@gmail.com"); // Replace with your email
                driver.findElement(By.id("continue")).click();

                // Enter password
                WebElement passwordField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("ap_password")));
                passwordField.sendKeys("007Rehan@"); // Replace with your password
                driver.findElement(By.id("signInSubmit")).click();

                // Search for the product
                WebElement searchBox = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("twotabsearchtextbox")));
                searchBox.sendKeys("Samsung Phone");
                driver.findElement(By.id("nav-search-submit-button")).click();

                // Wait for search results to load and select the first product
                WebElement firstProduct = wait.until(ExpectedConditions.elementToBeClickable(
                        By.id("a-autoid-1-announce")));
                firstProduct.click();

                // Switch to the new tab if opened
                for (String winHandle : driver.getWindowHandles()) {
                    driver.switchTo().window(winHandle);
                }

                // Get the product price
                WebElement priceElement = wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.className("a-price-whole")));
                String priceText = priceElement.getText().replace("₹", "").replace(",", "").trim();
                double price = Double.parseDouble(priceText);

                if (price > 500) {
                    // Add to cart
                    WebElement addToCartButton = wait.until(ExpectedConditions.elementToBeClickable(By.className("a-button-text")));
                    addToCartButton.click();

                    // Proceed to checkout
                    WebElement proceedToCheckoutButton = wait.until(ExpectedConditions.elementToBeClickable(
                            By.className("a-button-input")));
                    proceedToCheckoutButton.click();

                    // Confirm the address (Assuming default address is selected)
                    WebElement useThisAddressButton = wait.until(ExpectedConditions.elementToBeClickable(
                            By.id("deliver-to-customer-text")));
                    useThisAddressButton.click();

                    // Select payment method (Assuming default payment method is selected)
                    WebElement continueButton = wait.until(ExpectedConditions.elementToBeClickable(
                            By.className("a-button-input")));
                    continueButton.click();

                    // Place the order
                    WebElement placeOrderButton = wait.until(ExpectedConditions.elementToBeClickable(
                            By.className("a-button-input")));
                    placeOrderButton.click();

                    System.out.println("Order placed successfully.");
                } else {
                    System.out.println("Product price is less than ₹500. Test aborted.");
                }
            } catch (Exception e) {
                System.out.println("An error occurred: " + e.getMessage());
            } finally {
                System.out.println("Press Enter to close the browser...");
                new Scanner(System.in).nextLine();
                driver.quit();
            }
        } else {
            System.out.println("Test is allowed only between 6 PM and 7 PM.");
        }
    }
}
