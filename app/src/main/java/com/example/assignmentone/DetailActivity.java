package com.example.assignmentone;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.widget.ImageView;
import android.widget.TextView;

public class DetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_detail);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.detailRoot), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

// Get the topic index passed from MainActivity
        int topicIndex = getIntent().getIntExtra("topic_index", 0);


// Get the three arrays from arrays.xml
        String[] titles = getResources().getStringArray(
                R.array.string_array_titles);

        String[] contents = getResources().getStringArray(
                R.array.string_array_content);

        String[] images = getResources().getStringArray(
                R.array.string_array_images);


// Get the corresponding data
        String title = titles[topicIndex];
        String content = contents[topicIndex];
        String imageName = images[topicIndex];

// Find the views
        ImageView detailImage = findViewById(R.id.detailImage);
        TextView detailHeaderTitle = findViewById(R.id.detailHeaderTitle);
        TextView detailTitle = findViewById(R.id.detailTitle);
        TextView detailContent = findViewById(R.id.detailContent);

// Update the user interface
        detailHeaderTitle.setText(title);
        detailTitle.setText(title);
        detailContent.setText(content);

// Get the image resource ID
        int imageResource = getResources().getIdentifier(
                imageName,
                "drawable",
                getPackageName()
        );

// Display the corresponding image
        detailImage.setImageResource(imageResource);
    }
}