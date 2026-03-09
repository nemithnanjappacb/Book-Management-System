package bookmanagmentsystem.dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

import bookmanagmentsystem.dto.Book;

public class BookDao {
 EntityManagerFactory emf=Persistence.createEntityManagerFactory("books");
 EntityManager em=emf.createEntityManager();
 EntityTransaction et=em.getTransaction();
private Object id;
 
  public String addBook(Book book) {
	  
	 et.begin();
	 em.persist(book);
	 et.commit();
	 return "book is insert";
	  
  }
  
  public List<Book> bookList() {
	  Query q=em.createQuery("select a from Book a");
	  List<Book> list=q.getResultList();
	  if(list.isEmpty()) {
		  return null;
	  }else 
		  return list;
	  
	  
  }
  
  public void editBook(Book book) {
	  et.begin();
	  em.merge(book);
	  et.commit();
	  
  }
  
  public void deleteBook(int id) {
Book book=em.find(Book.class,id);
if(book ==null) {
	return;
}else {
	et.begin();
	em.remove(book);
	et.commit();
}
  }

}
