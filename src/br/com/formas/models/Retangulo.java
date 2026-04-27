package br.com.formas.models;

public class Retangulo extends FormaGeometrica {

    private double base;
    private double altura;


    public double getBase() {
        return base;
    }

    public void setBase(double base) {
        this.base = base;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    public Retangulo(){}
    public Retangulo(double base, double altura) {
        setAltura(altura);
        setBase(base);
    }

    @Override
    public int quantidadeArestas() {
        return 4;
    }

    @Override
    public void calculaArea() {
        super.setArea(base * altura);
        System.out.println("A área do retângulo é: " + super.getArea());
    }
}
