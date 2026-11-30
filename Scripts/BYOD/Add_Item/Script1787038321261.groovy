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

//khai báo tìm kiếm món:
String ObjectSearch = "//p[normalize-space()='Tìm kiếm']"
TestObject Search = new TestObject("ObjectSearch")
Search.addProperty("xpath", com.kms.katalon.core.testobject.ConditionType.EQUALS, ObjectSearch)
WebUI.click(Search)

//khai báo search món:
String ObjectSearchBar = "//input[@type='search']"
TestObject SearchBar = new TestObject("ObjectSearchBar")
SearchBar.addProperty("xpath", com.kms.katalon.core.testobject.ConditionType.EQUALS, ObjectSearchBar)
WebUI.click(SearchBar)

WebUI.setText(SearchBar, 'Deal Nóng 70% (Cỡ Vừa)')
WebUI.sendKeys(SearchBar, Keys.chord(Keys.ENTER))

//chọn DEAL NONG 70% (CỠ VỪA)
String ObjectDEALNONG70 = "//div[@id='FF48']"
TestObject DEALNONG70 = new TestObject("ObjectDEALNONG70")
DEALNONG70.addProperty("xpath", com.kms.katalon.core.testobject.ConditionType.EQUALS, ObjectDEALNONG70)
WebUI.waitForElementNotVisible(findTestObject('WEB/LoadingFullPage'),10)
WebUI.waitForElementClickable(DEALNONG70, 5)
WebUI.click(DEALNONG70)
WebUI.delay(3)

// nhấn Get Start trên detail page của combo
String ButtonGetStart = "//button[contains(@class, 'bg-primary') and contains(@class, 'fixed')]"
TestObject GetStart = new TestObject("ButtonGetStart")
GetStart.addProperty("xpath", com.kms.katalon.core.testobject.ConditionType.EQUALS, ButtonGetStart)
WebUI.waitForElementClickable(GetStart, 5)
WebUI.click(GetStart)

//Chọn Pizza 1
	//chọn bánh
	String ObjectPizza1 = "(//div[contains(@class, 'style_iconBottomRight')])[1]"
	TestObject Pizza1 = new TestObject("ObjectPizza1")
	Pizza1.addProperty("xpath", com.kms.katalon.core.testobject.ConditionType.EQUALS, ObjectPizza1)
	WebUI.waitForElementClickable(Pizza1, 5)
	WebUI.click(Pizza1)
		//chọn đế bánh ở step 1
		String ObjectCrustStepPizza = "//button[.//p[text()='Thêm vào giỏ hàng']]"
		TestObject CrustStepPizza = new TestObject("ObjectCrustStepPizza")
		CrustStepPizza.addProperty("xpath", com.kms.katalon.core.testobject.ConditionType.EQUALS, ObjectCrustStepPizza)
		WebUI.waitForElementClickable(CrustStepPizza, 5)
		WebUI.click(CrustStepPizza)

	//Continue qua step 2
TestObject Continue = findTestObject('WEB/Web_Order/Combo/buttonContinueOnCombo')
WebUI.waitForElementClickable(Continue, 10)
WebUI.click(Continue)

//Step 2 trong Combo
	String ObjectDrink1 = "//h6[text()='Pepsi Lon 320ml']"
	TestObject Drink1 = new TestObject("ObjectDrink1")
	Drink1.addProperty("xpath", com.kms.katalon.core.testobject.ConditionType.EQUALS, ObjectDrink1)
	WebUI.waitForElementClickable(Drink1, 5)
	WebUI.click(Drink1)
	
	String ObjectDrink2 = "//h6[text()='Pepsi No Calories Lon 320ml']"
	TestObject Drink2 = new TestObject("ObjectDrink2")
	Drink2.addProperty("xpath", com.kms.katalon.core.testobject.ConditionType.EQUALS, ObjectDrink2)
	WebUI.waitForElementClickable(Drink2, 5)
	WebUI.click(Drink2)
	
//click Continue
WebUI.waitForElementClickable(Continue, 10)
WebUI.click(Continue)

//Step 3 trong combo
	WebUI.waitForElementClickable(Pizza1, 5)
	WebUI.click(Pizza1)
		//chọn đế bánh
		WebUI.waitForElementClickable(CrustStepPizza, 5)
		WebUI.click(CrustStepPizza)

//click Continue
WebUI.waitForElementClickable(Continue, 10)
WebUI.click(Continue)

//Step Add-on
println("Nhập lựa chọn (1, 2, 3): ")
def input1 = System.in.newReader().readLine()
int choice1 = input1.toInteger()
//khai báo item AddOn - item đầu trên danh sách add-on
String ObjectAddOn1 = "(//div[contains(@class, 'styleAddOn_icon')])[1]"
TestObject AddOn1 = new TestObject("ObjectAddOn1")
AddOn1.addProperty("xpath", com.kms.katalon.core.testobject.ConditionType.EQUALS, ObjectAddOn1)
//khai báo item AddOn - item thứ 2 trong danh sách add-on
String ObjectAddOn2 = "(//div[contains(@class, 'styleAddOn_icon')])[3]"
TestObject AddOn2 = new TestObject("ObjectAddOn2")
AddOn2.addProperty("xpath", com.kms.katalon.core.testobject.ConditionType.EQUALS, ObjectAddOn2)
//khai báo button Skip Add-on
String ObjectSkipAddOn = "//button[contains(., 'Bỏ qua ưu đãi')]"
TestObject SkipAddOn = new TestObject("ObjectSkipAddOn")
SkipAddOn.addProperty("xpath", com.kms.katalon.core.testobject.ConditionType.EQUALS, ObjectSkipAddOn)

switch (choice1) {
	case 1:
		println("Bỏ qua Add-on")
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

try {
    WebUI.waitForElementNotVisible(findTestObject('WEB/LoadingFullPage'), 10)
} catch (Exception e) {
    // Loading đã biến mất quá nhanh làm hỏng reference, có thể bỏ qua
}

//Add Pizza vào giỏ hàng
WebUI.waitForElementClickable(findTestObject('WEB/Web_Order/Pizza/btn_OpenPizzaDetailPage'), 10)
WebUI.click(findTestObject('WEB/Web_Order/Pizza/btn_OpenPizzaDetailPage'))
WebUI.waitForElementVisible(findTestObject('WEB/Web_Order/Pizza/btn_AddPizza'), 2)
WebUI.click(findTestObject('WEB/Web_Order/Pizza/btn_AddPizza'))
WebUI.delay(5)

// Add combo member price vào giỏ hàng
WebUI.setText(SearchBar, 'Combo Đại Sứ Ăn Ngon')
WebUI.sendKeys(SearchBar, Keys.chord(Keys.ENTER))

//chọn combo Member Price Đại sứ ăn ngon
String ObjectLA474 = "//div[@id='LA474']//img[@alt='Combo Đại Sứ Ăn Ngon']"
TestObject LA474 = new TestObject ("ObjectLA474")
LA474.addProperty("xpath", com.kms.katalon.core.testobject.ConditionType.EQUALS, ObjectLA474)
WebUI.waitForElementNotVisible(findTestObject('WEB/LoadingFullPage'),5)
WebUI.waitForElementClickable(LA474, 5)
WebUI.click(LA474)
WebUI.delay(3)

// nhấn Get Start trên detail page của combo
WebUI.waitForElementClickable(GetStart, 5)
WebUI.click(GetStart)

//Step 1 trong Combo
	//chọn PIZZA
	String ObjectPizzaStep1 = "(//div[contains(@class, 'style_itemContent')])[1]//h6"
	TestObject StepPizza = new TestObject("ObjectPizzaStep1")
	StepPizza.addProperty("xpath", com.kms.katalon.core.testobject.ConditionType.EQUALS, ObjectPizzaStep1)
	WebUI.waitForElementClickable(StepPizza, 5)
	WebUI.click(StepPizza)
		//chọn đế bánh
		WebUI.waitForElementClickable(CrustStepPizza, 5)
		WebUI.click(CrustStepPizza)

	//Continue qua step 2
WebUI.waitForElementClickable(Continue, 10)
WebUI.click(Continue)

//Step 2 trong Combo
	WebUI.waitForElementClickable(StepPizza, 5)
	WebUI.click(StepPizza)
		//chọn đế bánh
		WebUI.waitForElementClickable(CrustStepPizza, 5)
		WebUI.click(CrustStepPizza)
	
//click Continue
WebUI.waitForElementClickable(Continue, 10)
WebUI.click(Continue)

//Step chọn nước
	WebUI.waitForElementClickable(Drink1, 5)
	WebUI.click(Drink1)
	//click Continue
	WebUI.waitForElementClickable(Continue, 10)
	WebUI.click(Continue)

//Step Add-on
println("Nhập lựa chọn (1, 2, 3): ")
def input2 = System.in.newReader().readLine()
int choice2 = input2.toInteger()

switch (choice2) {
	case 1:
		println("Bỏ qua Add-on")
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
WebUI.waitForElementVisible(AddCombo, 5)
WebUI.click(AddCombo)

