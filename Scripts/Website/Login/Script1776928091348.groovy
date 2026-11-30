import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.configuration.RunConfiguration as RunConfiguration
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.context.TestSuiteContext as TestSuiteContext
import com.kms.katalon.core.context.TestCaseContext as TestCaseContext
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys

WebUI.waitForElementVisible(findTestObject('WEB/Web_Sign-in/icon_Account'), 2)

WebUI.click(findTestObject('WEB/Web_Sign-in/icon_Account'))

WebUI.waitForElementVisible(findTestObject('WEB/Web_Sign-in/menu_Signin'), 2)

WebUI.click(findTestObject('WEB/Web_Sign-in/menu_Signin'))

WebUI.delay(2)

WebUI.click(findTestObject('WEB/Web_Sign-in/textbox_LoginEmailSĐT'))

WebUI.setText(findTestObject('WEB/Web_Sign-in/textbox_LoginEmailSĐT'), Login_Email_UAT)

WebUI.click(findTestObject('WEB/Web_Sign-in/textbox_LoginPassword'))

WebUI.setText(findTestObject('WEB/Web_Sign-in/textbox_LoginPassword'), Login_Password)

WebUI.click(findTestObject('WEB/Web_Sign-in/btn_Login'))

