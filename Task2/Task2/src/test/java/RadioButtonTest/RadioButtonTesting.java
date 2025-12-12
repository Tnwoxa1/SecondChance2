package RadioButtonTest;

import browser.Browser;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import page.TextBox;

import static browser.Config.START_URL;
import static page.TextBox.RadioBtnDfltLoc;

public class RadioButtonTesting {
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
        forms.checkRadioBtn(RadioBtnDfltLoc);
        Assert.assertTrue(forms.isRadioBtnSelected(RadioBtnDfltLoc));
    }

    @AfterTest
    public void afterTest(){
        driver.quit();
    }
}

