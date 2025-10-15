package org.example.preparcial2.Model;

public class MotoInfoDecorator extends MotoDecorator {
    public MotoInfoDecorator(Moto moto) {
        super(moto.getPlaca(), moto.getMarca(), moto.getModelo());
    }

    @Override
    public String getDescripcion() {
        return "Moto registrada: " + moto.toString();
    }
}
