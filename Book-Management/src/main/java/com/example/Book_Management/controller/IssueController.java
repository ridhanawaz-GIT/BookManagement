package com.example.Book_Management.controller;

import com.example.Book_Management.model.Book;
import com.example.Book_Management.model.Issue;
import com.example.Book_Management.model.User;
import com.example.Book_Management.service.BookService;
import com.example.Book_Management.service.IssueService;
import com.example.Book_Management.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;


import java.time.LocalDate;


import com.example.Book_Management.model.Book;
import com.example.Book_Management.model.Issue;
import com.example.Book_Management.model.User;
import com.example.Book_Management.service.BookService;
import com.example.Book_Management.service.IssueService;
import com.example.Book_Management.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@Controller
@RequestMapping("/issues")
public class IssueController {

    private final IssueService issueService;
    private final UserService userService;
    private final BookService bookService;

    public IssueController(IssueService issueService, UserService userService, BookService bookService) {
        this.issueService = issueService;
        this.userService = userService;
        this.bookService = bookService;
    }

    // List all issues
    @GetMapping
    public String listIssues(Model model) {
        model.addAttribute("issues", issueService.getAllIssues());
        return "issues/list";
    }

    // Show issue form
    @GetMapping("/new")
    public String newIssueForm(Model model) {
        model.addAttribute("users", userService.getAllUsers());
        model.addAttribute("books", bookService.getAllBooks());
        return "issues/form";
    }

    // Create issue
    @PostMapping
    public String createIssue(@RequestParam Long userId,
                              @RequestParam Long bookId,
                              @RequestParam String dueDate) {
        User user = userService.getUser(userId);
        Book book = bookService.getBook(bookId);
        LocalDate due = LocalDate.parse(dueDate);

        issueService.issueBook(user, book, due);
        return "redirect:/issues";
    }

    @PostMapping("/return/{id}")
    public String returnBook(@PathVariable Long id) {
        // Fetch the issue by ID directly
        Issue issue = issueService.getIssueById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid Issue ID: " + id));

        // Mark as returned
        issueService.returnBook(issue);

        return "redirect:/issues";
    }

}