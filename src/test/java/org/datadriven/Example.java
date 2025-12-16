package org.datadriven;

import java.util.ArrayList;

import org.json.simple.JSONObject;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Example extends BaseClass {

//	@BeforeMethod
//	private void beforeMethod() {
//		requestobject("https://reqres.in/");
//		attachHeaders("x-api-key","reqres-free-v1");
//	}
//	
//	@Test
//	private void tc01() {
//		attachQueryParam("page", "2");
//		responseobject("GET", "api/users");
//	}
//	
//	
//	@Test
//	private void tc02() {
//		attachpathparam("id", "2");
//		responseobject("GET", "api/users/{id}");
//	}
//	
//	@Test
//	private void tc03() {
//		JSONObject jsonObject = new JSONObject();
//		jsonObject.put("name", "morphepus");
//		jsonObject.put("job", "leader");
//		attachPayload(jsonObject);
//	}
	
	@AfterMethod
	private void afterMethod() {
		getResponsecode();
		getResponseBody();
	}
	
	@Test
	private void tc04 (int id, int id1,String name1, String name2,String photourls1, int id3, String name3,String status) {
		requestobject("https: //petstore.swagger.i/o");
		attachHeaders("content-Type", "application/json");
		ArrayList<Tags> tags = new ArrayList();
		Tags tags2 = new Tags(id3, name3);
		tags.add(tags2);
		ArrayList<String>photoUrls = new ArrayList();
		photoUrls.add(photourls1);
		Category category = new Category (id1,name1);
		Root root = new Root(id, category, name2, photoUrls, tags, status);
		requestobject.body(root);
		responseobject("POST", "v2/pet");
	}
	
	@DataProvider(name = "SampleData")
	private Object [][] dataSupply(){
		return new Object[][] {
			Integer.parseInt(readDataFromExcel (1,0)) {100, 1000, "Ravi", "Cat", "java", 10, "Maven", "Available"},
			{200, 2000, "Babu", "Dog", "Selenium", 20, "Testng", "Available"},
		};
		
		return obj;
		}
	
}
