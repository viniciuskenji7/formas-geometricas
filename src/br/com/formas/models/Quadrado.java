package br.com.formas.models;

public class Quadrado extends FormaGeometrica {

    private double lado;

    public double getLado() {
        return lado;
    }

    public void setLado(double lado) {
        this.lado = lado;
    }

    public Quadrado(){}
    public Quadrado(double lado) {
        setLado(lado);
    }

    @Override
    public int quantidadeArestas() {
        return 0;
    }

    @Override
    public void calculaArea() {
        super.setArea(lado * lado);
        System.out.println("A área do quadrado é: " + super.getArea());
    }
}
