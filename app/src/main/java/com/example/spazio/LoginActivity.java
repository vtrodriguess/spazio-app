package com.example.spazio;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.spazio.classes.ApiClient;
import com.example.spazio.classes.ApiService;
import com.example.spazio.classes.LoginRequest;
import com.example.spazio.classes.Usuario;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class LoginActivity extends AppCompatActivity {

    private String tipoPerfil;
    private EditText edtEmail, edtSenha;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        tipoPerfil = getIntent().getStringExtra("TIPO_PERFIL");
        if (tipoPerfil != null) {
            tipoPerfil = tipoPerfil.toUpperCase();
        }

        Log.d("LoginActivity", "tipoPerfil recebido: " + tipoPerfil);

        edtEmail = findViewById(R.id.edtEmail);
        edtSenha = findViewById(R.id.edtSenha);
        Button btnCadastrar = findViewById(R.id.btnCadastrar);
        Button btnEntrar = findViewById(R.id.btnEntrar);

        if ("ADMIN".equals(tipoPerfil)) {
            btnCadastrar.setVisibility(Button.GONE);
        }

        btnCadastrar.setOnClickListener(v -> abrirCadastro());
        btnEntrar.setOnClickListener(v -> loginUsuario());
    }

    private void abrirCadastro() {
        Intent intent;
        if ("MORADOR".equals(tipoPerfil)) {
            intent = new Intent(this, CadastroMoradorActivity.class);
        } else if ("PRESTADOR".equals(tipoPerfil)) {
            intent = new Intent(this, CadastroPrestadorActivity.class);
        } else {
            Toast.makeText(this, "Tipo de cadastro inválido", Toast.LENGTH_SHORT).show();
            return;
        }
        startActivity(intent);
    }

    private void loginUsuario() {
        String email = edtEmail.getText().toString().trim();
        String senha = edtSenha.getText().toString().trim();

        if (email.isEmpty() || senha.isEmpty()) {
            Toast.makeText(this, "Preencha todos os campos", Toast.LENGTH_SHORT).show();
            return;
        }

        ApiService apiService = ApiClient.getApiService();
        Call<Usuario> call = apiService.login(new LoginRequest(email, senha));
        call.enqueue(new Callback<Usuario>() {
            @Override
            public void onResponse(Call<Usuario> call, Response<Usuario> response) {
                if (response.isSuccessful() && response.body() != null) {
                    Usuario usuario = response.body();
                    abrirHome(usuario);
                } else {
                    Toast.makeText(LoginActivity.this, "Usuário ou senha inválidos", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<Usuario> call, Throwable t) {
                t.printStackTrace();
                Toast.makeText(LoginActivity.this, "Erro ao conectar à API", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void abrirHome(Usuario usuario) {
        if (usuario == null || usuario.getTipoPerfil() == null) {
            Toast.makeText(this, "Perfil inválido", Toast.LENGTH_SHORT).show();
            return;
        }

        String perfil = usuario.getTipoPerfil().toUpperCase();
        Intent intent;

        switch (perfil) {
            case "MORADOR":
                intent = new Intent(this, MoradorActivity.class);
                break;
            case "PRESTADOR":
                intent = new Intent(this, PrestadorActivity.class);
                break;
            case "ADMIN":
                intent = new Intent(this, AdminActivity.class);
                break;
            default:
                Toast.makeText(this, "Tipo de usuário desconhecido", Toast.LENGTH_SHORT).show();
                return;
        }

        intent.putExtra("TIPO_PERFIL", perfil);
        startActivity(intent);
        finish();
    }
}