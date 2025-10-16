package desiredpackage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.remote.DesiredCapabilities;

public class DesiredClass {

	public static void main(String[] args) {
		
		
		EdgeOptions option = new EdgeOptions();
		option.addArguments("Start-maximized");
		option.addArguments("--head");
		option.addArguments("--disable-notification");
		option.addArguments("--disable-popups");
		WebDriver driver = new EdgeDriver(option);
		String url="http:www.amazon.com";
		driver.get(url);

        DesiredCapabilities cap=new   DesiredCapabilities();
        cap.setCapability("operating system","window 11");
        cap.setCapability("version","window 11");
        cap.setCapability("Browsername","chrome");
        System.out.println("operating system:"+cap.getCapability("operating system"));
        System.out.println("Browsername:"+cap.getCapability("Browsername"));
        System.out.println("version:"+cap.getCapability("verion"));
        
        
        
        
        
        
}
}