package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;


// import io.github.bonigarcia.wdm.WebDriverManager;
import demo.wrappers.Wrappers;

public class TestCases {
    ChromeDriver driver;

    /*
     * TODO: Write your tests here with testng @Test annotation. 
     * Follow `testCase01` `testCase02`... format or what is provided in instructions
     */

     
    /*
     * Do not change the provided methods unless necessary, they will help in automation and assessment
     */
    @Test
    public void testCase01(){
        driver.get("https://www.flipkart.com/");
        By searchBox = By.xpath("//input[@class='nw1UBF v1zwn26' and @name='q']");
        Wrappers.sendKeys(driver, searchBox, "Washing Machine");
        By waitLocator = By.xpath("//div[@class='Vba09Z']");
        Wrappers.explicitWait(driver, waitLocator);
        String sortText = "Popularity";
        By sortLocator = By.xpath("//div[text()='"+sortText+"']");     
        Wrappers.click(driver, sortLocator);
        By ratingLocator = By.xpath("//div[@class='MKiFS6']");
        Wrappers.ratingCount(driver, ratingLocator);

    }

    @Test
    public void testCase02(){
        driver.get("https://www.flipkart.com/");
        By searchBox = By.xpath("//input[@class='nw1UBF v1zwn26' and @name='q']");
        Wrappers.sendKeys(driver, searchBox, "iPhone");
        By discountlocator = By.xpath("//div[@class='HQe8jr']/span");
        By titlelocator = By.xpath("./ancestor::div[@class='ZFwe0M row']/div/div[@class='RG5Slk']");
        Wrappers.discount(driver, discountlocator, titlelocator, 8);

    }

    @Test
    public void testCase03(){
        driver.get("https://www.flipkart.com/");
        By searchBox = By.xpath("//input[@class='nw1UBF v1zwn26' and @name='q']");
        Wrappers.sendKeys(driver, searchBox, "Coffee Mug");       
        String clickrating = "4";
       // By scrollElement = By.xpath("//div[@class='_6odwB UHMz4K' and contains(text(),'Customer Ratings')]");  
        Wrappers.scroll(driver);
        By ratingElement = By.xpath("//div[@class='buvtMR' and contains(text(),'"+clickrating+"')]");
        Wrappers.click(driver, ratingElement);
        By reviewElement = By.xpath("//span[@class='PvbNMB']");
        By titleElement = By.xpath("./ancestor::div/a[@class='pIpigb']");
        By imgElemet = By.xpath("./ancestor::div/a/div/div/div/img[@class='UCc1lI']");
        Wrappers.review(driver, reviewElement, titleElement, imgElemet);


    }




    @BeforeTest
    public void startBrowser()
    {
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
    public void endTest()
    {
        driver.close();
        driver.quit();

    }
}