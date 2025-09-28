package learning.excel;

import static io.restassured.RestAssured.given;

import java.util.HashMap;
import java.util.Map;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;

public class LibraryAPIExcelRead {

	@Test
	public void runTestLibrary() {
		// http://216.10.245.166/Library/Addbook.php
		String requestBody = "{\r\n\"name\":\"Making India Awesome\",\r\n\"isbn\":\"nfb2025\",\r\n\"aisle\":\"2016\",\r\n\"author\":\"Chetan Bhagat\"\r\n}";
		RestAssured.baseURI = "http://216.10.245.166";
		String response = given().header("Content-Type", "application/json").body(requestBody).when()
				.post("/Library/Addbook.php").then().assertThat().statusCode(200).extract().response().asString();
		System.out.println(response);
		JsonPath json = new JsonPath(response);
		String bookID = json.getString("ID");
		System.out.println(bookID);
		deleteBook(bookID);
	}

	@Test
	public void convertHashMapToJSON() {
		Map<String, Object> map = new HashMap<>();
		map.put("name", "Making Chennai Awesome");
		map.put("isbn", "chn2025");
		map.put("aisle", "2025");
		map.put("author", "Ravi Ram");

		RestAssured.baseURI = "http://216.10.245.166";
		String response = given().contentType(ContentType.JSON).body(map).when().post("/Library/Addbook.php").then()
				.assertThat().statusCode(200).extract().response().asString();
		JsonPath json = new JsonPath(response);
		String bookID = json.getString("ID");
		System.out.println(bookID);
		deleteBook(bookID);

	}

	public void deleteBook(String bookid) {
		Map<String, Object> map = new HashMap<>();
		map.put("ID", bookid);

		RestAssured.baseURI = "http://216.10.245.166";
		String response = given().header("Content-Type", "application/json").body(map).when()
				.post("/Library/DeleteBook.php").then().assertThat().statusCode(200).extract().response().asString();
		JsonPath json = new JsonPath(response);
		System.out.println(bookid + " => " + json.getString("msg"));
	}

	@Test
	public void addBookthroughExcel() {
		Map<String, String> map = new HashMap<>();
		map = ReadExcelData.fetchTestData("RestAssured", "TC_01_AddBook");
		RestAssured.baseURI = "http://216.10.245.166";
		String response = given().header("Content-Type", "application/json").body(map).when()
				.post("/Library/Addbook.php").then().assertThat().statusCode(200).extract().response().asString();
		JsonPath json = new JsonPath(response);
		String bookID = json.getString("ID");
		System.out.println("Excel read Data Book id: " + bookID);
		deleteBook(bookID);

	}

}
