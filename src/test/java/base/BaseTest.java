package base;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import utils.ConfigReader;
import java.time.Duration;
import java.util.logging.LogManager;

public class BaseTest {
    protected WebDriver driver;
    protected String baseURL;
    protected int implicitWait;

    @BeforeClass
    public void setUp() {
        // Read configuration
        baseURL = ConfigReader.getProperty("base.url");
        implicitWait = Integer.parseInt(ConfigReader.getProperty("implicit.wait"));

        // Initialize WebDriver
        String browser = ConfigReader.getProperty("browser").toLowerCase();

        if (browser.equals("chrome")) {
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();
        } else if (browser.equals("firefox")) {
            WebDriverManager.firefoxdriver().setup();
            driver = new FirefoxDriver();
        }

        // Set timeouts
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(implicitWait));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));

        // Maximize window
        driver.manage().window().maximize();

        // Navigate to base URL
        driver.get(baseURL);
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}