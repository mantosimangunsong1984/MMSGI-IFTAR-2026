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

WebUI.openBrowser('')

WebUI.maximizeWindow()

WebUI.navigateToUrl('https://uat-iftar.mmsgroup.co.id/register?token=V01bVbBLIA')

WebUI.selectOptionByLabel(findTestObject('Register/Register MMSGI IFTAR 2026/Page_MMSGI Iftar 2026 - Register/Select--Mr.Ms.Mrs'), 
    'Mr.', false)

WebUI.setText(findTestObject('Register/Register MMSGI IFTAR 2026/Page_MMSGI Iftar 2026 - Register/input_(62) Indonesia_mpnumber'), 
    '81287842107', FailureHandling.STOP_ON_FAILURE)

not_run: WebUI.click(findTestObject('Register/Register MMSGI IFTAR 2026/Page_MMSGI Iftar 2026 - Register/button_Get Your QR Code'))

WebUI.delay(2)

WebUI.takeFullPageScreenshot()

WebUI.closeBrowser()

