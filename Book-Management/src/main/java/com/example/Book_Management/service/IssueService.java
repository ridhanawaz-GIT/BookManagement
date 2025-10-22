package com.example.Book_Management.service;

import com.example.Book_Management.model.Book;
import com.example.Book_Management.model.Issue;
import com.example.Book_Management.model.User;
import com.example.Book_Management.repo.IssueRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class IssueService {

    private final IssueRepository issueRepository;

    public IssueService(IssueRepository issueRepository) {
        this.issueRepository = issueRepository;
    }

    // List all issues
    public List<Issue> getAllIssues() {
        return issueRepository.findAll();
    }

    // Get issue by id
    public Optional<Issue> getIssueById(Long id) {
        return issueRepository.findById(id);
    }

    public Issue issueBook(User user, Book book, LocalDate dueDate) {
        Issue issue = new Issue();
        issue.setUser(user);
        issue.setBook(book);
        issue.setIssueDate(LocalDate.now());
        issue.setDueDate(dueDate);
        issue.setStatus(Issue.Status.ISSUED);
        return issueRepository.save(issue);
    }

    // Return a book
    public Issue returnBook(Issue issue) {
        issue.setStatus(Issue.Status.RETURNED);
        issue.setReturnDate(LocalDate.now());
        return issueRepository.save(issue);
    }

    // Check overdue (optional)
    public void checkOverdueIssues() {
        List<Issue> issues = issueRepository.findAll();
        issues.stream()
                .filter(i -> i.getStatus() == Issue.Status.ISSUED &&
                        i.getDueDate().isBefore(LocalDate.now()))
                .forEach(i -> {
                    i.setStatus(Issue.Status.OVERDUE);
                    issueRepository.save(i);
                });
    }
}
