package com.example.quizapp_haitam;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    private TextView textViewWelcome;
    private Button buttonStartQuiz, buttonLogout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        textViewWelcome = findViewById(R.id.textViewWelcome);
        buttonStartQuiz = findViewById(R.id.buttonStartQuiz);
        buttonLogout = findViewById(R.id.buttonLogout);

        String username = SharedPrefManager.getInstance(this).getUser();
        textViewWelcome.setText("Welcome, " + username + "!");

        buttonStartQuiz.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, QuizActivity.class)));

        buttonLogout.setOnClickListener(v -> {
            SharedPrefManager.getInstance(MainActivity.this).logout();
            startActivity(new Intent(MainActivity.this, RegisterActivity.class));
            finish();
        });
    }
}
