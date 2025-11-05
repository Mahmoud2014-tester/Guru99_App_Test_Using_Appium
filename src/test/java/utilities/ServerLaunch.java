package utilities;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class ServerLaunch {

    public static AndroidDriver driver;
    public static AppiumDriverLocalService service;

    public static void startServer() {
        service = new AppiumServiceBuilder()
                .withAppiumJS(new File("C:\\Users\\engab\\AppData\\Roaming\\npm\\node_modules\\appium\\build\\lib\\main.js"))
                .withIPAddress("127.0.0.1")
                .usingPort(4723)
                .build();

        service.start();
        System.out.println("Appium Server Started");
    }

    public static void startApp() throws MalformedURLException {
        UiAutomator2Options options = new UiAutomator2Options();

        options.setDeviceName("Saber");
        options.setPlatformName("Android");
        options.setAutomationName("UIAutomator2");

        String appPath = System.getProperty("user.dir") + "/src/test/resources/app/Guru99App.apk";
        options.setApp(appPath);

        driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        System.out.println("App Started Successfully");
    }

    public static void stopServer() {
        if(driver != null){
            driver.quit();
            System.out.println("Driver Quit");
        }

        if(service != null){
            service.stop();
            System.out.println("Appium Server Stopped");
        }
    }
}
