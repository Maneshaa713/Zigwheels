package PageObjects;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.time.Duration;

public class BasePage {
    protected WebDriver driver;
    protected WebDriverWait wait;
    protected TakesScreenshot ts;

    public BasePage(WebDriver driver){
        this.driver=driver;
        wait= new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void takescreenshot(WebDriver driver){
        ts=(TakesScreenshot) driver;
        File srcFile=ts.getScreenshotAs(OutputType.FILE);
        File targetFile=new File("C:\\Users\\2487765\\Downloads\\ZigWheels\\ZigWheels\\src\\test\\java\\Screenshot\\error.png");
        srcFile.renameTo(targetFile);
    }
}
