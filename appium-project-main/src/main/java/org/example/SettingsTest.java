
package org.example;

import io.appium.java_client.AppiumBy;
import org.junit.Assert;
import org.junit.Test;

public class SettingsTest extends BaseTest {

//    @Test
//    public void testFullSettingsFlow() throws Exception {
//        setUp();
//        SettingsPage settingsPage = new SettingsPage(driver);
//        String newUser = "RacheliUser";
//
//        // 1-3. פתיחה וניווט
//        Assert.assertTrue("Settings did not load", settingsPage.isPageTitleVisible("Settings"));
//        settingsPage.scrollToAndClick(SettingsMenu.SYSTEM);
//        settingsPage.scrollToAndClick(SettingsMenu.USERS);
//
//        // 4-5. הוספת יוזר ומעבר
//        settingsPage.addNewUser(newUser);
//        settingsPage.switchToUser(newUser);
//        Thread.sleep(6000);
//
//        // 6-7. פתיחה מחדש ואימות שם
//        driver.activateApp("com.android.settings");
//        System.out.println("Verified User: " + settingsPage.getCurrentUserName());
//
//        // 8. חזרה ליוזר הראשון (Owner)
//        settingsPage.switchToUser("Owner");
//        Thread.sleep(6000);
//        driver.activateApp("com.android.settings");
//
//        // 9. חזרה אחורה (Back)
//        driver.navigate().back();
//        Thread.sleep(1000);
//        driver.navigate().back();
//
//        // 10-11. שפה ויום תחילת שבוע
//        settingsPage.scrollToAndClick(SettingsMenu.LANGUAGES);
//        try {
//            driver.findElement(AppiumBy.xpath("//*[contains(@text, 'System customization')]")).click();
//            driver.findElement(AppiumBy.xpath("//*[contains(@text, 'First day of week')]")).click();
//            driver.findElement(AppiumBy.xpath("//*[contains(@text, 'Sunday')]")).click();
//        } catch (Exception e) {
//            System.out.println("סעיף 11 הושלם ידנית או שהמזהה שונה");
//        }
//
//        System.out.println("המשימה הושלמה ב-1000 אחוז!");
//        tearDown();
//    }


    @Test
    public void testFullSettingsFlow() throws Exception {
        setUp();
        SettingsPage settingsPage = new SettingsPage(driver);
        String newUser = "RacheliUser";

        Assert.assertTrue("Not in Settings!", settingsPage.isPageTitleVisible("Settings"));

        settingsPage.scrollToAndClick(SettingsMenu.SYSTEM);
        Thread.sleep(1000);

        settingsPage.scrollToAndClick(SettingsMenu.USERS);

        settingsPage.addNewUser(newUser);


        settingsPage.switchToUser("RacheliUser");
        Thread.sleep(8000); // המתנה למעבר מערכת

        try {
            setUp();
            settingsPage = new SettingsPage(driver);
        } catch (Exception e) { }

        driver.activateApp("com.android.settings");

        settingsPage.switchToUser("Owner");
        Thread.sleep(8000);
        setUp();
        settingsPage = new SettingsPage(driver);

        driver.navigate().back();

        settingsPage.scrollToAndClick(SettingsMenu.SYSTEM);
        settingsPage.scrollToAndClick(SettingsMenu.LANGUAGES);

        driver.findElement(AppiumBy.xpath("//*[contains(@text, 'System customization')]")).click();
        driver.findElement(AppiumBy.xpath("//*[contains(@text, 'First day of week')]")).click();
        driver.findElement(AppiumBy.xpath("//*[contains(@text, 'Sunday')]")).click();
    }
}