package org.example;

public class Gato extends AnimalTerrestreAB {

    public Gato(String nome, String tipoAnimal, int idade, String habitat, double altura, double peso, int quantidadePatas) {
        super(nome, tipoAnimal, idade, habitat, altura, peso, quantidadePatas);
    }

    @Override
    public void comer() {
        qtdComidaIngerida += 1;
        System.out.println("O gato está comendo.");
    }

    @Override
    public void moverSe() {
        qtdCaminhoPercorrido += 10.0;
        System.out.println("O gato está se movendo.");
    }

    @Override
    public void dormir() {
        qtdHorasDormidas += 8;
        System.out.println("O gato está dormindo.");
    }
}
