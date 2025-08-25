import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class question_1 {
    public static void main(String[] args) {
        // Set the path to chromedriver.exe
        System.setProperty("webdriver.chrome.driver", "chromedriver.exe");

        // Launch the browser
        WebDriver driver = new ChromeDriver();

        // Open SauceDemo login page
        driver.get("https://www.saucedemo.com");

        // Locate username field by ID
        WebElement username = driver.findElement(By.id("user-name"));
        username.sendKeys("standard_user");

        // Locate password field by ID
        WebElement password = driver.findElement(By.id("password"));
        password.sendKeys("secret_sauce");

        // Locate login button by ID
        WebElement loginButton = driver.findElement(By.id("login-button"));
        loginButton.click();

        // DO NOT quit or close the browser — it will stay open
    }
}
