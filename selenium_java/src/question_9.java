import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.time.LocalTime;
import java.util.List;

public class question_9 {
    public static void main(String[] args) {
        LocalTime now = LocalTime.now();
        if (now.getHour() == 18) {  // Run only between 6 PM and 7 PM
            System.setProperty("webdriver.chrome.driver", "chromedriver.exe");
            WebDriver driver = new ChromeDriver();
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

            try {
                driver.manage().window().maximize();
                driver.get("https://www.amazon.in");

                // Login
                WebElement signIn = wait.until(ExpectedConditions.elementToBeClickable(By.id("nav-link-accountList")));
                signIn.click();

                WebElement email = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("ap_email")));
                email.sendKeys("your_email_here");

                WebElement continueBtn = driver.findElement(By.id("continue"));
                continueBtn.click();

                WebElement password = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("ap_password")));
                password.sendKeys("your_password_here");

                WebElement signInBtn = driver.findElement(By.id("signInSubmit"));
                signInBtn.click();

                // Validate profile name
                WebElement profile = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("nav-link-accountList-nav-line-1")));
                String profileName = profile.getText().trim();
                System.out.println("Logged in as: " + profileName);

                if (profileName.length() != 10 || !profileName.matches("^[a-zA-Z0-9]*$")) {
                    System.out.println("Invalid profile name. It must be 10 characters, no special characters.");
                    driver.quit();
                    return;
                } else {
                    System.out.println("Profile name is valid.");
                }

                // Search for products
                WebElement searchBox = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("twotabsearchtextbox")));
                searchBox.sendKeys("Shoes");
                driver.findElement(By.id("nav-search-submit-button")).click();

                // Select first 2 products from search results
                List<WebElement> products = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.cssSelector("h2 a.a-link-normal")));
                for (int i = 0; i < 2 && i < products.size(); i++) {
                    WebElement product = products.get(i);
                    String productLink = product.getAttribute("href");
                    driver.navigate().to(productLink);

                    WebElement addToCartBtn = wait.until(ExpectedConditions.elementToBeClickable(By.id("add-to-cart-button")));
                    addToCartBtn.click();

                    driver.navigate().back();
                }

                // Open cart
                WebElement cartBtn = wait.until(ExpectedConditions.elementToBeClickable(By.id("nav-cart")));
                cartBtn.click();

                // Get total price
                WebElement totalElement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("sc-subtotal-amount-buybox")));
                String totalText = totalElement.getText().replace("₹", "").replace(",", "").trim();
                double totalPrice = Double.parseDouble(totalText);

                System.out.println("Total Cart Price: ₹" + totalPrice);

                if (totalPrice > 2000) {
                    System.out.println("Test Passed ✅ - Total price is above ₹2000");
                } else {
                    System.out.println("Test Failed ❌ - Total price is below ₹2000");
                }

            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            } finally {
                System.out.println("Press Enter to close browser...");
                try { System.in.read(); } catch (Exception ignored) {}
                driver.quit();
            }
        } else {
            System.out.println("Testing allowed only between 6 PM to 7 PM.");
        }
    }
}
