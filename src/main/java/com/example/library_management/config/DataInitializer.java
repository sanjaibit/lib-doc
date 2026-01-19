package com.example.library_management.config;

import com.example.library_management.auth.entity.Book;
import com.example.library_management.auth.entity.Role;
import com.example.library_management.auth.repository.BookRepository;
import com.example.library_management.auth.repository.RoleRepository;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataInitializer {

    private final RoleRepository roleRepository;
    private final BookRepository bookRepository;
    public static final String ROLE_USER = "ROLE_USER";
    public static final String ROLE_ADMIN = "ROLE_ADMIN";

    @PostConstruct
    public void initRoles() {

        if (roleRepository.findByName(ROLE_USER).isEmpty()) {
            roleRepository.save(new Role(null, ROLE_USER));
        }

        if (roleRepository.findByName(ROLE_ADMIN).isEmpty()) {
            roleRepository.save(new Role(null, ROLE_ADMIN));
        }
        if (roleRepository.findByName("ROLE_STAFF").isEmpty()) {
            roleRepository.save(new Role(null, "ROLE_STAFF"));
        }

        if (bookRepository.count() == 0) {

            Book book = new Book();
            book.setTitle("Clean Code");
            book.setAuthor("Robert C. Martin");
            book.setIsbn("978-0132350884");
            book.setGenre("Programming");
            book.setDescription("Best practices for writing clean code");
            book.setAvailable(true);

            bookRepository.save(book);
        }
    }

}


