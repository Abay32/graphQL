package com.api.graphQL.model;

import java.util.Arrays;
import java.util.List;

public record Book(Integer id,
                   String name,
                   Integer pageCount,
                   Integer authorId) {
    public static List<Book> books = Arrays.asList(
            new Book(1, "Bible", 640, 1),
            new Book(2, "Harry Potter", 1256,2),
            new Book(3, "Vikings", 2342,2),
            new Book(4, "Spring Boot", 5476, 3)
    );

    public static Book getBookById(Integer id) {
        return books.stream()
                .filter(b->b.id.equals(id))
                .findFirst()
                .orElse(null);
    }
}
