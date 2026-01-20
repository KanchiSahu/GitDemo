package SeleniumDay1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class CheckboxAssignment {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://echoecho.com/htmlforms09.htm");
        List <WebElement> cb= driver.findElements(By.xpath("//input[starts-with(@name,'option')]"));
        int i =1;
        for (WebElement w:cb){
            System.out.println("Default status of the checkbox "+i+" "+w.getDomAttribute("value")+" is "+w.isSelected());
            w.click();
            System.out.println("After Click status of the checkbox "+i+" "+w.getDomAttribute("value")+" is "+w.isSelected());
            i++;

        }


    }

}
