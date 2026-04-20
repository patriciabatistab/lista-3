package org.example;

public class Main {
    public static void main(String[] args) {
        Cachorro cachorro = new Cachorro("Rex", "Cachorro", 5, "Casa", 0.5, 20.0, 4);
        Gato gato = new Gato("Pietro", "Gato", 3, "Casa", 0.3, 5.0, 4);
        Elefante elefante = new Elefante("Lilica", "Elefante", 10, "Selva", 3.0, 5000.0, 4);
        Leao leao = new Leao("Simba", "Leão", 7, "Savanna", 1.2, 190.0, 4);
        Peixe peixe = new Peixe("Nemo", "Peixe", 1, "Aquário", 0.1, 0.5);
        Pombo pombo = new Pombo("Pom", "Pombo", 2, "Cidade", 0.2, 0.3, 2, 0.5);

        System.out.println("------------------------------------------");

        cachorro.comer();
        cachorro.moverSe();
        cachorro.dormir();

        gato.comer();
        gato.moverSe();
        gato.dormir();

        elefante.comer();
        elefante.moverSe();
        elefante.dormir();

        leao.comer();
        leao.moverSe();
        leao.dormir();

        peixe.comer();
        peixe.moverSe();
        peixe.dormir();

        pombo.comer();
        pombo.moverSe();
        pombo.dormir();

        System.out.println("\nEstados");
        System.out.println("Cachorro - Comida: " + cachorro.getQtdComidaIngerida() + ", Caminho: " + cachorro.getQtdCaminhoPercorrido() + ", Sono: " + cachorro.getQtdHorasDormidas());
        System.out.println("Gato - Comida: " + gato.getQtdComidaIngerida() + ", Caminho: " + gato.getQtdCaminhoPercorrido() + ", Sono: " + gato.getQtdHorasDormidas());
        System.out.println("Elefante - Comida: " + elefante.getQtdComidaIngerida() + ", Caminho: " + elefante.getQtdCaminhoPercorrido() + ", Sono: " + elefante.getQtdHorasDormidas());
        System.out.println("Leão - Comida: " + leao.getQtdComidaIngerida() + ", Caminho: " + leao.getQtdCaminhoPercorrido() + ", Sono: " + leao.getQtdHorasDormidas());
        System.out.println("Peixe - Comida: " + peixe.getQtdComidaIngerida() + ", Caminho: " + peixe.getQtdCaminhoPercorrido() + ", Sono: " + peixe.getQtdHorasDormidas());
        System.out.println("Pombo - Comida: " + pombo.getQtdComidaIngerida() + ", Caminho: " + pombo.getQtdCaminhoPercorrido() + ", Sono: " + pombo.getQtdHorasDormidas());
    }
}
