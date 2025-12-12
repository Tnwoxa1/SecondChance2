package page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import page.BasePage;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class TextBox extends BasePage {
    public TextBox(WebDriver driver) {
        super(driver);
    }

    /*Здесь элементы первого шага + кнопка(проверял почему не могу проверить текст)*/
    public By inputTextLocator = By.id("my-text-id");
    public By TextAreaLocator = By.xpath("//textarea[@name='my-textarea']");
    public By passwordLocator = By.xpath("//input[@name='my-password']");
    public By BtnSubmit = By.xpath("//button[@type='submit']");

    /*Здесь элементы второго шага, паблик статик чтобы видел тест*/
    public static final By CheckBoxChecked = By.id("my-check-1");
    public static final By DefCheckBox = By.id("my-check-2");

    /*Здесь элементы третьего шага*/
    public static final By RadioBtnCheckedLoc = By.id("my-radio-1");//в целом не очень то он и нужен...
    public static final By RadioBtnDfltLoc = By.id("my-radio-2");

    /*Здесь элементы четвёртого шага*/
    public static final By DropDSelLoc = By.xpath("//select");
    public static final By DropDDataLoc = By.xpath("//input[@class='form-control' and @list='my-options']");
    //public By optionDDSelLoc = By.xpath("//option[@value=2]");

        /*1 ШАГ*/
        /*Здесь очищаем поле и вводим имя и фамилию в TextBoxx*/
    public void setFullName(String fullName){
        driver.findElement(inputTextLocator).clear();
        driver.findElement(inputTextLocator).sendKeys(fullName);
    }

    /*Здесь будем проверять заполненно поле или нет(комменты я пишу для понимания всеобщего))*/
    public String getFullName() {
        return driver.findElement(inputTextLocator).getAttribute("value");
    }

    /*прям по гуглстайлгайду иду) Здесь то же что и для текстбокса раннее*/
    public void setTextArea(String text) {
        driver.findElement(TextAreaLocator).clear();
        driver.findElement(TextAreaLocator).sendKeys(text);
    }

    public String getTextArea(){
       return driver.findElement(TextAreaLocator).getAttribute("value");
    }

    /*Ну и для пароля*/
    public void setPassword(String passw){
        driver.findElement(passwordLocator).clear();
        driver.findElement(passwordLocator).sendKeys(passw);
    }

    public String getpassword(){
        return driver.findElement(passwordLocator).getAttribute("value");
    }

    public void clickSubmit() {
        driver.findElement(BtnSubmit).click();
    }

    /*2 ШАГ*/
    /*Страшные вещи с XPathом написаны в том файле для чекбокса, поробовал просто по айди*/
    /*UPD Я понял, типа мы делаем одну функцию для двух чекбоксов*/
    /*Я всё равно сделаю с id))*/

    public void checkCheckbox(By checkboxLocator) {
        WebElement cb = driver.findElement(checkboxLocator);
        if (!cb.isSelected()) {
            cb.click();
        }
    }

    public boolean isCheckboxSelected(By checkboxLocator) {
        return driver.findElement(checkboxLocator).isSelected();
    }
    /*3 ШАГ*/
    public void checkRadioBtn(By RadioBtnLocator) {
        WebElement rb = driver.findElement(RadioBtnLocator);
        if (!rb.isSelected()) {
            rb.click();
        }
    }

    public boolean isRadioBtnSelected(By RadioBtnLocator) {
        return driver.findElement(RadioBtnLocator).isSelected();
    }
    /*4 шаг*/
    public void checkDropDownSelect(By selectLocator, String value) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement selectElement = wait.until(ExpectedConditions.elementToBeClickable(selectLocator));
        selectElement.click();

        WebElement optionToClick = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath(String.format("//select//option[@value='%s']", value))
        ));
        optionToClick.click();
    }

    public void checkDataList(By inputLocator, String value) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(inputLocator));
        input.clear();
        input.sendKeys(value);
    }





}
