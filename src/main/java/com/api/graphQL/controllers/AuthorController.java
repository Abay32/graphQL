package com.api.graphQL.controllers;

import com.api.graphQL.model.Author;
import com.api.graphQL.model.Book;
import org.springframework.graphql.data.method.annotation.SchemaMapping;
import org.springframework.stereotype.Controller;

import java.util.Optional;

@Controller
public class AuthorController {
    @SchemaMapping
    public Optional<Author> author(Book book) {
        return Author.getAuthorById( book.authorId() );
    }
}
