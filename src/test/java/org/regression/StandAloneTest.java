package org.regression;

import TestComponents.BaseTest;
import TestComponents.retryFailedCase;
import io.github.bonigarcia.wdm.WebDriverManager;
//import jdk.internal.org.jline.reader.History;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;


public class StandAloneTest extends BaseTest {
  //  @Test(retryAnalyzer = retryFailedCase.class)

    @Test(enabled = false)
    public void addProducttoCart() {
        /*WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://rahulshettyacademy.com/client/");*/

        WebDriver driver = lauchBrowserWithTestURL();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        WebElement userEmail = driver.findElement(By.xpath("//input[@id='userEmail'][1]"));
        WebElement userPassword = driver.findElement(By.cssSelector("#userPassword"));
        userEmail.sendKeys("ajrawat24@gmail.com");
        userPassword.sendKeys("Test@12345");
        WebElement loginButton = driver.findElement(By.xpath("//input[@id='login']"));
        loginButton.click();
        //WebElement loginSuccessText=driver.findElement(By.cssSelector("#toast-container"));
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement loginSuccessText = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container")));
        System.out.println(loginSuccessText.getText());

        Assert.assertEquals(loginSuccessText.getText(), "Login Successfully");
        String productName = "ZARA COAT 3";
        List<WebElement> products = driver.findElements(By.cssSelector(".mb-3"));

        System.out.println("Product Name: " + products.get(0).getText());

        for (WebElement product : products) {
            // get the product name inside this product card
            String name = product.findElement(By.cssSelector(".card-body b")).getText();

            System.out.println("Product name is======================== " + name);

            // compare with desired product name
            if (name.equalsIgnoreCase(productName)) {
                // find and click the 'Add to Cart' button inside this product card
                product.findElement(By.cssSelector(".card-body button:last-of-type")).click();

                // stop looping once found
                break;
            }

            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("window.scrollBy(0, 1200)");
        }
        /*
         WebElement productItem=products.stream().filter(product ->
               product.findElement(By.cssSelector(".b")).getText().equals(productName)).findFirst().orElse(null);
               item.findElement(By.cssSelector(".card-body button:last-of-type")).click();
               */
    }
    @Test

    public void jsFeatures() throws InterruptedException {
        WebDriver driver = lauchBrowserWithTestURL();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0, 1200)");
        Thread.sleep(2000);

    //js.executeScript("window.scrollBy(0, -1200)");

        WebElement element = driver.findElement(By.xpath("//a[normalize-space()='Register']"));
        js.executeScript("arguments[0].scrollIntoView(true);", element);
        js.executeScript("arguments[0].click();", element);
        js.executeScript("history.go(1)");

        WebElement inputbox=driver.findElement(By.xpath("//input[@type='firstName']"));
        js.executeScript("arguments[0].value='ajrawat24@gmail.com'", inputbox);


    }



}
