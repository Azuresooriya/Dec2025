package org.datadriven;

import java.util.ArrayList;

public class Root {

	private int id;
	
	private Category category;
	
	private String name;
	
	private ArrayList<String>photourls;
	
	private ArrayList<Tags> tags;
	
	private String status;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public Category getCategory() {
		return category;
	}

	public void setCategory(Category category) {
		this.category = category;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public ArrayList<String> getPhotourls() {
		return photourls;
	}

	public void setPhotourls(ArrayList<String> photourls) {
		this.photourls = photourls;
	}

	public ArrayList<Tags> getTags() {
		return tags;
	}

	public void setTags(ArrayList<Tags> tags) {
		this.tags = tags;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Root(int id, Category category, String name, ArrayList<String> photourls, ArrayList<Tags> tags,
			String status) {
		super();
		this.id = id;
		this.category = category;
		this.name = name;
		this.photourls = photourls;
		this.tags = tags;
		this.status = status;
	}
	
	

}
