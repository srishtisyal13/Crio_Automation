package demo;

import java.util.List;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.openqa.selenium.WebElement;

import java.util.logging.Level;
// import io.github.bonigarcia.wdm.WebDriverManager;

import demo.wrappers.Wrappers;

public class TestCases {
    ChromeDriver driver;
    Wrappers wrapper;

    /*
     * TODO: Write your tests here with testng @Test annotation. 
     * Follow `testCase01` `testCase02`... format or what is provided in instructions
     */
        @Test 
        public void testCase01() throws InterruptedException {
        System.out.println("Start Test case: testCase01");
        driver.get("https://docs.google.com/forms/d/e/1FAIpQLSep9LTMntH5YqIXa5nkiPKSs283kdwitBBhXWyZdAS-e4CxBQ/viewform");

        // Use the actual input element
        WebElement input = driver.findElement(By.xpath("//input[@type='text']"));
        wrapper.sendKeysToInputBox("Crio Learner", input);
        Thread.sleep(3000);


        WebElement reason = driver.findElement(By.xpath("//textarea[@class='KHxj8b tL9Q4c']"));
        long epochTime = System.currentTimeMillis() / 1000; 
        String msg="I want to be the best QA Engineer! "+epochTime;
        wrapper.sendKeysToInputBox(msg, reason);
        Thread.sleep(3000);

        WebElement btn = driver.findElement(By.xpath("//div[@id='i22']"));
        wrapper.clickBtn(btn);
        Thread.sleep(3000);







        List<WebElement> list = driver.findElements(By.xpath("//div[@class='eBFwI']"));

        for(WebElement element : list){
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].scrollIntoView(true);", element);
            String text = element.getText().trim();
            if (!text.equalsIgnoreCase("Springboot")) {
            wrapper.clickBtn(element);
        }
        Thread.sleep(2000);
        }



            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            // Dropdown
            WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//div[@role='presentation'])[4]")));
            wrapper.clickBtn(dropdown);

            // Option "Ms"
            WebElement selection = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//span[contains(@class,'vRMGwf') and contains(@class,'oJeWuf') and string(.)='Ms'])[2]")));
            
            wrapper.clickBtn(selection);

    
            Thread.sleep(2000);








        LocalDate today = LocalDate.now();
        LocalDate sevenDaysAgo = today.minusDays(7);

        // Format as Google Forms expects, usually "MM/dd/yyyy"
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
        String dateToEnter = sevenDaysAgo.format(formatter);


        WebElement dateField = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@type='date']")));
        dateField.clear(); // clear any pre-filled value
        dateField.sendKeys(dateToEnter);
        //wrapper.sendKeysToInputBox(dateToEnter, dateField);

         Thread.sleep(2000);




                    WebElement hourField = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//input[@type='number'])[1]")));
                hourField.clear();
                hourField.sendKeys("07");

            WebElement minuteField = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//input[@type='number'])[2]")));
            minuteField.clear();
            minuteField.sendKeys("30");
            Thread.sleep(2000);


            WebElement submit=driver.findElement(By.xpath("//span[text()='Submit']"));
            submit.click();
            Thread.sleep(2000);
            String text = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[text()='Thanks for your response, Automation Wizard!']"))).getText();
            System.out.println("Text is :"+text);



        }

     
    /*
     * Do not change the provided methods unless necessary, they will help in automation and assessment
     */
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

        // Initialize wrapper
        wrapper = new Wrappers();

    }

    @AfterTest
    public void endTest()
    {
        driver.close();
        driver.quit();

    }
}