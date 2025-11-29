package com.example.miniquiz;

import android.app.AlertDialog;
import android.os.Bundle;
import android.os.Handler;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;

public class MainActivity extends AppCompatActivity {

    private ArrayList<Question> questions;
    private int score;
    private int currentQuestionIndex;
    private TextView scoreText;
    private LinearLayout quizArea;
    private Button answerA, answerB, answerC;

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

        Button startQuiz = findViewById(R.id.startQuiz);
        Button resetQuiz = findViewById(R.id.resetQuiz);

        quizArea = findViewById(R.id.answerArea);
        scoreText = findViewById(R.id.scoreText);

        answerA = findViewById(R.id.answerA);
        answerB = findViewById(R.id.answerB);
        answerC = findViewById(R.id.answerC);

        score = 0;
        currentQuestionIndex = 0;
        questions = new ArrayList<>();
        questions.add(new Question("Stolica Włoch to: ", "Rzym", "Paryż", "Madryt", "Rzym"));
        questions.add(new Question("Stolica Polski to: ", "Warszawa", "Kraków", "Gdańsk", "Warszawa"));
        questions.add(new Question("Największa planeta w Układzie Słonecznym to: ", "Jowisz", "Mars", "Saturn", "Jowisz"));
        questions.add(new Question("Kto napisał 'Pana Tadeusza'? ", "Adam Mickiewicz", "Juliusz Słowacki", "Henryk Sienkiewicz", "Adam Mickiewicz"));
        questions.add(new Question("Stolica Francji to: ", "Paryż", "Londyn", "Berlin", "Paryż"));

        Collections.shuffle(questions);

        startQuiz.setOnClickListener(v -> {
            quizArea.setVisibility(LinearLayout.VISIBLE);
            score = 0;
            currentQuestionIndex = 0;
            setScore();
            showNextQuestion();
        });

        resetQuiz.setOnClickListener(v -> {
            quizArea.setVisibility(LinearLayout.GONE);
            score = 0;
            setScore();
        });

        answerA.setOnClickListener(v -> checkAnswer(answerA.getText().toString()));
        answerB.setOnClickListener(v -> checkAnswer(answerB.getText().toString()));
        answerC.setOnClickListener(v -> checkAnswer(answerC.getText().toString()));
    }

    private void setScore() {
        scoreText.setText("Wynik " + score + "/5");
    }

    private void showNextQuestion() {
        if (currentQuestionIndex < questions.size()) {
            Question currentQuestion = questions.get(currentQuestionIndex);

            RadioGroup radioGroup = findViewById(R.id.radioGroup);
            radioGroup.clearCheck();

            TextView questionText = findViewById(R.id.questionText);
            questionText.setText(currentQuestion.getQuestion());
            answerA.setText(currentQuestion.getAnswerA());
            answerB.setText(currentQuestion.getAnswerB());
            answerC.setText(currentQuestion.getAnswerC());
        } else {
            quizArea.setVisibility(LinearLayout.GONE);
            scoreText.setText("Koniec quizu! Twój wynik: " + score + "/5");
        }
    }


    private void checkAnswer(String answer) {
        Question currentQuestion = questions.get(currentQuestionIndex);
        boolean isCorrect = currentQuestion.checkAnswer(answer);


        if (isCorrect) {
            Toast.makeText(this, "Poprawna odpowiedź!", Toast.LENGTH_SHORT).show();
            score++;
        } else {
            Toast.makeText(this, "Niepoprawna odpowiedź!", Toast.LENGTH_SHORT).show();
        }


        currentQuestionIndex++;

        new Handler().postDelayed(this::showNextQuestion, 1000);

        setScore();
    }

    public class Question {
        private String question;
        private String answerA;
        private String answerB;
        private String answerC;
        private String correctAnswer;

        public Question(String question, String answerA, String answerB, String answerC, String correctAnswer) {
            this.question = question;
            this.answerA = answerA;
            this.answerB = answerB;
            this.answerC = answerC;
            this.correctAnswer = correctAnswer;
        }

        public String getQuestion() {
            return question;
        }

        public String getAnswerA() {
            return answerA;
        }

        public String getAnswerB() {
            return answerB;
        }

        public String getAnswerC() {
            return answerC;
        }

        public boolean checkAnswer(String answer) {
            return Objects.equals(correctAnswer, answer);
        }
    }
}
