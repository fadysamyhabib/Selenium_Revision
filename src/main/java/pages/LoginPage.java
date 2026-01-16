package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

WebDriver driver;

public LoginPage(WebDriver driver){
    this.driver=driver;
}

private By loginField = By.id("user-name");
private By passwordField = By.id("password");
private By loginButton = By.id("login-button");
private By usernameRequiredEror = By.xpath("//h3[normalize-space()='Epic sadface: Username is required']");
private By passwordRequiredEror = By.xpath("//h3[normalize-space()='Epic sadface: Password is required']");
private By invalidLoginEror = By.xpath("//h3[contains(text(),'Epic sadface: Username and password do not match a')]");


public void sendUsername(String username){
    driver.findElement(loginField).sendKeys(username);

}

public void sendPassword(String password){
    driver.findElement(passwordField).sendKeys(password);
}

public void clickLogin(){
    driver.findElement(loginButton).click();

}





}
