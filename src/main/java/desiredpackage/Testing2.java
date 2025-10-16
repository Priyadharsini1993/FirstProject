package desiredpackage;
		import java.io.File;
import java.io.FileInputStream;
import java.util.Properties;

import org.openqa.selenium.By;
		import org.openqa.selenium.WebDriver;
		import org.openqa.selenium.WebElement;
		import org.openqa.selenium.chrome.ChromeDriver;
		import org.openqa.selenium.edge.EdgeDriver;

		public class Testing2 {
			public static void main(String[] args) throws Exception{
				File file=new File("C:\\Users\\god\\eclipse-workspace\\desiredcapabilities\\src\\test\\resources\\GeneralFile");
				FileInputStream fi=new FileInputStream(file);
				Properties prop = new Properties();
				prop.load(fi);
				String browser=prop.getProperty("browser");
				WebDriver driver;
				if(browser.equals("edge")){
					driver=new EdgeDriver();
				}
				else {
					driver=new ChromeDriver();
				}
				driver.manage().window().maximize();
				String url=prop.getProperty("url1");
				driver.get(url);
				WebElement userName=driver.findElement(By.cssSelector("input#email"));
				String un=prop.getProperty("userName");
				userName.sendKeys(un);
				WebElement pass=driver.findElement(By.cssSelector("input#pass"));
				String pw=prop.getProperty("password");
				pass.sendKeys(pw);
				System.out.println(userName.getAttribute("value"));
				System.out.println(pass.getAttribute("value"));
				Thread.sleep(3000);
				driver.quit();
				
			

	}

}
