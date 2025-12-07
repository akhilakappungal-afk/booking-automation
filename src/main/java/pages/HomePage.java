package pages;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
public class HomePage {
    private WebDriver driver;
    private WebDriverWait wait;
    private By destinationInput = By.id("ss");
    private By searchButton = By.cssSelector("button[type='submit']");
    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }
    public void openHomePage() {
        driver.get("https://www.booking.com/");
    }
    public void enterDestination(String destination) {
        WebElement el = wait.until(ExpectedConditions.elementToBeClickable(destinationInput));
        el.clear();
        el.sendKeys(destination);
        el.sendKeys(Keys.ENTER);
    }
    public void clickSearch() {
        wait.until(ExpectedConditions.elementToBeClickable(searchButton)).click();
    }
    public void searchFor(String destination) {
        enterDestination(destination);
        clickSearch();
    }
}