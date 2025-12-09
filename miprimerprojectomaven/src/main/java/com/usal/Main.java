package com.usal;

import com.google.gson.Gson;

public class Main {
    public static void main(String[] args) {
        
        Gson gson = new Gson();
        Persona persona = new Persona("Juan", "Pérez");
        String json = gson.toJson(persona);
        System.out.println(json);
    }
}