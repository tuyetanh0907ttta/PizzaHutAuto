import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.checkpoint.CheckpointFactory as CheckpointFactory
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testcase.TestCaseFactory as TestCaseFactory
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testdata.TestDataFactory as TestDataFactory
import com.kms.katalon.core.testobject.ObjectRepository as ObjectRepository
import com.kms.katalon.core.testobject.TestObject as TestObject

import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile

import internal.GlobalVariable as GlobalVariable

import com.kms.katalon.core.annotation.SetUp
import com.kms.katalon.core.annotation.SetupTestCase
import com.kms.katalon.core.annotation.TearDown
import com.kms.katalon.core.annotation.TearDownTestCase
import org.openqa.selenium.Keys

/**
 * Some methods below are samples for using SetUp/TearDown in a test suite.
 */

/**
 * Setup test suite environment.
 */
@SetUp // Please change skipped to be false to activate this method.
def setUp() {
    WebUI.openBrowser('')
    WebUI.maximizeWindow()
    WebUI.navigateToUrl('https://uatred.pizzahut.vn/')
	boolean isA = WebUI.verifyElementPresent(findTestObject('WEB/textbox_PasswordUAT'), 5, FailureHandling.OPTIONAL)
	// Nếu có ràng buộc nhập mật khẩu để vào site UAT
	if (isA) {
		// Tìm textbox Password truy cập site UAT
		//WebUI.click(findTestObject('WEB/textbox_PasswordUAT'))
		//Nhập Password là ngày hôm nay
		def today = new Date().format('ddMMyy')
		WebUI.setText(findTestObject('WEB/textbox_PasswordUAT'), today)
		// Click button Đăng nhập để vào site UAT
		WebUI.click(findTestObject('WEB/Web_Menupage/btn_PasswordUAT'))
	}
    WebUI.waitForPageLoad(10)
	// Nếu có First popup -> thực hiện đóng popup
	boolean isB = WebUI.verifyElementPresent(findTestObject('WEB/Web_Menupage/btn_Close_popupFirstTime'), 5, FailureHandling.OPTIONAL)
	if (isB) {
		WebUI.click(findTestObject('WEB/Web_Menupage/btn_Close_popupFirstTime'))}
	WebUI.delay(5)
	
	WebUI.click(findTestObject('WEB/Web_Localize/btn_Where are you'))
	
	println("Nhập lựa chọn (1 hoặc 2): ")
	def input = System.in.newReader().readLine()
	int choice = input.toInteger()
	
	switch (choice) {
		case 1:
			println("Localize Delivery")
			WebUI.click(findTestObject('WEB/Web_Localize/textbox_MyLocation'))
			WebUI.setText(findTestObject('WEB/Web_Localize/textbox_MyLocation'), 'Pizza Hut Phan Xích Long')
			WebUI.waitForElementVisible(findTestObject('WEB/Web_Localize/Select first location'), 2)
			WebUI.click(findTestObject('WEB/Web_Localize/Select first location'))
			WebUI.click(findTestObject('WEB/Web_Localize/btn_StartOrdering'))
			break
		case 2:
			println("Localize Take Away")
			WebUI.click(findTestObject('WEB/Web_Localize/Select Take Away'))
			WebUI.click(findTestObject('WEB/Web_Localize/dropdownlist_City'))
			WebUI.click(findTestObject('WEB/Web_Localize/Search_CityDistrict'))
			WebUI.setText(findTestObject('WEB/Web_Localize/Search_CityDistrict'), 'Ho Chi Minh')
			WebUI.click(findTestObject('WEB/Web_Localize/Choose_City'))
			WebUI.click(findTestObject('WEB/Web_Localize/dropdownlist_District'))
			WebUI.setText(findTestObject('WEB/Web_Localize/Search_CityDistrict'), 'Tân Bình')
			WebUI.click(findTestObject('WEB/Web_Localize/Choose_District'))
			WebUI.waitForElementClickable(findTestObject('WEB/Web_Localize/TakeAway_Apply'),2)
			WebUI.click(findTestObject('WEB/Web_Localize/TakeAway_Apply'))
			WebUI.waitForElementVisible(findTestObject('WEB/Web_Localize/TakeAway_SelectStore'), 2)//chạy trên PRO thì chỉnh lại Object thành ID = D916
			WebUI.click(findTestObject('WEB/Web_Localize/TakeAway_SelectStore'))
			WebUI.waitForElementClickable(findTestObject('WEB/Web_Localize/btn_StartOrdering'),2)
			WebUI.click(findTestObject('WEB/Web_Localize/btn_StartOrdering'))
			break
		default:
			println("Không hợp lệ")
	}
	WebUI.delay(2)
	
	//nếu trong thời gian Pre-order
	boolean isD = WebUI.verifyElementPresent(findTestObject('WEB/popup_PreOrder'), 2, FailureHandling.OPTIONAL)
	if (isD) {
		WebUI.click(findTestObject('WEB/Web_Menupage/btn_ConfirmPreOrder'))}
	WebUI.delay(5)
}

/**
 * Clean test suites environment.
 */
@TearDown // Please change skipped to be false to activate this method.
def tearDown() {
	WebUI.delay(2)
	
	WebUI.click(findTestObject('WEB/Web_CheckOut/btn_CheckOut'))
	
	WebUI.delay(5)
	
	//Nếu order trong thời gian không thể chọn HẸN GIỜ GIAO
	boolean isC = WebUI.verifyElementPresent(findTestObject('WEB/Web_CheckOut/It is temporarily not possible to preselect a delivery time'), 5, FailureHandling.OPTIONAL)
	if (isC) {
		String dynamicXpath1 = "//button[.//span[normalize-space()='Xác nhận']]"
		TestObject myNewObject1 = new TestObject("dynamicObject1")
		myNewObject1.addProperty("xpath", com.kms.katalon.core.testobject.ConditionType.EQUALS, dynamicXpath1)
		WebUI.click(myNewObject1)}
	
	//Nhập Họ tên
	TestObject FullName = findTestObject('WEB/Web_CheckOut/textbox_FullName')
	WebUI.waitForElementClickable(FullName, 2)
	WebUI.click(FullName)
	WebUI.sendKeys(FullName, Keys.chord(Keys.CONTROL, 'a'))
	WebUI.sendKeys(FullName, Keys.chord(Keys.DELETE))
	WebUI.setText(FullName, 'Automation Testing OverviewFlow')
	
	//Nhập SĐT
	TestObject PhoneNumber = findTestObject('WEB/Web_CheckOut/textbox_SĐT')
	WebUI.waitForElementClickable(PhoneNumber, 2)
	WebUI.click(PhoneNumber)
	WebUI.sendKeys(PhoneNumber, Keys.chord(Keys.CONTROL, 'a'))
	WebUI.sendKeys(PhoneNumber, Keys.chord(Keys.DELETE))
	WebUI.setText(PhoneNumber, '378590697')
	
	//Nhập Email
	TestObject email = findTestObject('WEB/Web_CheckOut/textbox_Email')
	WebUI.waitForElementClickable(email, 10)
	WebUI.click(email)
	WebUI.sendKeys(email, Keys.chord(Keys.CONTROL, 'a'))
	WebUI.sendKeys(email, Keys.chord(Keys.DELETE))
	WebUI.setText(email, 'automationtest@gmail.com')
	
	WebUI.waitForElementClickable(findTestObject('WEB/Web_CheckOut/checkbox_PaymentMethod'), 5)
	WebUI.click(findTestObject('WEB/Web_CheckOut/checkbox_PaymentMethod'))
	
	WebUI.click(findTestObject('WEB/Web_CheckOut/checkbox_Agree_Checkoutpage'))
	
	WebUI.click(findTestObject('WEB/Web_CheckOut/btn_Order'))
}

/**
 * Run before each test case starts.
 */
@SetupTestCase(skipped = true) // Please change skipped to be false to activate this method.
def setupTestCase() {}

/**
 * Run after each test case ends.
 */
@TearDownTestCase(skipped = true) // Please change skipped to be false to activate this method.
def tearDownTestCase() {}

/**
 * References:
 * Groovy tutorial page: http://docs.groovy-lang.org/next/html/documentation/
 */