package com.example.application.views.inicio;

// Subclase Chef
public class Chef extends Empleado {
    private double bonoCucharaDeOro;

    public Chef(String nombre, double sueldoBase, double bono) {
        super(nombre, sueldoBase);
        this.bonoCucharaDeOro = bono;
    }

    public double getBonoCucharaDeOro() {
        return bonoCucharaDeOro;
    }

    @Override
    public double calcularSueldo() {
        return sueldoBase + bonoCucharaDeOro;
    }
}
