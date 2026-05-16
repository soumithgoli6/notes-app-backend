package com.soumith.notesapp.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.soumith.notesapp.core.req.NoteRequest;
import com.soumith.notesapp.core.resp.NoteResponse;
import com.soumith.notesapp.core.dto.PageResponse;
import com.soumith.notesapp.core.service.NoteService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/notes")
public class NoteController {

    private final NoteService noteService;

    public NoteController(NoteService noteService) {
        this.noteService = noteService;
    }

    // CREATE NOTE
    @PostMapping
    public NoteResponse createNote(
            @Valid @RequestBody NoteRequest request
    ) {

        return noteService.createNote(request);
    }

    // GET ALL NOTES WITH ENTERPRISE PAGINATION
    @GetMapping
    public PageResponse<NoteResponse> getAllNotes(

            @RequestParam(defaultValue = "0") int page,

            @RequestParam(defaultValue = "5") int size,

            @RequestParam(defaultValue = "id") String sortBy
    ) {

        return noteService.getAllNotes(
                page,
                size,
                sortBy
        );
    }

    // GET NOTE BY ID
    @GetMapping("/{id}")
    public NoteResponse getNoteById(@PathVariable Long id) {

        return noteService.getNoteById(id);
    }

    // UPDATE NOTE
    @PutMapping("/{id}")
    public NoteResponse updateNote(
            @PathVariable Long id,
            @Valid @RequestBody NoteRequest request
    ) {

        return noteService.updateNote(id, request);
    }

    // DELETE NOTE
    @DeleteMapping("/{id}")
    public String deleteNote(@PathVariable Long id) {

        return noteService.deleteNote(id);
    }

    // SEARCH NOTES
    @GetMapping("/search")
    public List<NoteResponse> searchNotes(
            @RequestParam String keyword
    ) {

        return noteService.searchNotes(keyword);
    }

    // FILTER NOTES BY TAG
    @GetMapping("/tag")
    public List<NoteResponse> getNotesByTag(
            @RequestParam String tag
    ) {

        return noteService.getNotesByTag(tag);
    }
}