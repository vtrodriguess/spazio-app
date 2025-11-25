package com.example.spazio;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class PrestadorActivity extends AppCompatActivity {

    private Button btnCadastrarServico;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_prestador);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.rootLayoutPres), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        btnCadastrarServico = findViewById(R.id.btn_cadastrar_servico);

        btnCadastrarServico.setOnClickListener(v -> {
            Intent intent = new Intent(PrestadorActivity.this, CadastrarServicoActivity.class);
            startActivity(intent);
        });
    }

}