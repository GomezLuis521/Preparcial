package org.example.preparcial2.Repository;

import org.example.preparcial2.Model.Moto;

import java.util.ArrayList;
import java.util.List;

public class GestorMotos {
    private static GestorMotos instancia;
    private final List<org.example.preparcial2.Model.Moto> motos;

    private GestorMotos() {
        motos = new ArrayList<>();
    }

    public static GestorMotos getInstancia() {
        if (instancia == null) {
            instancia = new GestorMotos();
        }
        return instancia;
    }

    public void agregarmoto(org.example.preparcial2.Model.Moto moto) {
        motos.add(moto);
    }

    public List<org.example.preparcial2.Model.Moto> getMotos() {
        return motos;
    }
}
