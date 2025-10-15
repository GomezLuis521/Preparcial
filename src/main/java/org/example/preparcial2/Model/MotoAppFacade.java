package org.example.preparcial2.Model;

import org.example.preparcial2.Repository.GestorMotos;

import java.util.List;

public class MotoAppFacade {
    private final GestorMotos gestor = GestorMotos.getInstancia();

    public void registrarMoto(String placa, String marca, int modelo) {
        Moto moto = motoFactory.crearMoto(placa, marca, modelo);
        gestor.agregarmoto(moto);
    }

    public List<Moto> obtenerMotos() {
        return gestor.getMotos();
    }
}

