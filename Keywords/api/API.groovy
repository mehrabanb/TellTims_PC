package api
import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.checkpoint.Checkpoint
import com.kms.katalon.core.checkpoint.CheckpointFactory
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testcase.TestCase
import com.kms.katalon.core.testcase.TestCaseFactory
import com.kms.katalon.core.testdata.TestData
import com.kms.katalon.core.testdata.TestDataFactory
import com.kms.katalon.core.testobject.ObjectRepository
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords

import internal.GlobalVariable

import org.openqa.selenium.WebElement
import org.openqa.selenium.WebDriver
import org.openqa.selenium.By

import com.kms.katalon.core.mobile.keyword.internal.MobileDriverFactory
import com.kms.katalon.core.webui.driver.DriverFactory

import com.kms.katalon.core.testobject.RequestObject
import com.kms.katalon.core.testobject.ResponseObject
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.testobject.TestObjectProperty

import com.kms.katalon.core.mobile.helper.MobileElementCommonHelper
import com.kms.katalon.core.util.KeywordUtil

import com.kms.katalon.core.webui.exception.WebElementNotFoundException
import groovy.json.JsonBuilder
import groovy.json.JsonSlurper

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Calendar


class API {
	/**
	 * Send request and verify status code
	 * @param request request object, must be an instance of RequestObject
	 * @param expectedStatusCode
	 * @return a boolean to indicate whether the response status code equals the expected one
	 */
	@Keyword
	def verifyStatusCode(TestObject request, int expectedStatusCode) {
		if (request instanceof RequestObject) {
			RequestObject requestObject = (RequestObject) request
			ResponseObject response = WSBuiltInKeywords.sendRequest(requestObject)
			if (response.getStatusCode() == expectedStatusCode) {
				KeywordUtil.markPassed("Response status codes match")
			} else {
				KeywordUtil.markFailed("Response status code not match. Expected: " +
						expectedStatusCode + " - Actual: " + response.getStatusCode() )
			}
		} else {
			KeywordUtil.markFailed(request.getObjectId() + " is not a RequestObject")
		}
	}

	/**
	 * Add Header basic authorization field,
	 * this field value is Base64 encoded token from user name and password
	 * @param request object, must be an instance of RequestObject
	 * @param username username
	 * @param password password
	 * @return the original request object with basic authorization header field added
	 */
	@Keyword
	def addBasicAuthorizationProperty(TestObject request, String username, String password) {
		if (request instanceof RequestObject) {
			String authorizationValue = username + ":" + password
			authorizationValue = "Basic " + authorizationValue.bytes.encodeBase64().toString()

			// Find available basic authorization field and change its value to the new one, if any
			List<TestObjectProperty> headerProperties = request.getHttpHeaderProperties()
			boolean fieldExist = false
			for (int i = 0; i < headerProperties.size(); i++) {
				TestObjectProperty headerField = headerProperties.get(i)
				if (headerField.getName().equals('Authorization')) {
					KeywordUtil.logInfo("Found existent basic authorization field. Replacing its value.")
					headerField.setValue(authorizationValue)
					fieldExist = true
					break
				}
			}

			if (!fieldExist) {
				TestObjectProperty authorizationProperty = new TestObjectProperty("Authorization",
						ConditionType.EQUALS, authorizationValue, true)
				headerProperties.add(authorizationProperty)
			}
			KeywordUtil.markPassed("Basic authorization field has been added to request header")
		} else {
			KeywordUtil.markFailed(request.getObjectId() + "is not a RequestObject")
		}
		return request
	}

	/** Getting today's date *
	 * 
	 * @author BarimaMe
	 *
	 */
	@Keyword
	def static String setTodayDate() {
		Date currentDate = new Date()
		SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd")
		String todayDate = dateFormat.format(currentDate)
		println("Today's Date: " + todayDate)
		return todayDate
	}

	/** set future date, one day ahead of current date
	 * @author BarimaMe
	 */
	@Keyword
	def static String setFutureDate() {
		Date currentDate = new Date()
		Calendar calendar = Calendar.getInstance()
		calendar.setTime(currentDate)
		calendar.add(Calendar.DATE, 1) // Add 1 day to the current date
		Date futureDate = calendar.getTime()
		SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd")
		String futureDateStr = dateFormat.format(futureDate)
		println("Future Date (1 day ahead): " + futureDateStr)
		return futureDateStr
	}



	/** set future date, with hours difference (Daylight saving) for timestamp verification
	 * @author BarimaMe
	 */
	@Keyword
	def static String setFutureDateTime(int noOfDays, int hrs_difference) {
		Date fDate = new Date() + noOfDays
		String timezoneOffset = String.format("%+03d:00", hrs_difference)
		SimpleDateFormat dateFormat = new SimpleDateFormat('yyyy-MM-dd\'T\'10:10:10.000')
		String futureDateTime = dateFormat.format(fDate) + timezoneOffset
		println ("Future DateTime: " + futureDateTime)
		return futureDateTime
	}

	/** Getting today's date and time *
	 *
	 * @author BarimaMe
	 *
	 */
	@Keyword
	def static String setTodayDateTime() {
		Date currentDateTime = new Date()
		SimpleDateFormat dateFormat = new SimpleDateFormat('yyyy-MM-dd\'T\'HH:mm:ss.SSSXXX')
		String todayDateTime = dateFormat.format(currentDateTime)
		println("Today's DateTime: " + todayDateTime)
		return todayDateTime
	}

	/** Getting yesterday's date and time *
	 *
	 * @author BarimaMe
	 *
	 */
	@Keyword
	def static String setEarlierDateTime() {
		Date currentDate = new Date()
		// Subtract one day
		Date EarlierDate = new Date(currentDate.time - (5 * 60 * 60 * 1000))
		SimpleDateFormat dateFormat = new SimpleDateFormat('yyyy-MM-dd\'T\'HH:mm:ss.SSSXXX')
		String EarlierDateTime = dateFormat.format(EarlierDate)
		println("Earlier DateTime: " + EarlierDateTime)
		return EarlierDateTime
	}



	/** function to get jsonData and caReferenceNumber as parameters from response and return corresponding clientReferenceNumber *
	 * 
	 * @param jsonData
	 * @param caReferenceNumber
	 * @return
	 */
	@Keyword
	def findClientReferenceNumber(jsonData, caReferenceNumber) {
		def slurper = new JsonSlurper()
		def data = slurper.parseText(jsonData)

		def eapDetails = data.eapDetails.find { it.caReferenceNumber == caReferenceNumber }
		return eapDetails ? eapDetails.clientReferenceNumber : null
	}



	//	/** converts bocks of data with [] to json format {}
	//	 *
	//	 *
	//	 * */
	//	@Keyword
	//	def convertToNestedJson(data) {
	//		def convertedData = [:]
	//
	//		data.each { key, value ->
	//			if (value instanceof Map) {
	//				convertedData[key] = convertToNestedJson(value)
	//			} else if (value instanceof List) {
	//				convertedData[key] = value.collect {
	//					if (it instanceof Map) {
	//						convertToNestedJson(it)
	//					} else {
	//						it
	//					}
	//				}
	//			} else {
	//				convertedData[key] = value != null ? value.toString() : null
	//			}
	//		}
	//
	//		return new JsonBuilder(convertedData).toPrettyString()
	//	}


}