package com.example.meritoquiz;

import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private TextView questionText;
    private Button answerButton1;
    private Button answerButton2;
    private Button answerButton3;
    private Button answerButton4;
    private TextView resultText;
    private ColorStateList defaultButtonTintList;

    private List<Question> questionList;
    private int currentQuestionIndex = 0;

    // Pomocnicza klasa do przechowywania pytań
    private static class Question {
        String questionText;
        String[] answers;
        String correctAnswer;

        Question(String questionText, String[] answers, String correctAnswer) {
            this.questionText = questionText;
            this.answers = answers;
            this.correctAnswer = correctAnswer;
        }
    }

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

        questionText = findViewById(R.id.question_text);
        answerButton1 = findViewById(R.id.answer_button_1);
        answerButton2 = findViewById(R.id.answer_button_2);
        answerButton3 = findViewById(R.id.answer_button_3);
        answerButton4 = findViewById(R.id.answer_button_4);
        resultText = findViewById(R.id.result_text);
        defaultButtonTintList = answerButton1.getBackgroundTintList();

        initializeQuestions();
        displayQuestion();

        View.OnClickListener answerListener = v -> {
            Button clickedButton = (Button) v;
            String selectedAnswer = clickedButton.getText().toString();
            Question currentQuestion = questionList.get(currentQuestionIndex);

            if (selectedAnswer.equals(currentQuestion.correctAnswer)) {
                resultText.setText("Prawidłowa odpowiedź!");
            } else {
                resultText.setText("Błędna odpowiedź!");
            }

            answerButton1.setEnabled(false);
            answerButton2.setEnabled(false);
            answerButton3.setEnabled(false);
            answerButton4.setEnabled(false);

            Button[] buttons = {answerButton1, answerButton2, answerButton3, answerButton4};
            for (Button button : buttons) {
                if (button.getText().toString().equals(currentQuestion.correctAnswer)) {
                    button.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#B9F6CA")));
                } else {
                    button.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#FFAB91")));
                }
            }

            // Przeniesienie do kolejnego pytania po 1.5 sekundzie
            new Handler().postDelayed(() -> {
                currentQuestionIndex++;
                if (currentQuestionIndex < questionList.size()) {
                    displayQuestion();
                    resultText.setText(""); // wyczyść tekst wynikowy
                } else {
                    // Koniec quizu
                    questionText.setText("Koniec! Dziękujemy za gre!");
                    answerButton1.setVisibility(View.GONE);
                    answerButton2.setVisibility(View.GONE);
                    answerButton3.setVisibility(View.GONE);
                    answerButton4.setVisibility(View.GONE);
                    resultText.setText("");
                }
            }, 1500); // 1.5 opóźnienie
        };

        answerButton1.setOnClickListener(answerListener);
        answerButton2.setOnClickListener(answerListener);
        answerButton3.setOnClickListener(answerListener);
        answerButton4.setOnClickListener(answerListener);
    }

    private void initializeQuestions() {
        questionList = new ArrayList<>();
        // Pytania
        questionList.add(new Question("Na jakiej ulicy znajduje się WSB Gdańsk?", new String[]{"Fryderyka Chopina", "Al. Grunwaldzka", "Wita Stwosza", "Hynka"}, "Al. Grunwaldzka"));
        questionList.add(new Question("W jakich godzinach czynne jest biuro obsługi studenta w środę?", new String[]{"W środę jest zamknięte", "7-13", "8-16", "10-19"}, "8-16"));
        questionList.add(new Question("Ilu studentów zaufało uniwersytetom WSB Merito?", new String[]{"ponad 150", "600 000", "co najmniej 200", "0"}, "600 000"));
        questionList.add(new Question("Czego NIE zrobisz na uczelni?", new String[]{"Zrobisz ksero", "Znajdziesz wolne miejsce parkingowe", "Zrelaksujesz się w cichej strefie studenta", "Wypożyczysz książki"}, "Znajdziesz wolne miejsce parkingowe"));
        questionList.add(new Question("Jakiego systemu LMS (Learning managment system) używają studenci WSB?", new String[]{"Google classroom", "Moodle", "Canvas LMS", "360Learning"}, "Moodle"));
        questionList.add(new Question("Ile jest kierunków na WSB Merito w Gdańsku?", new String[]{"13", "25", "35", "17"}, "25"));
        questionList.add(new Question("W ramach programu Erasmus+ NIE odwiedzisz", new String[]{"Malty", "Niemiec", "Kanady", "Turcji"}, "Kanady"));
        questionList.add(new Question("Aplikacje mobilne i bazy danych to specjalizacja jakiego kierunku?", new String[]{"Ekonomia", "Filologia", "Management", "Informatyka"}, "Informatyka"));
        questionList.add(new Question("Jaka usługa pomaga studentom WSB w znalezieniu praktyk?", new String[]{"JoinIT", "Jooble", "JobTeaser", "Pracuj.pl"}, "JobTeaser"));
        questionList.add(new Question("W którym roku rozpoczęły się pierwsze zajęcia pod marką WSB?", new String[]{"2015", "1998", "2002", "1950"}, "1998"));
    }

    private void displayQuestion() {
        Question currentQuestion = questionList.get(currentQuestionIndex);
        questionText.setText(currentQuestion.questionText);
        answerButton1.setText(currentQuestion.answers[0]);
        answerButton2.setText(currentQuestion.answers[1]);
        answerButton3.setText(currentQuestion.answers[2]);
        answerButton4.setText(currentQuestion.answers[3]);

        Button[] buttons = {answerButton1, answerButton2, answerButton3, answerButton4};
        for (Button button : buttons) {
            button.setBackgroundTintList(defaultButtonTintList);
            button.setEnabled(true);
        }
    }
}
