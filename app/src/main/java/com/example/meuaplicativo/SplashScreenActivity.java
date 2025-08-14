package com.example.meuaplicativo; // 1. NOME DO PACOTE CORRIGIDO

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper; // Import necessário para o Handler
import androidx.appcompat.app.AppCompatActivity;

public class SplashScreenActivity extends AppCompatActivity {

    private static final int SPLASH_TIME_OUT = 3000; // 3 segundos

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash_screen); // Verifique se o nome do seu layout XML é este

        // Delay para abrir a HomeActivity
        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            // 2. INTENT CORRIGIDO (sem repetir HomeActivity)
            Intent intent = new Intent(SplashScreenActivity.this, com.example.meuaplicativo.HomeActivity.class);
            startActivity(intent);
            finish(); // fecha a splash para não voltar nela com o botão "voltar"
        }, SPLASH_TIME_OUT);
    }
}