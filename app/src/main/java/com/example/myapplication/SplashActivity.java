package com.example.myapplication;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

@SuppressLint("CustomSplashScreen")
public class SplashActivity extends AppCompatActivity {


    private static final int SPLASH_DELAY = 4000;
    private ProgressBar progressBar;
    private TextView spProgress;
    private int progressStatus = 0;
    private Handler handler = new Handler();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_splash);

        progressBar = findViewById(R.id.spProgress);
        spProgress = findViewById(R.id.spProgressText);
        startAnimations();
        Loading();
    }

    private void startAnimations() {
        ImageView imageView = findViewById(R.id.spLogo);
        TextView textView = findViewById(R.id.spName);
        TextView textView1 = findViewById(R.id.spLoadText);
        Animation bounceAnim = AnimationUtils.loadAnimation(this, R.anim.bounceanimation);
        imageView.startAnimation(bounceAnim);
        Animation fadeInAnim = AnimationUtils.loadAnimation(this, R.anim.fadein);
        textView.startAnimation(fadeInAnim);
        Animation slideUpAnim = AnimationUtils.loadAnimation(this, R.anim.slideup);
        textView1.startAnimation(slideUpAnim);
    }


    private void Loading() {
        new Thread(new Runnable() {
            @Override
            public void run() {
                while (progressStatus < 100) {
                    progressStatus += 2;

                    handler.post(new Runnable() {
                        @SuppressLint("SetTextI18n")
                        @Override
                        public void run() {
                            progressBar.setProgress(progressStatus);
                            spProgress.setText(progressStatus + "%");
                        }
                    });

                    try {
                        Thread.sleep(80); // Плавность
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
                handler.postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        Intent intent = new Intent(SplashActivity.this, MainActivity.class);
                        startActivity(intent);
                        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
                        finish();
                    }
                }, 500);
            }
        }).start();
    }
    @Override
    protected void onPause() {
        super.onPause();
        findViewById(R.id.spLogo).clearAnimation();
        findViewById(R.id.spName).clearAnimation();
        findViewById(R.id.spLoadText).clearAnimation();
    }
}