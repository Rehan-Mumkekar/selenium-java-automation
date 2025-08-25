import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class question_2 {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver", "chromedriver.exe");
        WebDriver driver = new ChromeDriver();

        try {
            driver.get("https://www.google.com");
            System.out.println("Opened Google with get()");
            Thread.sleep(2000); // wait 2 seconds

            driver.navigate().to("https://www.wikipedia.org");
            System.out.println("Navigated to Wikipedia with navigate().to()");
            Thread.sleep(2000);

            driver.navigate().back();
            System.out.println("Navigated back to Google");
            Thread.sleep(2000);

            driver.navigate().forward();
            System.out.println("Navigated forward to Wikipedia");
            Thread.sleep(2000);

            driver.navigate().refresh();
            System.out.println("Page refreshed");

        } catch (InterruptedException e) {
            e.printStackTrace();
        }

       
    }
}
