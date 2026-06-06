package com.cwa.book_manage_java;

import jakarta.persistence.*;
@Entity
@Table(name = "Books")
public class Book {
	@Id
	@GeneratedValue()
	private Long id;
	
	private String title;
	
	private String author;
	
	private String editionYear;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getAuthor() {
		return author;
	}

	public void setAuthor(String author) {
		this.author = author;
	}

	public String getEditionYear() {
		return editionYear;
	}

	public void setEditionYear(String editionYear) {
		this.editionYear = editionYear;
	}
	
}
