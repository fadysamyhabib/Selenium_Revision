package tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.LoginPage;

import java.util.HashMap;
import java.util.Map;


public class LoginTest {
    WebDriver driver;
    @BeforeMethod
    public void setup(){
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();

        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        prefs.put("profile.password_manager_leak_detection", false);
        options.setExperimentalOption("prefs", prefs);

        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");


    }


    //Positive test cases
    //---------------------
    @Test
    public void validLogin(){
        LoginPage loginPage = new LoginPage(driver);
        loginPage.sendUsername("standard_user");
        loginPage.sendPassword("secret_sauce");
        loginPage.clickLogin();
        Assert.assertTrue(driver.findElement(By.xpath("//span[@class='title']")).isDisplayed());

    }

    //Negative test cases
    //---------------------
    @Test
    public void invalidLogin(){
        LoginPage loginPage = new LoginPage(driver);
        loginPage.sendUsername("wrong_user");
        loginPage.sendPassword("wrong_sauce");
        loginPage.clickLogin();
        Assert.assertTrue(driver.findElement(By.xpath("//h3[contains(text(),'Epic sadface: Username and password do not match a')]")).isDisplayed());

    }

    @Test
    public void emptyUserLogin(){
        LoginPage loginPage = new LoginPage(driver);
        loginPage.sendPassword("secret_sauce");
        loginPage.clickLogin();
        Assert.assertTrue(driver.findElement(By.xpath("//h3[normalize-space()='Epic sadface: Username is required']")).isDisplayed());

    }
    @Test
    public void emptyPassLogin(){
        LoginPage loginPage = new LoginPage(driver);
        loginPage.sendUsername("standard_user");
        loginPage.clickLogin();
        Assert.assertTrue(driver.findElement(By.xpath("//h3[normalize-space()='Epic sadface: Password is required']")).isDisplayed());

    }




    /*public void tearDown(){
        driver.quit();
    }*/
}
