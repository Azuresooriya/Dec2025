package org.logout;

import java.util.ArrayList;

import io.restassured.RestAssured;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class sample {

	public static void main(String[] args) {
		
		RestAssured.baseURI="https://petstore.swagger.io";
		RequestSpecification requestobject = RestAssured.given();
		requestobject.header("Content-Type","application/json");
		ArrayList<String> photoUrls=new ArrayList();
		photoUrls.add("string");
		ArrayList<Tags> tags=new ArrayList();
		Tags tags1 =new Tags(0, "String");
		tags.add(tags1);
		Category category =new Category(0,"string");
		Root root =new Root(0, category, "doggie", photoUrls, tags, "available");
		requestobject.body(root);
		Response responseobject = requestobject.request(Method.POST,"v2/pet");
		System.out.println(responseobject.getStatusCode());
		System.out.println(responseobject.getBody().asPrettyString());
		
		
	}
}
