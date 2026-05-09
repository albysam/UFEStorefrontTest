package task.testNG;

import org.testng.annotations.*;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;


import com.aventstack.extentreports.*;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import io.github.bonigarcia.wdm.WebDriverManager;
import java.lang.Thread;
public class UFEStorefrontTest {

WebDriver driver;
JavascriptExecutor js;
ExtentReports extent;
ExtentTest test;

@BeforeTest
public void beforeTest() throws InterruptedException {
	ExtentSparkReporter spark = new ExtentSparkReporter("C:\\Users\\Public\\UFEReport.html");
	extent = new ExtentReports();
	extent.attachReporter(spark);

	ChromeOptions options = new ChromeOptions();

	options.addArguments("--start-maximized");

	options.addArguments("--disable-blink-features=AutomationControlled");

	options.setExperimentalOption(
	"excludeSwitches",
	new String[]{"enable-automation"}
	);

	options.setExperimentalOption(
	"useAutomationExtension",
	false
	);

	WebDriverManager.chromedriver().setup();

	driver = new ChromeDriver(options);

	js = (JavascriptExecutor) driver;

	js.executeScript(
	"Object.defineProperty(navigator, 'webdriver', {get: () => undefined})"
	);

	driver.navigate().to(
	"https://qa-test-alby.myshopify.com"
	);

	Thread.sleep(3000);
}

// ---------------- LOGIN (DATAPROVIDER) ---------------- //

@Test(priority=1, enabled = true)
public void loginTest() {

test = extent.createTest("Login Test");

try {

    WebElement password =
    driver.findElement(By.id("password"));

    test.info("Password field located");

    password.click();

    test.info("Clicked password field");

    password.sendKeys("123");

    test.pass("Password entered successfully");

    WebElement enterBtn = driver.findElement(By.xpath("//button[text()='Enter']"));

    test.info("Enter button located");

    JavascriptExecutor js = (JavascriptExecutor) driver;
    

    js.executeScript("arguments[0].click();",enterBtn);
    
    test.pass("Login button clicked successfully");

    Thread.sleep(500);

    test.pass("Login Test Passed");

} catch(Exception e) {

    test.fail("Login Test Failed : "+ e.getMessage());
    
    System.out.println(e.getMessage());
}
}

// ---------------- Home ---------------- //

@Test(priority=2, enabled = true)
public void Home() {

test = extent.createTest("Home Test");

try {

    WebElement shopProducts = driver.findElement(By.xpath("//a[normalize-space()='Shop products']"));
    
    test.info("Shop Products button located");

    shopProducts.click();

    test.pass("Clicked Shop Products button");

    Thread.sleep(1000);

    driver.navigate().back();

    test.info("Navigated back to Home page");

    Thread.sleep(2000);

    test.pass("Home Test Passed");

} catch(Exception e) {

    test.fail("Home Test Failed : "+ e.getMessage());
    
    System.out.println(e.getMessage());
}
}

//---------------- Products ---------------- //

@Test(priority=3, enabled = true)
public void Products() {

test = extent.createTest("Products Test");

try {

    WebElement Catalog =
    driver.findElement(By.xpath("//span[normalize-space()='Catalog']"));
    
    test.info("Catalog menu located");

    Catalog.click();

    test.pass("Clicked Catalog menu");

    Thread.sleep(500);

    js.executeScript("window.scrollBy(0,500)");

    test.info("Scrolled down product page");

    Thread.sleep(500);

    WebElement Product = driver.findElement(By.cssSelector("#CardLink-template--22399114903800__product-grid-9493422407928"));
    
    test.info("Product located");

    Product.click();

    test.pass("Product opened successfully");

    Thread.sleep(500);

    js.executeScript("window.scrollBy(0,500)");

    test.info("Scrolled inside product details page");

    Thread.sleep(2000);

    test.pass("Products Test Passed");

} catch(Exception e) {

    test.fail("Products Test Failed : " + e.getMessage());
    
    System.out.println(e.getMessage());
}
}

//---------------- Add to cart ---------------- //

@Test(priority=4, enabled = true)
public void AddToCart() {

test = extent.createTest("Add To Cart Test");

try {

    // ADD TO CART

    WebElement cart = driver.findElement(By.cssSelector("[name='add']"));
    
    test.info("Add To Cart button located");

    cart.click();

    test.pass("Clicked Add To Cart button");

    Thread.sleep(3000);

    // CHECKOUT BUTTON

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
   
    WebElement checkoutBtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(text(),'Check out')]")));
    
    test.info("Checkout button located");

    JavascriptExecutor js = (JavascriptExecutor) driver;
    

    js.executeScript("arguments[0].click();", checkoutBtn);
    
    test.pass("Clicked Checkout button");

    Thread.sleep(2000);

    driver.navigate().back();

    test.info("Navigated back");

    Thread.sleep(500);

    // CLOSE DRAWER BUTTON

    WebElement closeBtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(@class,'drawer__close')]")));
    
    test.info("Drawer close button located");

    closeBtn.click();

    test.pass("Closed cart drawer successfully");

    Thread.sleep(2000);

    test.pass("Add To Cart Test Passed");

} catch(Exception e) {

    test.fail("Add To Cart Test Failed : " + e.getMessage());
    
    System.out.println(e.getMessage());
}
}

//---------------- Buy it Now ---------------- //

@Test(priority=5, enabled = true)
public void BuyItNow() {

test = extent.createTest("Buy It Now Test");

try {

    WebElement buy =
    driver.findElement(By.cssSelector("button[class='shopify-payment-button__button shopify-payment-button__button--unbranded']"));
    
    test.info("Buy It Now button located");

    buy.click();

    test.pass("Clicked Buy It Now button");

    Thread.sleep(2000);

    driver.navigate().back();

    test.info("Navigated back to previous page");

    Thread.sleep(2000);

    test.pass("Buy It Now Test Passed");

} catch(Exception e) {

    test.fail("Buy It Now Test Failed : " + e.getMessage());
    
    System.out.println(e.getMessage());
}
}

//---------------- Checkout ---------------- //

@Test(priority=6, enabled = true)
public void Checkout() {

test = extent.createTest("Checkout Test");

try {

    WebElement Checkout =
    driver.findElement(
    By.xpath("//span[normalize-space()='Checkout']")
    );

    test.info("Checkout button located");

    Checkout.click();

    test.pass("Clicked Checkout button");

    Thread.sleep(5000);

    // EMAIL

    WebElement email =
    driver.findElement(By.xpath("//input[@id='email']"));

    email.click();
    email.sendKeys("albypsam001@gmail.com");

    test.pass("Email entered successfully");

    Thread.sleep(200);

    // FIRST NAME

    WebElement firstName =
    driver.findElement(By.name("firstName"));

    firstName.click();
    firstName.sendKeys("Alby");

    test.pass("First name entered");

    Thread.sleep(200);

    // LAST NAME

    WebElement lastName =
    driver.findElement(By.name("lastName"));

    lastName.click();
    lastName.sendKeys("Sam");

    test.pass("Last name entered");

    Thread.sleep(200);

    // ADDRESS

    WebElement address =
    driver.findElement(By.name("address1"));

    address.click();

    address.sendKeys("3440 Sarah Drive");

    test.pass("Address entered");

    Thread.sleep(3000);

    Actions act = new Actions(driver);

    act.moveToElement(address)
       .sendKeys(Keys.ARROW_DOWN)
       .pause(Duration.ofSeconds(1))
       .sendKeys(Keys.ENTER)
       .build()
       .perform();

    test.info("Address suggestion selected");

    Thread.sleep(3000);

    // CITY

    WebElement city =
    driver.findElement(By.name("city"));

    city.click();

    city.sendKeys(Keys.CONTROL + "a");

    city.sendKeys(Keys.DELETE);

    Thread.sleep(500);

    city.sendKeys("Zion");

    test.pass("City entered");

    Thread.sleep(1000);

    // STATE

    WebElement state =
    driver.findElement(By.name("zone"));

    Select select = new Select(state);

    Thread.sleep(1000);

    select.selectByVisibleText("Alabama");

    test.pass("State selected");

    Thread.sleep(1000);

    // POSTAL CODE

    WebElement code =
    driver.findElement(By.name("postalCode"));

    code.click();

    code.sendKeys(Keys.CONTROL + "a");

    code.sendKeys(Keys.DELETE);

    Thread.sleep(1000);

    code.sendKeys("35206");

    test.pass("Postal code entered");

    Thread.sleep(1000);

    // PAYMENT IFRAME

    List<WebElement> frames =
    driver.findElements(By.tagName("iframe"));

    System.out.println("Total Frames: " + frames.size());

    test.info("Payment iframes located");

    js.executeScript("window.scrollBy(0,800)");

    Thread.sleep(1000);

    // CARD NUMBER

    driver.switchTo().frame(frames.get(0));

    WebElement cardNumber =
    driver.findElement(By.name("number"));

    cardNumber.sendKeys("1");

    test.pass("Card number entered");

    driver.switchTo().defaultContent();

    Thread.sleep(1000);

    // EXPIRY

    driver.switchTo().frame(frames.get(1));

    WebElement expiry =
    driver.findElement(By.name("expiry"));

    expiry.sendKeys("08");

    expiry.sendKeys("28");

    test.pass("Expiry date entered");

    driver.switchTo().defaultContent();

    Thread.sleep(1000);

    // CVV

    driver.switchTo().frame(frames.get(2));

    WebElement cvv =
    driver.findElement(By.name("verification_value"));

    cvv.sendKeys("123");

    test.pass("CVV entered");

    driver.switchTo().defaultContent();

    Thread.sleep(500);

    // CARD HOLDER NAME

    driver.switchTo().defaultContent();

    List<WebElement> allFrames =
    driver.findElements(By.tagName("iframe"));

    boolean found = false;

    for(int i = 0; i < allFrames.size(); i++) {

        driver.switchTo().defaultContent();

        driver.switchTo().frame(i);

        List<WebElement> nameField =
        driver.findElements(By.name("name"));

        if(nameField.size() > 0) {

            try {

                WebElement name =
                nameField.get(0);

                WebDriverWait wait =
                new WebDriverWait(
                driver,
                Duration.ofSeconds(10)
                );

                wait.until(
                ExpectedConditions.visibilityOf(name)
                );

                js.executeScript(
                "arguments[0].scrollIntoView(true);",
                name
                );

                Thread.sleep(500);

                name.click();

                Thread.sleep(500);

                name.clear();

                name.sendKeys("Alby");

                System.out.println(
                "Name field found in frame: " + i
                );

                test.pass("Card holder name entered");

                found = true;

                break;

            } catch(Exception e) {

                System.out.println(
                "Frame " + i + " not interactable"
                );
            }
        }
    }

    driver.switchTo().defaultContent();

    if(!found) {

        test.warning("Card holder name field not found");
    }

    // PAY NOW BUTTON

    WebDriverWait wait =
    new WebDriverWait(driver, Duration.ofSeconds(10));

    WebElement payNow =
    wait.until(
    ExpectedConditions.visibilityOfElementLocated(
    By.xpath("//button[contains(@id,'checkout-pay-button')]"))
    );

    js.executeScript(
    "arguments[0].scrollIntoView(true);",
    payNow
    );

    Thread.sleep(2000);

    wait.until(
    ExpectedConditions.elementToBeClickable(payNow)
    );

    js.executeScript(
    "arguments[0].click();",
    payNow
    );

    test.pass("Clicked Pay Now button");

    Thread.sleep(10000);

    // CONTINUE SHOPPING

    js.executeScript("window.scrollBy(0,200)");

    WebElement continueShopping =
    driver.findElement(
    By.cssSelector(
    "._1m2hr9gi._1m2hr9gh._1fragemzx._1fragemt6._1fragemva._1fragemz7._1fragemzo._1fragemzq._1fragemzf._1fragemvh._1m2hr9g1p._1m2hr9g1n._1fragemv6._1m2hr9g1h._1m2hr9g1e._1fragemze._1m2hr9g1z._1m2hr9g1w._1m2hr9g18._1m2hr9gl._1m2hr9gj._1fragem32._1m2hr9g1u._1m2hr9g1b._1m2hr9g19._1fragemwb._1m2hr9g1m")
    );

    continueShopping.click();

    test.pass("Clicked Continue Shopping");

    Thread.sleep(2000);

    test.pass("Checkout Test Passed");

} catch(Exception e) {

    test.fail(
    "Checkout Test Failed : "
    + e.getMessage()
    );

    System.out.println(e.getMessage());
}
}



@AfterTest
public void afterTest() {

	extent.flush();
	driver.quit();
}

}
