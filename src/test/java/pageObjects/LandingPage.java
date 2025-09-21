package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


  public class LandingPage
   {
       public WebDriver driver;

    public LandingPage(WebDriver driver)
    {
        this.driver = driver;
    }

    private By search = By.xpath("//input[@type='search' and @class='search-keyword']");
    private By productName = By.xpath("//h4[@class='product-name' and text()='Tomato - 1 Kg']");
    private By topDeals =  By.xpath("//a[text()='Top Deals']");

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
public void selecttopDeals()
{
    driver.findElement(topDeals).click();
}
  }
