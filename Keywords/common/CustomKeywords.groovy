package common

import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase

import org.openqa.selenium.JavascriptExecutor

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webui.driver.DriverFactory
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import org.openqa.selenium.By
import org.openqa.selenium.WebElement
import org.openqa.selenium.interactions.Actions




public class CustomKeywords {

	@Keyword
	public static void clickSearchButton(String txt) {
		TestObject to
		to = findTestObject('Object Repository/Common/element_by_id', [('id_text'): txt])
		WebUI.waitForElementPresent(to, 360)
		WebUI.click(to)
		WebUI.waitForPageLoad(360)
	}


	@Keyword
	public static void clickButton(String txt) {
		TestObject to
		to = findTestObject('Object Repository/Common/button_normalize', [('button_text') : txt])
		WebUI.waitForElementPresent(to, 360)
		WebUI.click(to)
		WebUI.waitForPageLoad(360)
	}

	@Keyword
	public static void clickProceedButton(String txt, String xpath) {
		/** Click on "Proceed" button and check if "required field" radio option exists: */
		clickButton('Proceed to next step')
		WebUI.waitForPageLoad(30)

		while (WebUI.verifyTextPresent(txt, false, FailureHandling.OPTIONAL) == true) {
			//			xpath = "//span[contains(text(), 'Required Field')]/../..//following-sibling::*/div/input"
			TestObject to
			to = findTestObject('Object Repository/Common/element_by_xpath', [('xpath') : xpath])
			WebUI.click(to)
			clickButton('Proceed to next step')
			WebUI.waitForPageLoad(30)
		}
	}


	@Keyword
	public static void scrollToBottomOfPage() {
		((JavascriptExecutor) DriverFactory.getWebDriver()).executeScript("window.scrollTo(0, document.body.scrollHeight)");
		// Optionally, you can add a wait here if needed.
	}


	/**
	 * 
	 * @param xpath (String) the Xpath selector used to find target element
	 * @return (TestObject) the constructed TestObject
	 */

	@Keyword
	public TestObject makeXpathTO(String xpath) {
		TestObject to = new TestObject()
		to.addProperty("xpath", ConditionType.EQUALS, xpath)
		return to
	}

	/** Right click action */

	@Keyword
	def rightClick(String locator) {
		WebElement element = WebUI.findTestObject(locator)
		Actions actions = new Actions(DriverFactory.getWebDriver())
		actions.contextClick(element).build().perform()
	}





	//	/** Click and wait until element appears */
	//	@Keyword
	//	def static void clickAndWaitForElement(TestObject element, String elementText, int waitTime) {
	//		while (true) {
	//			WebUI.click(element)
	//			WebUI.delay(waitTime)
	//			String expectedText = WebUI.getText(element, FailureHandling.OPTIONAL)
	//			if (expectedText == elementText ) {
	//				return // Element found, exit the loop
	//			}
	//		}
	//	}


}











