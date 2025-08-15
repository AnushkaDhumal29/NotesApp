package com.v2v.notesapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Button;
import android.text.SpannableString;
import android.text.style.StyleSpan;
import android.graphics.Typeface;
import android.view.ViewGroup;
import android.view.LayoutInflater;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    Button btnAddNote;
    ListView listView;
    public static ArrayList<String> notesList = new ArrayList<>();
    public static ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main); // Your first XML layout

        btnAddNote = findViewById(R.id.btnAddNote);
        listView = findViewById(R.id.listView);

        // Using custom layout for notes
        adapter = new ArrayAdapter<String>(this, R.layout.new_item, R.id.noteText, notesList) {
            @Override
            public View getView(int position, View convertView, ViewGroup parent) {
                View view = super.getView(position, convertView, parent);
                TextView noteText = view.findViewById(R.id.noteText);

                String note = notesList.get(position);
                String[] parts = note.split("\n", 2);

                if (parts.length == 2) {
                    SpannableString spannable = new SpannableString(note);
                    spannable.setSpan(new StyleSpan(Typeface.BOLD), 0, parts[0].length(), 0);
                    noteText.setText(spannable);
                } else {
                    noteText.setText(note);
                }

                return view;
            }
        };

        listView.setAdapter(adapter);

        btnAddNote.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, NewNoteActivity.class);
                startActivity(intent);
            }
        });
    }
}
