package com.v2v.notesapp;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class NewNoteActivity extends AppCompatActivity {

    EditText titleEditText, editTextNote;
    ImageButton btnSave;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.note); // Your second XML layout

        titleEditText = findViewById(R.id.titleEditText);
        editTextNote = findViewById(R.id.editTextNote);
        btnSave = findViewById(R.id.btnSave);

        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String title = titleEditText.getText().toString().trim();
                String note = editTextNote.getText().toString().trim();

                if (title.isEmpty() && note.isEmpty()) {
                    Toast.makeText(NewNoteActivity.this, "Note is empty", Toast.LENGTH_SHORT).show();
                } else {
                    String finalNote = title + "\n" + note;
                    MainActivity.notesList.add(finalNote);
                    MainActivity.adapter.notifyDataSetChanged();
                    finish(); // return to MainActivity
                }
            }
        });
    }
}
