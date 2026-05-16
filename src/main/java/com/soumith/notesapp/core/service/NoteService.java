package com.soumith.notesapp.core.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.soumith.notesapp.core.dto.PageResponse;
import com.soumith.notesapp.core.req.NoteRequest;
import com.soumith.notesapp.core.resp.NoteResponse;
import com.soumith.notesapp.exception.ResourceNotFoundException;
import com.soumith.notesapp.infrastructure.domain.model.Note;
import com.soumith.notesapp.infrastructure.domain.model.User;
import com.soumith.notesapp.infrastructure.domain.repository.NoteRepository;
import com.soumith.notesapp.infrastructure.domain.repository.UserRepository;

@Service
public class NoteService {

    private final NoteRepository noteRepository;
    private final UserRepository userRepository;

    public NoteService(NoteRepository noteRepository,
                       UserRepository userRepository) {

        this.noteRepository = noteRepository;
        this.userRepository = userRepository;
    }

    // GET LOGGED-IN USER
    private User getLoggedInUser() {

        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        String email = authentication.getName();

        return userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found"));
    }

    // CONVERT ENTITY TO DTO
    private NoteResponse mapToResponse(Note note) {

        return new NoteResponse(
                note.getId(),
                note.getTitle(),
                note.getContent(),
                note.getTag(),
                note.getCreatedAt(),
                note.getUpdatedAt()
        );
    }

    // CREATE NOTE
    public NoteResponse createNote(NoteRequest request) {

        User user = getLoggedInUser();

        Note note = new Note();

        note.setTitle(request.getTitle());
        note.setContent(request.getContent());
        note.setTag(request.getTag());
        note.setUser(user);

        Note savedNote = noteRepository.save(note);

        return mapToResponse(savedNote);
    }

    // GET ALL NOTES WITH ENTERPRISE PAGINATION
    public PageResponse<NoteResponse> getAllNotes(
            int page,
            int size,
            String sortBy
    ) {

        User user = getLoggedInUser();

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by(sortBy).ascending()
        );

        Page<Note> notesPage =
                noteRepository.findByUser(user, pageable);

        List<NoteResponse> noteResponses =
                notesPage.getContent()
                        .stream()
                        .map(this::mapToResponse)
                        .collect(Collectors.toList());

        return new PageResponse<>(
                noteResponses,
                notesPage.getNumber(),
                notesPage.getSize(),
                notesPage.getTotalElements(),
                notesPage.getTotalPages(),
                notesPage.isLast()
        );
    }

    // GET NOTE BY ID
    public NoteResponse getNoteById(Long id) {

        User user = getLoggedInUser();

        Note note = noteRepository.findByIdAndUser(id, user)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Note not found"));

        return mapToResponse(note);
    }

    // UPDATE NOTE
    public NoteResponse updateNote(Long id, NoteRequest request) {

        User user = getLoggedInUser();

        Note note = noteRepository.findByIdAndUser(id, user)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Note not found"));

        note.setTitle(request.getTitle());
        note.setContent(request.getContent());
        note.setTag(request.getTag());

        Note updatedNote = noteRepository.save(note);

        return mapToResponse(updatedNote);
    }

    // DELETE NOTE
    public String deleteNote(Long id) {

        User user = getLoggedInUser();

        Note note = noteRepository.findByIdAndUser(id, user)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Note not found"));

        noteRepository.delete(note);

        return "Note deleted successfully";
    }

    // SEARCH NOTES
    public List<NoteResponse> searchNotes(String keyword) {

        User user = getLoggedInUser();

        return noteRepository
                .findByUserAndTitleContainingIgnoreCase(user, keyword)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    // FILTER NOTES BY TAG
    public List<NoteResponse> getNotesByTag(String tag) {

        User user = getLoggedInUser();

        return noteRepository
                .findByUserAndTagIgnoreCase(user, tag)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }
}