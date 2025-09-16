// File: MainActivity.java

// 1. Add this package declaration at the very top
package com.example.spacecraft;

import androidx.appcompat.app.AppCompatActivity;
import androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.widget.ImageView;

// 2. Add the import for your R class


public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ImageView imageView = findViewById(R.id.animated_image);

        // 3. (Optional but recommended) Use a lambda for a cleaner listener
        imageView.setOnClickListener(v -> {
            Drawable drawable = imageView.getDrawable();
            if (drawable instanceof AnimatedVectorDrawableCompat) {
                AnimatedVectorDrawableCompat avd = (AnimatedVectorDrawableCompat) drawable;
                avd.start();
            }
        });
    }
}