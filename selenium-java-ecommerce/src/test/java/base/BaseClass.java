package base;

import org.apache.commons.io.FileUtils;
import org.jspecify.annotations.Nullable;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
public class BaseClass {
        public static WebDriver driver;
        public static Actions a;
        public static Robot r;
        public static Alert al;
        public static WebDriverWait wait;
        public static FluentWait<WebDriver> wait1;
        public static Select s;
        public static TakesScreenshot t;
        public static JavascriptExecutor js;

        public static void launchBrowser() {          
           // ChromeOptions options = new ChromeOptions();
            //options.addArguments("--incognito");
            //driver = new ChromeDriver();
        	
        	 ChromeOptions options = new ChromeOptions();
        	    options.addArguments("--host-resolver-rules=MAP googleads.g.doubleclick.net 127.0.0.1, MAP ://googlesyndication.com 127.0.0.1");
        	    driver = new ChromeDriver(options);
       }
        public static void launchUrl(String url) {
            driver.manage().window().maximize();
            driver.get(url);
        }

        public static void close() {
            driver.close();
        }

        public static void quit() {
            driver.quit();
        }

        public static void sendKey(WebElement ref,String value) {

            ref.sendKeys(value);
        }

        public static void click(WebElement ref) {

            ref.click();
        }
        public static void getText(WebElement ref) {
            String text = ref.getText();
            System.out.println(text);
        }

    public static void getUrl(String ref) {
        String s = driver.getCurrentUrl();
        System.out.println(s);
    }

        public static void getProperty(WebElement ref,String value)
        {
            String attribute = ref.getDomProperty(value);
            System.out.println(attribute);
        }
        
        public static void getAttribute(WebElement ref,String attribute)
        {
			String domAttribute = ref.getDomAttribute(attribute);
			System.out.println(domAttribute);
        }
        
        public static void movetoElement(WebElement ref) {
            a = new Actions(driver);
            a.moveToElement(ref).perform();

        }
        public static void doubleClick(WebElement ref) {
            a = new Actions(driver);
            a.doubleClick(ref).perform();

        }
        public static void contextClick(WebElement ref) {
            a = new Actions(driver);
            a.contextClick(ref).perform();

        }
        public static void dragAndDrop(WebElement from,WebElement to) {
            a = new Actions(driver);
            a.dragAndDrop(from,to).perform();
        }

        public static void enter() throws AWTException {
            r = new Robot();
            r.keyPress(KeyEvent.VK_ENTER);
            r.keyRelease(KeyEvent.VK_ENTER);
        }
    public static void inspect() throws AWTException {
        r = new Robot();
        r.keyPress(KeyEvent.VK_CONTROL);
        r.keyPress(KeyEvent.VK_SHIFT);
        r.keyPress(KeyEvent.VK_I);
        r.keyRelease(KeyEvent.VK_I);
        r.keyRelease(KeyEvent.VK_SHIFT);
        r.keyRelease(KeyEvent.VK_CONTROL);
    }

    public static void select_network() throws AWTException {
        r = new Robot();
        r.delay(2000);

        // Navigate to the "Network" tab
        r.keyPress(KeyEvent.VK_CONTROL);
        r.keyPress(KeyEvent.VK_SHIFT);
        r.keyPress(KeyEvent.VK_P);

        // Release the keys
        r.keyRelease(KeyEvent.VK_P);
        r.keyRelease(KeyEvent.VK_SHIFT);
        r.keyRelease(KeyEvent.VK_CONTROL);
        r.delay(500);

        r.keyPress(KeyEvent.VK_N);
        r.keyRelease(KeyEvent.VK_N);
        r.keyPress(KeyEvent.VK_E);
        r.keyRelease(KeyEvent.VK_E);
        r.keyPress(KeyEvent.VK_T);
        r.keyRelease(KeyEvent.VK_T);
    }
    public static void arrowUp() throws AWTException {
        r = new Robot();
        r.keyPress(KeyEvent.VK_UP);
        r.keyRelease(KeyEvent.VK_UP);
    }
    public static void arrowDown() throws AWTException {
        r = new Robot();
        r.keyPress(KeyEvent.VK_DOWN);
        r.keyRelease(KeyEvent.VK_DOWN);
    }
    public static void arrowLeft() throws AWTException {
        r = new Robot();
        r.keyPress(KeyEvent.VK_LEFT);
        r.keyRelease(KeyEvent.VK_LEFT);
    }
    public static void arrowRight() throws AWTException {
        r = new Robot();
        r.keyPress(KeyEvent.VK_RIGHT);
        r.keyRelease(KeyEvent.VK_RIGHT);
    }
        public static void copy() throws AWTException {
            r = new Robot();
            r.keyPress(KeyEvent.VK_CONTROL);
            r.keyPress(KeyEvent.VK_C);
            r.keyRelease(KeyEvent.VK_C);
            r.keyRelease(KeyEvent.VK_CONTROL);
        }
        public static void cut() throws AWTException {
            r = new Robot();
            r.keyPress(KeyEvent.VK_CONTROL);
            r.keyPress(KeyEvent.VK_X);
            r.keyRelease(KeyEvent.VK_X);
            r.keyRelease(KeyEvent.VK_CONTROL);
        }
        public static void paste() throws AWTException {
            r = new Robot();
            r.keyPress(KeyEvent.VK_CONTROL);
            r.keyPress(KeyEvent.VK_V);
            r.keyRelease(KeyEvent.VK_V);
            r.keyRelease(KeyEvent.VK_CONTROL);
        }
        public static void tab() throws AWTException {
            r = new Robot();
            r.keyPress(KeyEvent.VK_TAB);
            r.keyRelease(KeyEvent.VK_TAB);
        }
        public static void esc() throws AWTException {
            r = new Robot();
            r.keyPress(KeyEvent.VK_ESCAPE);
            r.keyRelease(KeyEvent.VK_ESCAPE);
        }

       public static  void accept() {
            al = driver.switchTo().alert();
            al.accept();
        }
        public static void dismiss() {
            al = driver.switchTo().alert();
            al.dismiss();
        }
        public static void promptAlert(String value) {
            al = driver.switchTo().alert();
            al.sendKeys(value);
        }
        public static void textAlert() {
            al = driver.switchTo().alert();
            String alert = al.getText();
            System.out.println(alert);
        }
        public static void framesIndex(int index) {
            driver.switchTo().frame(index);
        }
        public static void framesLocator(String locator) {
            driver.switchTo().frame(locator);
        }
        public static void framesWebElement(WebElement ref) {
            driver.switchTo().frame(ref);
        }
        public static void parentFrame() {
            driver.switchTo().parentFrame();
        }
        public static void defaultContent() {
            driver.switchTo().defaultContent();
        }

        public static void Thread(long time) throws InterruptedException {
            Thread.sleep(time);
        }
        public static void implicitWait(long sec) {
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(sec));
        }
        public static void fluentWait(WebElement ref) {
            wait1 = new FluentWait<WebDriver>(driver).withTimeout
                            (Duration.ofSeconds(10)).pollingEvery(Duration.ofMillis(10)).
                    ignoring(Throwable.class);
            wait1.until(ExpectedConditions.elementToBeClickable(ref));
        }
        public static void fluentWait1(WebElement ref1) {
            wait1 = new FluentWait<WebDriver>(driver).withTimeout
                            (Duration.ofSeconds(10)).pollingEvery(Duration.ofMillis(10)).
                    ignoring(Throwable.class);
            wait1.until(ExpectedConditions.elementToBeSelected(ref1));
        }
        public static  void selectByIndex(WebElement ref,int index) {
            s = new Select(ref);
            s.selectByIndex(index);

        }
        public static  void selectByValue(WebElement ref,String value) {
            s = new Select(ref);
            s.selectByValue(value);

        }
        public static  void selectByVisibileText(WebElement ref,String text) {
            s = new Select(ref);
            s.selectByVisibleText(text);

        }

        public static  void deselectByIndex(WebElement ref,int index) {
            s = new Select(ref);
            s.deselectByIndex(index);

        }
        public static  void deselectByValue(WebElement ref,String value) {
            s = new Select(ref);
            s.deselectByValue(value);

        }
        public static  void deselectByVisibileText(WebElement ref,String text) {
            s = new Select(ref);
            s.deselectByVisibleText(text);

        }
        public static void screenshot(String name) throws IOException
        {
            t = (TakesScreenshot)driver;
            File temp = t.getScreenshotAs(OutputType.FILE);
            File f = new File("C:\\Users\\anithamani.c\\IdeaProjects\\Cucumber\\target\\Images\\"+name+".png");
            FileUtils.copyFile(temp, f);
        }
        public static void jssetValues(WebElement ref,String passvalue) {
            js = (JavascriptExecutor)driver;
            js.executeScript("arguments[0].setAttribute('value','"+passvalue+"')", ref);

        }
        public static void jsgetValue(WebElement ref) {
            js = (JavascriptExecutor)driver;
            js.executeScript("return arguments[0].getAttribute('value')", ref);

        }
        public static void jsclick(WebElement ref) {
            js = (JavascriptExecutor)driver;
            js.executeScript("arguments[0].click()", ref);

        }
        public static void jsscrollingTrue(WebElement ref) {
            js = (JavascriptExecutor)driver;
            js.executeScript("arguments[0].scrollIntoView(true)", ref);

        }
        public static void jsscrollingFalse(WebElement ref) {
            js = (JavascriptExecutor)driver;
            js.executeScript("arguments[0].scrollIntoView(false)", ref);

        }
        public static void windowHandle() {
            String parentwindow = driver.getWindowHandle();
            Set<String> allwindows = driver.getWindowHandles();
            for (String childwindow : allwindows) {

                if (childwindow!=parentwindow) {
                    driver.switchTo().window(childwindow);
                }
            }}
        public static void windowHandles(int window_index) {
            String parentwindow = driver.getWindowHandle();
            Set<String> allwindows = driver.getWindowHandles();
            List<String> windows = new LinkedList<String>();
            windows.addAll(allwindows);
            String partwindow = windows.get(window_index);
            driver.switchTo().window(parentwindow);

        }


	    }


