package controller;

//public class BookServlet {
//}


import entity.Book;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import service.LibraryService;

import java.io.IOException;

@WebServlet("/books")
public class BookServlet extends HttpServlet {

    private LibraryService service = new LibraryService();

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        request.setAttribute("books",
                service.listBooks());

        request.getRequestDispatcher("books.jsp")
                .forward(request,response);
    }

    protected void doPost(HttpServletRequest req,
                          HttpServletResponse res)
            throws ServletException, IOException {

        Book book = new Book();

        book.setTitle(req.getParameter("title"));
        book.setAuthor(req.getParameter("author"));
        book.setPublisher(req.getParameter("publisher"));
        book.setIsbn(req.getParameter("isbn"));
        book.setQuantity(
                Integer.parseInt(req.getParameter("quantity"))
        );

        service.addBook(book);

        res.sendRedirect("books");
    }
}