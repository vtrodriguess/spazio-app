package com.example.spazio;

import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.spazio.classes.ApiClient;
import com.example.spazio.classes.TipoServico;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class AgendarServicoActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private com.example.spazio.ServicoAdapterr servicoAdapterr;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_agendar_servico);

        recyclerView = findViewById(R.id.recycler_servicos);
        recyclerView.setLayoutManager(new GridLayoutManager(this, 2));

        carregarServicos();
    }

    private void carregarServicos() {

        Call<List<TipoServico>> call = ApiClient.getApiService().getTipoServicos();

        call.enqueue(new Callback<List<TipoServico>>() {
            @Override
            public void onResponse(Call<List<TipoServico>> call, Response<List<TipoServico>> response) {

                if (!response.isSuccessful()) {
                    Toast.makeText(AgendarServicoActivity.this, "Erro ao carregar serviços", Toast.LENGTH_SHORT).show();
                    return;
                }

                List<TipoServico> lista = response.body();

                servicoAdapterr = new com.example.spazio.ServicoAdapterr(lista);
                recyclerView.setAdapter(servicoAdapterr);
            }

            @Override
            public void onFailure(Call<List<TipoServico>> call, Throwable t) {
                Toast.makeText(AgendarServicoActivity.this, "Falha na conexão", Toast.LENGTH_SHORT).show();
                Log.e("API_ERROR", t.getMessage());
            }
        });
    }
}