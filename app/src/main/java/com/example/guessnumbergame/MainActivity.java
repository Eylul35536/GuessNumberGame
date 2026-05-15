package com.example.guessnumbergame;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private EditText etGuessInput;
    private Button btnSubmitGuess, btnResetGame;
    private TextView tvAttemptCounter, tvResultMessage, tvHint;

    private int targetNumber, attempts = 0;
    private final int maxAttempts = 10;
    private Random random = new Random();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Görünümleri bağla
        etGuessInput = findViewById(R.id.etGuessInput);
        btnSubmitGuess = findViewById(R.id.btnSubmitGuess);
        btnResetGame = findViewById(R.id.btnResetGame);
        tvAttemptCounter = findViewById(R.id.tvAttemptCounter);
        tvResultMessage = findViewById(R.id.tvResultMessage);
        tvHint = findViewById(R.id.tvHint);

        startNewGame();

        btnSubmitGuess.setOnClickListener(v -> handleGuess());
        btnResetGame.setOnClickListener(v -> startNewGame());
    }

    private void startNewGame() {
        targetNumber = random.nextInt(100) + 1; // 1-100 arası
        attempts = 0;
        tvAttemptCounter.setText("Attempts: 0 / 10");
        tvResultMessage.setText("");
        tvHint.setVisibility(View.GONE);
        etGuessInput.setText("");
        etGuessInput.setError(null);
        etGuessInput.setEnabled(true);
        btnSubmitGuess.setEnabled(true);
    }

    private void handleGuess() {
        String input = etGuessInput.getText().toString();

        if (input.isEmpty()) {
            etGuessInput.setError("Enter a number!");
            return;
        }

        int guess;
        try {
            guess = Integer.parseInt(input);
        } catch (NumberFormatException e) {
            etGuessInput.setError("Invalid number!");
            return;
        }

        attempts++;
        tvAttemptCounter.setText("Attempts: " + attempts + " / 10");

        if (guess == targetNumber) {
            tvResultMessage.setText("Correct!");
            tvResultMessage.setTextColor(Color.GREEN);
            endGame();
        } else {
            tvResultMessage.setTextColor(Color.RED);
            if (guess < targetNumber) tvResultMessage.setText("Too low!");
            else tvResultMessage.setText("Too high!");

            checkHintAndGameOver();
        }
        etGuessInput.setText("");
    }

    private void checkHintAndGameOver() {
        // 3. tahminden sonra ipucu
        if (attempts >= 3) {
            tvHint.setVisibility(View.VISIBLE);
            String hint = (targetNumber % 2 == 0) ? "Even" : "Odd";
            tvHint.setText("Hint: The number is " + hint);
        }

        // 10 deneme sınırı
        if (attempts >= maxAttempts) {
            tvResultMessage.setText("Game Over! Number was: " + targetNumber);
            endGame();
            Toast.makeText(this, "No more attempts!", Toast.LENGTH_SHORT).show();
        }
    }

    private void endGame() {
        etGuessInput.setEnabled(false);
        btnSubmitGuess.setEnabled(false);
    }
}