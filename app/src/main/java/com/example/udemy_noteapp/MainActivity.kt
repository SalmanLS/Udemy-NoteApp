package com.example.udemy_noteapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.udemy_noteapp.screen.NoteScreen
import com.example.udemy_noteapp.screen.NoteViewModel
import com.example.udemy_noteapp.ui.theme.UdemyNoteAppTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            UdemyNoteAppTheme {
                val noteViewModel = viewModel<NoteViewModel>()
                NotesApp(noteViewModel = noteViewModel)
            }
        }
    }
}

@Composable
fun NotesApp(noteViewModel: NoteViewModel) {
    val noteList = noteViewModel.noteList.collectAsState().value
    NoteScreen(
        noteList = noteList,
        onAddNote = { note ->
            noteViewModel.addNote(note)
        },
        onRemoveNote = { note ->
            noteViewModel.deleteNote(note)
        }
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    UdemyNoteAppTheme {
    }
}