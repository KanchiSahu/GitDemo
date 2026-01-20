package SeleniumDay1;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertAssignment {

    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://demoqa.com/alerts");
        driver.findElement(By.cssSelector("body")).sendKeys(Keys.PAGE_DOWN);
        driver.findElement(By.id("alertButton")).click();
        Alert alt = driver.switchTo().alert();
        System.out.println(alt.getText());
       alt.accept();
       Thread.sleep(5000);

        driver.findElement(By.id("timerAlertButton")).click();
        Thread.sleep(6000);
        Alert alt1 = driver.switchTo().alert();
        System.out.println(alt1.getText());



        driver.findElement(By.id("confirmButton")).click();
        Alert alt2 = driver.switchTo().alert();
        alt2.accept();
        Thread.sleep(3000);

        driver.findElement(By.id("confirmButton")).click();
        Alert alt3 = driver.switchTo().alert();
        alt3.sendKeys("Pop up functionalty tested");

    }
}
