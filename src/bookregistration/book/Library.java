package bookregistration.book;

import java.util.Scanner;

public class Library {

	public static void main(String[] args) {
		Bookregistration lib=new Bookregistration();
		Scanner sc=new Scanner(System.in);
		while(true)
		{
			System.out.println("\n 1.Add Book");
			System.out.println("2.Remove Book");
			System.out.println("3. Search Book");
			System.out.println("4.Display Book");
			System.out.println("5.Exit Book");
			System.out.println("Enter your choice");
			int ch=sc.nextInt();
			switch(ch)
			{
			case 1:{
				lib.addBook();
				break;
			}
			case 2:{
				System.out.println("Enter the isbn number");
				String isbn=sc.next();
				lib.removebook(isbn);
				break;
			}
			case 3:{
				System.out.println("Enter the book to be searched");
				String author=sc.next();
				Book b=lib.search(author);
				if(b!=null) {
					System.out.println(b);
				}
				else
				{
					System.out.println("No Book Found");
				}
				break;
				}
			case 4:
			{
				lib.printall();
				break;	
			}
			case 5:
			{
				System.exit(0);
				break;
			}
			default:
				throw new IllegalArgumentException("Unexpected Exception");
			}
		}
		

	}

}
