package com.kce.service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.kce.bean.Book;
import com.kce.bean.BorrowRecord;
import com.kce.bean.Member;

public class LibraryService {
	
	private Map<Integer,Book> books = new HashMap<>();
	private Map<Integer,Member> members = new HashMap<>();
	
	public void addBook(int bookId,String title,String authorName,int noOfCopies)
	{
		if(books.containsKey(bookId))
		{
			System.out.println("Bookid Already Exists");
			return;
		}
		books.put(bookId,new Book(bookId,title,authorName,noOfCopies));
		System.out.println("Book added successfully");
	}
	
	public void registerMember(int memberId,String memberName)
	{
		if(members.containsKey(memberId))
		{
			System.out.println("Member already Existed");
			return;
		}
		members.put(memberId,new Member(memberId, memberName));
		System.out.println("Members added successfully");
	}
	
	public void borrowBook(int bookId,int memberId)
	{
		if(!members.containsKey(memberId) || !books.containsKey(bookId))
		{
			System.out.println("Book or Member Not found");
			return;
		}
		
		Member member = members.get(memberId);
		Book book=books.get(bookId);
		
		if(member.getBorrowedBooks().size()>=3)
		{
			System.out.println("Borrow limit Exceeded");
			return;
		}
		if(book.getAvailableCopies()<= 0)
		{
			System.out.println("Copies not available");
			return;
		}
		
		for(BorrowRecord br : member.getBorrowedBooks())
		{
			if(br.getBookId()==bookId)
			{
				System.out.println("Duplicates not allowed");
				return;
			}
		}
		BorrowRecord record = new BorrowRecord(bookId);
		member.getBorrowedBooks().add(record);
		member.incrementTotalBooksBorrowed();
		
		book.decreaseCopy();
		book.getBorrowedByMembers().add(memberId);
		
		System.out.println("Book Borrowed Successfully");
	}
	
	public void returnBook(int bookId,int memberId)
	{
		Member member = members.get(memberId);
		Book book = books.get(bookId);
		
		if(member==null || book==null)
		{
			System.out.println("Book or Member not found");
			return;
		}
		
		BorrowRecord found = null;
		for(BorrowRecord br:member.getBorrowedBooks())
		{
			if(br.getBookId()==bookId)
			{
				found=br;
				break;
			}
		}
		
		if(found == null)
		{
			System.out.println("Borrowed book not found");
			return;
		}
		
		long overdueDays = ChronoUnit.DAYS.between(found.getDueDate(), LocalDate.now());
        if (overdueDays > 0) {
            System.out.println("Fine: Rs." + (overdueDays * 2));
        }
        
       member.getBorrowedBooks().remove(found);
       book.increaseCopy();
       book.getBorrowedByMembers().remove(memberId);
       
       System.out.println("Book returned Successfully");
       
       
	}
	
	public void searchBook(String keyword)
	{
		for(Book book:books.values())
		{
			if(book.getTitle().toLowerCase().contains(keyword.toLowerCase()) || book.getAuthorName().toLowerCase().contains(keyword.toLowerCase()))
			{
				System.out.println(book.getTitle()+ " "+book.getAuthorName());
			}
		}
		
	}
	
	public void memberReport(int memberId)
	{
		Member member = members.get(memberId);
		if(member==null)
		{
			System.out.println("Member not found");
			return;
		}
		for(BorrowRecord br:member.getBorrowedBooks())
		{
			System.out.println("BookId" + br.getBookId() + "Borrowed" + br.getBorrowDate() + "Duedate" + br.getDueDate());
		}
	}
	
	public void bookReport(int bookId)
	{
		Book book = books.get(bookId);
		if(book==null)
		{
			System.out.println("Books not found");
			return;
		}
		System.out.println("Book copies" + book.getAvailableCopies());
		System.out.println("Borrowed Members" + book.getBorrowedByMembers());
	}
    
	public void topBorrowers()
	{
		List<Member> list = new ArrayList<>(members.values());
		list.sort((a,b)->b.getTotalBooksBorrowed()-a.getTotalBooksBorrowed());
		for(Member m : list)
		{
			System.out.println(m.getMemberId() + "-" + m.getTotalBooksBorrowed());
			
		}
	}
}
