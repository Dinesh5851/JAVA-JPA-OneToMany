package com.jspider.Book_Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
	public class book1 
	{
		@Id
		private int bookId;
		private String title;
		private String publisher;
		private int isbnno;
		private int price;
		
		//GETTERS & SETTERS(SHIFT+ALT+S)
		public int getBookId() {
			return bookId;
		}
		public void setBookId(int bookId) {
			this.bookId = bookId;
		}
		public String getTitle() {
			return title;
		}
		public void setTitle(String title) {
			this.title = title;
		}
		public String getPublisher() {
			return publisher;
		}
		public void setPublisher(String publisher) {
			this.publisher = publisher;
		}
		public int getIsbnno() {
			return isbnno;
		}
		public void setIsbnno(int isbnno) {
			this.isbnno = isbnno;
		}
		public int getPrice() {
			return price;
		}
		public void setPrice(int price) {
			this.price = price;
		}
		
		
	

}
