package com.example.cabaning_apps;

import android.os.Bundle;
import android.view.DragEvent;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    TextView dog, cat, bird;
    TextView homeDog, homeCat, homeBird;
    TextView result;

    int score = 0; // count correct answers

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // ANIMALS
        dog = findViewById(R.id.dog);
        cat = findViewById(R.id.cat);
        bird = findViewById(R.id.bird);

        // HOMES
        homeDog = findViewById(R.id.homeDog);
        homeCat = findViewById(R.id.homeCat);
        homeBird = findViewById(R.id.homeBird);

        result = findViewById(R.id.result);

        // DRAG START
        View.OnLongClickListener dragStart = v -> {
            View.DragShadowBuilder shadow = new View.DragShadowBuilder(v);
            v.startDragAndDrop(null, shadow, v, 0);
            return true;
        };

        dog.setOnLongClickListener(dragStart);
        cat.setOnLongClickListener(dragStart);
        bird.setOnLongClickListener(dragStart);

        // DROP LOGIC
        View.OnDragListener dropListener = (v, event) -> {

            if (event.getAction() == DragEvent.ACTION_DROP) {

                View dragged = (View) event.getLocalState();

                // CORRECT MATCHES
                if (dragged.getId() == R.id.dog && v.getId() == R.id.homeDog) {
                    result.setText("Correct! 🐶");
                    score++;
                    dog.setVisibility(View.INVISIBLE);
                }
                else if (dragged.getId() == R.id.cat && v.getId() == R.id.homeCat) {
                    result.setText("Correct! 🐱");
                    score++;
                    cat.setVisibility(View.INVISIBLE);
                }
                else if (dragged.getId() == R.id.bird && v.getId() == R.id.homeBird) {
                    result.setText("Correct! 🐦");
                    score++;
                    bird.setVisibility(View.INVISIBLE);
                }

                // WRONG
                else {
                    result.setText("Try again 😊");
                }

                // CHECK IF FINISHED
                if (score == 3) {
                    result.setText("Good job!");
                }
            }
            return true;
        };

        homeDog.setOnDragListener(dropListener);
        homeCat.setOnDragListener(dropListener);
        homeBird.setOnDragListener(dropListener);
    }
}