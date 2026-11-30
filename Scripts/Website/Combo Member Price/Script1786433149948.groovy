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

WebUI.openBrowser('')
WebUI.maximizeWindow()
WebUI.navigateToUrl('https://uatred.pizzahut.vn/')
boolean isA = WebUI.verifyElementPresent(findTestObject('WEB/textbox_PasswordUAT'), 5, FailureHandling.OPTIONAL)
// Nếu có ràng buộc nhập mật khẩu để vào site UAT
if (isA) {
	// Tìm textbox Password truy cập site UAT
	WebUI.click(findTestObject('WEB/textbox_PasswordUAT'))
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
def inputLocalize = System.in.newReader().readLine()
int choiceLocalize = inputLocalize.toInteger()

switch (choiceLocalize) {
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

//Order
	//khai báo icon Search
		String ObjectSearch = "//button[.//span[contains(@class,'headerSearchGlyph')]]"
		TestObject Search = new TestObject("ObjectSearch")
		Search.addProperty("xpath", com.kms.katalon.core.testobject.ConditionType.EQUALS, ObjectSearch)
	//khai báo text box Search món:
		String ObjectSearchBar = "//input[@type='search']"
		TestObject SearchBar = new TestObject("ObjectSearchBar")
		SearchBar.addProperty("xpath", com.kms.katalon.core.testobject.ConditionType.EQUALS, ObjectSearchBar)

// Khởi tạo
int itemCount = 0
int maxItems = 10

// Theo dõi đã chọn đủ 3 loại chưa
boolean comboSelected = false
boolean pizzaSelected = false
boolean foodSelected = false

// Danh sách loại sản phẩm
def categories = ["Combo", "Pizza", "Food"]

// Vòng lặp chính
while (!(comboSelected && pizzaSelected && foodSelected)
		&& itemCount < maxItems) {

	// Chọn loại sản phẩm tiếp theo
	String category = categories[itemCount % 3]

	println("Đang chọn: " + category)

	switch (category) {

		case "Combo":
			WebUI.click(Search)
			WebUI.click(SearchBar)//search item
			//khai báo món muốn chọn
			println("Chọn Combo thêm vào giỏ hàng: ")
			def inputCombo = System.in.newReader().readLine()
			String choiceCombo = inputCombo
			println(choiceCombo)
			WebUI.setText(SearchBar, inputCombo)
			WebUI.sendKeys(SearchBar, Keys.chord(Keys.ENTER))

		// Click Thêm vào giỏ hàng
			//WebUI.click Thêm vào giỏ hàng

		// Nếu click không phát sinh exception thì đánh dấu true
			comboSelected = true

			//println("Đã click Add to Cart của Combo thành công")
			break
		case "Pizza":
			try {
				WebUI.click(Search)
				WebUI.click(SearchBar) // Search item
				// Khai báo món muốn chọn
				WebUI.sendKeys(SearchBar, Keys.chord(Keys.CONTROL, 'a'))
				WebUI.sendKeys(SearchBar, Keys.chord(Keys.DELETE))
				println("Chọn Pizza thêm vào giỏ hàng: ")
				def inputPizza = System.in.newReader().readLine()
				String choicePizza = inputPizza
				println(choicePizza)
				WebUI.setText(SearchBar, inputPizza)
				WebUI.sendKeys(SearchBar, Keys.chord(Keys.ENTER))
				WebUI.waitForElementClickable(findTestObject('WEB/Web_Order/Pizza/btn_OpenPizzaDetailPage'),10)// Chờ đến khi clickable
				WebUI.click(findTestObject('WEB/Web_Order/Pizza/btn_OpenPizzaDetailPage')) // Nhấn chọn Pizza
				WebUI.waitForElementVisible(findTestObject('WEB/Web_Order/Pizza/btn_AddPizza'), 10) // Chờ button Thêm vào giỏ hàng hiển thị
				WebUI.click(findTestObject('WEB/Web_Order/Pizza/btn_AddPizza')) // Thêm Pizza vào giỏ hàng
				WebUI.delay(5)
				// Nếu không có lỗi ở các bước trên
				pizzaSelected = true
				println("Pizza đã được click Add to Cart thành công")
				} catch (Exception e) {
					pizzaSelected = false
					println("Lỗi khi chọn Pizza: " + e.getMessage())}
				break

		case "Food":

			// TODO: Thao tác chọn Food của bạn
			// WebUI.click(findTestObject('Object Repository/Food'))

			//foodSelected = true
			break
	}

	// Tăng số lượng item đã chọn
	itemCount++

	println("Số item đã chọn: " + itemCount)
}

println("Đã dừng vòng lặp")

if (comboSelected && pizzaSelected && foodSelected) {
	println("Đã chọn đủ 3 loại sản phẩm")
} else {
	println("Đã đạt giới hạn 10 items nhưng chưa đủ 3 loại")
}




