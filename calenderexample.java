package calender;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class calenderexample {
	public static void main(String[] args) throws IOException, InterruptedException
	{
		System.out.println("hello selenium");
		System.setProperty("webdriver.chrome.driver","E:\\SeleniumTesting\\131\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://demo.automationtesting.in/Datepicker.html");
		
		driver.manage().window().maximize();
		
		//driver.switchTo().frame(0);
		
		driver.findElement(By.id("datepicker2")).click();
		
		WebElement w=driver.findElement(By.tagName("select"));
		Select s=new Select(w);
		s.selectByVisibleText("October");
		System.out.println("hello");
		
		
		List<WebElement> al=driver.findElements(By.tagName("a"));
		int count=al.size();
		System.out.println("total number of count is--" +count);
		/*List<WebElement> al=.findElement(By.cssSelector("td[data-handler='selectDay']"));
		int count=al.size();
		System.out.println("total count is " +count);
		*/
		
		for(int i=0;i<count;i++)
		{
			String dayvalue=driver.findElements(By.tagName("a")).get(i).getText();
			
			if(dayvalue.equalsIgnoreCase("6"))
			{
					driver.findElements(By.tagName(dayvalue)).get(i).click();
			}
		}
		
		
		//driver.findElement(By.className("datepick-cmd datepick-cmd-close ")).clear();
		driver.findElement(By.className("datepick-ctrl")).click();
		System.out.println("end");
	}
}
