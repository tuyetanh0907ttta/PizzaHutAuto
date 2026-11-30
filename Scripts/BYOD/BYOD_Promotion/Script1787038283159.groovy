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

import groovy.console.ui.Console
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys
import com.kms.katalon.core.webui.exception.WebElementNotFoundException
import com.kms.katalon.core.logging.KeywordLogger
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.util.KeywordUtil

WebUI.click(findTestObject('WEB/Web_Order/Pizza/btn_OpenPizzaDetailPage'))
WebUI.waitForElementVisible(findTestObject('WEB/Web_Order/Pizza/Pizza_SizeLarge'), 2)
WebUI.click(findTestObject('WEB/Web_Order/Pizza/Pizza_SizeLarge'))
WebUI.click(findTestObject('WEB/Web_Order/Pizza/Button_PlusQuantity'))
WebUI.waitForElementVisible(findTestObject('WEB/Web_Order/Pizza/btn_AddPizza'), 2)
WebUI.click(findTestObject('WEB/Web_Order/Pizza/btn_AddPizza'))

//khai báo Object icon cart trong byod
String ObjectCart = "//button[@aria-label='Open basket']"
TestObject Cart = new TestObject("ObjectCart")
Cart.addProperty("xpath", com.kms.katalon.core.testobject.ConditionType.EQUALS, ObjectCart)
WebUI.waitForElementVisible(Cart, 5)
WebUI.click(Cart)

WebUI.delay(2)

boolean isPopupRecommend = WebUI.verifyElementPresent(findTestObject('WEB/Web_Menupage/btn_DenGioHang'), 5, FailureHandling.OPTIONAL)
if (isPopupRecommend) {
	WebUI.click(findTestObject('WEB/Web_Menupage/btn_DenGioHang'))}
WebUI.delay(2)

WebUI.click(findTestObject('WEB/Web_Order/Voucher_Coupon/OpenPopupVoucher'))

//Apply Gift Coupon
boolean isGiftCoupon = WebUI.verifyElementPresent(findTestObject('WEB/Web_Order/Voucher_Coupon/GiftCouponOnList'), 2, FailureHandling.OPTIONAL)
if (isGiftCoupon) {
	WebUI.click(findTestObject('WEB/Web_Order/Voucher_Coupon/GiftCouponOnList'))
	WebUI.waitForElementVisible(findTestObject('WEB/Web_Order/Voucher_Coupon/AddGiftCouponToBasket'), 2)
	WebUI.click(findTestObject('WEB/Web_Order/Voucher_Coupon/AddGiftCouponToBasket'))
	//khai báo button Xác nhận trên popup Thông báo
	String dynamicXpath1 = "//span[contains(text(), 'Confirm') or contains(text(), 'Xác nhận')]"
	TestObject myNewObject1 = new TestObject("dynamicObject1")
	myNewObject1.addProperty("xpath", com.kms.katalon.core.testobject.ConditionType.EQUALS, dynamicXpath1)
	WebUI.waitForElementVisible(myNewObject1, 5)
	WebUI.click(myNewObject1)}

// Apply Voucher Code
println("Nhập lựa chọn (1, 2): ")
def inputVoucher = System.in.newReader().readLine()
int choiceVoucher = inputVoucher.toInteger()
//khai báo button [Xong] trên popup Voucher
String dynamicXpath5 = "//span[normalize-space()='Xong']/ancestor::button"
TestObject myNewObject5 = new TestObject("dynamicObject5")
myNewObject5.addProperty("xpath", com.kms.katalon.core.testobject.ConditionType.EQUALS, dynamicXpath5)

switch (choiceVoucher) {
	case 1:
		println("Bỏ qua Voucher")
		WebUI.waitForElementVisible(myNewObject5, 5)
		WebUI.click(myNewObject5)
		break
	case 2:
		println("Nhập mã voucher: ")
		def input2 = System.in.newReader().readLine()
	//Khai báo Xpath cho textbox nhập mã voucher
		String dynamicXpath2 = "//input[@placeholder='Nhập mã giảm giá của bạn']"
		TestObject myNewObject2 = new TestObject("dynamicObject2")
		myNewObject2.addProperty("xpath", com.kms.katalon.core.testobject.ConditionType.EQUALS, dynamicXpath2)
		WebUI.click(myNewObject2)
		WebUI.setText((myNewObject2), input2)
	//khai báo Xpath cho button Apply Voucher
		String dynamicXpath3 = "//button[.//p[contains(text(), 'Áp dụng')]]"
		TestObject myNewObject3 = new TestObject("dynamicObject3")
		myNewObject3.addProperty("xpath", com.kms.katalon.core.testobject.ConditionType.EQUALS, dynamicXpath3)
		WebUI.click(myNewObject3)

		WebUI.delay(10)

		//khai báo button Xác nhận trên popup Thông báo
		String dynamicXpath1 = "//span[contains(text(), 'Confirm') or contains(text(), 'Xác nhận')]"
		TestObject myNewObject1 = new TestObject("dynamicObject1")
		myNewObject1.addProperty("xpath", com.kms.katalon.core.testobject.ConditionType.EQUALS, dynamicXpath1)
		WebUI.waitForElementVisible(myNewObject1, 5)
		WebUI.click(myNewObject1)

		//click button [Xong] trên popup Voucher
		WebUI.waitForElementVisible(myNewObject5, 5)
		WebUI.click(myNewObject5)
		break
	default:
		println("Không hợp lệ")}

