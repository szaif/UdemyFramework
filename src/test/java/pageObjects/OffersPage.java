package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class OffersPage {
    public WebDriver driver;

    public OffersPage(WebDriver driver)
    {
        this.driver = driver;
    }

    private By search = By.xpath("//input[@type='search' and @class='search-keyword']");
    private By productName = By.xpath("//h4[@class='product-name' and text()='Tomato - 1 Kg']");


    public void searchItem(String Name)
    {
        driver.findElement(search).sendKeys(Name);
    }
    public void getSearch()
    {
        driver.findElement(search).getText();
    }
    public String getProductName()
    {
        return driver.findElement(productName).getText();
    }

}
