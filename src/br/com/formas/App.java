package br.com.formas;

import br.com.formas.models.Circulo;
import br.com.formas.models.Quadrado;
import br.com.formas.models.Retangulo;
import br.com.formas.models.Triangulo;

public class App {
    public static void main(String[] args) {

        Circulo circulo = new Circulo(4);
        circulo.calculaArea();

        Quadrado quadrado = new Quadrado(2);
        quadrado.calculaArea();

        Triangulo triangulo = new Triangulo();
        triangulo.setBase(2);
        triangulo.setAltura(3);
        triangulo.calculaArea();

        Retangulo retangulo = new Retangulo();
        retangulo.setBase(4);
        retangulo.setAltura(5);
        retangulo.calculaArea();

    }
}
