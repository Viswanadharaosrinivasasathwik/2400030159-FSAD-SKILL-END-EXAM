package com.klef.fsad.exam;

import javax.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "library")
public class Library {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "lib_id")
    private int id;

    @Column(name = "lib_name", nullable = false, length = 150)
    private String name;

    @Column(name = "lib_description", length = 500)
    private String description;

    @Column(name = "lib_date")
    private LocalDate date;

    @Column(name = "lib_status", length = 50)
    private String status;

    @Column(name = "lib_author", length = 100)
    private String author;

    @Column(name = "lib_isbn", unique = true, length = 20)
    private String isbn;

    @Column(name = "lib_category", length = 80)
    private String category;

    // No-arg constructor required by Hibernate
    public Library() {}

    public Library(String name, String description, LocalDate date, String status,
                   String author, String isbn, String category) {
        this.name = name;
        this.description = description;
        this.date = date;
        this.status = status;
        this.author = author;
        this.isbn = isbn;
        this.category = category;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    @Override
    public String toString() {
        return "\n--- Library Record ---" +
               "\n  ID          : " + id +
               "\n  Name        : " + name +
               "\n  Description : " + description +
               "\n  Date        : " + date +
               "\n  Status      : " + status +
               "\n  Author      : " + author +
               "\n  ISBN        : " + isbn +
               "\n  Category    : " + category;
    }
}