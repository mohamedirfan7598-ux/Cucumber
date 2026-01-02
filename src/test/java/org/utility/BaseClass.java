package org.utility;

import java.awt.AWTException;
import java.awt.Robot;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import org.openqa.selenium.Alert;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;





public class BaseClass {
	private static ThreadLocal<WebDriver> tdriver=new ThreadLocal<WebDriver>();
	public static Actions ac;
	public static Robot ro;
	public static Select s;
	public static Alert a;
	public static TakesScreenshot ts;
	
	
	public static  WebDriver getDriver() {
		return tdriver.get();
	}

	public static void launchBrowser(WebDriver driver) {
		driver = new ChromeDriver();
		tdriver.set(driver);

	}

	public static void fireFoxBrowser(WebDriver driver) {
		driver = new FirefoxDriver();
		tdriver.set(driver);

	}

	public static void edgeBrowser(WebDriver driver) {
		driver = new EdgeDriver();
		tdriver.set(driver);
	}

	public static void url(String website) {
	     getDriver().get(website);

	}
	
	//---------------?

	public static void passvalue(WebElement ele, String v) {
		ele.sendKeys(v);
	}

	public static void geturl() {

		String url = getDriver().getCurrentUrl();
		System.out.println(url);
	}

	
	
	
	//------------?
	public static void text(WebElement ele, String letter) {
		ele.getText();
	}

	public static void data(WebElement e, String input) {
		e.sendKeys(input);
	}

	//....
	public static void choose(WebElement e) {
		e.click();
	}

	public static void closebrowser() {
		getDriver().close();
	}

	
	//..
	public static void mousehovor(WebElement e) {
		ac = new Actions(getDriver());
		ac.moveToElement(e);
	}

	//..
	public static void drag(WebElement e1, WebElement e2) {
		ac = new Actions(getDriver());
		ac.dragAndDrop(e1, e2).perform();
	}

	//..
	public static void copyclick(WebElement e) {
		ac.doubleClick(e).perform();
	}

	//..
	public static void rightclick(WebElement e) {
		ac.contextClick(e).perform();
	}

	//....
	public static void key(WebElement e, int Letter) throws AWTException {
		ro = new Robot();
		ro.keyPress(Letter);
		ro.keyRelease(Letter);
	}

	public static void snap(String s) throws IOException {

		TakesScreenshot ts = (TakesScreenshot) tdriver;

		File temp = ts.getScreenshotAs(OutputType.FILE);

		File sc = new File("C:\\Users\\irfan\\eclipse-workspace\\LaunchBrowser\\Photos\\" +s+".png");

		FileUtils.copyFile(temp, sc);

	}

	public static void indexdrop(WebElement e, int i) {

		s = new Select(e);
		s.selectByIndex(i);

	}

	public static void textDrop(WebElement e, String txt) {
		s = new Select(e);
		s.selectByVisibleText(txt);

	}

	public static void valueDrop(WebElement e1, String txt) {
		s = new Select(e1);
		s.selectByValue(txt);
	}

	public static void multi(WebElement e1) {

		s = new Select(e1);
		boolean mul = s.isMultiple();
		System.out.println("Is Mulitiple option Selected" + mul);
	}

	public static void getallopt(WebElement ele) {

		s = new Select(ele);
		List<WebElement> opt = s.getOptions();

		for (int i = 0; i < opt.size(); i++) {

			String all = opt.get(i).getText();
			System.out.println(all);
		}

	}

	public static void getsingle(WebElement e1, int i) {

		s = new Select(e1);
		List<WebElement> op = s.getOptions();

		String tx = op.get(i).getText();
		System.out.println(tx);
	}

	public static void selectedopt(WebElement e1) {

		s = new Select(e1);
		List<WebElement> allopt = s.getAllSelectedOptions();
		for (WebElement all : allopt) {
			all.getAttribute("Value");
		}
	}

	public static void firstSelected(WebElement e1) {
		s = new Select(e1);
		WebElement tx = s.getFirstSelectedOption();
		System.out.println(tx.getText());

	}

	public static void deIndex(WebElement e1, int index) {
		s = new Select(e1);
		s.deselectByIndex(index);

	}

	public static void deValue(WebElement e1, String val) {
		s = new Select(e1);
		s.deselectByValue(val);

	}

	public static void deselAll(WebElement e1, String val) {
		s = new Select(e1);
		s.deselectAll();

	}

	public static void Alertacc() {
		a = getDriver().switchTo().alert();
		a.accept();
	}

	public static void Alertdis() {
		a = getDriver().switchTo().alert();
		a.dismiss();

	}

	public static void Alertsendkey(String key) {
		a = getDriver().switchTo().alert();
		a.sendKeys(key);

	}

	public static void AlertText() {
		a = getDriver().switchTo().alert();
		String tex = a.getText();
		System.out.println(tex);
	}

	public static void strframe(String nameOrId) {
		getDriver().switchTo().frame(nameOrId);

	}

	public static void intframe(String index) {
		getDriver().switchTo().frame(index);

	}

	public static void eleframe(WebElement e1) {
		getDriver().switchTo().frame(e1);

	}

	public static void jsSendKey(WebElement ele, String name) {

		JavascriptExecutor js = (JavascriptExecutor) tdriver;

		js.executeScript("arguments[0].setAttribute('value','" + name + "')", ele);

	}

	public static void jsClick(WebElement ele) {

		JavascriptExecutor js = (JavascriptExecutor) tdriver;

		js.executeScript("arguments[0].click()", ele);
	}

	public static void tpPage(WebElement ele) {
		JavascriptExecutor js = (JavascriptExecutor) tdriver;
		js.executeScript("arguments[0].scrollIntoView(True)", ele);

	}

	public static void btPage(WebElement ele) {
		JavascriptExecutor js = (JavascriptExecutor) tdriver;
		js.executeScript("arguments[0].scrollIntoView(False)", ele);

	}

	public static void windows(int no) {
		Set<String> allwin = getDriver().getWindowHandles();
		List li = new ArrayList();
		li.addAll(allwin);
		li.get(no);

	}

	public static void impwait(Long sec) {
		getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(sec));

	}

	public static void fluWait(Long sec, Long mill) {

		FluentWait<WebDriver> w = new FluentWait<WebDriver>(getDriver()).withTimeout(Duration.ofSeconds(sec))
				.pollingEvery(Duration.ofMillis(mill)).ignoring(Throwable.class);

	}

	public static void WebWait(Long sec) {
		WebDriverWait ww = new WebDriverWait(getDriver(), Duration.ofSeconds(sec));

	}
	public static String excelData(String shName,int rownum,int cellnum) throws IOException {
		File f = new File("C:\\Users\\irfan\\eclipse-workspace\\LaunchBrowser\\Exceldata\\Details.xlsx");

		FileInputStream fis = new FileInputStream(f);

		Workbook w = new XSSFWorkbook(fis);

		Sheet sh = w.getSheet(shName);

		Row rw = sh.getRow(rownum);

		Cell ce = rw.getCell(cellnum);

		int type = ce.getCellType();

		String value = "";

		if (type == 1) {
			value = ce.getStringCellValue();
		} else if (DateUtil.isCellDateFormatted(ce)) {

			Date date = ce.getDateCellValue();
			SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
			value = sdf.format(date);

		} else {
			double dd = ce.getNumericCellValue();

			long num = (long) dd;

			value = String.valueOf(num);
		}

		return value;

	}

	
	
}
