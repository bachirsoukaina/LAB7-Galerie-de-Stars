package com.example.lab7_galerie_de_stars.screen999;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import com.example.lab7_galerie_de_stars.R;

public class WelcomeScreen999 extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_welcome999);

        ImageView splash999 = findViewById(R.id.splashIcon999);

        splash999.animate()
                .rotation(360f)
                .setDuration(1000)
                .withEndAction(() ->
                    splash999.animate()
                            .scaleX(1.3f).scaleY(1.3f)
                            .setDuration(500)
                            .withEndAction(() ->
                                splash999.animate()
                                        .alpha(0f)
                                        .translationYBy(-800f)
                                        .setDuration(800)
                                        .withEndAction(() -> {
                                            startActivity(new Intent(
                                                    WelcomeScreen999.this,
                                                    GalleryScreen999.class));
                                            finish();
                                        })
                            )
                );
    }
}
