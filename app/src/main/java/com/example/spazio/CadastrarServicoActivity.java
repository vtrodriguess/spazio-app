package com.example.spazio;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.spazio.classes.ApiClient;
import com.example.spazio.classes.CadastroServico;
import com.example.spazio.classes.TipoServico;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class CadastrarServicoActivity extends AppCompatActivity {

    private AutoCompleteTextView autoServico;
    private EditText edtValor;
    private Button btnCadastrar;
    private ImageButton btnMostrarLista;

    private List<TipoServico> listaServicos = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cadastrar_servico);

        autoServico = findViewById(R.id.autoServico);
        edtValor = findViewById(R.id.edtValor);
        btnCadastrar = findViewById(R.id.btnCadastrarServico);
        btnMostrarLista = findViewById(R.id.btnMostrarLista);

        carregarServicos();

        btnMostrarLista.setOnClickListener(v -> autoServico.showDropDown());

        btnCadastrar.setOnClickListener(v -> {
            String servicoSelecionado = autoServico.getText().toString().trim();
            String valorStr = edtValor.getText().toString().trim();

            if (servicoSelecionado.isEmpty() || valorStr.isEmpty()) {
                Toast.makeText(this, "Preencha todos os campos", Toast.LENGTH_SHORT).show();
                return;
            }

            double valor = Double.parseDouble(valorStr);

            TipoServico tipoSelecionado = null;
            for (TipoServico ts : listaServicos) {
                if (ts.getNome().equals(servicoSelecionado)) {
                    tipoSelecionado = ts;
                    break;
                }
            }

            if (tipoSelecionado == null) {
                Toast.makeText(this, "Serviço inválido", Toast.LENGTH_SHORT).show();
                return;
            }

            Long idPrestador = getIdPrestadorLogado();

            CadastroServico cs = new CadastroServico(idPrestador, tipoSelecionado.getId(), valor);

            Call<CadastroServico> callCadastro = ApiClient.getApiService().cadastrarS(cs);
            callCadastro.enqueue(new Callback<CadastroServico>() {
                @Override
                public void onResponse(Call<CadastroServico> call, Response<CadastroServico> response) {
                    if (response.isSuccessful()) {
                        Toast.makeText(CadastrarServicoActivity.this, "Serviço cadastrado com sucesso!", Toast.LENGTH_SHORT).show();
                        autoServico.setText("");
                        edtValor.setText("");
                    } else {
                        Toast.makeText(CadastrarServicoActivity.this, "Erro ao cadastrar serviço", Toast.LENGTH_SHORT).show();
                    }
                }

                @Override
                public void onFailure(Call<CadastroServico> call, Throwable t) {
                    Toast.makeText(CadastrarServicoActivity.this, "Falha na comunicação com o servidor", Toast.LENGTH_SHORT).show();
                }
            });
        });
    }

    private void carregarServicos() {
        Call<List<TipoServico>> call = ApiClient.getApiService().getTipoServicos();
        call.enqueue(new Callback<List<TipoServico>>() {
            @Override
            public void onResponse(Call<List<TipoServico>> call, Response<List<TipoServico>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    listaServicos = response.body();
                    List<String> nomesServicos = new ArrayList<>();
                    for (TipoServico ts : listaServicos) {
                        nomesServicos.add(ts.getNome());
                    }
                    ArrayAdapter<String> adapter = new ArrayAdapter<>(CadastrarServicoActivity.this,
                            android.R.layout.simple_dropdown_item_1line, nomesServicos);
                    autoServico.setAdapter(adapter);
                    autoServico.setOnFocusChangeListener((v, hasFocus) -> {
                        if (hasFocus) autoServico.showDropDown();
                    });
                }
            }

            @Override
            public void onFailure(Call<List<TipoServico>> call, Throwable t) {
                Toast.makeText(CadastrarServicoActivity.this, "Erro ao carregar serviços", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private Long getIdPrestadorLogado() {
        return 3L;
    }
}