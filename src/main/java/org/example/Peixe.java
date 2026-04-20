package org.example;

public class Peixe extends AnimalMarinhoAB {


    public Peixe(String nome, String tipoAnimal, int idade, String habitat, double altura, double peso) {
        super(nome, tipoAnimal, idade, habitat, altura, peso);
    }

    @Override
    public void comer() {
        qtdComidaIngerida += 1;
        System.out.println("O peixe está comendo.");
    }

    @Override
    public void moverSe() {
        qtdCaminhoPercorrido += 10.0;
        System.out.println("O peixe está nadando.");
    }

    @Override
    public void dormir() {
        qtdHorasDormidas += 8;
        System.out.println("O peixe está dormindo.");
    }
}
