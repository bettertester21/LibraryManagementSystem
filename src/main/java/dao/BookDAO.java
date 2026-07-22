package dao;

//public class BookDAO {
//}

import entity.Book;
import jakarta.persistence.EntityManager;
import util.JPAUtil;

import java.util.List;

public class BookDAO {

    public void save(Book book){

        EntityManager em = JPAUtil.getEntityManager();

        em.getTransaction().begin();

        em.persist(book);

        em.getTransaction().commit();

        em.close();
    }

    public List<Book> getAllBooks(){

        EntityManager em = JPAUtil.getEntityManager();

        return em.createQuery("from Book", Book.class)
                .getResultList();
    }

    public Book find(int id){

        EntityManager em = JPAUtil.getEntityManager();

        return em.find(Book.class,id);
    }

    public void delete(int id){

        EntityManager em = JPAUtil.getEntityManager();

        em.getTransaction().begin();

        Book b=em.find(Book.class,id);

        em.remove(b);

        em.getTransaction().commit();

        em.close();
    }
}