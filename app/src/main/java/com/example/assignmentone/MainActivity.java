package com.example.assignmentone;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.widget.ImageButton;
import android.widget.Toast;
import android.view.View;
import android.content.Intent;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        ImageButton facilitiesButton = findViewById(R.id.facilitiesButton);
        ImageButton eventsButton = findViewById(R.id.eventsButton);
        ImageButton clubsButton = findViewById(R.id.clubsButton);
        ImageButton supportButton = findViewById(R.id.supportButton);
// Facilities
        facilitiesButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(MainActivity.this,
                        DetailActivity.class);

                intent.putExtra("topic_index", 0);

                startActivity(intent);
            }
        });

// Events
        eventsButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(MainActivity.this,
                        DetailActivity.class);

                intent.putExtra("topic_index", 1);

                startActivity(intent);
            }
        });

// Clubs
        clubsButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(MainActivity.this,
                        DetailActivity.class);

                intent.putExtra("topic_index", 2);

                startActivity(intent);
            }
        });

// Support
        supportButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(MainActivity.this,
                        DetailActivity.class);

                intent.putExtra("topic_index", 3);

                startActivity(intent);
            }
        });
    }
}