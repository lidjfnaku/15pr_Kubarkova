package com.example.practica15;

import android.content.Intent;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class main extends AppCompatActivity {

    private ImageButton moodCalm;
    private ImageView moodRelax;
    private ImageView moodFocus;
    private ImageView moodAnxious;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        moodCalm = findViewById(R.id.imageButton5);
        moodRelax = findViewById(R.id.imageView4);
        moodFocus = findViewById(R.id.imageView6);
        moodAnxious = findViewById(R.id.imageView7);

        View.OnClickListener moodClickListener = v -> {
            resetMoodColors();

            int messageResId = 0;
            int viewId = v.getId();

            if (viewId == R.id.imageButton5) {
                messageResId = R.string.toast_calm;
                moodCalm.setColorFilter(Color.parseColor("#FFC107"), PorterDuff.Mode.SRC_IN);
            } else if (viewId == R.id.imageView4) {
                messageResId = R.string.toast_relaxed;
                moodRelax.setColorFilter(Color.parseColor("#FFC107"), PorterDuff.Mode.SRC_IN);
            } else if (viewId == R.id.imageView6) {
                messageResId = R.string.toast_focused;
                moodFocus.setColorFilter(Color.parseColor("#FFC107"), PorterDuff.Mode.SRC_IN);
            } else if (viewId == R.id.imageView7) {
                messageResId = R.string.toast_anxious;
                moodAnxious.setColorFilter(Color.parseColor("#FFC107"), PorterDuff.Mode.SRC_IN);
            }

            Toast.makeText(main.this, messageResId, Toast.LENGTH_SHORT).show();
        };

        moodCalm.setOnClickListener(moodClickListener);
        moodRelax.setOnClickListener(moodClickListener);
        moodFocus.setOnClickListener(moodClickListener);
        moodAnxious.setOnClickListener(moodClickListener);

        ImageButton imageButton4 = findViewById(R.id.imageButton4);
        ImageButton imageButton9 = findViewById(R.id.imageButton9);

        imageButton4.setOnClickListener(v -> goToProfileActivity());
        imageButton9.setOnClickListener(v -> goToProfileActivity());
    }

    private void resetMoodColors() {
        moodCalm.clearColorFilter();
        moodRelax.clearColorFilter();
        moodFocus.clearColorFilter();
        moodAnxious.clearColorFilter();
    }

    private void goToProfileActivity() {
        Intent intent = new Intent(main.this, profile.class);
        startActivity(intent);
    }
}