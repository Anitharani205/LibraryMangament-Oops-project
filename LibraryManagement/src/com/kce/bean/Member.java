package com.kce.bean;

import java.util.ArrayList;
import java.util.List;

public class Member {
	private int memberId;
	private String memberName;
	
	private List<BorrowRecord> borrowedBooks=new ArrayList<>();
	private int totalBooksBorrowed;
	
	public Member(int memberId,String memberName)
	{
		this.memberId=memberId;
		this.memberName=memberName;
	}
	
	public int getMemberId() {
		return memberId;
	}
	public void setMemberId(int memberId) {
		this.memberId = memberId;
	}
	public String getMemberName() {
		return memberName;
	}
	public void setMemberName(String memberName) {
		this.memberName = memberName;
	}
	public List<BorrowRecord> getBorrowedBooks() {
		return borrowedBooks;
	}
	public void setBorrowedBooks(List<BorrowRecord> borrowedBooks) {
		this.borrowedBooks = borrowedBooks;
	}
	public int getTotalBooksBorrowed() {
		return totalBooksBorrowed;
	}
	public void setTotalBooksBorrowed(int totalBooksBorrowed) {
		this.totalBooksBorrowed = totalBooksBorrowed;
	}
	
	public void incrementTotalBooksBorrowed() {
		totalBooksBorrowed++;
	}
	

}
