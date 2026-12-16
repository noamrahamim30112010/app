package com.katza.myfirstappnoam98;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.ImageView;
import android.view.View;
import android.util.Log;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    EditText etGuess;

    Button btnCheck, btnNewGame;
    Button btnPlus, btnMinus, btnPlus10, btnMinus10;

    TextView tvMessage, tvCounter, tvHistory;

    ImageView imgWin;

    int secretNumber;
    int counter;
    String history;

    Random random = new Random();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etGuess = findViewById(R.id.etGuess);

        btnCheck = findViewById(R.id.btnCheck);
        btnNewGame = findViewById(R.id.btnNewGame);

        btnPlus = findViewById(R.id.btnPlus);
        btnMinus = findViewById(R.id.btnMinus);
        btnPlus10 = findViewById(R.id.btnPlus10);
        btnMinus10 = findViewById(R.id.btnMinus10);

        tvMessage = findViewById(R.id.tvMessage);
        tvCounter = findViewById(R.id.tvCounter);
        tvHistory = findViewById(R.id.tvHistory);

        imgWin = findViewById(R.id.imgWin);

        newGame();

        btnPlus.setOnClickListener(v -> changeNumber(1));
        btnMinus.setOnClickListener(v -> changeNumber(-1));

        btnPlus10.setOnClickListener(v -> changeNumber(10));
        btnMinus10.setOnClickListener(v -> changeNumber(-10));

        btnCheck.setOnClickListener(v -> checkGuess());
        btnNewGame.setOnClickListener(v -> newGame());
    }

    public void changeNumber(int amount) {

        int number;

        try {
            number = Integer.parseInt(etGuess.getText().toString());
        } catch (NumberFormatException e) {
            number = 50;
        }

        if (number > 100) {
            number = 100;
        }

        if (number < 1) {
            number = 1;
        }

        number = number + amount;

        if (number > 100) {
            number = 100;
        }

        if (number < 1) {
            number = 1;
        }

        etGuess.setText("" + number);
    }

    public void checkGuess() {

        String input = etGuess.getText().toString();

        if (input.isEmpty()) {
            tvMessage.setText("יש להכניס מספר");
            return;
        }

        int guess;

        try {
            guess = Integer.parseInt(input);
        } catch (NumberFormatException e) {
            tvMessage.setText("יש להכניס מספר חוקי");
            return;
        }

        if (guess < 1 || guess > 100) {
            tvMessage.setText("יש להכניס מספר בין 1 ל-100");
            return;
        }

        counter++;

        tvCounter.setText("מספר ניסיונות: " + counter);

        if (history.isEmpty()) {
            history = "" + guess;
        } else {
            history = history + ", " + guess;
        }

        tvHistory.setText("היסטוריית ניחושים:\n" + history);

        int distance = Math.abs(secretNumber - guess);
        String hint;

        if (distance <= 5) {
            hint = "🔥 חם מאוד";
        } else if (distance <= 15) {
            hint = "🌡️ חם";
        } else {
            hint = "❄️ קר";
        }

        if (guess > secretNumber) {

            tvMessage.setText("המספר גדול מדי, נסה מספר קטן יותר ⬇️\n" + hint);

        } else if (guess < secretNumber) {

            tvMessage.setText("המספר קטן מדי, נסה מספר גדול יותר ⬆️\n" + hint);

        } else {

            tvMessage.setText("כל הכבוד! גילית את המספר הנכון ב-"
                    + counter + " ניסיונות!");

            imgWin.setVisibility(View.VISIBLE);

            btnCheck.setEnabled(false);
            etGuess.setEnabled(false);

            btnPlus.setEnabled(false);
            btnMinus.setEnabled(false);
            btnPlus10.setEnabled(false);
            btnMinus10.setEnabled(false);
        }
    }

    public void newGame() {

        secretNumber = random.nextInt(100) + 1;

        Log.d("GuessGame", "Secret number: " + secretNumber);

        counter = 0;
        history = "";

        etGuess.setText("50");
        tvMessage.setText("בהצלחה!");
        tvCounter.setText("מספר ניסיונות: 0");
        tvHistory.setText("היסטוריית ניחושים:");

        imgWin.setVisibility(View.GONE);

        btnCheck.setEnabled(true);
        etGuess.setEnabled(true);

        btnPlus.setEnabled(true);
        btnMinus.setEnabled(true);
        btnPlus10.setEnabled(true);
        btnMinus10.setEnabled(true);
    }
}