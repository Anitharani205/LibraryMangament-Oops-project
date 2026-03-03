package com.kce.main;

import java.util.Scanner;

import com.kce.service.LibraryService;

public class LibraryMain {
	
	public static void main(String[] args)
	{
		
		        Scanner sc = new Scanner(System.in);
		        LibraryService service = new LibraryService();
		        int choice;

		        do {
		           
		            System.out.println("1.Add Book");
		            System.out.println("2.Register Member");
		            System.out.println("3.Borrow Book");
		            System.out.println("4.Return Book");
		            System.out.println("5.Search Book");
		            System.out.println("6.Member Report");
		            System.out.println("7.Book Report");
		            System.out.println("8.Top Borrowers");
		            System.out.println("9.Exit");
		            System.out.print("Enter your choice: ");

		            choice = sc.nextInt();
		            sc.nextLine(); 

		            switch (choice) {

		                case 1:
		                    System.out.print("Enter BookID: ");
		                    int bookId = sc.nextInt();
		                    sc.nextLine();

		                    System.out.print("Enter Book Title: ");
		                    String title = sc.nextLine();

		                    System.out.print("Enter Author Name: ");
		                    String author = sc.nextLine();
		                    System.out.print("Enter NoOfCopies: ");
		                    int copies = sc.nextInt();
		                    service.addBook(bookId,title,author,copies);
		                    break;

		                case 2:
		                    System.out.print("Enter MemberID: ");
		                    int memberId = sc.nextInt();
		                    sc.nextLine();
		                    System.out.print("Enter MemberName: ");
		                    String name = sc.nextLine();
		                    service.registerMember(memberId,name);
		                    break;

		                case 3:
		                    System.out.print("Enter MemberID: ");
		                    int mId = sc.nextInt();

		                    System.out.print("Enter BookID: ");
		                    int bId = sc.nextInt();
		                    service.borrowBook(bId, mId);
		                    break;

		                case 4:
		                    System.out.print("Enter MemberID: ");
		                    int rmId = sc.nextInt();

		                    System.out.print("Enter BookID: ");
		                    int rbId = sc.nextInt();
		                    service.returnBook(rmId, rbId);
		                    break;

		                case 5:
		                    System.out.print("Enter Book Title toSearch: ");
		                    String search = sc.nextLine();
		                    service.searchBook(search);
		                    break;

		                case 6:
		                    System.out.print("Enter MemberID: ");
		                    int reportMemberId = sc.nextInt();
		                    service.memberReport(reportMemberId);
		                    break;

		                case 7:
		                    System.out.print("Enter BookID: ");
		                    int reportBookId = sc.nextInt();
		                    service.bookReport(reportBookId);
		                    break;

		                case 8:
		                    service.topBorrowers();
		                    break;

		                default:
		                    System.out.println("Invalid choice. Please try again.");
		            }

		        } while (choice != 8);
		        sc.close();
		    }
		
		
	}


