package learning.OAuth2_0;

import static io.restassured.RestAssured.given;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.restassured.parsing.Parser;
import io.restassured.path.json.JsonPath;

public class OAuthTest {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		String url = "https://accounts.google.com/o/oauth2/v2/auth?scope=https://www.googleapis.com/auth/userinfo.email&auth_url=https://accounts.google.com/o/oauth2/v2/auth&client_id=692183103107-p0m7ent2hk7suguv4vq22hjcfhcr43pj.apps.googleusercontent.com&response_type=code&redirect_uri=https://rahulshettyacademy.com/getCourse.php";
		driver.get(url);
		driver.findElement(By.cssSelector("input[type='email']")).sendKeys("deva19900202@gmail.com");
		driver.findElement(By.xpath("//span[text()='Next']/ancestor::button")).click();
		Wait<WebDriver> wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("input[type='password']")));
		driver.findElement(By.cssSelector("input[type='password']")).sendKeys("Deva@02021990");
		driver.findElement(By.xpath("//span[text()='Next']/ancestor::div[@id='passwordNext']//child::button")).click();
		//wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Continue']/parent::button")))
	//			.click();
		Thread.sleep(3000);
		String codeURL = driver.getCurrentUrl();
		System.out.println(codeURL);
		driver.quit();
		String code = codeURL.split("code=")[1].split("&scope")[0];
		System.out.println("Code Value is==> " + code);

		String accessTokenResponse = given().urlEncodingEnabled(false).queryParams("code", code)
				.queryParams("client_id", "692183103107-p0m7ent2hk7suguv4vq22hjcfhcr43pj.apps.googleusercontent.com")
				.queryParams("client_secret", "erZOWM9g3UtwNRj340YYaK_W")
				.queryParams("redirect_uri", "https://rahulshettyacademy.com/getCourse.php")
				.queryParams("grant_type", "authorization_code").when().log().all()
				.post("https://www.googleapis.com/oauth2/v4/token").asString();
		JsonPath jsonPath = new JsonPath(accessTokenResponse);
		String accessToken = jsonPath.getString("access_token");
		System.out.println("Acess Token:==>"+accessToken);

		String response = given().contentType("application/json").queryParams("access_token", accessToken).expect().defaultParser(Parser.JSON).when()
				.get("https://rahulshettyacademy.com/getCourse.php").asString();
		System.out.println("Response====>" + response);

	}

}
