package org.example;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import java.net.MalformedURLException;
import java.net.URL;

public class BaseTest {
    protected AndroidDriver driver;

    public void setUp() throws MalformedURLException {
        UiAutomator2Options options = new UiAutomator2Options()
                .setPlatformName("android")
                .setPlatformVersion("15")
                .setDeviceName("emulator-5554")
                .setAppPackage("com.android.settings")
                .setAppActivity("com.android.settings.Settings")
                .setAutomationName("UiAutomator2")
                .setNoReset(false);

        driver = new AndroidDriver(new URL("http://127.0.0.1:4723/"), options);
    }

    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}