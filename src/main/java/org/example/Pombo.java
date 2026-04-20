package org.example;

public class Pombo extends AnimalVoadorAB {


    public Pombo(String nome, String tipoAnimal, int idade, String habitat, double altura, double peso, int quantidadeAssas, double envergaduraAssa) {
        super(nome, tipoAnimal, idade, habitat, altura, peso, quantidadeAssas, envergaduraAssa);
    }

    @Override
    public void comer() {
        qtdComidaIngerida += 1;
        System.out.println("O pombo está comendo.");
    }

    @Override
    public void moverSe() {
        qtdCaminhoPercorrido += 10.0;
        System.out.println("O pombo está voando.");
    }

    @Override
    public void dormir() {
        qtdHorasDormidas += 8;
        System.out.println("O pombo está dormindo.");
    }
}
