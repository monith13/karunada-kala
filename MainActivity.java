package com.example.karunadakala;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.view.animation.Animation;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

public class MainActivity extends AppCompatActivity {

    private CardView cardArtForms, cardArtisans, cardWorkshop, cardEvents;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Hide action bar for full-screen cultural feel
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        // Initialize cards
        cardArtForms = findViewById(R.id.cardArtForms);
        cardArtisans = findViewById(R.id.cardArtisans);
        cardWorkshop = findViewById(R.id.cardWorkshop);
        cardEvents   = findViewById(R.id.cardEvents);

        // Animate cards on entry with staggered delays
        animateCardEntrance();

        // Click listeners
        cardArtForms.setOnClickListener(v -> {
            pulseThenNavigate(v, ArtFormActivity.class);
        });

        cardArtisans.setOnClickListener(v -> {
            pulseThenNavigate(v, ArtisanActivity.class);
        });

        cardWorkshop.setOnClickListener(v -> {
            pulseThenNavigate(v, WorkshopActivity.class);
        });

        cardEvents.setOnClickListener(v -> {
            pulseThenNavigate(v, EventActivity.class);
        });
    }

    /**
     * Staggered fade-in + slide-up animation for all cards on screen load.
     */
    private void animateCardEntrance() {
        CardView[] cards = {cardArtForms, cardArtisans, cardWorkshop, cardEvents};
        int delay = 100;

        for (int i = 0; i < cards.length; i++) {
            final CardView card = cards[i];
            card.setAlpha(0f);
            card.setTranslationY(60f);
            card.animate()
                    .alpha(1f)
                    .translationY(0f)
                    .setDuration(400)
                    .setStartDelay(delay * (i + 1))
                    .start();
        }
    }

    /**
     * Quick scale pulse on tap before navigating to next screen.
     */
    private void pulseThenNavigate(View view, Class<?> destination) {
        view.animate()
                .scaleX(0.95f)
                .scaleY(0.95f)
                .setDuration(100)
                .withEndAction(() ->
                        view.animate()
                                .scaleX(1f)
                                .scaleY(1f)
                                .setDuration(100)
                                .withEndAction(() ->
                                        startActivity(new Intent(MainActivity.this, destination))
                                )
                                .start()
                )
                .start();
    }
}