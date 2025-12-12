package TextBoxTest;

import browser.Browser;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import page.TextBox;

import static browser.Config.START_URL;

public class TestText {
    private WebDriver driver;
    private TextBox forms;
    @BeforeTest
    public void beforeTest(){
        driver = Browser.createDriver();
        /*Тут вот затупил с созданием страниц, не до конца дома разобрал как работает и
         торопился на экзамене видимо сейчас понятнее)
        Создал класс MainPage, моя ошибка... здесь он не нужен, тк сразу
         открываем страницу со всеми необходимыми элементами*/
        //mainPage = new MainPage(driver);
        forms = new TextBox(driver);
        forms.openURL(START_URL);

        /*Здесь задаём ФИО и пароль, можно наверное ещё в переменную объединить чтобы в одном месте менять*/


    }

    @Test
    public void step_1(){
//        System.out.println(driver.getCurrentUrl());
        String fio = "Kolupaev Timofey Vladimirovich";
        forms.setFullName(fio);
        //forms.clickSubmit();
        Assert.assertEquals(forms.getFullName(), fio);
    }

    @Test
    public void step_2(){
        String fio2 = "Kolupaev Timofey Vladimirovich";
       // forms.clickSubmit();
        forms.setTextArea(fio2);

        Assert.assertEquals(forms.getTextArea(), fio2);
    }


    @Test
    public void step_3(){
        String pwd = "123";
        forms.setPassword(pwd);
        //forms.clickSubmit();
        Assert.assertEquals(forms.getpassword(), pwd);
    }


    //

    @AfterTest
    public void afterTest(){
        driver.quit();
    }
}