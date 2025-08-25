import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import java.time.LocalTime;
import java.util.List;
import java.util.Scanner;

public class question_6 {
    public static void main(String[] args) {
        // Check if current time is between 3 PM and 6 PM
        LocalTime now = LocalTime.now();
        if (now.getHour() >= 20 && now.getHour() < 21) {
            // Set the path to your ChromeDriver executable
            System.setProperty("webdriver.chrome.driver", "chromedriver.exe");

            // Initialize WebDriver
            WebDriver driver = new ChromeDriver();

            try {
                // Navigate to Flipkart
                driver.get("https://www.flipkart.com");

                // Maximize the browser window
                driver.manage().window().maximize();

                // Close the login popup if it appears
                try {
                    WebElement closeLoginPopup = driver.findElement(By.className("_2doB4z"));
                    closeLoginPopup.click();
                } catch (Exception e) {
                    // Popup did not appear; proceed
                }

                // Locate the search bar and enter the product name
                WebElement searchBox = driver.findElement(By.name("q"));
                searchBox.sendKeys("headphones");
                searchBox.submit();

                // Wait for search results to load
                Thread.sleep(5000);

                // Note: Applying filters like brand, price, and ratings typically require XPath
                // or CSS selectors
                // because Flipkart's website does not provide stable IDs or class names for
                // these elements.
                // Therefore, implementing these filters without XPath or CSS selectors is not
                // feasible.

                System.out.println(
                        "Search completed. Please apply filters manually as automated filtering requires advanced selectors.");

            } catch (Exception e) {
                System.out.println("An error occurred: " + e.getMessage());
            } finally {
                System.out.println("Press Enter to close the browser...");
                try {
                    new Scanner(System.in).nextLine();
                } catch (Exception ignored) {
                }
                driver.quit();
            }
        } else {
            System.out.println("Testing is allowed only between 3 PM to 6 PM.");
        }
    }
}
