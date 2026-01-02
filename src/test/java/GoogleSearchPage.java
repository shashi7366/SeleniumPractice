import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class GoogleSearchPage {

    @Test
    public void searchYourName(){
        WebDriver driver=new ChromeDriver();
        driver.get("https://www.google.com/");
        WebElement textarea=driver.findElement(By.xpath("//textarea[@name='q']"));
        textarea.sendKeys("desired capabilities in selenium");
        textarea.sendKeys(Keys.ENTER);


    }
}
