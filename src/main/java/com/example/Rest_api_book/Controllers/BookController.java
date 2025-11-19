package com.example.Rest_api_book.Controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Rest_api_book.entities.Book;


@RestController
public class BookController {
    // @RequestMapping(value = "/books",method = RequestMethod.GET)
    @GetMapping("/books")
    public Book getBooks()
    {
        Book book = new Book();
        book.setId(123);
        book.setTitle("Java Complete Reference");
        book.setAuthor("dimpal");
        return book;
    }
    
}

