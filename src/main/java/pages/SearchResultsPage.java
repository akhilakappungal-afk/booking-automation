package pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
public class SearchResultsPage {
    private WebDriver driver;
    private WebDriverWait wait;
    private By resultsContainer = By.cssSelector("div[data-testid='property-card']");
    private By noResultsMessage = By.cssSelector(".no_results");
    public SearchResultsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }
    public boolean hasResults() {
        try {
            wait.until(ExpectedConditions.or(
                    ExpectedConditions.visibilityOfElementLocated(resultsContainer),
                    ExpectedConditions.visibilityOfElementLocated(noResultsMessage)
            ));
        } catch (Exception e) {
            return false;
        }
        return !driver.findElements(resultsContainer).isEmpty();
    }
}