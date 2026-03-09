package automationdemo.cucumberproject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Sample {

	public static void main(String[] args) throws InterruptedException {
		
		   WebDriver driver=new ChromeDriver();
		   driver.manage().window().maximize();
		   driver.get("https://artoftesting.com/samplesiteforselenium");
		   
		   WebElement dropdown=driver.findElement(By.id("testingDropdown"));
		   Select sl=new Select(dropdown);
		   
		 //  sl.selectByIndex(2);
		 //    sl.selectByValue("Performance");
		     sl.selectByVisibleText("Database Testing");
		     Thread.sleep(2000);
		     try {
		    	 sl.deselectByIndex(0);
			     sl.deselectAll();
		     }
		     catch(UnsupportedOperationException e)
		     {
		    	 	System.out.println("This is a some other kind of issue...");
		     }
//		     s1.deselectByid();
		     Thread.sleep(3000);
		     driver.findElement(By.id("//*[@id=\"AlertBox\"]/button"));
	}
}
//
//
//public class TestDropdown {
//
//	
//	   
//	}
//
//}
