package testComponant;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.epam.healenium.SelfHealingDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest {

    public WebDriver driver;

    // ================= DRIVER SETUP =================
    public WebDriver getDriver() throws IOException {

        String browserName = getProperties("browserName");
        WebDriver driver;

        if (browserName.equalsIgnoreCase("chrome")) {
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();
        } else if (browserName.equalsIgnoreCase("firefox")) {
            WebDriverManager.firefoxdriver().setup();
            driver = new FirefoxDriver();
        } else {
            WebDriverManager.edgedriver().setup();
            driver = new EdgeDriver();
        }

        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));

        return driver;
    }

//    public WebDriver getDriver() throws IOException {
//
//        String browser = getProperties("browserName");
//        String healing = getProperties("healing");
//
//        WebDriver rawDriver;
//
//        if (browser.equalsIgnoreCase("chrome")) {
//            WebDriverManager.chromedriver().setup();
//            rawDriver = new ChromeDriver();
//        } else {
//            WebDriverManager.firefoxdriver().setup();
//            rawDriver = new FirefoxDriver();
//        }
//
//        // ================= HEALING =================
//        if (healing.equalsIgnoreCase("true")) {
//
//            driver = SelfHealingDriver.create(rawDriver);
//
//        } else {
//            driver = rawDriver;
//        }
//
//        driver.manage().window().maximize();
//        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//
//        return driver;
//    }
    
    public void openApplication() {
        driver.get("https://www.facebook.com/");
        
    }

    // ================= PROPERTIES =================
    public String getProperties(String key) throws IOException {
        Properties prop = new Properties();
        File file = new File(System.getProperty("user.dir")
                + "\\src\\main\\java\\resources\\global.properties");

        FileInputStream fis = new FileInputStream(file);
        prop.load(fis);

        return prop.getProperty(key);
    }

    // ================= SCREENSHOT =================
    public String getScreenshot(String testCaseName, WebDriver driver) throws IOException {
        TakesScreenshot t = (TakesScreenshot) driver;
        File src = t.getScreenshotAs(OutputType.FILE);

        File dest = new File(System.getProperty("user.dir")
                + "//reports//"
                + testCaseName
                + ".png");

        FileUtils.copyFile(src, dest);
        
        return dest.getAbsolutePath();
    }

    
    
}