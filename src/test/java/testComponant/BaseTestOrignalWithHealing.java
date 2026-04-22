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

public class BaseTestOrignalWithHealing {

    public WebDriver driver;

    // ================= DRIVER SETUP =================
    public WebDriver getDriver() throws IOException {

        String browserName = getProperties("browserName");
        WebDriver delegate = null;

        if (browserName.equalsIgnoreCase("chrome")) {
            WebDriverManager.chromedriver().setup();
            delegate = new ChromeDriver();
        } else if (browserName.equalsIgnoreCase("firefox")) {
            WebDriverManager.firefoxdriver().setup();
            delegate = new FirefoxDriver();
        } else if (browserName.equalsIgnoreCase("edge")) {
            WebDriverManager.edgedriver().setup();
            delegate = new EdgeDriver();
        }

        driver = SelfHealingDriver.create(delegate);

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));

        return driver;
    }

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