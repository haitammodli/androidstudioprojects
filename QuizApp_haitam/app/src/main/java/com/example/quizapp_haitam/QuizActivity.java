package com.example.quizapp_haitam;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Arrays;
import java.util.List;

public class QuizActivity extends AppCompatActivity {
    private TextView textViewQuestion;
    private RadioGroup radioGroupOptions;
    private Button buttonNext;
    private List<Question> questionList;
    private int currentQuestionIndex = 0, score = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz);

        textViewQuestion = findViewById(R.id.textViewQuestion);
        radioGroupOptions = findViewById(R.id.radioGroupOptions);
        buttonNext = findViewById(R.id.buttonNext);

        questionList = Arrays.asList(
                new Question("Which muscle group do squats primarily target?",
                        Arrays.asList("Chest", "Legs", "Arms", "Back"), "Legs"),

                new Question("What is the recommended daily protein intake for muscle growth?",
                        Arrays.asList("0.5g per kg", "1.6g per kg", "3.0g per kg", "5.0g per kg"), "1.6g per kg"),

                new Question("Which exercise is best for strengthening the back muscles?",
                        Arrays.asList("Bench Press", "Pull-ups", "Squats", "Lunges"), "Pull-ups"),

                new Question("What does 'hypertrophy' refer to in fitness?",
                        Arrays.asList("Fat Loss", "Muscle Growth", "Endurance Training", "Stretching"), "Muscle Growth"),

                new Question("Which macronutrient is the body's primary source of energy?",
                        Arrays.asList("Protein", "Carbohydrates", "Fats", "Vitamins"), "Carbohydrates"),

                new Question("How long should you rest between sets for muscle gain?",
                        Arrays.asList("15 seconds", "30-90 seconds", "5 minutes", "No rest"), "30-90 seconds"),

                new Question("Which of these exercises is an isolation movement?",
                        Arrays.asList("Deadlift", "Squat", "Bicep Curl", "Pull-up"), "Bicep Curl"),

                new Question("What is the benefit of compound exercises?",
                        Arrays.asList("They target multiple muscle groups", "They only focus on one muscle",
                                "They burn fewer calories", "They don’t require weights"),
                        "They target multiple muscle groups")
        );


        loadQuestion();

        buttonNext.setOnClickListener(v -> {
            int selectedId = radioGroupOptions.getCheckedRadioButtonId();
            if (selectedId != -1) {
                RadioButton selectedRadioButton = findViewById(selectedId);
                if (selectedRadioButton.getText().toString().equals(questionList.get(currentQuestionIndex).getAnswer())) {
                    score++;
                }
                currentQuestionIndex++;
                if (currentQuestionIndex < questionList.size()) {
                    loadQuestion();
                } else {
                    Intent intent = new Intent(QuizActivity.this, ResultActivity.class);
                    intent.putExtra("score", score);
                    startActivity(intent);
                    finish();
                }
            }
        });
    }

    private void loadQuestion() {
        Question q = questionList.get(currentQuestionIndex);
        textViewQuestion.setText(q.getQuestion());
        radioGroupOptions.clearCheck();
        for (int i = 0; i < radioGroupOptions.getChildCount(); i++) {
            ((RadioButton) radioGroupOptions.getChildAt(i)).setText(q.getOptions().get(i));
        }
    }
}
