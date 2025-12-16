package org.login;

import java.util.ArrayList;
import java.util.HashMap;

import javax.swing.plaf.synth.SynthSeparatorUI;

import org.json.simple.JSONObject;

import io.restassured.RestAssured;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class Sample {

	public static void main(String[] args) {

		RestAssured.baseURI="https://reqres.in";
		RequestSpecification requestObject = RestAssured.given();
		requestObject.queryParam("page", "2");
		requestObject.header("x-api-key", "reqres-free-v1");
		Response responseObject = requestObject.request(Method.GET, "api/users");
		System.out.println(responseObject.statusCode());
		Root root = responseObject.as(Root.class);
		System.out.println(root.getPage());
		System.out.println(root.getPer_page());
		System.out.println(root.getTotal());
		System.out.println(root.getTotal_pages());
		ArrayList<Data> data = root.getData();
		for (int i=0; i<data.size(); i++) {
			Data data2 = data.get(i);
			System.out.println(data2.getId());
			System.out.println(data2.getEmail());
			System.out.println(data2.getFirst_name());
			System.out.println(data2.getLast_name());
			System.out.println(data2.getAvatar());
		}
		Support support = root.getSupport();
		System.out.println(support.getUrl());
		System.out.println(support.getText());
		System.out.println(support.getClass());
		Meta get_meta = root.get_meta();
		System.out.println(get_meta.getDocs_url());
		System.out.println(get_meta.getMessage());
		System.out.println(get_meta.getPowered_by());
		System.out.println(get_meta.getTemplate_gallery());
		System.out.println(get_meta.getUpgrade_cta());
		ArrayList<String> features = get_meta.getFeatures();
		for(int i=0; i<features.size(); i++) {
			System.out.println(features.get(i));
		}
	}

}
