package debugdriveshowdown;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class GithubLogin {

    public static String credentialsLogin(String usernameInput, String passwordInput) throws InterruptedException {

        int lengthUser = usernameInput.length();
        int lengthPassword = passwordInput.length();


        //verification
        if (lengthUser < 4 && lengthPassword < 4) {
            return "username & password length must be > 4";
        } else if (lengthUser > 15 && lengthPassword > 15) {
            return "username & password length must be < 15";
        } else if (lengthUser < 4) {
            return "username length must be > 4";
        } else if (lengthUser > 15) {
            return "username length must be < 15";
        } else if (lengthPassword < 4) {
            return "password length must be > 4";
        } else if (lengthPassword > 15) {
            return "password length must be < 15";
        }

        // 2️⃣Selenium login after validation
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.get("https://github.com/login");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        WebElement username = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("login_field")));
        username.clear();
        username.sendKeys(usernameInput);

        WebElement password = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("password")));
        password.clear();
        password.sendKeys(passwordInput);

        WebElement loginBtn = wait.until(ExpectedConditions.elementToBeClickable(By.name("commit")));
        loginBtn.click();

        Thread.sleep(3000);


        if (driver.getPageSource().contains("Incorrect username or password.") ||
                driver.getCurrentUrl().contains("login")) {
            driver.quit();
            return  "❌ Invalid login";
        } else {
            driver.quit();
            return "✅ Logged in successfully";
        }
    }

    public static void main(String[] args) throws InterruptedException {

        System.out.println(credentialsLogin("klu2300032431", "Klu@02322500"));
        System.out.println(credentialsLogin("avramkumar", "Klu@02322500"));
    }
}
