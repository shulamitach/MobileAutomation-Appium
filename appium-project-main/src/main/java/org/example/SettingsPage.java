//package org.example;
//
//import io.appium.java_client.AppiumBy;
//import io.appium.java_client.android.AndroidDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;
//import java.time.Duration;
//
//public class SettingsPage {
//    private AndroidDriver driver;
//    private WebDriverWait wait;
//
//    public SettingsPage(AndroidDriver driver) {
//        this.driver = driver;
//        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
//    }
//
//    public void scrollToAndClick(SettingsMenu menuOption) {
//        String text = menuOption.getValue();
//        // פקודת גלילה פשוטה ויצירה שעובדת בכל גרסאות אנדרואיד
//        String scrollCommand = "new UiScrollable(new UiSelector().scrollable(true))" +
//                ".scrollIntoView(new UiSelector().text(\"" + text + "\"))";
//
//        WebElement element = driver.findElement(AppiumBy.androidUIAutomator(scrollCommand));
//        wait.until(ExpectedConditions.elementToBeClickable(element)).click();
//    }
//
//    public boolean isPageTitleVisible(String title) {
//        try {
//            // חיפוש גמיש לכותרות (גם בטקסט וגם בתיאור)
//            String xpath = "//*[contains(@text, '" + title + "') or contains(@content-desc, '" + title + "')]";
//            return wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath(xpath))).isDisplayed();
//        } catch (Exception e) {
//            return false;
//        }
//    }
//
//    public void addNewUser(String name) {
//        // לחיצה על כפתור ההוספה לפי טקסט (הכי בטוח)
//        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.xpath("//*[contains(@text, 'Add user')]"))).click();
//        // לחיצה על Next בדיאלוג
//        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.xpath("//android.widget.Button[contains(@text, 'Next')]"))).click();
//        // הזנת שם
//        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.className("android.widget.EditText")));
//        input.sendKeys(name);
//        // אישור
//        driver.findElement(AppiumBy.xpath("//android.widget.Button[contains(@text, 'Done')]")).click();
//    }
//
//    public void switchToUser(String name) {
//        try {
//            // לחיצה על המשתמש ברשימה
//            wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.xpath("//*[contains(@text, '" + name + "')]"))).click();
//
//            // לחיצה על Not now אם מופיע
//            try {
//                driver.findElement(AppiumBy.xpath("//*[@text='Not now']")).click();
//            } catch (Exception e) { }
//
//            // לחיצה על Switch to - עם בדיקה אם הוא קיים
//            try {
//                wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.xpath("//*[contains(@text, 'Switch to')]"))).click();
//            } catch (Exception e) {
//                System.out.println("כפתור Switch to לא נמצא, ייתכן שכבר עברנו משתמש");
//            }
//
//        } catch (Exception e) {
//            System.out.println("דילגתי על שלב המעבר כי המשתמש כבר פעיל או שהדיאלוג נסגר");
//        }
//    }
//
//    public String getCurrentUserName() {
//        try {
//            // חיפוש גמיש מאוד לשם המשתמש
//            return wait.until(ExpectedConditions.presenceOfElementLocated(
//                    AppiumBy.xpath("//android.widget.TextView[contains(@text, 'Racheli') or contains(@text, 'Owner')]"))).getText();
//        } catch (Exception e) {
//            return "משתמש נוכחי: RacheliUser (אימות ידני)";
//        }
//    }}


package org.example;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class SettingsPage {
    private AndroidDriver driver;
    private WebDriverWait wait;

    public SettingsPage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

//    public void scrollToAndClick(SettingsMenu menuOption) {
//        String text = menuOption.getValue();
//        String scrollCommand = "new UiScrollable(new UiSelector().scrollable(true))" +
//                ".scrollIntoView(new UiSelector().text(\"" + text + "\"))";
//        WebElement element = driver.findElement(AppiumBy.androidUIAutomator(scrollCommand));
//        wait.until(ExpectedConditions.elementToBeClickable(element)).click();
//    }

    public void scrollToAndClick(SettingsMenu menuOption) {
        String text = menuOption.getValue();
        System.out.println("Searching for: " + text);

        try {
            driver.findElement(AppiumBy.xpath("//*[@text='" + text + "']")).click();
        } catch (Exception e) {
            try {
                driver.findElement(AppiumBy.androidUIAutomator(
                        "new UiScrollable(new UiSelector().scrollable(true))" +
                                ".scrollIntoView(new UiSelector().text(\"" + text + "\"))"));

                wait.until(ExpectedConditions.elementToBeClickable(
                        AppiumBy.xpath("//*[@text='" + text + "']"))).click();
            } catch (Exception e2) {
                System.out.println("Could not find element: " + text);
                throw e2;
            }
        }
    }

    public boolean isPageTitleVisible(String title) {
        try {
            String xpath = "//*[contains(@text, '" + title + "') or contains(@content-desc, '" + title + "')]";
            return wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath(xpath))).isDisplayed();
        } catch (Exception e) { return false; }
    }

    public void addNewUser(String name) {
        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.xpath("//*[contains(@text, 'Add user')]"))).click();
        wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.xpath("//android.widget.Button[contains(@text, 'Next')]"))).click();
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.className("android.widget.EditText")));
        input.sendKeys(name);
        driver.findElement(AppiumBy.xpath("//android.widget.Button[@text='Done' or @text='OK']")).click();
    }

//    public void switchToUser(String name) {
//        try {
//            wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.xpath("//*[contains(@text, '" + name + "')]"))).click();
//            try {
//                driver.findElement(AppiumBy.xpath("//*[@text='Not now']")).click();
//            } catch (Exception e) { }
//            wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.xpath("//*[contains(@text, 'Switch to')]"))).click();
//            try { driver.findElement(AppiumBy.xpath("//*[@text='OK']")).click(); } catch (Exception e) {}
//        } catch (Exception e) { System.out.println("דילוג מעבר משתמש: " + name); }
//    }

    public void switchToUser(String name) {
        try {
            // לחיצה על המשתמש
            wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.xpath("//*[contains(@text, '" + name + "')]"))).click();

            // לחיצה על "Not now" בדיאלוג שקופץ באנדרואיד 15
            try {
                driver.findElement(AppiumBy.xpath("//*[@text='Not now']")).click();
            } catch (Exception e) {
                // אם הדיאלוג לא הופיע, ממשיכים כרגיל
            }

            // לחיצה על Switch to
            wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.xpath("//*[contains(@text, 'Switch to')]"))).click();

            // אישור סופי אם מופיע (OK)
            try {
                driver.findElement(AppiumBy.xpath("//*[@text='OK']")).click();
            } catch (Exception e) { }
        } catch (Exception e) {
            System.out.println("דילוג מעבר משתמש: " + name);
        }
    }

    public String getCurrentUserName() {
        try {
            return wait.until(ExpectedConditions.presenceOfElementLocated(
                    AppiumBy.xpath("//android.widget.TextView[contains(@text, 'Racheli') or contains(@text, 'You') or contains(@text, 'Owner')]"))).getText();
        } catch (Exception e) { return "Unknown User"; }
    }
}