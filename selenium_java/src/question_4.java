import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;
import java.util.Properties;
import javax.mail.*;
import javax.mail.internet.*;

import java.util.Scanner;

public class question_4 {
    public static void main(String[] args) {
        // Set the path to the ChromeDriver executable
        System.setProperty("webdriver.chrome.driver", "chromedriver.exe");

        WebDriver driver = new ChromeDriver();
        driver.get("https://automationexercise.com/products");

        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            // Locate the product name and price elements
            WebElement productName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='productinfo text-center']/p"))
            );
            WebElement productPrice = driver.findElement(By.xpath("//div[@class='productinfo text-center']/h2"));

            String name = productName.getText();
            String priceText = productPrice.getText().replace("Rs. ", "").replace(",", "").trim();
            int price = Integer.parseInt(priceText);

            System.out.println("Product: " + name);
            System.out.println("Price: Rs. " + price);

            // Check if the price is below the threshold
            if (price < 1000) {
                sendEmail(name, price);
            } else {
                System.out.println("Price is above the threshold. No email sent.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        // Keep the browser open until the user presses Enter
        System.out.println("Press Enter to close the browser...");
        new Scanner(System.in).nextLine();
        driver.quit();
    }

    public static void sendEmail(String productName, int price) {
        final String username = "rehanhafiz645@gmail.com";       // Sender's Gmail
        final String password = "afsd nehb mkaw ivgt";          // Gmail App Password

        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");

        Session session = Session.getInstance(props,
            new Authenticator() {
                protected PasswordAuthentication getPasswordAuthentication() {
                    return new PasswordAuthentication(username, password);
                }
            });

        try {
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(username));
            message.setRecipients(
                Message.RecipientType.TO,
                InternetAddress.parse("rehanmumkekar2005@gmail.com") // Receiver's email
            );
            message.setSubject("🔔 Price Alert: " + productName);
            message.setText("The price of '" + productName + "' dropped to Rs. " + price + "!");

            Transport.send(message);
            System.out.println("✅ Email alert sent!");

        } catch (MessagingException e) {
            e.printStackTrace();
        }
    }
}
