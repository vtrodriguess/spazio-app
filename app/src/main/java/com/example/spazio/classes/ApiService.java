package com.example.spazio.classes;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;

public interface ApiService {

    @POST("auth/login")
    Call<Usuario> login(@Body LoginRequest loginRequest);

    @GET("servicos")
    Call<List<TipoServico>> getTipoServicos();

    @POST("cadastrarServico")
    Call<CadastroServico> cadastrarS(@Body CadastroServico cs);

    @POST("servicos")
    Call<TipoServico> tipoServico(@Body TipoServico tipoServico);
}
