package com.fp.patinho;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class Principal {
    public static void main(String[] args) {
        try {
            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create("https://dummyjson.com/products"))
                    .GET()
                    .build();
            HttpResponse<String> respuesta = client.send(request, HttpResponse.BodyHandlers.ofString());
            System.out.println(respuesta.body());
        } catch (IOException | InterruptedException e) {
            //Aqui tienes que gestionar el error, pintarlo o lo que consideres
        }
    }
}
