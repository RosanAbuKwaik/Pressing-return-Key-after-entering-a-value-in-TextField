package recenttest;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class OmayoEnterKeyTask {
    public static void main(String[] args) {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        try {
            // تكبير الشاشة
            driver.manage().window().maximize();

            // الخطوة 1: فتح موقع omayo
            driver.get("http://omayo.blogspot.com/");

            // الخطوة 2: تحديد مكان الـ Text Area Field
            // في الموقع، الـ Text Area موجودة ولها لوكيتور سهل بالـ ID وهو "ta1"
            WebElement textArea = driver.findElement(By.id("ta1"));

            // الخطوة 3: كتابة أي نص داخل الحقل
            textArea.sendKeys("Hello Rozan! Testing Enter Key.");

            // لعمل تأخير بسيط بمقدار ثانيتين عشان تشوفي النص قبل الضغط
            Thread.sleep(2000);

            // الخطوة 4: الضغط على زر Enter (Return Key)
            textArea.sendKeys(Keys.ENTER);
            
            // كتابة نص إضافي في السطر الجديد المتولد للتأكيد على نجاح العملية
            textArea.sendKeys("This text is in a new line now!");

            System.out.println("==============================================");
            System.out.println("SUCCESS: Text entered and Enter key pressed!");
            System.out.println("==============================================");

            // تأخير خفيف قبل إغلاق المتصفح عشان تلمحي النتيجة بعينك
            Thread.sleep(3000);

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // إغلاق المتصفح وتنظيف الذاكرة
            if (driver != null) {
                driver.quit();
            }
        }
    }
}