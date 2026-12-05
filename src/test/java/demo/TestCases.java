package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.io.File;
import java.text.DateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.logging.Level;
// import io.github.bonigarcia.wdm.WebDriverManager;

import javax.swing.text.DateFormatter;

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
    public void testCase01() {

        //Navigating to URL
        Wrappers.navigate(driver, "https://forms.gle/wjPkzeSEk1CM7KgGA");
        Wrappers.explicitWait(driver, (By.xpath("//div[text()='Your answer']/preceding-sibling::input")));
        System.out.println("Explicit Wait 1");

        //Entering Name
        By nameInput = By.xpath("//div[text()='Your answer']/preceding-sibling::input");
        Wrappers.type(driver, nameInput, "Crio Learner");

        //Entering Practicing Automation
        By practiceAutomation = By.xpath("//div[@class='Pc9Gce Wic03c']/textarea");
        long epoch = System.currentTimeMillis() / 1000;
        Wrappers.type(driver, practiceAutomation, "I want to be the best QA Engineer!" +" "+ epoch);

        //Clicking on number of experience
        Wrappers.click(driver, "0 - 2");

        //Clicking on Subjects
        Wrappers.click(driver, "Java");
        Wrappers.click(driver, "Selenium");
        Wrappers.click(driver, "TestNG");

        //Selecting Salutation
        By SubmitButton = By.xpath("//span[text()='Submit']");
        Wrappers.scrollIntoView(driver, SubmitButton);
        Wrappers.click(driver, "Choose");
        String salutationString = "Mr";
        By salutation = By.xpath("//div[@role='option' and @data-value='" + salutationString + "']");
        Wrappers.explicitWait(driver, salutation);
        System.out.println("Explicit Wait 2");
        Wrappers.salutionSelection(driver, salutation);


        //Send SevenDays old date
        By dateElement = By.xpath("//input[@type='date']");
        Wrappers.explicitWait(driver, dateElement);
        System.out.println("Explicit Wait 3");
        Wrappers.sendDate(driver, dateElement);

        //hardCode Time
        By hrs = By.xpath("(//input[@role='combobox'])[1]");
        By mins = By.xpath("(//input[@role='combobox'])[2]");
        Wrappers.type(driver, hrs, "07");
        Wrappers.type(driver, mins, "30");

        //Click on Submit
        Wrappers.click(driver, "Submit");
        By newPage = By.xpath("//div[text()='Thanks for your response, Automation Wizard!']");
        Wrappers.explicitWait(driver, newPage);

        //Getting Text
        WebElement submitMessagElement = driver.findElement(By.xpath("//div[text()='Thanks for your response, Automation Wizard!']"));
        String message = submitMessagElement.getText();
        System.out.println(message);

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
