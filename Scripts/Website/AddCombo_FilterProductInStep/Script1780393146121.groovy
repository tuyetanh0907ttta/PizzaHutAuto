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

// Nếu có First popup -> thực hiện đóng popup
boolean isB = WebUI.verifyElementPresent(findTestObject('WEB/Web_Menupage/btn_Close_popupFirstTime'), 5, FailureHandling.OPTIONAL)
if (isB) {
    WebUI.click(findTestObject('WEB/Web_Menupage/btn_Close_popupFirstTime'))}

WebUI.delay(5)

//chọn combo Mybox3 - Melts
TestObject Mybox3 = findTestObject('WEB/Web_Order/Combo/ComboMybox1Melts')
WebUI.waitForElementNotVisible(findTestObject('WEB/LoadingFullPage'),10)
WebUI.waitForElementClickable(Mybox3, 5)
WebUI.click(Mybox3)
WebUI.delay(3)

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
		WebUI.click(findTestObject('Select TaKe Away'))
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

// nhấn Get Start trên detail page của combo
String ButtonGetStart = "//button[contains(@class, 'bg-primary') and contains(@class, 'fixed')]"
TestObject GetStart = new TestObject("ButtonGetStart")
GetStart.addProperty("xpath", com.kms.katalon.core.testobject.ConditionType.EQUALS, ButtonGetStart)
WebUI.waitForElementClickable(GetStart, 5)
WebUI.click(GetStart)

//Step 1 trong Combo
	//chọn bánh
String ObjectStep1 = "//h6[text()='Melts Phô Mai 5 Vị (2 pcs)']"
TestObject Step1 = new TestObject("ObjectStep1")
Step1.addProperty("xpath", com.kms.katalon.core.testobject.ConditionType.EQUALS, ObjectStep1)
WebUI.waitForElementClickable(Step1, 5)
WebUI.click(Step1)
		//chọn đế bánh ở step 1
String ObjectCrustStep1 = "//button[.//p[text()='Thêm vào giỏ hàng']]"
TestObject CrustStep1 = new TestObject("ObjectCrustStep1")
CrustStep1.addProperty("xpath", com.kms.katalon.core.testobject.ConditionType.EQUALS, ObjectCrustStep1)
WebUI.waitForElementClickable(CrustStep1, 5)
WebUI.click(CrustStep1)

	//Continue qua step 2
TestObject Continue = findTestObject('WEB/Web_Order/Combo/buttonContinueOnCombo')
WebUI.waitForElementClickable(Continue, 10)
WebUI.click(Continue)

//Step 2 trong Combo
//chọn xốt
String ObjectStep2 = "//h6[text()='Xốt Mù Tạt Mật Ong']"
TestObject Step2 = new TestObject("ObjectStep2")
Step2.addProperty("xpath", com.kms.katalon.core.testobject.ConditionType.EQUALS, ObjectStep2)
WebUI.waitForElementClickable(Step2, 5)
WebUI.click(Step2)
//click Continue
WebUI.waitForElementClickable(Continue, 10)
WebUI.click(Continue)

//Step 3 trong combo
String ObjectStep3 = "//h6[text()='Khoai Tây Chiên']"
TestObject Step3 = new TestObject("ObjectStep3")
Step3.addProperty("xpath", com.kms.katalon.core.testobject.ConditionType.EQUALS, ObjectStep3)
WebUI.waitForElementClickable(Step3, 5)
WebUI.click(Step3)
//click Continue
WebUI.waitForElementClickable(Continue, 10)
WebUI.click(Continue)

//Step 4 trong Combo
String ObjectStep4 = "//h6[text()='Cánh Gà BBQ Múa Lửa Hồng (2 Miếng)']"
TestObject Step4 = new TestObject("ObjectStep4")
Step4.addProperty("xpath", com.kms.katalon.core.testobject.ConditionType.EQUALS, ObjectStep4)
WebUI.waitForElementClickable(Step4, 5)
WebUI.click(Step4)
//click Continue
WebUI.waitForElementClickable(Continue, 10)
WebUI.click(Continue)

//Step 5 trong combo
String ObjectStep5 = "//h6[text()='Aquafina 500ml']"
TestObject Step5 = new TestObject("ObjectStep5")
Step5.addProperty("xpath", com.kms.katalon.core.testobject.ConditionType.EQUALS, ObjectStep5)
WebUI.waitForElementClickable(Step5, 5)
WebUI.click(Step5)
//click Continue
WebUI.waitForElementClickable(Continue, 10)
WebUI.click(Continue)

//Step Add-on
println("Nhập lựa chọn (1, 2, 3): ")
def input1 = System.in.newReader().readLine()
int choice1 = input1.toInteger()
//khai báo item AddOn: "Xà Lách Bơ Xanh Gà Giòn"
String ObjectAddOn1 = "//h6[text()='Xà Lách Bơ Xanh Gà Giòn']"
TestObject AddOn1 = new TestObject("ObjectAddOn1")
AddOn1.addProperty("xpath", com.kms.katalon.core.testobject.ConditionType.EQUALS, ObjectAddOn1)
//khai báo item AddOn: "Xà Lách Cá Ngừ Cải Kale"
String ObjectAddOn2 = "//h6[text()='Xà Lách Cá Ngừ Cải Kale']"
TestObject AddOn2 = new TestObject("ObjectAddOn2")
AddOn2.addProperty("xpath", com.kms.katalon.core.testobject.ConditionType.EQUALS, ObjectAddOn2)

switch (choice1) {
	case 1:
		println("Bỏ qua Add-on")
		String ObjectSkipAddOn = "//button[contains(., 'Bỏ qua ưu đãi')]"
		TestObject SkipAddOn = new TestObject("ObjectSkipAddOn")
		SkipAddOn.addProperty("xpath", com.kms.katalon.core.testobject.ConditionType.EQUALS, ObjectSkipAddOn)
		WebUI.waitForElementClickable(SkipAddOn, 5)
		WebUI.click(SkipAddOn)
		break
	case 2:
		println("Add 1 item Add-on")
		WebUI.waitForElementClickable(AddOn1, 5)
		WebUI.click(AddOn1)
		//click Continue
		WebUI.waitForElementClickable(Continue, 10)
		WebUI.click(Continue)
		break
	case 3:
		println("Add 2 item Add-on")
		WebUI.waitForElementClickable(AddOn1, 5)
		WebUI.click(AddOn1)
		WebUI.delay(2)
		WebUI.waitForElementClickable(AddOn2, 5)
		WebUI.click(AddOn2)
		//click Continue
		WebUI.waitForElementClickable(Continue, 10)
		WebUI.click(Continue)
		break
	default:
		println("Không hợp lệ")}

//Add Combo vào giỏ hàng
String ObjectAddCombo = "//button[contains(., 'Thêm vào giỏ hàng')]"
TestObject AddCombo = new TestObject("ObjectAddCombo")
AddCombo.addProperty("xpath", com.kms.katalon.core.testobject.ConditionType.EQUALS, ObjectAddCombo)
WebUI.waitForElementVisible(AddCombo, 5)
WebUI.click(AddCombo)

WebUI.waitForElementNotVisible(findTestObject('WEB/LoadingFullPage'),10)

//Add Pizza vào giỏ hàng
WebUI.waitForElementClickable(findTestObject('WEB/Web_Order/Pizza/btn_OpenPizzaDetailPage'), 10)
WebUI.click(findTestObject('WEB/Web_Order/Pizza/btn_OpenPizzaDetailPage'))
WebUI.waitForElementVisible(findTestObject('WEB/Web_Order/Pizza/btn_AddPizza'), 2)
WebUI.click(findTestObject('WEB/Web_Order/Pizza/btn_AddPizza'))
WebUI.delay(5)

WebUI.click(findTestObject('WEB/Web_Menupage/btn_IconCart'))

WebUI.click(findTestObject('WEB/Web_Menupage/btn_DenGioHang'))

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

