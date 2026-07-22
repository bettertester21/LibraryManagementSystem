package service;

//public class LibraryService {
//}

import dao.BookDAO;
import entity.Book;

import java.util.List;

public class LibraryService {

    private BookDAO dao = new BookDAO();

    public void addBook(Book book){

        dao.save(book);
    }

    public List<Book> listBooks(){

        return dao.getAllBooks();
    }

}