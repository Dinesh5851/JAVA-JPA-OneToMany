package com.jspider.Book_Entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class author1
{
	@Id
	private int authorId;
	private String name;
	private String email;
	private long phone;
	
	@OneToMany
	List<book1> b1 = new ArrayList<>();
	
	public int getAuthorId() {
		return authorId;
	}
	public void setAuthorId(int authorId) {
		this.authorId = authorId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public long getPhone() {
		return phone;
	}
	public void setPhone(long phone) {
		this.phone = phone;
	}
	public List<book1> getB1() {
		return b1;
	}
	public void setB1(List<book1> b1) {
		this.b1 = b1;
	}	
}
