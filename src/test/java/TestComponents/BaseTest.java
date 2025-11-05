package TestComponents;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.File;
import java.io.IOException;

public class BaseTest {

    public WebDriver driver;
    public WebDriver lauchBrowserWithTestURL(){

        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://rahulshettyacademy.com/client/");
        return driver;

    }


    public String getScreenshot(String testCaseName, WebDriver driver) throws IOException {
        TakesScreenshot ts = (TakesScreenshot) driver;
        File source = ts.getScreenshotAs(OutputType.FILE);

        // Create report folder path
        String folderPath = System.getProperty("user.dir") + "//reports//";
        File directory = new File(folderPath);
        if (!directory.exists()) {
            directory.mkdirs();  // ✅ create folder if missing
            System.out.println("Created reports folder at: " + directory.getAbsolutePath());
        }

        // Create file path
        File file = new File(folderPath + testCaseName + ".png");
        FileUtils.copyFile(source, file);

        return file.getAbsolutePath();
    }


}
