package com.example.Book_Management.repo;

import com.example.Book_Management.model.Issue;
import org.springframework.data.jpa.repository.JpaRepository;


import java.util.List;


public interface IssueRepository extends JpaRepository<Issue, Long> {
    List<Issue> findByStatus(Issue.Status status);
}