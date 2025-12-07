package tests;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.SearchResultsPage;
public class BookingSearchTest extends BaseTest {
    @Test
    public void testSearchShowsResults() {
        HomePage home = new HomePage(driver);
        home.openHomePage();
        home.searchFor("Amsterdam");
        SearchResultsPage results = new SearchResultsPage(driver);
        Assert.assertTrue(results.hasResults(), "Expected to find search results for Amsterdam");
    }
}