import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class BaseTest {

    WebDriver driver;
    @BeforeClass
    @Parameters({"browser","url"})
    public void initBrowser(String browser, String url){
        System.out.println("Starting Test on Browser: ="+ browser);
        System.out.println("Launching URL : ="+url);


        //initializing the driver
        if(browser.equalsIgnoreCase("chrome")){
            WebDriverManager.chromedriver().setup();
            driver= new ChromeDriver();
        } else if (browser.equalsIgnoreCase("firefox")) {
            WebDriverManager.firefoxdriver().setup();
            driver= new FirefoxDriver();
        }else if (browser.equalsIgnoreCase("edge")){
            WebDriverManager.edgedriver().setup();
            driver= new EdgeDriver();
        }else{
            throw new IllegalArgumentException("Invalid browser selection: =" + browser);
        }

        driver.manage().window().maximize();
        driver.get(url);
    }

    @AfterClass
    public void dispose(){
        if(driver != null){
            driver.quit();
            System.out.println("Closing the session!");
        }
    }

}
