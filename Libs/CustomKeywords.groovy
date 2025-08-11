
/**
 * This class is generated automatically by Katalon Studio and should not be modified or deleted.
 */

import java.lang.String

import com.kms.katalon.core.testobject.TestObject

import groovy.lang.Closure

import org.openqa.selenium.Keys

import org.openqa.selenium.WebElement

import java.util.Map

import java.util.List



def static "common.CustomKeywords.clickSearchButton"(
    	String txt	) {
    (new common.CustomKeywords()).clickSearchButton(
        	txt)
}


def static "common.CustomKeywords.clickButton"(
    	String txt	) {
    (new common.CustomKeywords()).clickButton(
        	txt)
}


def static "common.CustomKeywords.clickProceedButton"(
    	String txt	
     , 	String xpath	) {
    (new common.CustomKeywords()).clickProceedButton(
        	txt
         , 	xpath)
}


def static "common.CustomKeywords.scrollToBottomOfPage"() {
    (new common.CustomKeywords()).scrollToBottomOfPage()
}

 /**
	 * 
	 * @param xpath (String) the Xpath selector used to find target element
	 * @return (TestObject) the constructed TestObject
	 */ 
def static "common.CustomKeywords.makeXpathTO"(
    	String xpath	) {
    (new common.CustomKeywords()).makeXpathTO(
        	xpath)
}

 /** Right click action */ 
def static "common.CustomKeywords.rightClick"(
    	String locator	) {
    (new common.CustomKeywords()).rightClick(
        	locator)
}

 /**
	 * Send request and verify status code
	 * @param request request object, must be an instance of RequestObject
	 * @param expectedStatusCode
	 * @return a boolean to indicate whether the response status code equals the expected one
	 */ 
def static "api.API.verifyStatusCode"(
    	TestObject request	
     , 	int expectedStatusCode	) {
    (new api.API()).verifyStatusCode(
        	request
         , 	expectedStatusCode)
}

 /**
	 * Add Header basic authorization field,
	 * this field value is Base64 encoded token from user name and password
	 * @param request object, must be an instance of RequestObject
	 * @param username username
	 * @param password password
	 * @return the original request object with basic authorization header field added
	 */ 
def static "api.API.addBasicAuthorizationProperty"(
    	TestObject request	
     , 	String username	
     , 	String password	) {
    (new api.API()).addBasicAuthorizationProperty(
        	request
         , 	username
         , 	password)
}

 /** Getting today's date *
	 * 
	 * @author BarimaMe
	 *
	 */ 
def static "api.API.setTodayDate"() {
    (new api.API()).setTodayDate()
}

 /** set future date, one day ahead of current date
	 * @author BarimaMe
	 */ 
def static "api.API.setFutureDate"() {
    (new api.API()).setFutureDate()
}

 /** set future date, with hours difference (Daylight saving) for timestamp verification
	 * @author BarimaMe
	 */ 
def static "api.API.setFutureDateTime"(
    	int noOfDays	
     , 	int hrs_difference	) {
    (new api.API()).setFutureDateTime(
        	noOfDays
         , 	hrs_difference)
}

 /** Getting today's date and time *
	 *
	 * @author BarimaMe
	 *
	 */ 
def static "api.API.setTodayDateTime"() {
    (new api.API()).setTodayDateTime()
}

 /** Getting yesterday's date and time *
	 *
	 * @author BarimaMe
	 *
	 */ 
def static "api.API.setEarlierDateTime"() {
    (new api.API()).setEarlierDateTime()
}

 /** function to get jsonData and caReferenceNumber as parameters from response and return corresponding clientReferenceNumber *
	 * 
	 * @param jsonData
	 * @param caReferenceNumber
	 * @return
	 */ 
def static "api.API.findClientReferenceNumber"(
    	Object jsonData	
     , 	Object caReferenceNumber	) {
    (new api.API()).findClientReferenceNumber(
        	jsonData
         , 	caReferenceNumber)
}

 /**
	 * Refresh browser
	 */ 
def static "helpers.Helpers.refreshBrowser"() {
    (new helpers.Helpers()).refreshBrowser()
}

 /**
	 * Click element
	 * @param to Katalon test object
	 */ 
def static "helpers.Helpers.clickElement"(
    	TestObject to	) {
    (new helpers.Helpers()).clickElement(
        	to)
}

 /** Custom wait for Element
	 * 
	 */ 
def static "helpers.Helpers.waitForElement"(
    	String xpath	) {
    (new helpers.Helpers()).waitForElement(
        	xpath)
}

 /** Custom wait for TestObject TO
	 * 
	 */ 
def static "helpers.Helpers.waitForTestObject"(
    	TestObject to	) {
    (new helpers.Helpers()).waitForTestObject(
        	to)
}


def static "helpers.Helpers.checkErrorMessages"(
    	String errorXpath	) {
    (new helpers.Helpers()).checkErrorMessages(
        	errorXpath)
}


def static "helpers.Helpers.checkErrorMessages"() {
    (new helpers.Helpers()).checkErrorMessages()
}


def static "helpers.Helpers.c_click"(
    	TestObject to	
     , 	int timeOut	) {
    (new helpers.Helpers()).c_click(
        	to
         , 	timeOut)
}


def static "helpers.Helpers.c_click"(
    	TestObject to	) {
    (new helpers.Helpers()).c_click(
        	to)
}


def static "helpers.Helpers.customStep"(
    	String description	
     , 	Closure action	) {
    (new helpers.Helpers()).customStep(
        	description
         , 	action)
}


def static "helpers.Helpers.pressCustomKey"(
    	Keys key	) {
    (new helpers.Helpers()).pressCustomKey(
        	key)
}


def static "helpers.Helpers.getElementsByXPath"(
    	String xpath	) {
    (new helpers.Helpers()).getElementsByXPath(
        	xpath)
}


def static "helpers.Helpers.getTextFromElements"(
    	String xpath	) {
    (new helpers.Helpers()).getTextFromElements(
        	xpath)
}


def static "helpers.Helpers.openTab"(
    	String tabName	
     , 	boolean contains	) {
    (new helpers.Helpers()).openTab(
        	tabName
         , 	contains)
}


def static "helpers.Helpers.openTab"(
    	String tabName	) {
    (new helpers.Helpers()).openTab(
        	tabName)
}


def static "helpers.Helpers.closeTab"(
    	String tabName	
     , 	boolean contains	) {
    (new helpers.Helpers()).closeTab(
        	tabName
         , 	contains)
}


def static "helpers.Helpers.closeTab"(
    	String tabName	) {
    (new helpers.Helpers()).closeTab(
        	tabName)
}

 /** Click and wait until element appears
	 *
	 *  */ 
def static "helpers.Helpers.clickAndWaitForElementText"(
    	TestObject to	
     , 	TestObject to1	
     , 	String expectedText	
     , 	int delay	
     , 	int maxAttempts	) {
    (new helpers.Helpers()).clickAndWaitForElementText(
        	to
         , 	to1
         , 	expectedText
         , 	delay
         , 	maxAttempts)
}

 /**
	 * Get all rows of HTML table
	 * @param table Katalon test object represent for HTML table
	 * @param outerTagName outer tag name of TR tag, usually is TBODY
	 * @return All rows inside HTML table
	 */ 
def static "helpers.Helpers.getHtmlTableRows"(
    	TestObject table	
     , 	String outerTagName	) {
    (new helpers.Helpers()).getHtmlTableRows(
        	table
         , 	outerTagName)
}


def static "helpers.Helpers.getTOwXpath"(
    	String xpath	) {
    (new helpers.Helpers()).getTOwXpath(
        	xpath)
}


def static "helpers.Helpers.scrollToView"(
    	WebElement el	) {
    (new helpers.Helpers()).scrollToView(
        	el)
}


def static "helpers.Helpers.scrollToBottomOfPage"() {
    (new helpers.Helpers()).scrollToBottomOfPage()
}


def static "helpers.Helpers.clickUsingJavaScript"(
    	TestObject to	) {
    (new helpers.Helpers()).clickUsingJavaScript(
        	to)
}


def static "helpers.Helpers.clickUsingJS"(
    	TestObject to	) {
    (new helpers.Helpers()).clickUsingJS(
        	to)
}


def static "helpers.Helpers.getSIN"() {
    (new helpers.Helpers()).getSIN()
}


def static "helpers.Helpers.getRandomString"(
    	int length	) {
    (new helpers.Helpers()).getRandomString(
        	length)
}


def static "helpers.Helpers.generateRandomText"(
    	String nameText	
     , 	int randomAlphabeticLength	
     , 	int randomNumericLength	) {
    (new helpers.Helpers()).generateRandomText(
        	nameText
         , 	randomAlphabeticLength
         , 	randomNumericLength)
}


def static "helpers.Helpers.GenerateRandonEmail"() {
    (new helpers.Helpers()).GenerateRandonEmail()
}


def static "helpers.Helpers.generateRandomDob"() {
    (new helpers.Helpers()).generateRandomDob()
}


def static "helpers.Helpers.generateRandomNumber"(
    	int lowerBound	
     , 	int upperBound	) {
    (new helpers.Helpers()).generateRandomNumber(
        	lowerBound
         , 	upperBound)
}

 /** Get RandomMID to use for SamsID.xlsx excel sheet 
	 * @author BarimaMe
	 */ 
def static "helpers.Helpers.randomMID"(
    	String pathname	
     , 	int maxAttempts	
     , 	String primaryAlternateId	) {
    (new helpers.Helpers()).randomMID(
        	pathname
         , 	maxAttempts
         , 	primaryAlternateId)
}


def static "helpers.Helpers.randomMID1"(
    	String pathname	
     , 	int maxAttempts	) {
    (new helpers.Helpers()).randomMID1(
        	pathname
         , 	maxAttempts)
}

 /** 
	 * Read Yaml config file */ 
def static "helpers.Helpers.readYAMLConfig"(
    	String yamlFilePath	) {
    (new helpers.Helpers()).readYAMLConfig(
        	yamlFilePath)
}

 /** Read Yaml specific value */ 
def static "helpers.Helpers.readYAMLConfigValue"(
    	String yamlFilePath	
     , 	String key	) {
    (new helpers.Helpers()).readYAMLConfigValue(
        	yamlFilePath
         , 	key)
}

 /**
	 * Update a specific key in a YAML file.
	 * @param configPath The path to the YAML file.
	 * @param keyToUpdate The key to update.
	 * @param newValue The new value for the key.
	 */ 
def static "helpers.Helpers.updateYamlKey"(
    	String configPath	
     , 	Object keyToUpdate	
     , 	Object newValue	) {
    (new helpers.Helpers()).updateYamlKey(
        	configPath
         , 	keyToUpdate
         , 	newValue)
}

 /**
	 * Write data to a YAML file.
	 * @param configPath The path to the YAML file.
	 * @param dataToWrite The data to write to the YAML file.
	 */ 
def static "helpers.Helpers.writeToYaml"(
    	String configPath	
     , 	Object dataToWrite	) {
    (new helpers.Helpers()).writeToYaml(
        	configPath
         , 	dataToWrite)
}

 /** Appending data as a new value to .yaml file in project path: */ 
def static "helpers.Helpers.appendToYAMLFile"(
    	String yamlFilePath	
     , 	java.util.Map<String, java.lang.Object> dataToAppend	) {
    (new helpers.Helpers()).appendToYAMLFile(
        	yamlFilePath
         , 	dataToAppend)
}

 /** write to csv file: */ 
def static "helpers.Helpers.writeToCSV"(
    	String filePath	
     , 	String[] rowData	) {
    (new helpers.Helpers()).writeToCSV(
        	filePath
         , 	rowData)
}

 /** read from csv file: */ 
def static "helpers.Helpers.readFromCSV"(
    	String filePath	
     , 	java.util.List<String[]> data	) {
    (new helpers.Helpers()).readFromCSV(
        	filePath
         , 	data)
}


def static "helpers.Helpers.convertYamlToCsv"(
    	String yamlFilePath	
     , 	String csvFilePath	) {
    (new helpers.Helpers()).convertYamlToCsv(
        	yamlFilePath
         , 	csvFilePath)
}

 /** WARNING - Permanently updates a variable in currently used execution profile.<br>
	 * Original value will be replaced with new value and cannot be restored.
	 * @param varName
	 * @param newValue
	 */ 
def static "helpers.Helpers.updateGlobalVariablePermanently"(
    	String globalVarName	
     , 	String newValue	) {
    (new helpers.Helpers()).updateGlobalVariablePermanently(
        	globalVarName
         , 	newValue)
}
