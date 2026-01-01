package calender;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class calender {
	public static void main(String[] args) throws IOException, InterruptedException
	{
		System.out.println("hello selenium");
		System.setProperty("webdriver.chrome.driver","E:\\SeleniumTesting\\131\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://jqueryui.com/datepicker/");
		
		driver.manage().window().maximize();
		
		driver.switchTo().frame(0);
		
		driver.findElement(By.id("datepicker")).click();
		//date textbox click calender open
		
		while(!driver.findElement(By.cssSelector("[class='ui-datepicker ui-widget ui-widget-content ui-helper-clearfix ui-corner-all'] [class='ui-datepicker-month']")).getText().contains("February"))
		{
			Thread.sleep(2000);
			System.out.println("in loop");
			driver.findElement(By.cssSelector("[class='ui-datepicker ui-widget ui-widget-content ui-helper-clearfix ui-corner-all'] [class='ui-icon ui-icon-circle-triangle-e']")).click();
			
		}
		//print february month calender
		
		List al=driver.findElements(By.cssSelector("td[data-handler='selectDay']"));
		int count=al.size();
		System.out.println("total count is " +count);
		
		//count how many day in one month.
		
		for(int i=0;i<count;i++)
		{
			String dayvalue=driver.findElements(By.cssSelector("td[data-handler='selectDay']")).get(i).getText();
			
			if(dayvalue.equalsIgnoreCase("6"))
			{
					driver.findElements(By.cssSelector("td[data-handler='selectDay']")).get(i).click();
			}
		}
		
		//particular date selected
		}
	}


