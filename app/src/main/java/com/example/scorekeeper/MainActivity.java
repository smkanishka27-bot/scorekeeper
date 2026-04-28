package com.example.scorekeeper;

import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    int scoreA = 0;
    int scoreB = 0;

    TextView tvA, tvB;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvA = findViewById(R.id.scoreA);
        tvB = findViewById(R.id.scoreB);

        // Team A buttons
        findViewById(R.id.a1).setOnClickListener(v -> updateScore('A',1));
        findViewById(R.id.a2).setOnClickListener(v -> updateScore('A',2));
        findViewById(R.id.a3).setOnClickListener(v -> updateScore('A',3));

        // Team B buttons
        findViewById(R.id.b1).setOnClickListener(v -> updateScore('B',1));
        findViewById(R.id.b2).setOnClickListener(v -> updateScore('B',2));
        findViewById(R.id.b3).setOnClickListener(v -> updateScore('B',3));

        // Reset
        findViewById(R.id.reset).setOnClickListener(v -> resetGame());
    }

    // ================= SCORE FUNCTION =================
    void updateScore(char team, int points){

        if(team=='A'){
            scoreA += points;
            if(scoreA < 0) scoreA = 0;
            tvA.setText(String.valueOf(scoreA));
        }
        else{
            scoreB += points;
            if(scoreB < 0) scoreB = 0;
            tvB.setText(String.valueOf(scoreB));
        }

        // highlight winner
        if(scoreA > scoreB){
            tvA.setTextColor(getColor(android.R.color.holo_green_dark));
            tvB.setTextColor(getColor(android.R.color.black));
        }
        else if(scoreB > scoreA){
            tvB.setTextColor(getColor(android.R.color.holo_green_dark));
            tvA.setTextColor(getColor(android.R.color.black));
        }

        // winner popup
        if(scoreA >= 50){
            Toast.makeText(this,"Team A Wins!",Toast.LENGTH_LONG).show();
        }
        if(scoreB >= 50){
            Toast.makeText(this,"Team B Wins!",Toast.LENGTH_LONG).show();
        }
    }

    // ================= RESET =================
    void resetGame(){
        scoreA = 0;
        scoreB = 0;

        tvA.setText("0");
        tvB.setText("0");

        Toast.makeText(this,"Game Reset",Toast.LENGTH_SHORT).show();
    }

    // ================= SAVE STATE =================
    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState){
        super.onSaveInstanceState(outState);
        outState.putInt("A",scoreA);
        outState.putInt("B",scoreB);
    }

    // ================= RESTORE STATE =================
    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState){
        super.onRestoreInstanceState(savedInstanceState);

        scoreA = savedInstanceState.getInt("A");
        scoreB = savedInstanceState.getInt("B");

        tvA.setText(String.valueOf(scoreA));
        tvB.setText(String.valueOf(scoreB));
    }
}
