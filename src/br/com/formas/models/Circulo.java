package br.com.formas.models;

public class Circulo extends FormaGeometrica {
    private double raio;

    public double getRaio() {
        return raio;
    }

    public void setRaio(double raio) {
        this.raio = raio;
    }

    public Circulo(){}
    public Circulo(double raio) {
        setRaio(raio);
    }

    @Override
    public void calculaArea() {
        double calculo = 3.14 * (this.raio * this.raio);
        super.setArea(calculo);
        System.out.println("A área do circulo é: " + super.getArea());
    }

    @Override
    public int quantidadeArestas() {
        return 1;
    }

}
