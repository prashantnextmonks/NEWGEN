package helper;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.openqa.selenium.ie.InternetExplorerOptions;

import java.io.File;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.logging.Logger;

public class WebDriverWrapper {


    private static final String BROWSER = System.getProperty("browser", "chrome");
    private static final String HEADLESS = System.getProperty("headless", "true");
    private static final String USE_PREINSTALLED = System.getProperty("use.Preinstalled.chrome", "false");
    private static final String CHROME_DRIVER_PATH = System.getProperty("webdriver.chrome.driver", "opt/devtooling/symlinks/chromedrivers");
    private static final String CHROME_BIN_PATH = System.getProperty("chrome.binary.path", "opt/devtooling/chrome-driver/chrome");

    /**
     * @return : true/false
     * @Method_Name : LoadWebDriver
     * @sample_usage : WebDriverWrapper.LoadWebDriver();
     */

    public static boolean LoadWebDriver() {
        try {
            System.out.println("Inside the load webdriver");
            if (!isRunningInCI()) {
                if (Framework.framework.GetProperty("BROWSERTYPE").toUpperCase().equals("CHROME")) {
                    java.lang.String strChromeDriverPath = System.getProperty("user.dir")
                            + File.separator + "resources" + File.separator + "chromedriver.exe";
                    System.setProperty("webdriver.chrome.driver", strChromeDriverPath);
                    Framework.framework.webDriver = (WebDriver) new ChromeDriver();

                } else if (Framework.framework.GetProperty("BROWSERTYPE").toUpperCase().equals("HEADLESS")) {

                    java.lang.String strChromeDriverPath = System.getProperty("user.dir")
                            + File.separator + "resources" + File.separator + "chromedriver.exe";
                    System.setProperty("webdriver.chrome.driver", strChromeDriverPath);
                    ChromeOptions options = new ChromeOptions();
                    options.addArguments("--headless");
                    options.addArguments("--Window-size=1920,1080");
                    options.addArguments("--disable-gpu");
                    options.addArguments("--disable-extensions");
                    options.addArguments("--proxy-server='direct://'");
                    options.addArguments("--proxy-bypass-list=*");
                    options.addArguments("--start-maximized");
                    options.setExperimentalOption("useAutomationExtension", false);
                    Framework.framework.webDriver = (WebDriver) new ChromeDriver(options);

                } else if (Framework.framework.GetProperty("BROWSERTYPE").toUpperCase().equals("IE")) {

                    java.lang.String strIEDriverPath = System.getProperty("user.dir") + "\\resources\\IEDriverServer.exe";
                    System.setProperty("webdriver.ie.driver", strIEDriverPath);
                    InternetExplorerOptions options = new InternetExplorerOptions();

                    options.setCapability(InternetExplorerDriver.INTRODUCE_FLAKINESS_BY_IGNORING_SECURITY_DOMAINS, true);
                    options.setCapability(InternetExplorerDriver.REQUIRE_WINDOW_FOCUS, true);
                    options.setCapability(InternetExplorerDriver.ENABLE_PERSISTENT_HOVERING, true);
                    options.setCapability(InternetExplorerDriver.IGNORE_ZOOM_SETTING, true);
                    options.setCapability(InternetExplorerDriver.ENABLE_ELEMENT_CACHE_CLEANUP, true);
                    options.setCapability("ignoreProtectedModeSettings", true);
                    options.setCapability("disable-popup-blocking", true);
                    Framework.framework.webDriver = new InternetExplorerDriver(options);

                } else if (Framework.framework.GetProperty("BROWSERTYPE").toUpperCase().equals("EDGE")) {

                    EdgeOptions options = new EdgeOptions();
                    java.lang.String strChromeDriverPath = System.getProperty("user.dir") + "\\resources\\msedgedriver.exe";
                    System.setProperty("webdriver.edge.driver", strChromeDriverPath);
                    options.setCapability("ie.edgechromium", true);
                    options.setCapability("edge-devtools-wdp-remote-debugging", "false");
                    options.addArguments("--headless");
                    Framework.framework.webDriver = (WebDriver) new EdgeDriver();

                } else {

                    FirefoxOptions options = new FirefoxOptions();
                    options.setCapability("marionette", true);
                    options.setCapability("handleAlerts", true);
                    options.setCapability("acceptSslCerts", true);
                    options.setCapability("acceptInsecureCerts", true);
                    options.setCapability("moz:firefoxOptions", options);
                    String strGeckoDriverPath = System.getProperty("user.dir") + "\\resources\\geckodriver.exe";
                    System.setProperty("webdriver.gecko.driver", strGeckoDriverPath);
                    Framework.framework.webDriver = new FirefoxDriver(options);
                    Thread.sleep(10000);

                }

            } else {

                Framework.framework.webDriver = createChromeDriver();
            }

            //Set default Timeout for Web Driver
            SetPageLoadTimeOut(Long.parseLong(Framework.framework.GetProperty("PAGE_LOAD_TIMEOUT")));
            SetImplicitTimeOut(Long.parseLong(Framework.framework.GetProperty("IMPLICIT_TIMEOUT")));
            SetScriptTimeOut(Long.parseLong(Framework.framework.GetProperty("SCRIPT_TIMEOUT")));
            return true;
        } catch (Exception e) {

            Logger.logStatus("WebDriver Initialized", "NEWGEN: Web Driver Intialization not happened",
                    "Webdriver should be Initialized", "WebDriver Not Intialized", "Failed", Logger.getCurrentDateStamp());

            System.out.println(e.getMessage());
            return false;
        }
    }


    public static void SetPageLoadTimeOut(long intValue){

        Framework.framework.webDriver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(intValue));
    }
    public static void SetImplicitTimeOut(long intValue){
        Framework.framework.webDriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(intValue));
    }
    public static void SetScriptTimeOut(long intValue){
        Framework.framework.webDriver.manage().timeouts().scriptTimeout(Duration.ofSeconds(intValue));
    }


    public static String CaptureScreenshot() {

        DateFormat format = new SimpleDateFormat("dd_MMM_YY");
        Date dateobj = new Date();
        String folderName = Framework.framework.strCurrentScenarioName + "_" + format.format(dateobj);
        File file = new File(System.getProperty("user.dir") + "\\Logs\\" + folderName);
        if (!file.exists()){
            file.mkdir();
        }


        format = new SimpleDateFormat("hh_mm_ss");
        dateobj = new Date();
        String strFileName = format.format(dateobj) + ".png";

        String strCompleteFileName = System.getProperty("user.dir") + "\\Logs\\" + folderName + "\\" + strFileName;
        File srcFile = ((TakesScreenshot) Framework.framework.webDriver).getScreenshotAs(OutputType.FILE);
        try{
            FileUtils.copyFile(srcFile, new File(strCompleteFileName));
        } catch (IOException e) {

            System.out.println(e.getMessage());
            strCompleteFileName = "";

        }


    }






            private static boolean isRunningInCI() {

                    System.out.println("Running in CI mode: -" + System.getenv("CI"));

                    return System.getenv("CI") != null;