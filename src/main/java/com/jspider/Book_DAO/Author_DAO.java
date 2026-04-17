package com.jspider.Book_DAO;

import java.util.List;

import com.jspider.Book_Entity.author1;
import com.jspider.Book_Entity.book1;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class Author_DAO
{
	static EntityManagerFactory factory = Persistence.createEntityManagerFactory("development");
    static EntityManager manager = factory.createEntityManager();
    static EntityTransaction transaction = manager.getTransaction();
    
    public static void createauthor(int authorId,String name,String email,long phone)
    {
    	author1  a = new author1();
    	a.setAuthorId(authorId);
    	a.setB1(null);
    	a.setEmail(email);
    	a.setName(name);
    	a.setPhone(phone);
    	
    	
    	 transaction.begin();
    	 manager.persist(a);
    	 transaction.commit();
    }
    
    public static void findUser(int authorId) {

        author1 user = manager.find(author1.class, authorId);

        if (user != null) {
            System.out.println("User ID: " + user.getAuthorId());
           

        } else {
            System.out.println("User Not Found");
        }
    }
    public static void update(int authorId,String email,String name,long phone) {
		author1 e=manager.find(author1.class,authorId);
		 if(e!=null)
		 {
			 transaction.begin();
			 e.setEmail(email);
			 e.setName(name);
			 e.setPhone(phone);
			 manager.persist(e);
			 transaction.commit();
			 System.out.println("Updated!!!");
			
		 }
		 else {
			 System.out.println("InvalidId");
		 }
	 
    }
 
}
