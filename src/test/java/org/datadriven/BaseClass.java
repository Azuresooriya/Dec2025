package org.datadriven;

import org.json.simple.JSONObject;

import io.restassured.RestAssured;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class BaseClass {
	
	public static RequestSpecification requestobject;
	public static Response response;

	public static void requestobject (String baseURI) {
		RestAssured.baseURI=baseURI;
		requestobject = RestAssured.given();
	}
	public static void attachQueryParam (String parameterName, String parameterValues) {
		requestobject.queryParam(parameterName, parameterValues);
	}
	public static void attachpathparam(String parameterName, String parameterValue) {
		requestobject.pathParam(parameterName, parameterValue);

	}
	public static void attachHeaders(String headerName, String headerValue) {
		requestobject.header(headerName, headerValue);
	}
	public static void authentication(String userName, String password) {
		requestobject.auth().basic(userName, password);
	}
	public static void authentication(String accessToken) {
		requestobject.auth().oauth2(accessToken);
	}
	public static void attachPayload(JSONObject jsonObject) {
		requestobject.body(jsonObject.toJSONString());
	}
	public static void responseobject(String requestType,String resources) {
		switch (requestType) {
		case "GET":{response =requestobject.request(Method.GET,resources);break;}
		case "POST":{response =requestobject.request(Method.POST,resources);break;}
		case "PUT":{response =requestobject.request(Method.PUT,resources);break;}
		default:{response =requestobject.request(Method.DELETE,resources);}
		}
	}
	public static void getResponsecode() {
		int statusCode = response.getStatusCode();
		System.out.println(statusCode);
	}
	public static void getResponseBody() {
		String asPrettyString = response.getBody().asPrettyString();
		System.out.println(asPrettyString);
		
	}
	
}

	