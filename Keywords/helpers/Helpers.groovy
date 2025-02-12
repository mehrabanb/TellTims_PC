package helpers
//import static com.moe.applications.camoe.support.AppHelper.*

import java.nio.file.Files
import java.nio.file.Paths
import java.nio.file.StandardOpenOption

import javax.xml.parsers.DocumentBuilder
import javax.xml.parsers.DocumentBuilderFactory
import javax.xml.transform.OutputKeys
import javax.xml.transform.Transformer
import javax.xml.transform.TransformerFactory
import javax.xml.transform.dom.DOMSource
import javax.xml.transform.stream.StreamResult

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.poi.ss.usermodel.CellType
import org.apache.poi.ss.usermodel.DataFormatter
import org.apache.poi.xssf.usermodel.XSSFSheet
import org.apache.poi.xssf.usermodel.XSSFWorkbook
import org.openqa.selenium.By
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver
import org.openqa.selenium.WebElement
import org.w3c.dom.Document
import org.w3c.dom.Element
import org.w3c.dom.NodeList
import org.yaml.snakeyaml.DumperOptions
import org.yaml.snakeyaml.Yaml

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.configuration.RunConfiguration
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.util.KeywordUtil
import com.kms.katalon.core.webui.driver.DriverFactory
import com.kms.katalon.core.webui.exception.WebElementNotFoundException
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.webui.common.WebUiCommonHelper
import internal.GlobalVariable as GlobalVariable

import org.openqa.selenium.support.ui.ExpectedConditions
import org.openqa.selenium.support.ui.WebDriverWait
import java.util.concurrent.TimeUnit

import org.openqa.selenium.interactions.Actions
import org.openqa.selenium.Keys as Keys

import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.time.temporal.TemporalAdjusters
import java.util.Map
import java.util.Random
import java.io.File

import groovy.json.JsonSlurper


public class Helpers {

	/**
	 * Refresh browser
	 */
	@Keyword
	def refreshBrowser() {
		KeywordUtil.logInfo("Refreshing")
		WebDriver webDriver = DriverFactory.getWebDriver()
		webDriver.navigate().refresh()
		KeywordUtil.markPassed("Refresh successfully")
	}

	/**
	 * Click element
	 * @param to Katalon test object
	 */
	@Keyword
	def clickElement(TestObject to) {
		try {
			WebElement element = WebUiBuiltInKeywords.findWebElement(to);
			KeywordUtil.logInfo("Clicking element")
			element.click()
			KeywordUtil.markPassed("Element has been clicked")
		} catch (WebElementNotFoundException e) {
			KeywordUtil.markFailed("Element not found")
		} catch (Exception e) {
			KeywordUtil.markFailed("Fail to click on element")
		}
	}



	/** Custom wait for Element
	 * 
	 */
	@Keyword
	public void waitForElement(String xpath) {
		WebDriver driver = DriverFactory.getWebDriver();

		WebDriverWait wait = new WebDriverWait(driver, 120)

		wait.pollingEvery(250, TimeUnit.MILLISECONDS);

		wait.ignoring(NoSuchElementException.class);

		By locator = By.xpath(xpath);

		wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
	}


	/** Custom wait for TestObject TO
	 * 
	 */
	@Keyword
	public void waitForTestObject(TestObject to) {
		WebDriver driver = DriverFactory.getWebDriver();

		WebDriverWait wait = new WebDriverWait(driver, 120)

		wait.pollingEvery(250, TimeUnit.MILLISECONDS);

		wait.ignoring(NoSuchElementException.class);

		WebElement locator = WebUiCommonHelper.findWebElement(to, 120)

		wait.until(ExpectedConditions.visibilityOf(locator));
	}






	/** Imported from CAMS_Regression repo
	 * 
	 * @param description
	 * @param action
	 */



	@Keyword
	public static checkErrorMessages(String errorXpath) throws Exception {
		def exclude_messages = ["Your search request exceeds the number of results that can be displayed on this page"]
		if (!WebUI.waitForElementNotPresent(getTOwXpath(errorXpath), GlobalVariable.short_timeout)) {
			String errorMsg = WebUI.getText(getTOwXpath(errorXpath))
			if (!exclude_messages.any { errorMsg.contains(it) }) {
				throw new Exception("Error detected:\n${errorMsg}")
			}
		}
	}


	@Keyword
	public static checkErrorMessages() {
		String errorXpath = "//*[@id='error-messages']"
		return checkErrorMessages(errorXpath)
	}

	@Keyword
	public static c_click(TestObject to, int timeOut) {
		WebUI.waitForElementClickable(to, timeOut)

		WebUI.click(to)
		WebUI.delay(2)
		checkErrorMessages()
	}


	@Keyword
	public static c_click(TestObject to) {
		return c_click(to, GlobalVariable.short_timeout)
	}


	@Keyword
	public static void customStep(String description, Closure action) {
		try {
			action.call()
			KeywordUtil.markPassed(description)
		} catch (Exception ex) {
			WebUI.closeBrowser()
			KeywordUtil.markFailedAndStop("Step '${description}' failed.\nException: ${ex.getMessage()}")
		}
	}


	@Keyword
	public static void pressCustomKey(Keys key) {
		WebDriver driver = DriverFactory.getWebDriver()
		Actions action = new Actions(driver)

		action.sendKeys(key).perform()
	}

	@Keyword
	public static List<WebElement> getElementsByXPath(String xpath) {
		WebDriver webDriver = DriverFactory.getWebDriver()
		List<WebElement> elements = webDriver.findElements(By.xpath(xpath))
		return elements
	}

	@Keyword
	public static List<String> getTextFromElements(String xpath) {
		List<WebElement> elements_list = getElementsByXPath(xpath)
		List<String> texts_list = new ArrayList<>()

		for (WebElement el: elements_list) {
			String el_text = el.getText().trim()
			texts_list.add(el_text)
		}
		return texts_list
	}


	@Keyword
	public static openTab(String tabName, boolean contains) {
		String tabLocator = "//span[@role='tab' and @title[not(.='&nbsp;')]][descendant::text()='${tabName}']"

		if (contains) {
			tabLocator = "//span[@role='tab' and @title[not(.='&nbsp;')]][descendant::text()[contains(.,'${tabName}')]]"
		}

		TestObject tabObject = getTOwXpath(tabLocator)
		WebUI.waitForElementPresent(tabObject, GlobalVariable.short_timeout, FailureHandling.STOP_ON_FAILURE)
		WebElement tabElement = WebUI.findWebElement(tabObject, GlobalVariable.short_timeout)

		if (!tabElement.getAttribute("aria-selected").equals("true")) {
			WebUI.click(tabObject)
		}
	}

	@Keyword
	public static openTab(String tabName) {
		return openTab(tabName, false)
	}

	@Keyword
	public static closeTab(String tabName, boolean contains) {
		String tabCloseLocator = "//span[@role='tab' and @title[not(.='&nbsp;')]][descendant::text()='" + tabName + "']/parent::div//button[contains(@class,'Close')]"

		if (contains) {
			tabCloseLocator = "//span[@role='tab' and @title[not(.='&nbsp;')]][descendant::text()[contains(.,'" + tabName + "')]]/parent::div//button[contains(@class,'Close')]"
		}

		TestObject tabCloseObject = getTOwXpath(tabCloseLocator)
		WebUI.waitForElementPresent(tabCloseObject, GlobalVariable.short_timeout, FailureHandling.STOP_ON_FAILURE)
		WebElement tabCloseElement = WebUI.findWebElement(tabCloseObject, GlobalVariable.short_timeout)

		if (tabCloseElement.isDisplayed()) {
			c_click(tabCloseObject)
		}
	}

	@Keyword
	public static closeTab(String tabName) {
		return closeTab(tabName, false)
	}












	/** Click and wait until element appears
	 *
	 *  */
	@Keyword
	public static void clickAndWaitForElementText (TestObject to, TestObject to1,  String expectedText, int delay, int maxAttempts) {
		WebUI.click(to)

		int attempts = 0
		while (attempts < maxAttempts) {
			String elementText = WebUI.getText(to1, FailureHandling.STOP_ON_FAILURE)
			println(elementText)
			WebUI.comment("$elementText")

			if (elementText == expectedText) {
				break
			} else {
				WebUI.delay(delay)
				WebUI.click(to)
				WebUI.verifyElementText(to1, expectedText, FailureHandling.STOP_ON_FAILURE)
				attempts++
			}
		}

		if (attempts == maxAttempts) {
			println("Search results do not match the expected text after ${maxAttempts} attempts.")
			WebUI.comment("Search results do not match the expected text after ${maxAttempts} attempts.")
		}
	}





	/**
	 * Get all rows of HTML table
	 * @param table Katalon test object represent for HTML table
	 * @param outerTagName outer tag name of TR tag, usually is TBODY
	 * @return All rows inside HTML table
	 */
	@Keyword
	def List<WebElement> getHtmlTableRows(TestObject table, String outerTagName) {
		WebElement mailList = WebUiBuiltInKeywords.findWebElement(table)
		List<WebElement> selectedRows = mailList.findElements(By.xpath("./" + outerTagName + "/tr"))
		return selectedRows
	}

	public static boolean waitForTO(TestObject to) {
		int polling_time = 2
		int timeout = 120
		long time_start = System.currentTimeMillis() / 1000L

		while (!WebUI.verifyElementPresent(to, polling_time, FailureHandling.OPTIONAL)) {
			long current_time = System.currentTimeMillis() / 1000L

			if (current_time > time_start + timeout) {
				KeywordUtil.markFailed('Timeout reached.')
				return false
			}
			WebUI.delay(polling_time)
		}
		return true
	}






	//Wait for some time (set by integer value given in the argument)
	//	@Keyword
	//	public static void waitForXHR(int times) {
	//		for (int i = 0; i<times; i++) {
	//			WebHelper.sleep(200);
	//			try {
	//				WebHelper.waitForXHR();
	//			} catch (Exception ignore){}
	//		}
	//	}


	@Keyword
	public static TestObject getTOwXpath(String xpath) {
		return new TestObject().addProperty('xpath', ConditionType.EQUALS, xpath)
	}


	//Scroll to view element keyword:
	@Keyword
	public static void scrollToView(WebElement el) {
		((JavascriptExecutor) DriverFactory.getWebDriver()).executeScript("arguments[0].scrollIntoViewIfNeeded(true);", el);
		Thread.sleep(500); // Wait for scroll to complete
	}


	//Scroll to bottom of the page
	@Keyword
	public static void scrollToBottomOfPage() {
		((JavascriptExecutor) DriverFactory.getWebDriver()).executeScript("window.scrollTo(0, document.body.scrollHeight)");
		DriverFactory.sleep(500); // Wait for scroll to complete
	}


	//Click element using JavaScript:
	@Keyword
	public static void clickUsingJavaScript(TestObject to) {
		WebElement element = WebUiCommonHelper.findWebElement(to, 10)
		WebUI.executeJavaScript("arguments[0].scrollIntoView(true);", Arrays.asList(element))
		WebUI.executeJavaScript('arguments[0].click()', Arrays.asList(element))
	}

	//Click element using JavaScript:
	@Keyword
	public static void clickUsingJS(TestObject to) {
		WebElement element = WebUiCommonHelper.findWebElement(to, 10)
		WebUI.executeJavaScript("arguments[0].scrollIntoView(true);", Arrays.asList(element))
		WebUI.executeJavaScript('arguments[0].click()', Arrays.asList(element))
	}
	
	//	//Click actions class:
	//	@Keyword
	//	public static void clickActions(WebComponent el) {
	//		Actions action=new Actions(WebHelper.getWebDriver());
	//		action.click(el.getCoreElement()).build().perform();
	//		WebHelper.sleep(500); // Wait for scroll to complete
	//	}






	//Get random Sin number:
	@Keyword
	public static String getSIN() {

		int upperLimit = 9
		int choice = 0
		String sin = ""

		Random rand = new Random()

		for (int cnt = 0; cnt < 8; cnt++) {
			choice = rand.nextInt(upperLimit)
			sin = sin.concat(choice.toString())
		}

		sin = sin.concat(calculateLastDigit(sin))

		return sin
	}




	// get random String:
	@Keyword
	public static String getRandomString(int length) {
		String characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789"
		StringBuilder randomString = new StringBuilder()

		Random random = new Random()

		for (int i = 0; i < length; i++) {
			int index = random.nextInt(characters.length())
			randomString.append(characters.charAt(index))
		}

		return randomString.toString()
	}

	//get random text string:
	@Keyword
	public String generateRandomText(String nameText, int randomAlphabeticLength, int randomNumericLength) {
		String generatetext = (nameText + RandomStringUtils.randomAlphabetic(randomAlphabeticLength) + RandomStringUtils.randomNumeric(randomNumericLength));
		return generatetext;
	}


	//get random email:
	@Keyword
	public static String GenerateRandonEmail() {
		String generateEmail = ("TestEmail" + RandomStringUtils.randomNumeric(4)) + "@email.com";
		return generateEmail;
	}


	// Generate random Date of birth:
	@Keyword
	public static String generateRandomDob() {
		int dd = generateRandomNumber(01, 28);
		int yyyy = generateRandomNumber(1923, 2006);
		int mm = generateRandomNumber(1, 12);
		String month;

		switch (mm) {
			case 1:
				month = "Jan";
				break;
			case 2:
				month = "Feb";
				break;
			case 3:
				month = "Mar";
				break;
			case 4:
				month = "Apr";
				break;
			case 5:
				month = "May";
				break;
			case 6:
				month = "Jun";
				break;
			case 7:
				month = "Jul";
				break;
			case 8:
				month = "Aug";
				break;
			case 9:
				month = "Sep";
				break;
			case 10:
				month = "Oct";
				break;
			case 11:
				month = "Nov";
				break;
			case 12:
				month = "Dec";
				break;
			default:
				month = "Jan";
		}
		String randomDob = (dd + month + yyyy);
		return randomDob;
	}

	//Get random number:
	@Keyword
	public static int generateRandomNumber(int lowerBound, int upperBound) {
		return (lowerBound + (int) Math.round(Math.random()
				* (upperBound - lowerBound)));
	}






















	//####################################
	/** Get RandomMID to use for SamsID.xlsx excel sheet 
	 * @author BarimaMe
	 */
	@Keyword
	public static String randomMID(String pathname, int maxAttempts, String primaryAlternateId) throws IOException {
		println("Start randomMID")
		File file = new File(pathname);

		// Open workbook
		FileInputStream inputStream = new FileInputStream(file);
		XSSFWorkbook workbook = new XSSFWorkbook(inputStream);
		def sheet = workbook.getSheetAt(0)
		def row = sheet.getRow(0)
		def cell = row.getCell(0)
		Random rand = new Random();
		int randomAttempts = 0;

		try {
			while (randomAttempts < maxAttempts) {
				int random = rand.nextInt(10)
				println("Random: " + random);
				println ("Value: " + (sheet.getRow(random).getCell(0).toString()) + " " + (sheet.getRow(random).getCell(1).toString()))

				if (sheet.getRow(random).getCell(0).toString().equals("Used")) {
					println("Row " + random + " is Used");
					continue;
				}

				if (sheet.getRow(random).getCell(2).toString().equals("Not used")) {
					println("Row " + random + " is not used, setting 'Used'");
					sheet.getRow(random).createCell(2).setCellValue("Used");
					primaryAlternateId = sheet.getRow(random).getCell(0)
					FileOutputStream fos = new FileOutputStream(file);
					workbook.write(fos);
					println ("This value $random is being used")
					return primaryAlternateId

				}

				randomAttempts++;
			}

			// Handle the case where no unused random number is found
			println("Unable to find an unused random number within " + maxAttempts + " attempts.");
			return null;  // You may choose to throw an exception here if needed

		} catch (Exception e) {

			e.printStackTrace();
			throw e;
		} finally {
			workbook.close();
		}
	}









	@Keyword
	public static Long randomMID1(String pathname, int maxAttempts) throws IOException {
		println("Start randomMID")
		File file = new File(pathname);

		// Open workbook
		FileInputStream inputStream = new FileInputStream(file);
		XSSFWorkbook workbook = new XSSFWorkbook(inputStream);
		XSSFSheet sheet = workbook.getSheet("MID");
		DataFormatter dataFormatter = new DataFormatter();

		Random rand = new Random();
		int randomAttempts = 0;

		try {
			int maxRow = sheet.getLastRowNum();

			while (randomAttempts < maxAttempts) {
				int random = rand.nextInt(maxRow + 1); // Adjust to include the last row
				println("Random: " + random);

				if (random >= sheet.getPhysicalNumberOfRows() || sheet.getRow(random) == null) {
					println("Row " + random + " is null or out of range");
					continue;
				}

				if (sheet.getRow(random).getCell(1) == null) {
					println("Row " + random + " is not used, setting 'Used'");
					sheet.getRow(random).createCell(1).setCellValue("Used");
					FileOutputStream fos = new FileOutputStream(file);
					workbook.write(fos);

					// Check if the cell contains numeric data before attempting to convert
					if (sheet.getRow(random).getCell(0).getCellType() == CellType.NUMERIC) {
						Double numericValue = sheet.getRow(random).getCell(0).getNumericCellValue();
						Long v = numericValue.longValue();
						println("Generated random MID: " + v);

						// Print the retrieved value on the screen
						println("Retrieved value from the cell: " + v);

						return v;
					} else {
						// Handle the case where the cell does not contain numeric data
						println("Cell does not contain numeric data");
					}
				}

				randomAttempts++;
			}

			// Handle the case where no unused random number is found
			println("Unable to find an unused random number within " + maxAttempts + " attempts.");
			return null;  // You may choose to throw an exception here if needed
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		} finally {
			workbook.close();
		}
	}



	//####################################











	//####################################

	//Calculate last digit
	private static String calculateLastDigit(String partSin) {
		int test = 0
		int total = 0
		def value = ""

		for (int pos = 0; pos < partSin.length(); pos++) {
			value = partSin.substring(pos, pos + 1)

			switch (pos) {
				case 0: case 2: case 4: case 6:
				// since strings start count at 0, not 1, these are odds
					total += Integer.parseInt(value)

					break

				case 1: case 3: case 5: case 7:
				// since strings start count at 0, not 1, these are evens
					test = Integer.parseInt(value) * 2
					test = (test > 9) ? test - 9 : test
					total += test

					break
			}
		}
		// if resultant here is zero, then make it 10 so final below is zero
		test = ((total % 10) == 0) ? 10 : (total % 10)

		def finalRef = 10 - test

		return finalRef.toString()
	}

	/** 
	 * Read Yaml config file */
	@Keyword
	public static Map<String, Object> readYAMLConfig(String yamlFilePath) {
		try {
			def yaml = new Yaml()
			def yamlData = yaml.load(new File(yamlFilePath).text)
			return yamlData
		} catch (Exception e) {
			KeywordUtil.markFailed("Failed to read YAML config file: " + e.getMessage())
			return [:]
		}
	}


	/** Read Yaml specific value */	
	/* Read a specific key from a YAML config file */
	@Keyword
	public static Object readYAMLConfigValue(String yamlFilePath, String key) {
		try {
			def yaml = new Yaml()
			def yamlData = yaml.load(new File(yamlFilePath).text)

			if (yamlData.containsKey(key)) {
				return yamlData[key]
			} else {
				KeywordUtil.markFailed("Key '" + key + "' not found in the YAML config file.")
				return null
			}
		} catch (Exception e) {
			KeywordUtil.markFailed("Failed to read YAML config file: " + e.getMessage())
			return null
		}
	}





	/**
	 * Update a specific key in a YAML file.
	 * @param configPath The path to the YAML file.
	 * @param keyToUpdate The key to update.
	 * @param newValue The new value for the key.
	 */
	@Keyword
	def updateYamlKey(String configPath, keyToUpdate, newValue) {
		// Read the existing YAML data from the file
		def file = new File(configPath)
		def existingData = [:]
		if (file.exists()) {
			def yaml = new Yaml()
			existingData = yaml.load(file.text)
		}

		// Update the specific key in the existing data
		existingData[keyToUpdate] = newValue

		// Create a Yaml object with options
		def yamlOptions = new DumperOptions()
		yamlOptions.setDefaultFlowStyle(DumperOptions.FlowStyle.BLOCK)
		def yaml = new Yaml(yamlOptions)

		// Convert the updated data to YAML format
		def yamlData = yaml.dump(existingData)

		// Write the updated YAML data back to the file
		file.text = yamlData
	}

	/** Example usage:
	 * def configPath = Paths.get(RunConfiguration.getProjectDir(), 'config.yaml').toString()
	 * def keyToUpdate = 'lastName'
	 * def newValue = 'NewLastName'
	 * updateYamlKey(configPath, keyToUpdate, newValue)
	 */


	/**
	 * Write data to a YAML file.
	 * @param configPath The path to the YAML file.
	 * @param dataToWrite The data to write to the YAML file.
	 */
	@Keyword
	def writeToYaml(String configPath, dataToWrite) {
		// Create a Yaml object with options
		def yamlOptions = new DumperOptions()
		yamlOptions.setDefaultFlowStyle(DumperOptions.FlowStyle.BLOCK)
		def yaml = new Yaml(yamlOptions)

		// Convert the data to YAML format
		def yamlData = yaml.dump(dataToWrite)

		// Write the YAML data back to the file
		def file = new File(configPath)
		file.text = yamlData
	}

	/** Example usage:
	 def configPath = Paths.get(RunConfiguration.getProjectDir(), 'config.yaml').toString()
	 def newData = [lastName: 'NewLastName']
	 writeToYaml(configPath, newData)
	 In this modified method:
	 writeToYaml takes two parameters: configPath (the path to the YAML file) and dataToWrite (the data you want to write to the YAML file).
	 Inside the method, it uses SnakeYAML to convert the dataToWrite to YAML format and then writes the YAML data back to the file specified by configPath.
	 You can call this writeToYaml method with different data as needed to update your config.yaml file.
	 */






	//	@Keyword
	//	public static void appendToYAMLFile(String yamlFilePath, Map<String, Object> dataToAppend) {
	//		// Read the existing YAML data
	//		def existingData = new Yaml().load(new File(yamlFilePath).text)
	//
	//		// Update the existing data with the new data
	//		existingData.putAll(dataToAppend)
	//
	//		// Create DumperOptions to control YAML output
	//		def options = new DumperOptions()
	//		options.setIndent(2) // Set the desired indentation
	//
	//		// Write the updated data back to the YAML file
	//		def updatedYaml = new Yaml(options).dump(existingData)
	//		new File(yamlFilePath).text = updatedYaml
	//	}



	/** Appending data as a new value to .yaml file in project path: */
	@Keyword
	public static void appendToYAMLFile(String yamlFilePath, Map<String, Object> dataToAppend) {
		// Read the existing YAML data
		def existingData = new Yaml().load(new File(yamlFilePath).text)

		// Check if the existing data is null or not a list
		if (existingData == null || existingData.getClass() != ArrayList) {
			existingData = []
		}

		// Append the new data as a new map in the list
		existingData.add(dataToAppend)

		// Create DumperOptions to control YAML output
		def options = new DumperOptions()
		options.setDefaultFlowStyle(DumperOptions.FlowStyle.BLOCK) // Set the flow style to BLOCK

		// Write the updated data back to the YAML file
		def updatedYaml = new Yaml(options).dump(existingData)
		new File(yamlFilePath).text = updatedYaml
	}








	// Following code are set of Functions to generate SIN (8 Chars, not starting with 0 or 8):
	public SinGenerator() {
	}

	public static String GetValidSin() {
		int sin;
		for(sin = GenerateSin(); !SinIsValid(sin); sin = GenerateSin()) {
		}

		return String.valueOf(sin);
	}

	private static int GenerateSin() {
		int[] s = new int[9];
		Random r = new Random();

		int result;
		for(result = 0; result < 9; ++result) {
			s[result] = r.nextInt(10);
		}

		result = 0;
		int offset = 1;

		for(int i = s.length - 1; i >= 0; --i) {
			result += s[i] * offset;
			offset *= 10;
		}

		return result;
	}

	private static boolean SinIsValid(int sin) {
		if (sin >= 0 && sin <= 999999998) {
			int checksum = 0;

			for(int i = 4; i != 0; --i) {
				checksum += sin % 10;
				sin /= 10;
				int addend = 2 * (sin % 10);
				if (addend >= 10) {
					addend -= 9;
				}

				checksum += addend;
				sin /= 10;
			}

			return (checksum + sin) % 10 == 0;
		} else {
			return false;
		}
	}



	/** write to csv file: */
	@Keyword
	public static void writeToCSV(String filePath, String[] rowData) {
		try {
			String data = rowData.join(',') + '\n'
			Files.write(Paths.get(filePath), data.getBytes(), StandardOpenOption.APPEND, StandardOpenOption.CREATE)
		} catch (Exception e) {
			// Handle exceptions, e.g., log an error message
			println("Error writing data to CSV: ${e.message}")
		}
	}



	/** read from csv file: */
	@Keyword
	def readFromCSV(String filePath, List<String[]> data) {
		try {
			new File(filePath).withReader { reader ->
				reader.eachLine { line ->
					// Assuming the CSV file uses a comma as a delimiter
					def rowData = line.split(",")
					data.add(rowData)
				}
			}
		} catch (IOException e) {
			// Handle exceptions, e.g., log an error message
			println("Error reading data from CSV: ${e.message}")
		}
	}

	static void main(String[] args) {
		// Replace 'your_file.csv' with the actual file path
		String filePath = "your_file.csv"

		// Create a list to store the CSV data
		List<String[]> csvData = new ArrayList<>()

		// Create an instance of Helpers
		def helpers = new Helpers()

		// Use readFromCSV() method to read data from the CSV file
		helpers.readFromCSV(filePath, csvData)

		// Now, 'csvData' contains the data from the CSV file
		csvData.each { rowData ->
			// Process each row of data as needed
			rowData.each { value ->
				print("$value ")
			}
			println() // Move to the next line for the next row
		}
	}


	/** Yaml to csv converter 
	 * @author BarimaMe
	 * 
	 * */


	static final String CSV_DELIMITER = ','

	@Keyword
	public void convertYamlToCsv(String yamlFilePath, String csvFilePath) {
		try {
			def yamlContent = new File(yamlFilePath).text
			def yamlData = new Yaml().load(yamlContent)

			if (yamlData instanceof Map) {
				def header = yamlData.keySet().join(CSV_DELIMITER)
				def values = yamlData.values().join(CSV_DELIMITER)

				String csvContentNHeader = "${header}\n${values}\n"
				String csvContent = "${values}\n"

				if (new File(csvFilePath).exists()) {
					Files.write(Paths.get(csvFilePath), csvContent.getBytes(), StandardOpenOption.APPEND)
				} else {
					Files.write(Paths.get(csvFilePath), csvContentNHeader.getBytes(), StandardOpenOption.CREATE)
				}

				println "Conversion successful. CSV file written to: ${csvFilePath}"


			} else {
				println "Invalid YAML format. Expected a map."
			}
		} catch (Exception e) {
			println "Error converting YAML to CSV: ${e.message}"
		}
	}


	//update Global variable in execution profile:
	/** WARNING - Permanently updates a variable in currently used execution profile.<br>
	 * Original value will be replaced with new value and cannot be restored.
	 * @param varName
	 * @param newValue
	 */

	@Keyword
	public static void updateGlobalVariablePermanently(String globalVarName, String newValue) {
		updatePermanently(RunConfiguration.getExecutionProfile(), globalVarName, newValue)
	}

	/** WARNING - Permanently updates a variable in specified execution profile.<br>
	 * Original value will be replaced with new value and cannot be restored.
	 * @param envName
	 * @param varName
	 * @param newValue
	 */

	public static void updatePermanently(String envName, String globalVarName, String newValue ) {
		File inputFile = new File(RunConfiguration.getProjectDir() + "//Profiles//" + envName + ".glbl")
		if(!Files.exists(Paths.get(inputFile.getAbsolutePath()))) {
			KeywordUtil.markFailed("A file with profile was not found - check path: " + inputFile.getAbsolutePath())
		}
		DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance()
		DocumentBuilder builder = factory.newDocumentBuilder()
		Document document = builder.parse(inputFile)

		NodeList elems = document.getDocumentElement().getElementsByTagName("GlobalVariableEntity")
		for(Element elem in elems) {
			if(elem.getElementsByTagName("name").item(0).getTextContent() == globalVarName) {
				elem.getElementsByTagName("initValue").item(0).setTextContent("'" + newValue + "'")
				document.getDocumentElement().normalize()
				Transformer transformer = TransformerFactory.newInstance().newTransformer()
				DOMSource source = new DOMSource(document)
				StreamResult result = new StreamResult(inputFile)
				transformer.setOutputProperty(OutputKeys.INDENT, "yes")
				transformer.transform(source, result)
				return
			}
		}
		KeywordUtil.markWarning("Global variable with name " + globalVarName + " was not found.")
	}

	//@Keyword
	//public static void writeToCSVAppend(String filePath, String[] rowData) {
	//    try {
	//        // Read existing data from CSV (if any)
	//        List<String> lines = Files.readAllLines(Paths.get(filePath))
	//        List<String[]> existingData = lines.collect { it.split(',') }
	//
	//        // Ensure all rows have enough columns
	//        existingData.each { row ->
	//            while (row.size() < rowData.size()) {
	//                row.add('')
	//            }
	//        }
	//
	//        // Add the new row to the existing data
	//        existingData.add(rowData)
	//
	//        // Write the updated data back to the CSV file
	//        String newData = existingData.collect { it.join(',') }.join('\n')
	//        Files.write(Paths.get(filePath), newData.getBytes(), StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING)
	//    } catch (Exception e) {
	//        // Handle exceptions, e.g., log an error message
	//        println("Error writing data to CSV: ${e.message}")
	//    }
	//}


	//	@Keyword
	//public static void processCSV(String sourceFilePath, int rowNumber, int columnNumber) {
	//    try {
	//        // Read data from the source CSV file
	//        List<String> lines = Files.readAllLines(Paths.get(sourceFilePath))
	//        List<String[]> data = lines.collect { it.split(',') }
	//
	//        // Get the value from the specified cell
	//        String cellValue = data[rowNumber - 1][columnNumber - 1]
	//
	//        // Modify the data in the list (for example, set the cell value to an empty string)
	//        data[rowNumber - 1][columnNumber - 1] = ""
	//
	//        // Write the modified data to a new CSV file
	//        String destinationFilePath = "Data Files/modifiedData.csv"
	//        Files.write(Paths.get(destinationFilePath), data.collect { it.join(',') }.join('\n').getBytes(), StandardOpenOption.CREATE)
	//
	//        // Optionally, you can write the extracted cell value to a new CSV file if needed
	//        // String valueFilePath = "Data Files/extractedValue.csv"
	//        // String[] valueRowData = [cellValue]
	//        // writeToCSV(valueFilePath, valueRowData)
	//
	//    } catch (Exception e) {
	//        // Handle exceptions, e.g., log an error message
	//        println("Error processing CSV: ${e.message}")
	//    }
	//  }

	//	}



}













