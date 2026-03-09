package com.literalura.service;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class GutendexAPI {
    private final static String URL_BASE = "https://gutendex.com/books/";

    private String consultar(String endpoint){
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(URL_BASE+endpoint))
                .build();
        HttpResponse<String> response;
        try{
            response = client.send(request, HttpResponse.BodyHandlers.ofString());
        } catch (Exception e){
            throw new RuntimeException(e);
        }
        return response.body();
    }

    public String BuscarLibroPorTitulo(String titulo){
        return consultar("?search=" + titulo.replace(" ", "+"));
    }
}
