import org.openqa.selenium.By;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import utilities.ServerLaunch;

import java.net.MalformedURLException;


public class FirstTest {
  @BeforeTest
  public void setup() throws MalformedURLException {
     ServerLaunch.startServer();
     ServerLaunch.startApp();
  }

@Test
public void showHomePageText() {
      ServerLaunch.driver.findElement(By.id("com.guru99app:id/edtText"))
              .sendKeys("Mahmoud Saber");
      ServerLaunch.driver.findElement(By.id("com.guru99app:id/edtText")).click();
}









@AfterTest
  public void tearDownServer() {
      ServerLaunch.stopServer();
  }
}

