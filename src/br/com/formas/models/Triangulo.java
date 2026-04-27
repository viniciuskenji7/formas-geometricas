package br.com.formas.models;

public class Triangulo extends FormaGeometrica {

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

    public Triangulo(){}

    public Triangulo(double base, double altura) {
        setBase(base);
        setAltura(altura);
    }

    @Override
    public int quantidadeArestas() {
        return 3;
    }

    @Override
    public void calculaArea() {
        super.setArea((base * altura) / 2);
        System.out.println("A área do triângulo é: " + super.getArea());
    }
}
