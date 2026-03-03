package com.kce.bean;

import java.time.LocalDate;

public class BorrowRecord {
	private int bookId;
	private LocalDate borrowDate;
	private LocalDate dueDate;
	
	
	public BorrowRecord(int bookId)
	{
		this.bookId=bookId;
		this.borrowDate=LocalDate.now();
		this.dueDate=borrowDate.plusDays(14);
	}
	
	public int getBookId() {
		return bookId;
	}
	public void setBookId(int bookId) {
		this.bookId = bookId;
	}
	public LocalDate getBorrowDate() {
		return borrowDate;
	}
	public void setBorrowDate(LocalDate borrowDate) {
		this.borrowDate = borrowDate;
	}
	public LocalDate getDueDate() {
		return dueDate;
	}
	public void setDueDate(LocalDate dueDate) {
		this.dueDate = dueDate;
	}
	
	

}
