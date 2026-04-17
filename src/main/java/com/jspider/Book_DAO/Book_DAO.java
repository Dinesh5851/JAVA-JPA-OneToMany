package com.jspider.Book_DAO;

import java.util.Iterator;
import java.util.List;

import com.jspider.Book_Entity.author1;
import com.jspider.Book_Entity.book1;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class Book_DAO 
{
	static EntityManagerFactory factory = Persistence.createEntityManagerFactory("development");
    static EntityManager manager = factory.createEntityManager();
    static EntityTransaction transaction = manager.getTransaction();
   
    public static void createbook( int bookId,String title,String publisher,int isbnno,int price,int authorId)
    {
    	book1 b = new book1();
    	b.setBookId(bookId);
    	b.setIsbnno(isbnno);
    	b.setPrice(price);
    	b.setPublisher(publisher);
    	b.setTitle(title);
    	
    	author1 a = manager.find(author1.class,authorId);
    	List<book1> b1 = a.getB1();
    	b1.add(b);
    	a.setB1(b1);
    	
    	transaction.begin();
    	manager.persist(b);
    	transaction.commit();
    }
    public static void deleteBookId(int bookId, int authorId) {

        author1 a = manager.find(author1.class, authorId);

        List<book1> b1 = a.getB1();

        Iterator<book1> iterator = b1.iterator();

        while (iterator.hasNext()) {
            book1 bo = iterator.next();

            if (bo.getBookId() == bookId) {

                transaction.begin();

                iterator.remove();        
//                bo.setbookId(authorId);      
                manager.remove(bo);     

                transaction.commit();
                System.out.println("Book deleted successfully");
                return;
            }
        }

        System.out.println("Invalid Book ID");
    }
}
  
	    
	


