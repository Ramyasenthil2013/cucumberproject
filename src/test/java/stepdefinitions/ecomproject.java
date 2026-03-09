package stepdefinitions;

import java.time.Duration;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class ecomproject {
	
	static WebDriver driver;
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(4));
	
	
	@Given("User launches the Browser")
	public void launchbrowser()
	{
		driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
	}
	
	@When("User navigate to the page")
	public void browsernavigation()
	{
		driver.manage().window().maximize();
		driver.get("https://www.thescmsilk.in/");
	}
	
	
	@Given ("User selects Boys Clothing")
	public void boyscloth()
	{
		
		WebElement boys=driver.findElement(By.xpath("//div[@id=\"cat-id-66\"]/a/div/div/div/following-sibling::div/p"));
		wait.until(ExpectedConditions.elementToBeClickable(boys)).click();
			
	}
	
	@When("Selection of T-shirts")
	public void tshirts()
	{
		WebElement tshirt=driver.findElement(By.xpath("//a[contains(@title,'T-Shirts')]"));
		tshirt.click();
	}
	
	@Then("selection of an Item")
	public void item()
	{
		WebElement tshirt=driver.findElement(By.linkText("Gracecharm Boys Hosiery Hooded T-Shirt Pullover – Smart..."));
		tshirt.click();
	}
	
	@Given("User selects the Size")
	public void sizeselection()
	{
		WebElement size=driver.findElement(By.id("attribute138"));
		size.click();
		Select s1=new Select(size);
		s1.selectByVisibleText("10 Years");
	}
	
	@Then("User selects the Quantity")
	public void quantity()
	{
		WebElement qty=driver.findElement(By.id("qty"));
		qty.clear();
		qty.sendKeys("1");
	}
	
	@Given("User adds the product to cart")
	public void addcart()
	{
		WebElement cart=driver.findElement(By.id("product-addtocart-button"));
		cart.click();
	}
	
	@Given("user hovers HomeFurnishing Menu")
	 public void home()
		{
			WebElement furnish=driver.findElement(By.xpath("//span[text()=\"Home Furnishing\"]"));
			Actions act=new Actions(driver);
			act.moveToElement(furnish).perform();
		}
	
	@Then("User selects towels")
	public void towel()
	{
		WebElement item=driver.findElement(By.xpath("//a[contains(@href,'https://www.thescmsilk.in/homefurnishing/towels.html')]"));
		item.click();
	}
	
	@Then("User selects an item")
	public void selectitem()
	{
		WebElement towel=driver.findElement(By.linkText("Boutique Living Luxe Loom 100% Combed Cotton Terry Bath..."));
		towel.click();
		
	}
	
	@Given("User adds towel to cart")
	public void cart()
	{
		WebElement add=driver.findElement(By.id("product-addtocart-button"));
		add.click();
	}
	
	@Given("User views the product in cart")
	public void viewcart()
    {
		WebElement cart1=driver.findElement(By.xpath("//div[@class=\"minicart-wrapper\"]/a"));
		wait.until(ExpectedConditions.elementToBeClickable(cart1)).click();
	  
    }   
	
	@Given("User checkout the product")
	public void checkout()
    {
	    
	    WebElement check=driver.findElement(By.id("top-cart-btn-checkout"));
		wait.until(ExpectedConditions.elementToBeClickable(check)).click();
	    
	}   
	
@Given("User clicks Login Button")
    public void login()
    {
	  WebElement loginbutton=driver.findElement(By.xpath("//form[@data-role=\"login\"]/div[2]/div/button"));
      loginbutton.click();
    }

@When("fills the form")
    public void form(DataTable datatable)
    {
	List<Map<String,String>> list=datatable.asMaps();
	for(Map<String,String> u:list)
	{
		driver.findElement(By.id("login-email")).sendKeys(u.get("Email"));
		driver.findElement(By.id("login-password")).sendKeys(u.get("Password"));
	}
    }

@Before
   public void beforevalidation()
   {
	System.out.println("Before Validation");
   }

@After
public void aftervalidation()
{
	System.out.println("After Validation");
	
}

@Given("Background display")
public void background()
{
	System.out.println("The Chennai Silks Welcome You");
}

@Given("User closes the Webpage")
public void teardown()
{
	System.out.println("Webpage Successfully Validated");
	driver.quit();
}

}