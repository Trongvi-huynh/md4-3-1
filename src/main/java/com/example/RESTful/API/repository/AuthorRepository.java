package com.example.RESTful.API.repository;

import com.example.RESTful.API.model.Author;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class AuthorRepository {
    private final List<Author> authors = new ArrayList<>();

    // Khởi tạo sẵn 3 tác giả mẫu trong Constructor
    public AuthorRepository() {
        authors.add(new Author(1, "Nguyễn Nhật Ánh", "nhatanh@example.com"));
        authors.add(new Author(2, "Nam Cao", "namcao@example.com"));
        authors.add(new Author(3, "Tô Hoài", "tohoai@example.com"));
    }

    // Trả về danh sách tác giả
    public List<Author> findAll() {
        return authors;
    }
}