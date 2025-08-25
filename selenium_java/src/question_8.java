import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.time.LocalTime;

public class question_8 {
    public static void main(String[] args) {
        LocalTime now = LocalTime.now();
        if (now.getHour() >= 12 && now.getHour() < 15) {
            System.setProperty("webdriver.chrome.driver", "chromedriver.exe");
            WebDriver driver = new ChromeDriver();
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

            try {
                driver.manage().window().maximize();
                driver.get("https://www.amazon.in");

                WebElement signIn = wait.until(ExpectedConditions.elementToBeClickable(By.id("nav-link-accountList")));
                signIn.click();

                WebElement email = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("ap_email")));
                email.sendKeys("rehanhafiz645@gmail.com");

                WebElement continueBtn = driver.findElement(By.id("continue"));
                continueBtn.click();

                WebElement password = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("ap_password")));
                password.sendKeys("007Rehan@");

                WebElement signInBtn = driver.findElement(By.id("signInSubmit"));
                signInBtn.click();

                WebElement profile = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("nav-link-accountList-nav-line-1")));
                String profileName = profile.getText();
                System.out.println("Logged in as: " + profileName);

                if (profileName.matches(".*[ACGILK].*")) {
                    System.out.println("Invalid profile name. Contains restricted characters.");
                } else {
                    System.out.println("Profile name is valid.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            } finally {
                System.out.println("Press Enter to close browser...");
                try { System.in.read(); } catch (Exception ignored) {}
                driver.quit();
            }
        } else {
            System.out.println("Testing allowed only between 12 PM to 3 PM.");
        }
    }
}
