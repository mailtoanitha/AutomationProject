package TestCases;

import static org.testng.Assert.assertTrue;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Random;
import java.util.Scanner;
import java.util.Set;
import java.util.function.Supplier;
import java.util.stream.Stream;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import POM.LoginPage;
import POM.SearchPage;
import base.BaseClass;

public class AddProduct extends BaseClass {
	
    SearchPage addProd;
    LoginPage login;
	
	@BeforeClass
	public void loginApp()
	{
		launchBrowser();
		launchUrl("https://www.automationexercise.com/login");
		implicitWait(5);
		addProd = new SearchPage();
		login = new LoginPage();
		sendKey(login.getUsername(), "mailtoanitha2023@gmail.com");
		sendKey(login.getPassword(), "Pranav#15");
		click(login.getLogin());
		click(addProd.getProductLink());
	}
	
	@Test(priority=1)
	public void verifySearchProduct()
	{
		
		sendKey(addProd.getSearchProduct(), "Tops");
		assertTrue(addProd.getSearchProduct().isDisplayed(), "Search Box is not displayed");
		click(addProd.getSubmitSearch());
		assertTrue(addProd.getSubmitSearch().isEnabled(), "Submit Search is not clickable");
	}
	
	//@Test(priority=2,dependsOnMethods = "verifySearchProduct")
	@Test
	public void verifyDynamicProdSearch() throws InterruptedException
	{
		click(addProd.getWomenSearch());
		click(addProd.getWomenSearch_Dress());
		List<WebElement> productsList_Women = addProd.getProductsList_Women();
		/*for(int i=0;i<productsList_Women.size();i++)
		{
			WebElement dress = productsList_Women.get(i);
			//dress.getDomAttribute("textContect");
			System.out.println(dress.getDomProperty("textContent").trim());
		}
		boolean contains = productsList_Women.contains("VioletDress");*/
		
		/*if(contains)
		{
			System.out.println("Searched product availabe, Not checking correctly");
			
		}
		else
		{
			System.out.println("Searched Product is not in the dress list, Checked properly");	
		}*/
		
		List<String> matchingProduct = productsList_Women.stream().map(dress->dress.getDomProperty("textContent").trim()).
				              filter(name->name.contains("Violet Dress")).toList();
		
		if(matchingProduct.isEmpty())
		{
			System.out.println("The product is not available");
		}
		else
		{
			Assert.fail("The product is available");
		}
		
		
		/*click(addProd.getAddProduct());
		Thread.sleep(2000);
		assertTrue(addProd.getViewCart().isDisplayed(),"View Cart is not visible, cart may not be added");
	    click(addProd.getViewCart());*/
	}
	
	@DataProvider(name = "keywordData")
	public Object[][] keywordData() {
	    return new Object[][] {
	        { "Top" },
	        { "XYZ999" }
	    };
	}

	
	@DataProvider(name = "categoryData")
	public Object[][] categoryData() {
	    return new Object[][] {
	        { "Women", (Supplier<WebElement>) () -> addProd.getWomenSearch_Dress()},
	        { "Men", (Supplier<WebElement>) () -> addProd.getMenSearch_Jeans() }
	    };
	}
	@Test(dataProvider="keywordData")
	public void searchProduct(String search)
	{
		
		sendKey(addProd.getSearchProduct(), search);
		click(addProd.getSubmitSearch());
	}
	
	@Test(dataProvider="categoryData")
	public void searchProduct(String search,Supplier<WebElement> categorySupplier)
	{
		

	    if (search.equalsIgnoreCase("Women")) {
	        click(addProd.getWomenSearch());
	    } else if (search.equalsIgnoreCase("Men")) {
	        click(addProd.getMenSearch());
	    }

	    // Call .get() to retrieve the live WebElement right when needed
	    WebElement subCategory = categorySupplier.get();
	    fluentWait(subCategory);
	    click(subCategory);
	}
	@Test
	public void multiProductAdd() throws InterruptedException
	{ 
		Map<String,Integer> m = new HashMap<String, Integer>();	    
	   
		for(int i=0;i<2;i++)
		{
			 List<WebElement> viewProductList = driver.findElements(By.xpath("//a//i[@class='fa fa-plus-square']"));	
		Random rand = new Random();
		int nextInt = rand.nextInt(viewProductList.size());
		WebElement viewProduct = viewProductList.get(nextInt);
		click(viewProduct);
		WebElement productQuantity = addProd.getProductQuantity();
		productQuantity.clear();
		
		if(i==0)
		{	
		sendKey(productQuantity, "3");		
		}
		else		
		{
			sendKey(productQuantity, "1");
		}
		
		click(addProd.getAddCartProduct());
		Thread.sleep(2000);
				
		String dressName = driver.findElement(By.xpath("//div[@class=\"product-information\"]/h2")).getDomProperty("textContent");
		System.out.println(dressName);
		
		@Nullable
		String price = driver.findElement(By.xpath("//div[@class=\"product-information\"]/span/span")).getDomProperty("textContent");
		String priceNumber = price.replace("Rs.", "").trim();
		int priceInInt = Integer.parseInt(priceNumber);
		System.out.println(priceInInt);
		
		@Nullable
		String quantity = driver.findElement(By.xpath("//div[@class=\"product-information\"]/span/input[1]")).getDomProperty("value");
		int quantityInInt = Integer.parseInt(quantity);
		System.out.println(quantityInInt);
		//click(addProd.getAddCartProduct());

		int expectedPrice = quantityInInt * priceInInt;
		System.out.println(expectedPrice);
		
		m.put(dressName, expectedPrice);
		
		if(i==0)
		{
		driver.findElement(By.xpath("//button[text()='Continue Shopping']")).click();
		WebElement home = driver.findElement(By.xpath("(//a[@href=\"/\"])[2]"));
		home.click();
		
		}
		else
		{
			click(addProd.getViewCart());
			List<WebElement> listOfDresses = driver.findElements(By.xpath("//table[@id='cart_info_table']/tbody/tr"));	
			System.out.println(listOfDresses.size());
			for (WebElement row : listOfDresses) {
				String dressListName = row.findElement(By.xpath(".//td[@class='cart_description']/h4/a")).getDomProperty("textContent").trim();
				
			    if(!m.containsKey(dressListName))
			    {System.out.println(dressListName);
			    
			       row.findElement(By.xpath(".//td[@class='cart_delete']/a")).click();
			    }
				
			}		
			driver.findElement(By.xpath("//a[text()='Proceed To Checkout']")).click();
			
			List<WebElement> dressesOrderPage = driver.findElements(By.xpath("//table[@class=\"table table-condensed\"]/tbody/tr[starts-with(@id, 'product-')]"));
			
			for (WebElement row : dressesOrderPage) {
				
				String dressName_OrderPage = row.findElement(By.xpath("./td[@class='cart_description']/h4/a")).getDomProperty("textContent").trim();
				String totalPrice = row.findElement(By.xpath("./td[@class='cart_total']/p")).getDomProperty("textContent").replace("Rs.", "").trim();
				int totalPriceInInt = Integer.parseInt(totalPrice);
				
				 Assert.assertTrue(m.containsKey(dressName_OrderPage),"Unexpected dress found on Order page: " + dressName_OrderPage);

				   
				 int priceInOrderPage = m.get(dressName_OrderPage);
				 Assert.assertEquals(totalPriceInInt, priceInOrderPage,"Total price mismatch for: " + dressName_OrderPage);
				
			}
		}
		
		/*Set<Entry<String, Integer>> entrySet = m.entrySet();
		
		for(Entry<String,Integer> a:entrySet)
		{
			System.out.println(a.getKey()); 
			System.out.println(a.getValue());
		}*/
		
		}
	// Need to ITestListener for retrying fail test cases	-1234
	}
	
	@AfterClass
	public void tearDown()
	{
		//quit();
	}

}
