import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;
import java.time.LocalTime;
import java.util.List;

public class question_7 {
    public static void main(String[] args) {
        LocalTime now = LocalTime.now();
        if (now.getHour() >= 15 && now.getHour() < 18) {
            System.setProperty("webdriver.chrome.driver", "chromedriver.exe");
            WebDriver driver = new ChromeDriver();
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

            try {
                driver.manage().window().maximize();
                driver.get("https://www.amazon.in");

                WebElement searchBox = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("twotabsearchtextbox")));
                searchBox.sendKeys("kitchen storage"); // Non-electronic category
                driver.findElement(By.id("nav-search-submit-button")).click();

                wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("s-title-instructions-style")));
                List<WebElement> products = driver.findElements(By.className("s-title-instructions-style"));

                boolean productClicked = false;
                for (WebElement product : products) {
                    String title = product.getText();
                    if (!title.isEmpty()) {
                        char firstChar = Character.toUpperCase(title.charAt(0));
                        if (firstChar >= 'E' && firstChar <= 'Z') {
                            product.click();
                            productClicked = true;
                            break;
                        }
                    }
                }

                if (productClicked) {
                    for (String handle : driver.getWindowHandles()) {
                        driver.switchTo().window(handle);
                    }

                    WebElement productTitle = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("productTitle")));
                    System.out.println("Product Title: " + productTitle.getText());

                    WebElement price = driver.findElement(By.className("a-price-whole"));
                    System.out.println("Product Price: " + price.getText());
                } else {
                    System.out.println("No suitable product found.");
                }

            } catch (Exception e) {
                System.out.println("Error occurred: " + e.getMessage());
            } finally {
                System.out.println("Press Enter to close the browser...");
                try {
                    System.in.read();
                } catch (Exception ignored) {}
                driver.quit();
            }
        } else {
            System.out.println("Test allowed only between 3 PM and 6 PM.");
        }
    }
}
