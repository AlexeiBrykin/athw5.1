package google;

import org.junit.Assert;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GoogleSearch {
    @Test
    public void strangerThingsSearchGoogle() throws InterruptedException {
        WebDriver driver = new ChromeDriver();

        driver.get("http://www.google.com/");

        Assert.assertEquals("https://www.google.com/", driver.getCurrentUrl());
        Assert.assertEquals("Google", driver.getTitle());

        driver.findElement(By.cssSelector("[aria-label=\"Найти\"]")).click();
        driver.findElement(By.cssSelector("[aria-label=\"Найти\"]")).sendKeys("Очень странные дела");
        driver.findElement(By.cssSelector("[aria-label=\"Найти\"]")).sendKeys(Keys.ENTER);

        driver.findElement(By.cssSelector("[id=\"logo\"]")).isDisplayed();
        Assert.assertEquals("Очень странные дела", driver.findElement(By.cssSelector("[aria-label=\"Найти\"]")).getText());


        Thread.sleep(5000);
        driver.quit();
    }
}
