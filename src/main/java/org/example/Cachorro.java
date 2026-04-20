package org.example;

public class Cachorro extends AnimalTerrestreAB {

    public Cachorro(String nome, String tipoAnimal, int idade, String habitat, double altura, double peso, int quantidadePatas) {
        super(nome, tipoAnimal, idade, habitat, altura, peso, quantidadePatas);
    }

    @Override
    public void comer() {
        qtdComidaIngerida += 1;
        System.out.println("O cachorro está comendo.");
    }

    @Override
    public void moverSe() {
        qtdCaminhoPercorrido += 10.0;
        System.out.println("O cachorro está correndo.");
    }

    @Override
    public void dormir() {
        qtdHorasDormidas += 8;
        System.out.println("O cachorro está dormindo.");
    }
}
