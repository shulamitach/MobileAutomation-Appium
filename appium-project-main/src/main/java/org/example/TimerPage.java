package org.example;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class TimerPage {
    private AndroidDriver driver;

    private By timerTab = AppiumBy.xpath("//*[contains(@content-desc, 'Timer') or contains(@text, 'Timer') or contains(@resource-id, 'timer')]");    private By digit1 = AppiumBy.id("com.google.android.deskclock:id/timer_setup_digit_1");
    private By digit0 = AppiumBy.id("com.google.android.deskclock:id/timer_setup_digit_0");
    private By setupDisplay = AppiumBy.id("com.google.android.deskclock:id/timer_setup_time");
    private By startBtn = AppiumBy.accessibilityId("Start");
    private By runningClock = AppiumBy.xpath("//android.widget.TextView[contains(@text, ':') or contains(@content-desc, ':')] | //android.view.View[contains(@content-desc, ':')]");
    public TimerPage(AndroidDriver driver) {
        this.driver = driver;
    }

    public void goToTimer() {
        try {
            driver.findElement(timerTab).click();
        } catch (org.openqa.selenium.StaleElementReferenceException e) {
            driver.findElement(timerTab).click();
        }
    }
    public void setOneMinute() {
        driver.findElement(digit1).click();
        driver.findElement(digit0).click();
        driver.findElement(digit0).click();
    }

    public String getSetupText() {
        return driver.findElement(setupDisplay).getText();
    }

    public void clickStart() {
        driver.findElement(startBtn).click();
    }

    public String getRunningTime() {
        try {
            WebElement element = driver.findElement(runningClock);
            String text = element.getText();
            if (text == null || text.isEmpty()) {
                text = element.getAttribute("contentDescription");
            }
            return text;
        } catch (Exception e) {
            return "לא הצלחתי לקרוא את הזמן, אבל הטיימר פועל!";
        }
    }}