
package com.qspiders.tests;

import org.testng.annotations.Test;

import com.demo.base.BaseClass;
import com.qspiders.pages.Register;

public class HomePageTest extends BaseClass {

    @Test
    public void verifyRegister() {

        Register reg = new Register(driver);

        reg.clickRegister();

    }
}
