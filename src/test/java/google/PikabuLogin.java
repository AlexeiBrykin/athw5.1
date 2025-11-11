package google;

import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class PikabuLogin {
    WebDriver driver;

    @Before
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @Test
    public void pikabuLoginChek() throws InterruptedException {
        String pikabuTitle = "Горячее – самые интересные и обсуждаемые посты | Пикабу";
        String autError = "Ошибка. Вы ввели неверные данные авторизации";

        //1. перейти на сайт
        driver.get("https://pikabu.ru/");

        //2 шаг найти титул
        Assert.assertEquals(pikabuTitle, driver.getTitle());
        System.out.println("титул нашёлся");

        //3 шаг нажать кнопку войти
        driver.findElement(By.cssSelector("button.pkb-normal-btn.header-right-menu__login-button")).click();

        //4 шаг проверить модалку
        Assert.assertTrue(driver.findElement(By.cssSelector("div.auth-modal")).isDisplayed());
        System.out.println("модалка отобразилась");

        //5 шаг ввести данные
//        driver.findElement(By.xpath("/html/body/div[7]/div/div[1]/div/div[1]/div/div[2]/div[1]/div/div[1]/div[2]/form/div[1]/div")).sendKeys("Qwerty");
//        driver.findElement(By.xpath("/html/body/div[7]/div/div[1]/div/div[1]/div/div[2]/div[1]/div/div[1]/div[2]/form/div[2]/div")).sendKeys("Qwerty");
        List<WebElement> loginFields = driver.findElements(By.cssSelector("#signin-form > div:nth-child(2) > div > div > input"));
        System.out.println("собран массив логинов");
        loginFields.get(1).sendKeys("Qwerty");
        System.out.println("запощен логин");
        List<WebElement> passwordFields = driver.findElements(By.cssSelector("#signin-form > div:nth-child(3) > div > div > input"));
        passwordFields.get(1).sendKeys("Qwerty");
        System.out.println("данные введены");
        List<WebElement> loginButtons = driver.findElements(By.cssSelector("#signin-form > div.auth__field.auth__field_firstbtn > button"));
        System.out.println("собран массив кнопок войти");
        loginButtons.get(1).click();
        System.out.println("Вход кликнут");
        Thread.sleep(5000);

        //6 шаг проверка ошибки
        Assert.assertTrue(driver.findElement(By.cssSelector("body > div.overlay > div > div.popup__wrapper > div > div.popup__content > div > span")).isDisplayed());
        System.out.println("ошибка отобразилась");
        Assert.assertEquals(autError,driver.findElement(By.cssSelector("body > div.overlay > div > div.popup__wrapper > div > div.popup__content > div > span")).getText());
        System.out.println("текст верный");
    }

    @After
    public void shutDown(){
        driver.quit();
    }
}