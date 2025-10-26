package com.example.quiz_app_haitam2;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.bumptech.glide.Glide;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;

public class Quiz2 extends AppCompatActivity {

    private TextView questionTextView;
    private RadioGroup radioGroup;
    private RadioButton optionA, optionB;
    private Button nextButton;
    private ImageView imageView;

    private FirebaseFirestore db;
    private String correctAnswer = "";
    private int score;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz2);

        questionTextView = findViewById(R.id.questionTextView);
        radioGroup = findViewById(R.id.radioGroup);
        optionA = findViewById(R.id.optionA);
        optionB = findViewById(R.id.optionB);
        nextButton = findViewById(R.id.nextButton);
        imageView = findViewById(R.id.imageView);

        db = FirebaseFirestore.getInstance();
        score = getIntent().getIntExtra("score", 0);

        loadQuizQuestion();

        nextButton.setOnClickListener(v -> {
            int selectedId = radioGroup.getCheckedRadioButtonId();

            if (selectedId == -1) {
                Toast.makeText(this, "Please select an answer", Toast.LENGTH_SHORT).show();
            } else {
                RadioButton selectedRadio = findViewById(selectedId);
                String answer = selectedRadio.getTag().toString();

                if (answer.equals(correctAnswer)) {
                    Toast.makeText(this, "✅ Correct!", Toast.LENGTH_SHORT).show();
                    score++;
                } else {
                    Toast.makeText(this, "❌ Wrong!", Toast.LENGTH_SHORT).show();
                }

                // Replace with next quiz activity if you have more
                Intent intent = new Intent(Quiz2.this, Quiz3.class);
                intent.putExtra("score", score);
                startActivity(intent);
                finish();
            }
        });
    }

    private void loadQuizQuestion() {
        db.collection("quizzes")
                .get()
                .addOnSuccessListener(queryDocumentSnapshots -> {
                    if (!queryDocumentSnapshots.isEmpty() && queryDocumentSnapshots.size() > 1) {
                        QueryDocumentSnapshot document = (QueryDocumentSnapshot) queryDocumentSnapshots.getDocuments().get(1); // Second question

                        String question = document.getString("question");
                        String option1 = document.getString("option1");
                        String option2 = document.getString("option2");
                        String imageUrl = document.getString("q2img");
                        correctAnswer = document.getString("correctanswer");

                        questionTextView.setText(question);
                        optionA.setText(option1);
                        optionA.setTag("A");

                        optionB.setText(option2);
                        optionB.setTag("B");

                        Glide.with(this).load(imageUrl).into(imageView);
                    }
                })
                .addOnFailureListener(e -> Toast.makeText(this, "Error loading question", Toast.LENGTH_SHORT).show());
    }
}
