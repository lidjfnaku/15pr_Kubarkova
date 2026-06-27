package com.example.practica15;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class login extends AppCompatActivity {

    private EditText editTextEmail;
    private EditText editTextPassword;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.login);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        editTextEmail = findViewById(R.id.editTextTextEmailAddress);
        editTextPassword = findViewById(R.id.editTextTextPassword);
        Button buttonSignIn = findViewById(R.id.button2);
        Button buttonProfile = findViewById(R.id.button3);


        buttonSignIn.setOnClickListener(v -> {

            if (isFieldsValid()) {

                Intent intent = new Intent(login.this, main.class);
                startActivity(intent);

            } else {

                Toast.makeText(login.this, "Пожалуйста, заполните все поля", Toast.LENGTH_SHORT).show();
            }
        });


        buttonProfile.setOnClickListener(v -> {

            Intent intent = new Intent(login.this, main.class);
            startActivity(intent);

        });
    }


    private boolean isFieldsValid() {
        String email = editTextEmail.getText().toString().trim();
        String password = editTextPassword.getText().toString().trim();



        return !email.isEmpty() && !password.isEmpty();
    }
}