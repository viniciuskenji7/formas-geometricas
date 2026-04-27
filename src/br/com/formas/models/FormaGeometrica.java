package br.com.formas.models;

import br.com.formas.interfaces.Forma;

public abstract class FormaGeometrica implements Forma {
    private double area;

    public void setArea(double area) {
        this.area = area;
    }

    public double getArea() {
        return this.area;
    }
}
