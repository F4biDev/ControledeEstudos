package br.com.etecia.myapp;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.ProgressBar;


import androidx.appcompat.app.AppCompatActivity;

public class SplashActivity extends AppCompatActivity {

    private int progresso = 0;
    private final Handler handler = new Handler(Looper.getMainLooper());
    private ProgressBar progressBar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.layout_splash);

        progressBar = findViewById(R.id.progressBar);

        handler.post(atualizarBarra);
    }

    private final Runnable atualizarBarra = new Runnable() {
        @Override
        public void run() {
            progresso += 2;
            progressBar.setProgress(progresso);

            if (progresso < 100) {
                handler.postDelayed(this, 50);
            } else {
                startActivity(new Intent(SplashActivity.this, MenuPrincipalActivity.class));
                finish();
            }
        }
    };

    @Override
    protected void onDestroy() {
        super.onDestroy();
        handler.removeCallbacks(atualizarBarra);
    }
}