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

WebUI.click(findTestObject('Roles/Page_MMSGI Iftar 2026 - Admin Dashboard/span_Roles'))

WebUI.click(findTestObject('Roles/Page_MMSGI Iftar 2026 - Admin Dashboard/button_New'))

WebUI.setText(findTestObject('Roles/Page_MMSGI Iftar 2026 - Admin Dashboard/input_Form Add Roles_roles'), 'HR Team')

WebUI.setText(findTestObject('Roles/Page_MMSGI Iftar 2026 - Admin Dashboard/input_Form Add Roles_desc'), 'For checking Data Only')

WebUI.selectOptionByLabel(findTestObject('Roles/Page_MMSGI Iftar 2026 - Admin Dashboard/select_Active'), 'Active', false)

WebUI.click(findTestObject('Roles/Page_MMSGI Iftar 2026 - Admin Dashboard/button_Save'))

WebUI.delay(2)

WebUI.click(findTestObject('Roles/Page_MMSGI Iftar 2026 - Admin Dashboard/label_Map Menu'))

WebUI.delay(2)

WebUI.takeFullPageScreenshot()

WebUI.closeBrowser()

