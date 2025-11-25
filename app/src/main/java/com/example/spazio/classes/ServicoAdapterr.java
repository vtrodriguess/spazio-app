package com.example.spazio;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.spazio.classes.TipoServico;

import java.util.List;

public class ServicoAdapterr extends RecyclerView.Adapter<ServicoAdapterr.ServicoViewHolder> {

    private List<TipoServico> lista;

    public ServicoAdapterr(List<TipoServico> lista) {
        this.lista = lista;
    }

    @NonNull
    @Override
    public ServicoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_servico, parent, false);
        return new ServicoViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ServicoViewHolder holder, int position) {
        TipoServico servico = lista.get(position);

        holder.txtNomeServico.setText(servico.getNome());

        // botão ainda não funciona — como você pediu
        holder.btnVerPrestadores.setOnClickListener(v -> {
            // futuro clique
        });
    }

    @Override
    public int getItemCount() {
        return lista.size();
    }

    public static class ServicoViewHolder extends RecyclerView.ViewHolder {

        TextView txtNomeServico;
        Button btnVerPrestadores;

        public ServicoViewHolder(@NonNull View itemView) {
            super(itemView);
            txtNomeServico = itemView.findViewById(R.id.txtNomeServico);
            btnVerPrestadores = itemView.findViewById(R.id.btnVerPrestadores);
        }
    }
}