// Import required Selenium classes
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

// Import classes for explicit wait
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

// Import Java utility classes
import java.time.Duration;
import java.util.List;

public class WikipediaSearchTestRelativeXPath {

    // Main method – program execution starts here
    public static void main() {

        // Create a ChromeDriver instance to launch Chrome browser
        WebDriver driver = new ChromeDriver();

        // Open the Wikipedia search test website
        driver.get("https://qawikisearch.ccbp.tech/");

        // Locate the search input box using Relative XPath
        WebElement searchBar = driver.findElement(
                By.xpath("//input[@type = 'search']")
        );

        // Enter the search keyword "HTML" into the search box
        searchBar.sendKeys("HTML");

        // Locate the search button using its class attribute
        WebElement searchButton = driver.findElement(
                By.xpath("//button[@class = 'search-button']")
        );

        // Click the search button
        searchButton.click();

        // Create an explicit wait with a timeout of 10 seconds
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Wait until at least one search result becomes visible
        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//div[@class = 'result-item']")
                )
        );

        // Locate all search result elements and store them in a list
        List<WebElement> htmlResults = driver.findElements(
                By.xpath("//div[@class = 'result-item']")
        );

        // Check if any results are found
        if (htmlResults.size() > 0) {

            // Print the total number of results found
            System.out.println(htmlResults.size() + " Results Found");
        }

        // (Optional) Close the browser
        driver.quit();
    }
}
