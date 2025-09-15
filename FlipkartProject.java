package JungleProject;

import org.openqa.selenium.By;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class FlipkartProject {

    public static void main(String[] args) {
    	
    	
    	WebDriver driver = new ChromeDriver();
    	driver.manage().window().maximize();
    	
    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(90));
    	
    	try {
    		driver.get("https://www.flipkart.com/");
    		
    		
    		try {
    			
    			WebElement closePopup = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(text(),'X']")));
    			closePopup.click();
            } catch (Exception e) {
                System.out.println("No popup appeared.");
            }
    		
    		WebElement loginBtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(text(),'Login')]")));
            loginBtn.click();
            
            WebElement emailInput = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@class='_2IX_2- VJZDxU']")));
            emailInput.sendKeys("v.kant2580@gmail.com");
            
            WebElement passwordInput = driver.findElement(By.xpath("//input[@type='password']"));
            passwordInput.sendKeys("your_password");
            
            WebElement submitLogin = driver.findElement(By.xpath("//button[@type='submit']"));
            submitLogin.click();
            
            
            WebElement searchBox = wait.until(ExpectedConditions.presenceOfElementLocated(By.name("q")));
            searchBox.sendKeys("shoes");
            searchBox.submit();
            
            WebElement firstProduct = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[contains(@class,'_1AtVbE')]//a")));
            firstProduct.click();
            
            for (String handle : driver.getWindowHandles()) {
                driver.switchTo().window(handle);
            }
            
            WebElement addToCart = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(text(),'Add to Cart')]")));
            addToCart.click();
            
            WebElement cartIcon = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@href='/viewcart?otracker=Cart_Icon_Click']")));
            cartIcon.click();
            WebElement placeOrder = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(text(),'Place Order')]")));
            placeOrder.click();
            
            wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[contains(text(),'Select a payment method')]")));
            System.out.println("Reached payment page successfully!");
    	 } catch (Exception e) {
             System.out.println("❌ Test encountered an issue: " + e.getMessage());
         } finally {
             try {
                 Thread.sleep(5000); // Wait for a few seconds before closing
             } catch (InterruptedException e) {
                 e.printStackTrace();
             }
             driver.quit();
         }
    	}
        
    }
