package com.soumith.notesapp.infrastructure.domain.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.soumith.notesapp.infrastructure.domain.model.Note;
import com.soumith.notesapp.infrastructure.domain.model.User;

@Repository
public interface NoteRepository extends JpaRepository<Note, Long> {

    // GET ALL NOTES WITH PAGINATION
    Page<Note> findByUser(
            User user,
            Pageable pageable
    );

    // GET NOTE BY ID AND USER
    Optional<Note> findByIdAndUser(
            Long id,
            User user
    );

    // SEARCH NOTES BY TITLE
    List<Note> findByUserAndTitleContainingIgnoreCase(
            User user,
            String keyword
    );

    // FILTER NOTES BY TAG
    List<Note> findByUserAndTagIgnoreCase(
            User user,
            String tag
    );
}