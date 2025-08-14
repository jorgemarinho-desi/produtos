package com.example.meuaplicativo; // Certifique-se que seu package está correto

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast; // Import para exibir mensagens
import androidx.appcompat.app.AppCompatActivity;

public class HomeActivity extends AppCompatActivity {

    // 1. Declaração dos botões
    private Button btnCadastrar, btnListar, btnDeletar, btnAtualizar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        // 2. Conexão dos botões com o layout (findViewById)
        btnCadastrar = findViewById(R.id.btnCadastrar);
        btnListar = findViewById(R.id.btnListar);
        btnDeletar = findViewById(R.id.btnDeletar);
        btnAtualizar = findViewById(R.id.btnAtualizar);

        // 3. Ação de clique para os botões
        btnCadastrar.setOnClickListener(v -> {
            Toast.makeText(this, "Abrindo cadastro...", Toast.LENGTH_SHORT).show();
        });

        btnListar.setOnClickListener(v -> {
            Toast.makeText(this, "Abrindo lista...", Toast.LENGTH_SHORT).show();
        });
    }
}