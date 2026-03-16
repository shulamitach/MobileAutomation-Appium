package org.example;

public class ClockTest extends BaseTest {

    public void runTimerTest() {
        try {
            setUp();
            TimerPage timerPage = new TimerPage(driver);


            timerPage.goToTimer();

            timerPage.setOneMinute();

            String currentVal = timerPage.getSetupText();
            if (currentVal.contains("1") && currentVal.contains("00")) {
                System.out.println("אימות הצלחה: הספרות נקלטו!");
            }

            timerPage.clickStart();

            System.out.println("ממתין 15 שניות לבדיקת התקדמות...");
            Thread.sleep(15000);
            String timeLeft = timerPage.getRunningTime();
            System.out.println("הזמן שנותר כעת: " + timeLeft);

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            tearDown();
        }
    }

    public static void main(String[] args) {
        new ClockTest().runTimerTest();
    }
}