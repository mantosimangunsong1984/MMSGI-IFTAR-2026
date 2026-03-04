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

WebUI.click(findTestObject('Invitation/span_Invitation'))

WebUI.click(findTestObject('Invitation/button_New_inv'))

WebUI.setText(findTestObject('Invitation/Nik'), '10203073')

WebUI.setText(findTestObject('Invitation/Fullname'), 'Manto')

WebUI.setText(findTestObject('Invitation/Email'), 'manto.manto@yopmail.com')

WebUI.setText(findTestObject('Invitation/Whatsapp_No'), '81287842107')

WebUI.setText(findTestObject('Invitation/Company_name'), 'MMSGI')

WebUI.setText(findTestObject('Invitation/Page_MMSGI Iftar 2026 - Admin Dashboard/input_Form Add Invitation_bus_no'), 'MMSGI')

WebUI.selectOptionByLabel(findTestObject('Invitation/Page_MMSGI Iftar 2026 - Admin Dashboard/select_Internal'), 'Panitia', 
    false)

WebUI.click(findTestObject('Invitation/Page_MMSGI Iftar 2026 - Admin Dashboard/button_Save'))

WebUI.delay(2)

WebUI.takeFullPageScreenshot()

WebUI.closeBrowser()

