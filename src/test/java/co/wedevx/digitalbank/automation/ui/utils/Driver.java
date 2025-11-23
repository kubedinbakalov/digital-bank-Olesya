package co.wedevx.digitalbank.automation.ui.utils;

import io.cucumber.java.Scenario;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.openqa.selenium.safari.SafariDriver;

import java.time.Duration;

public class Driver {

    private static WebDriver driver;

    private Driver() {
        // prevent instantiation
    }

    /**
     * Returns a singleton WebDriver instance
     */
    public static WebDriver getDriver() {

        // if WebDriver is already initialized → return it
        if (driver != null) {
            return driver;
        }

        // read browser from config
        String browser = ConfigReader.getPropertiesValue("digitalbank.browser").toLowerCase();

        // read base URL (FIXED — no more environment suffix)
//        String baseUrl = ConfigReader.getPropertiesValue("digitalbank.baseurl");
//
//        if (baseUrl == null || baseUrl.trim().isEmpty()) {
//            throw new RuntimeException("❌ digitalbank.baseurl is missing in configuration!");
//        }


        switch (browser) {

            case "firefox":
                WebDriverManager.firefoxdriver().setup();
                driver = new FirefoxDriver();
                break;

            case "safari":
                driver = new SafariDriver();
                break;

            case "ie":
            case "internetexplorer":
                WebDriverManager.iedriver().setup();
                driver = new InternetExplorerDriver();
                break;

            case "headless":
                ChromeOptions headlessOptions = new ChromeOptions();
                headlessOptions.addArguments("--headless=new");
                headlessOptions.addArguments("--window-size=1920,1080");
                WebDriverManager.chromedriver().setup();
                driver = new ChromeDriver(headlessOptions);
                break;

            case "chrome":
            default:
                WebDriverManager.chromedriver().setup();
                ChromeOptions options = new ChromeOptions();
                options.addArguments("--remote-allow-origins=*");
                driver = new ChromeDriver(options);
                break;
        }

        // global browser settings
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();

        // navigate to base URL ONCE (only during first driver creation)
        //driver.get(baseUrl);

        return driver;
    }

    /** Screenshot for failed scenarios */
    public static void takeScreenShot(Scenario scenario) {
        if (scenario.isFailed() && driver != null) {
            byte[] screenshot = ((TakesScreenshot) driver)
                    .getScreenshotAs(OutputType.BYTES);
            scenario.attach(screenshot, "image/png", "Failure screenshot");
        }
    }

    /** Close driver after scenario */
    public static void closeDriver() {
        if (driver != null) {
            driver.quit();
            driver = null; // necessary to reset driver
        }
    }
}



//package co.wedevx.digitalbank.automation.ui.utils;
//
//import io.cucumber.java.Scenario;
//import io.github.bonigarcia.wdm.WebDriverManager;
//import org.openqa.selenium.OutputType;
//import org.openqa.selenium.TakesScreenshot;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.chrome.ChromeOptions;
//import org.openqa.selenium.firefox.FirefoxDriver;
//import org.openqa.selenium.ie.InternetExplorerDriver;
//import org.openqa.selenium.remote.DesiredCapabilities;
//import org.openqa.selenium.remote.RemoteWebDriver;
//import org.openqa.selenium.safari.SafariDriver;
//
//import java.net.MalformedURLException;
//import java.net.URL;
//import java.time.Duration;
//
//public class Driver {
//
//    private static WebDriver driver;
//
//    private Driver() {
//        // private constructor to prevent instantiation
//    }
//
//    /**
//     * Returns a singleton WebDriver instance
//     * Automatically navigates to the configured environment base URL
//     */
//    public static WebDriver getDriver() {
//        if (driver == null) {
//
//            String browser = ConfigReader.getPropertiesValue("digitalbank.browser").toLowerCase();
//            String environment = System.getProperty("env", "dev"); // default to dev
//            String baseUrl = ConfigReader.getPropertiesValue("digitalbank.baseurl." + environment);
//
//            switch (browser) {
//                case "firefox":
//                    WebDriverManager.firefoxdriver().setup();
//                    driver = new FirefoxDriver();
//                    break;
//
//                case "safari":
//                    driver = new SafariDriver();
//                    break;
//
//                case "ie":
//                    WebDriverManager.iedriver().setup();
//                    driver = new InternetExplorerDriver();
//                    break;
//
//                case "headless":
//                    WebDriverManager.chromedriver().setup();
//                    ChromeOptions options = new ChromeOptions();
//                    options.addArguments("--window-size=1920,1080");
//                    options.addArguments("--start-maximized");
//                    options.addArguments("--headless");
//                    options.addArguments("--disable-extensions");
//                    options.setExperimentalOption("useAutomationExtension", false);
//                    driver = new ChromeDriver(options);
//                    break;
//
//                case "chrome":
//                default:
//                    WebDriverManager.chromedriver().setup();
//                    driver = new ChromeDriver();
//                    break;
//            }
//
//            // common driver settings
//            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//            driver.manage().window().maximize();
//
//            // navigate to environment base URL
//            driver.get(baseUrl);
//        }
//
//        return driver;
//    }
//
//    /**
//     * Takes a screenshot for failed scenarios
//     */
//    public static void takeScreenShot(Scenario scenario) {
//        if (scenario.isFailed() && driver != null) {
//            final byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
//            scenario.attach(screenshot, "image/png", "screenshot");
//        }
//    }
//
//    /**
//     * Closes the WebDriver
//     */
//    public static void closeDriver() {
//        if (driver != null) {
//            driver.quit();
//            driver = null;
//        }
//    }
//
//    /**
//     * Load RemoteWebDriver for SauceLabs
//     */
//    private WebDriver loadSauceLabs(String platform, String browserType, String browserVersion) throws MalformedURLException {
//        String username = ConfigReader.getPropertiesValue("db.saucelabs.username");
//        String accessKey = ConfigReader.getPropertiesValue("db.saucelabs.accesskey");
//        //String baseUrl = ConfigReader.getPropertiesValue("digitalbank.baseurl");
//
//        String url = "https://" + username + ":" + accessKey + "@ondemand.saucelabs.com:443/wd/hub";
//
//        DesiredCapabilities capabilities = new DesiredCapabilities();
//        capabilities.setCapability("platformName", platform);
//        capabilities.setCapability("browserName", browserType);
//        capabilities.setCapability("browserVersion", browserVersion);
//
//        return new RemoteWebDriver(new URL(url), capabilities);
//    }
//}


//package co.wedevx.digitalbank.automation.ui.utils;
//
//import io.cucumber.java.Scenario;
//import io.github.bonigarcia.wdm.WebDriverManager;
//import org.openqa.selenium.OutputType;
//import org.openqa.selenium.TakesScreenshot;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.chrome.ChromeOptions;
//import org.openqa.selenium.firefox.FirefoxDriver;
//import org.openqa.selenium.ie.InternetExplorerDriver;
//import org.openqa.selenium.remote.DesiredCapabilities;
//import org.openqa.selenium.remote.RemoteWebDriver;
//import org.openqa.selenium.safari.SafariDriver;
//
//import java.net.MalformedURLException;
//import java.net.URL;
//import java.time.Duration;
//
//
//
//public class Driver {
//
//    private static WebDriver driver;
//
//    private Driver(){
//
//    }
//
//    public static WebDriver getDriver() {
//
//        if (driver == null) {
//
//            String browser = ConfigReader.getPropertiesValue("digitalbank.browser");
//
//            switch (browser.toLowerCase()) {
//                case "firefox":
//                    WebDriverManager.firefoxdriver().setup();
//                    driver = new FirefoxDriver();
//                    break;
//                    case "safari":
//                    driver = new SafariDriver();
//                    break;
//                case "ie":
//                    WebDriverManager.iedriver().setup();
//                    driver = new InternetExplorerDriver();
//                    break;
//                case "headless":
//                    WebDriverManager.chromedriver().setup();
//                    ChromeOptions options = new ChromeOptions();
//
//                    options.addArguments("--window-size=1920, 1080");
//                    options.addArguments("disable-extensions");
//                    options.setExperimentalOption("useAutomationExtension", false);
//                    options.addArguments("--proxy-server='direct://'");
//                    options.addArguments("--proxy-bypass-list=*");
//                    options.addArguments("--start-maximized");
//                    options.addArguments("--headless");
//
//                    driver = new ChromeDriver(options);
//                    break;
//
//
//                case "chrome":
//                default:
//                    WebDriverManager.chromedriver().setup();
//                    driver = new ChromeDriver();
//                    break;
//            }
//
//    }
//        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//        driver.manage().window().maximize();
//
//        return driver;
//    }
//
//    public static void takeScreenShot(Scenario scenario){
//        if (scenario.isFailed()){
//            //taking a screenshot
//            final byte[] screenshot = ((TakesScreenshot)driver).getScreenshotAs(OutputType.BYTES);
//                    //adding the screenshot to the report
//            scenario.attach(screenshot, "image/phg", "screenshot");
//
//        }
//    }
//
//
//    public static void closeDriver(){
//        if(driver != null){
//            driver.quit();
//            driver = null;
//        }
//    }
//
//    private WebDriver loadSauceLabs(String platform, String browserType, String browserVersion ) throws MalformedURLException {
//
//        String USERNAME =ConfigReader.getPropertiesValue("db.saucelabs.username");
//        String ACCESS_KEY="df18dac8-1405-491b-9d86-c4cb16f26add";
//
//        //setup url to the hub which is running on saucelabs VMs.
//        String url = "https://" + USERNAME + ":" + ACCESS_KEY;
//
//        DesiredCapabilities capabilities = new DesiredCapabilities();
//        capabilities.setCapability("platformName", platform);//enum - constant values,
//        capabilities.setCapability("browserName", browserType);
//        capabilities.setCapability("browserVersion", browserVersion);
//
//        WebDriver driver = new RemoteWebDriver(new URL(url), capabilities);
//        return driver;
//    }
//}
