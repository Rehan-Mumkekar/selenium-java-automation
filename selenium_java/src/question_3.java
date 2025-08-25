import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class question_3 {
    public static void main(String[] args) {
        // Set path to ChromeDriver
        System.setProperty("webdriver.chrome.driver", "chromedriver.exe");

        // Initialize the Chrome browser
        WebDriver driver = new ChromeDriver();

        // Navigate to the desired URL
        driver.get("https://www.google.com");

        // Optionally print the page title to confirm the page loaded
        System.out.println("Page title: " + driver.getTitle());

        
    }
}
