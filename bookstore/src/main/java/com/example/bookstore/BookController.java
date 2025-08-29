package com.example.bookstore;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.RestController;

import com.example.bookstore.book.Book;

import jakarta.servlet.http.HttpServletRequest;

import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;




@RestController
public class BookController {    

private List<Book> books = new ArrayList<>(List.of(
    new Book(1, "Wings of fire", "APJKalam", 80 ),
    new Book(2, "Shyam chi aai", "sane guruji", 90)
));

    @GetMapping("/books")
    public List<Book> getBooks(){
        return books;
         }

          @GetMapping("/csrf-token")
    public CsrfToken getCsrfToken(HttpServletRequest request){
        return (CsrfToken) request.getAttribute("_csrf");

    }

         @PostMapping("/books")
         public Book addBook(@RequestBody Book book ) {
            books.add(book);
            return book;
         }
         


}

