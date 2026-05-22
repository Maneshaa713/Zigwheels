package PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class HomePage extends BasePage{

    JavascriptExecutor js=(JavascriptExecutor) driver;
    By newbike=By.xpath("//*[text()='NEW BIKES']");
    By upcoming=By.xpath("//*[text()='Upcoming Bikes']");
    By moreclick=By.xpath("//span[text()='MORE']");
    By usedcars=By.xpath("//a[text()='Used Cars']");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void GoToUpcomingBikes(){
        WebElement newbikesMenu = driver.findElement(newbike);
        js.executeScript("arguments[0].click()", newbikesMenu);

        WebElement upcomingbikes = driver.findElement(upcoming);
        js.executeScript("arguments[0].click()", upcomingbikes);

    }
    public void GoToUsedCars(){
        WebElement used=driver.findElement(moreclick);
        used.click();

        wait.until(ExpectedConditions.elementToBeClickable(usedcars)).click();
    }


}
