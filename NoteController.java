package com.vijay.notesapi;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/notes")
public class NoteController {

    private final NoteService noteService;

    public NoteController(NoteService noteService) {
        this.noteService = noteService;
    }

    // Create Note
    @PostMapping
    public Note createNote(@RequestBody Note note) {
        return noteService.createNote(note);
    }

    // Get All Notes
    @GetMapping
    public List<Note> getAllNotes() {
        return noteService.getAllNotes();
    }

    @GetMapping("/{id}")
public Note getNoteById(@PathVariable String id) {
    return noteService.getNoteById(id);
}
    // Update Note
    @PutMapping("/{id}")
    public Note updateNote(@PathVariable String id,
                           @RequestBody Note note) {
        return noteService.updateNote(id, note);
    }

    // Delete Note
    @DeleteMapping("/{id}")
    public String deleteNote(@PathVariable String id) {
        noteService.deleteNote(id);
        return "Note deleted successfully";
    }
}