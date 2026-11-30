package com.vijay.notesapi;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class NoteService {

    private final NoteRepository noteRepository;

    public NoteService(NoteRepository noteRepository) {
        this.noteRepository = noteRepository;
    }

    // Create Note
    public Note createNote(Note note) {
        return noteRepository.save(note);
    }

    // Get All Notes
    public List<Note> getAllNotes() {
        return noteRepository.findAll();
    }

    public Note getNoteById(String id) {
    return noteRepository.findById(id).orElse(null);
}

    // Update Note
    public Note updateNote(String id, Note updatedNote) {

        Note existingNote = getNoteById(id);

        existingNote.setTitle(updatedNote.getTitle());
        existingNote.setContent(updatedNote.getContent());
        existingNote.setCategory(updatedNote.getCategory());

        return noteRepository.save(existingNote);
    }

    // Delete Note
    public void deleteNote(String id) {
        noteRepository.deleteById(id);
    }
}