package com.fp.comas;

import com.fasterxml.jackson.databind.ObjectMapper;


public class EjemploJackson {
    public static void main(String[] args) throws Exception {
        ObjectMapper mapper = new ObjectMapper();


        // Serializar
//        Persona p = new Persona("Ana", 25, "ana@example.com");
//        String json = mapper.writeValueAsString(p);
//        System.out.println("JSON: " + json);


        // Deserializar
        String jsonInput = "{\"nombre\":\"Ana\",\"edad\":25,\"email\":\"ana@example.com\"}";
        Persona p2 = mapper.readValue(jsonInput, Persona.class);
        System.out.println("Objeto: " + p2.getNombre());
    }
}
