package steps;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.cucumber.java.en.Given;


public class Loginsteps {

    WebDriver driver;

    @Given("user is on Facebook login page")
    public void user_is_on_facebook_login_page() {
        // ChromeDriver path must be set in system property or via WebDriverManager
        driver = new ChromeDriver();
        driver.get("https://www.facebook.com/");
        System.out.println("Opened Facebook login page");
        driver.quit();
    }
}
