import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import java.time.Duration;

public class FileUploadDownload {

    @Test
    public void uploadFile(){
        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://practice.expandtesting.com/upload");
        WebElement uploadFileBtn=driver.findElement(By.xpath("//input[@type='file']"));
        uploadFileBtn.sendKeys(System.getProperty("user.dir")+"\\fileToBeUploaded.jpg");
//        WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
//        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("button#fileSubmit")));

        WebElement uploadBtn=driver.findElement(By.cssSelector("button#fileSubmit"));
        Actions a=new Actions(driver);
        a.moveToElement(uploadBtn).click().build().perform();


    }
}
