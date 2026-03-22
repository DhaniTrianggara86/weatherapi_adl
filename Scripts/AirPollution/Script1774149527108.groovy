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
import static org.assertj.core.api.Assertions.*
import com.kms.katalon.core.testobject.ResponseObject

// 1. Ambil Respon
ResponseObject response = WS.sendRequest(findTestObject('Object Repository/AirPollutionAPI'))

// 2. Gunakan getHeaderFields() sebagai pengganti getResponseHeaders()
def headers = response.getHeaderFields()

// 3. Validasi Rate Limit (Mindful of Free Tier)
// Cek apakah header tersebut ada
if (headers.containsKey("X-RateLimit-Remaining")) {
    def rateLimitList = headers.get("X-RateLimit-Remaining")
    int remaining = Integer.parseInt(rateLimitList[0])
    
    println(">>> SISA KUOTA API: " + remaining)
    
    // Hentikan test jika kuota habis
    assert remaining > 0 : "EROR: Kuota API Free Tier habis!"
} else {
    println("Header X-RateLimit-Remaining tidak ditemukan, melewati pengecekan kuota.")
}

// 4. Verifikasi Body (Data JSON yang kamu berikan)
WS.verifyElementPropertyValue(response, 'list[0].components.co', 122.56)
WS.verifyElementPropertyValue(response, 'list[0].main.aqi', 1)