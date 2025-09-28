package RWCO.RWCO;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class FirstPage {
	
	
	WebDriver Bharti;
	
	
	public FirstPage(WebDriver Driti)
	{
	Bharti = Driti;
	
	PageFactory.initElements(Driti,this);
		
	}
	@FindBy(xpath="//a[@id='category-women-link']")WebElement WOMEN;
	@FindBy(linkText="Tops")WebElement selectWomenProduct;
	//
	@FindBy(xpath="(//a[@title = 'Satin Long-Sleeve Buttoned-Down Blouse'])[1]")WebElement FirstTOp;
	public void mouseOverwomensection() throws InterruptedException
	{
		
		Actions act=new Actions(Bharti);
		act.moveToElement(WOMEN).perform();
		Thread.sleep(6000);
		selectWomenProduct.click();
		Thread.sleep(6000);
		FirstTOp.click();
	}
	
	
	
}
