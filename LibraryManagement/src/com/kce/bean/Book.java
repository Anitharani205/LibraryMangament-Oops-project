package com.kce.bean;

import java.util.ArrayList;
import java.util.List;

public class Book {
	private int bookId;
	private String title;
	private String authorName;
	private int noOfCopies;
	private int availableCopies;
	
	private List<Integer> borrowedByMembers = new ArrayList<>();
	public Book(int bookId,String title,String authorName,int noOfCopies)
	{
		this.bookId=bookId;
		this.title=title;
		this.authorName=authorName;
		this.noOfCopies=noOfCopies;
	}
	public int getAvailableCopies() {
		return availableCopies;
	}
	public void setAvailableCopies(int availableCopies) {
		this.availableCopies = availableCopies;
	}
	public void setBorrowedByMembers(List<Integer> borrowedByMembers) {
		this.borrowedByMembers = borrowedByMembers;
	}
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
	public String getAuthorName() {
		return authorName;
	}
	public void setAuthorName(String authorName) {
		this.authorName = authorName;
	}
	public int getNoOfCopies() {
		return noOfCopies;
	}
	public void setNoOfCopies(int noOfCopies) {
		this.noOfCopies = noOfCopies;
	}
	public void increaseCopy()
	{
		availableCopies++;
	}
	public void decreaseCopy()
	{
		availableCopies--;
	}
	
	public List<Integer> getBorrowedByMembers()
	{
		return borrowedByMembers;
	}
	
	

}
