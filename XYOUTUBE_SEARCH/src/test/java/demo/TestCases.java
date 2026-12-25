package demo;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.testng.asserts.Assertion;
import org.testng.asserts.SoftAssert;

import java.time.Duration;
import java.util.logging.Level;

import demo.utils.ExcelDataProvider;
// import io.github.bonigarcia.wdm.WebDriverManager;
import demo.wrappers.Wrappers;

public class TestCases extends ExcelDataProvider{ // Lets us read the data
        ChromeDriver driver;

        /*
         * TODO: Write your tests here with testng @Test annotation.
         * Follow `testCase01` `testCase02`... format or what is provided in
         * instructions
         */

        /*
         * Do not change the provided methods unless necessary, they will help in
         * automation and assessment
         */

        @Test
        public void testCase01() {
                driver.get("https://www.youtube.com/");
                SoftAssert sa = new SoftAssert();
                sa.assertEquals(driver.getCurrentUrl(), "https://www.youtube.com/");
                By AboutElement = By.xpath("//a[text()='About']");
                WebElement el = driver.findElement(AboutElement);
                Wrappers.performClick(driver, el);
                By Aboutpara = By.xpath("//p[@data-cy='pageSubHeading']");
                Wrappers.explicitWait(driver, Aboutpara);
                WebElement aboutparaElement = driver.findElement(Aboutpara);
                String para = aboutparaElement.getText();
                System.out.println("Test Case 1 - Travel to YouTube and check About page");
                System.out.print(para);
                sa.assertAll();
               
               
        }

        @Test
        public void testCase02() throws InterruptedException{
                driver.navigate().back();
                By MoviesElement = By.linkText("Movies & TV");
                Wrappers.explicitWait(driver, MoviesElement);
                
                WebElement movies = driver.findElement(MoviesElement);
                Wrappers.explicitWait(driver, MoviesElement);
                Wrappers.performClick(driver, movies);
                By TopSelling = By.linkText("Top selling");
                Wrappers.explicitWait(driver, TopSelling);
                WebElement rightarrow = driver.findElement(By.xpath("(//div[@id='right-arrow']/ytd-button-renderer)[1]"));
                while(rightarrow.isDisplayed()){
                        Wrappers.performClick(driver, rightarrow);
                        Thread.sleep(1000);
                }
                By topSellingMovies = By.xpath("(//div[@id='scroll-container']/div)[1]/ytd-grid-movie-renderer");
                Wrappers.TopSelling(driver, topSellingMovies);                
        }

        @Test
        public void testCase03() throws InterruptedException{
                WebElement musicElement = driver.findElement(By.linkText("Music"));
                Wrappers.performClick(driver, musicElement);
                Thread.sleep(3000);
                By musicSection = By.xpath("(//div[@id='contents-container'])[1]");
                Wrappers.explicitWait(driver, musicSection);
                Wrappers.scrollDown(driver,musicSection);
                
                
                Wrappers.Music(driver);
                
        }

        @Test
        public void testCase04(){
              WebElement LiveElement = driver.findElement(By.linkText("Live"));
              Wrappers.performClick(driver, LiveElement);
              By LiveNews = By.xpath("//div[@id='dismissible']/descendant::span[text()='Live Now - News']");
              Wrappers.explicitWait(driver, LiveNews);
              Wrappers.scrollDown(driver, LiveNews);
              //WebElement LiveNewsElement = driver.findElement(By.xpath("//div[@id='dismissible']/descendant::span[text()='Live Now - News']"));
              //Title -->//div[@id='dismissible']/descendant::span[text()='Live Now - News']/ancestor::div[@id='dismissible']/descendant::div[@id='meta']/h3/yt-formatted-string
              // count--> //div[@id='dismissible']/descendant::span[text()='Live Now - News']/ancestor::div[@id='dismissible']/descendant::div[@id='metadata-line']/span
              Wrappers.liveNews(driver);
              
        }

        @BeforeTest
        public void startBrowser() {
                System.setProperty("java.util.logging.config.file", "logging.properties");

                // NOT NEEDED FOR SELENIUM MANAGER
                // WebDriverManager.chromedriver().timeout(30).setup();

                ChromeOptions options = new ChromeOptions();
                LoggingPreferences logs = new LoggingPreferences();

                logs.enable(LogType.BROWSER, Level.ALL);
                logs.enable(LogType.DRIVER, Level.ALL);
                options.setCapability("goog:loggingPrefs", logs);
                options.addArguments("--remote-allow-origins=*");

                System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "build/chromedriver.log");

                driver = new ChromeDriver(options);

                driver.manage().window().maximize();
        }

        @AfterTest
        public void endTest() {
                driver.close();
                driver.quit();

        }
}