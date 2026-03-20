package com.example.application.views.inicio;

// Subclase Mesero
public class Mesero extends Empleado {
    private double propinasSemanales;

    public Mesero(String nombre, double sueldoBase, double propinas) {
        super(nombre, sueldoBase);
        this.propinasSemanales = propinas;
    }

    public double getPropinasSemanales() {
        return propinasSemanales;
    }

    @Override
    public double calcularSueldo() {
        return sueldoBase + propinasSemanales;
    }
}
