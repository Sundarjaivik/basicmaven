
package com.qspiders.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Register{

    WebDriver driver;

    public Register(WebDriver driver) {
        this.driver = driver;
    }

    private By registerButton = By.xpath("//button[.='Register']");

    public void clickRegister() {
        driver.findElement(registerButton).click();
    }
}
