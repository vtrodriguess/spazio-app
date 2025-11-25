package com.example.spazio;

import android.content.Intent;
import android.os.Bundle;
import android.widget.LinearLayout;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        LinearLayout layoutMorador = findViewById(R.id.layoutMorador);
        LinearLayout layoutPrestador = findViewById(R.id.layoutPrestador);

        layoutMorador.setOnClickListener(v -> abrirLogin("MORADOR"));
        layoutPrestador.setOnClickListener(v -> abrirLogin("PRESTADOR"));
    }

    private void abrirLogin(String tipo) {
        Intent intent = new Intent(MainActivity.this, LoginActivity.class);
        intent.putExtra("TIPO_PERFIL", tipo);
        startActivity(intent);
    }
}