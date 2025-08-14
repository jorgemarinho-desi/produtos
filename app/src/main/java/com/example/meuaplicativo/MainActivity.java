package com.example.meuaplicativo;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private Button btnIrParaListagem;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        Button btnIrParaCadastro = findViewById(R.id.btnIrParaCadastro);
        btnIrParaListagem = findViewById(R.id.btnIrParaListagem);


        btnIrParaListagem.setOnClickListener(v -> {
            // Cria uma "intenção" de ir da tela atual (MainActivity) para a ListarProdutosActivity
            Intent intent = new Intent(MainActivity.this, Produto.class);
            // Inicia a nova tela
            startActivity(intent);
        });


    }
}