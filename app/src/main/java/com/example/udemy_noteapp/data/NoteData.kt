package com.example.udemy_noteapp.data

import com.example.udemy_noteapp.model.Note

class NoteDataSource {
    fun loadNotes(): List<Note> {
        return listOf(
            Note(
                title = "A good day",
                description = "We went on a vacation by the lake"
            ),
            Note(
                title = "Android Compose",
                description = "Working on Android Compose course today"
            )
        )
    }
}