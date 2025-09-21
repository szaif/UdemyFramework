package utils;

import org.openqa.selenium.WebDriver;
import pageObjects.PageObjectManager;

public class TextContextSetup {

    public WebDriver driver;
    public String landingpageProd;
    public PageObjectManager pageObjectManager;

    public TextContextSetup()
    {
        pageObjectManager = new PageObjectManager(driver);
    }


}
