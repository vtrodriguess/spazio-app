package com.example.spazio;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.spazio.classes.ApiClient;
import com.example.spazio.classes.CadastroServico;
import com.example.spazio.classes.TipoServico;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class AdminCadastrarServicoActivity extends AppCompatActivity {

    private EditText txt;
    private Button btnCadastrar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_cadastrar_servico);

        txt = findViewById(R.id.edtNomeServico);
        btnCadastrar = findViewById(R.id.btnCadastrarServico);

        btnCadastrar.setOnClickListener(v -> cadastrarServico());
    }

    private void cadastrarServico() {
        String nome = txt.getText().toString().trim();

        if (nome.isEmpty()) {
            txt.setError("Informe o nome do serviço");
            return;
        }

        TipoServico ts = new TipoServico(nome);

        Call<TipoServico> callCadastro = ApiClient.getApiService().tipoServico(ts);

        callCadastro.enqueue(new Callback<TipoServico>() {
            @Override
            public void onResponse(Call<TipoServico> call, Response<TipoServico> response) {
                if (response.isSuccessful()) {
                    Toast.makeText(AdminCadastrarServicoActivity.this,
                            "Serviço cadastrado com sucesso!",
                            Toast.LENGTH_SHORT).show();
                    finish();
                } else {
                    Toast.makeText(AdminCadastrarServicoActivity.this,
                            "Erro ao cadastrar. Código: " + response.code(),
                            Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<TipoServico> call, Throwable t) {
                Toast.makeText(AdminCadastrarServicoActivity.this,
                        "Falha na conexão: " + t.getMessage(),
                        Toast.LENGTH_SHORT).show();
            }
        });
    }
}