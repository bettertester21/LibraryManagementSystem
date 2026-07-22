package entity;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class BookTest {

    @Test
    public void shouldStoreAndReadBookDetails() {
        Book book = new Book();
        book.setTitle("Clean Code");
        book.setAuthor("Robert C. Martin");
        book.setPublisher("Prentice Hall");
        book.setIsbn("9780132350884");
        book.setQuantity(3);

        assertEquals("Clean Code", book.getTitle());
        assertEquals("Robert C. Martin", book.getAuthor());
        assertEquals("Prentice Hall", book.getPublisher());
        assertEquals("9780132350884", book.getIsbn());
        assertEquals(3, book.getQuantity());
    }
}
