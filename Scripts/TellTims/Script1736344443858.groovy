import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.keyword.excel.ExcelKeywords as ExcelKeywords

import static helpers.Helpers.*

import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys

import org.openqa.selenium.JavascriptExecutor as JavascriptExecutor
import org.openqa.selenium.By as By
import org.openqa.selenium.WebElement as WebElement

import com.kms.katalon.keyword.excel.ExcelKeywords as ExcelKeywords
import com.kms.katalon.core.configuration.RunConfiguration



//Opening TellTims:
WebUI.openBrowser("https://Telltims.ca")

WebUI.maximizeWindow()

TestObject to

to = findTestObject('Object Repository/Page_TellTims Canada Survey/input_Welcome to the Tell Tims Survey_QRQID9TEXT')


//def variables: 
def survey_number = survey_number

excel_path = "Data Files/survey_numbers.xlsx"
data = findTestData("Data Files/survey_numbers (1)")

WebUI.comment("$data")

println data

def int dataExcelRow = data.getRowNumbers()

println "Total number of rows: $dataExcelRow"

def workbook = ExcelKeywords.getWorkbook("${RunConfiguration.projectDir}/Data Files/survey_numbers.xlsx")

def sheet = ExcelKeywords.getExcelSheet(workbook, 'sheet1')






WebUI.setText(to, survey_number)

to_NextButton = findTestObject('Object Repository/Page_TellTims Canada Survey/input_Welcome to the Tell Tims Survey_NextButton')

WebUI.click(to_NextButton)

to = findTestObject('Object Repository/Page_TellTims Canada Survey/label_Yes')

WebUI.waitForElementClickable(to, 5)

WebUI.click(to)

WebUI.click(to_NextButton)

to_Satisfied = findTestObject('Object Repository/Page_TellTims Canada Survey/label_Satisfied1')

WebUI.click(to_Satisfied)

WebUI.click(to_NextButton)

to_textarea =  findTestObject('Object Repository/Page_TellTims Canada Survey/textarea_What could we have done better to improve your experience_QRQID80TEXT')

WebUI.click(to_textarea)

WebUI.setText(to_textarea, 'MahJabeen is the best customer service rep there. please improve others to be more like her')

WebUI.click(to_NextButton)

to = findTestObject('Object Repository/Page_TellTims Canada Survey/label_Carry-Out')

WebUI.click(to)

WebUI.click(to_NextButton)

to = findTestObject('Object Repository/Page_TellTims Canada Survey/label_Front counter')

WebUI.click(to)

WebUI.click(to_NextButton)

to = findTestObject('Object Repository/Page_TellTims Canada Survey/label_Beverage only')

WebUI.click(to)

WebUI.click(to_NextButton)

//click radio buttons: 
to = findTestObject('Object Repository/Page_TellTims Canada Survey/td_Satisfied_1')

WebUI.click(to)

to = findTestObject('Object Repository/Page_TellTims Canada Survey/td_Satisfied2')

WebUI.click(to)

to = findTestObject('Object Repository/Page_TellTims Canada Survey/td_Satisfied3')

WebUI.click(to)

to = findTestObject('Object Repository/Page_TellTims Canada Survey/td_Satisfied4')

WebUI.click(to)

to = findTestObject('Object Repository/Page_TellTims Canada Survey/td_Satisfied5')

WebUI.click(to)

to = findTestObject('Object Repository/Page_TellTims Canada Survey/td_Satisfied_6')

WebUI.click(to)

WebUI.click(to_NextButton)

WebUI.waitForElementPresent(to_NextButton, 5)

to = findTestObject('Object Repository/Page_TellTims Canada Survey/input_The following questions will help us better understand your experience_NextButton')


//to = findTestObject('Object Repository/Common/element_by_xpath', [('xpath') : '//*[@id="NextButton"]'])

WebUI.click(to)

//washroom?
to = findTestObject('Object Repository/Page_TellTims Canada Survey/label_No1 Problem')

WebUI.waitForElementPresent(to, 5)

WebUI.scrollToElement(to, 2)

WebUI.click(to)

WebUI.delay(2)

WebUI.click(to_NextButton)

//likely1,2
to = findTestObject('Object Repository/Page_TellTims Canada Survey/td_Likely1')

WebUI.delay(2)
WebUI.waitForElementClickable(to, 30)

WebUI.click(to)

to = findTestObject('Object Repository/Page_TellTims Canada Survey/td_Likely2')

WebUI.delay(2)
WebUI.waitForElementClickable(to, 30)

WebUI.click(to)

WebUI.click(to_NextButton)

to = findTestObject('Object Repository/Page_TellTims Canada Survey/label_No1 Problem')

WebUI.delay(2)
WebUI.waitForElementClickable(to, 30)

WebUI.click(to)	

WebUI.click(to_NextButton)

to = findTestObject('Object Repository/Page_TellTims Canada Survey/label_No2 retail merchandise')

WebUI.delay(2)
WebUI.waitForElementClickable(to, 30)

WebUI.click(to)

WebUI.click(to_NextButton)

to = findTestObject('Object Repository/Page_TellTims Canada Survey/label_No3_Teams Rewards')

WebUI.delay(2)
WebUI.waitForElementClickable(to, 30)

WebUI.click(to)

WebUI.click(to_NextButton)

to = findTestObject('Object Repository/Page_TellTims Canada Survey/label_Hot Beverage (e.g., Latte, Cappuccino, etc.)')

WebUI.delay(2)
WebUI.waitForElementClickable(to, 30)

WebUI.click(to)

WebUI.click(to_NextButton)

to = findTestObject('Object Repository/Page_TellTims Canada Survey/label_Original Blend')

WebUI.delay(2)
WebUI.waitForElementClickable(to, 30)

WebUI.click(to)

WebUI.click(to_NextButton)

to = findTestObject('Object Repository/Page_TellTims Canada Survey/label_Satisfied2')

WebUI.delay(2)
WebUI.waitForElementClickable(to, 30)

WebUI.click(to)

WebUI.click(to_NextButton)

//click radio buttons
findTestObject('Object Repository/Page_TellTims Canada Survey/Page_TellTims Canada Survey/td_Satisfied_appearance')

to = findTestObject('Object Repository/Page_TellTims Canada Survey/Page_TellTims Canada Survey/td_Satisfied_appearance')

WebUI.click(to)

to = findTestObject('Object Repository/Page_TellTims Canada Survey/Page_TellTims Canada Survey/td_Satisfied_flavor')

WebUI.click(to)

to = findTestObject('Object Repository/Page_TellTims Canada Survey/Page_TellTims Canada Survey/td_Satisfied_packaging')

WebUI.click(to)

to = findTestObject('Object Repository/Page_TellTims Canada Survey/Page_TellTims Canada Survey/td_Satisfied_portion')

WebUI.click(to)

to = findTestObject('Object Repository/Page_TellTims Canada Survey/Page_TellTims Canada Survey/td_Satisfied_quality')

WebUI.click(to)

to = findTestObject('Object Repository/Page_TellTims Canada Survey/Page_TellTims Canada Survey/td_Satisfied_taste')

WebUI.click(to)

to = findTestObject('Object Repository/Page_TellTims Canada Survey/Page_TellTims Canada Survey/td_Satisfied_temperature')

WebUI.click(to)

to = findTestObject('Object Repository/Page_TellTims Canada Survey/Page_TellTims Canada Survey/td_Satisfied_value')

WebUI.delay(2)
WebUI.waitForElementClickable(to, 30)

WebUI.click(to)

to = findTestObject('Object Repository/Page_TellTims Canada Survey/input_Highly Dissatisfied_NextButton')

WebUI.delay(2)
WebUI.waitForElementClickable(to, 30)

WebUI.click(to)

to = findTestObject('Object Repository/Page_TellTims Canada Survey/label_Likely')

WebUI.click(to)

to = findTestObject('Object Repository/Page_TellTims Canada Survey/input_Not At All Likely_NextButton')

WebUI.click(to)

to = findTestObject('Object Repository/Page_TellTims Canada Survey/textarea_What could we have done better to improve the Original Blend_QRQID79TEXT')

WebUI.click(to)

WebUI.setText(to, 'NA')

to = findTestObject('Object Repository/Page_TellTims Canada Survey/input_What could we have done better to improve the Original Blend_NextButton')

WebUI.click(to)


//get validation code: 
xpath = '//*[@id="__next"]/div/main/iframe'
to = findTestObject('Object Repository/Common/element_by_xpath', [('xpath') : xpath])

WebUI.switchToDefaultContent()
WebUI.switchToFrame(to, 5)

xpath = '/html/body/div[3]/div/form/div/div[2]/div[2]/div[3]/div[1]/div/strong[1]'

to = findTestObject('Object Repository/Common/element_by_xpath', [('xpath') : xpath])

WebUI.waitForElementPresent(to, 10)

String validation_code = WebUI.getText(to)

println validation_code

WebUI.comment("$validation_code")

WebUI.delay(60)
















