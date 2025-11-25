package com.example.spazio.classes;

import com.google.gson.annotations.SerializedName;

public class CadastroServico {

    @SerializedName("id_prestador")
    private Long idPrestador;

    @SerializedName("id_tipo_servico")
    private Long idTipoServico;

    @SerializedName("preco")
    private Double preco;

    public CadastroServico(Long idPrestador, Long idTipoServico, Double preco) {
        this.idPrestador = idPrestador;
        this.idTipoServico = idTipoServico;
        this.preco = preco;
    }

    public Long getIdPrestador() {
        return idPrestador;
    }

    public void setIdPrestador(Long idPrestador) {
        this.idPrestador = idPrestador;
    }

    public Long getIdTipoServico() {
        return idTipoServico;
    }

    public void setIdTipoServico(Long idTipoServico) {
        this.idTipoServico = idTipoServico;
    }

    public Double getPreco() {
        return preco;
    }

    public void setPreco(Double preco) {
        this.preco = preco;
    }
}
