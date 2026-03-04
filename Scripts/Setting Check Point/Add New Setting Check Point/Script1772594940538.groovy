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

WebUI.callTestCase(findTestCase('Login/Login_Positive'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('Setting Check Point/Page_MMSGI Iftar 2026 - Admin Dashboard/span_Setting Check Point'))

WebUI.click(findTestObject('Setting Check Point/Page_MMSGI Iftar 2026 - Admin Dashboard/button_New Location'))

WebUI.setText(findTestObject('Setting Check Point/Page_MMSGI Iftar 2026 - Admin Dashboard/input_Location Name_location_name'), 
    'Check Out Testing')

WebUI.selectOptionByLabel(findTestObject('Setting Check Point/Page_MMSGI Iftar 2026 - Admin Dashboard/select_Status'), 'Inactive', 
    false)

WebUI.setText(findTestObject('Setting Check Point/Page_MMSGI Iftar 2026 - Admin Dashboard/textarea_Notes_notes'), 'For Testing Purposes')

WebUI.click(findTestObject('Setting Check Point/Page_MMSGI Iftar 2026 - Admin Dashboard/button_Save-Add-Loc'))

WebUI.delay(2)

WebUI.takeFullPageScreenshot()

WebUI.closeBrowser()

