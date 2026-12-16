package POM;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import base.BaseClass;

public class SearchPage extends BaseClass {
	
	
	public SearchPage()
	{
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(xpath="//a[@href='/products']")
	private WebElement productLink;
	
	@FindBy(id="search_product")
	private WebElement searchProduct;
	
	@FindBy(id="submit_search")
	private WebElement submitSearch;
	
	@FindBy(className ="product-overlay")
	private WebElement moveToProduct;
	
	@FindBy(xpath="//a[@href=\"#Women\"]//i[@class=\"fa fa-plus\"]")
	private WebElement womenSearch;
	
	@FindBy(xpath="//a[@href='#Men']")
	private WebElement menSearch;
	
	@FindBy(xpath="//a[@href='/category_products/6']")
	private WebElement menSearch_Jeans;
	
	@FindBy(xpath="//a[@href=\"/category_products/1\"]")
	private WebElement womenSearch_Dress;
	
	@FindBy(xpath="(//a[@data-product-id='13'])[1]")
	private WebElement addProduct;
	
	@FindBy(xpath="//u[text()='View Cart']")
	private WebElement viewCart;
	
	@FindBy(xpath="//div[@class='product-overlay']/div/p")
	private List<WebElement> productsList_Women;
	
	@FindBy(xpath="//a[@href='/product_details/1']")
	private WebElement viewProduct;
	
	@FindBy(xpath="//button[@class='btn btn-default cart']")
	private WebElement addCartProduct;
	
	@FindBy(id="quantity")
	private WebElement productQuantity;

	public WebElement getViewCart() {
		return viewCart;
	}

	public WebElement getProductLink() {
		return productLink;
	}

	public WebElement getSearchProduct() {
		return searchProduct;
	}

	public WebElement getSubmitSearch() {
		return submitSearch;
	}

	public WebElement getMoveToProduct() {
		return moveToProduct;
	}

	public WebElement getAddProduct() {
		return addProduct;
	}

	public WebElement getWomenSearch() {
		return womenSearch;
	}

	public WebElement getWomenSearch_Dress() {
		return womenSearch_Dress;
	}

	public List<WebElement> getProductsList_Women() {
		return productsList_Women;
	}

	public WebElement getMenSearch() {
		return menSearch;
	}

	public WebElement getMenSearch_Jeans() {
		return menSearch_Jeans;
	}

	public WebElement getViewProduct() {
		return viewProduct;
	}

	public WebElement getAddCartProduct() {
		return addCartProduct;
	}

	public WebElement getProductQuantity() {
		return productQuantity;
	}
	
	

}
