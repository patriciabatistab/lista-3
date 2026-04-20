package org.example;

public abstract class AnimalAB implements AnimalIF {
    private String nome;
    private String tipoAnimal;
    private int idade;
    private String habitat;
    protected int qtdComidaIngerida;
    protected double qtdCaminhoPercorrido;
    protected int qtdHorasDormidas;
    private double altura;
    private double peso;

    public AnimalAB(String nome, String tipoAnimal, int idade, String habitat, double altura, double peso) {
        this.nome = nome;
        this.tipoAnimal = tipoAnimal;
        this.idade = idade;
        this.habitat = habitat;
        this.altura = altura;
        this.peso = peso;
        this.qtdComidaIngerida = 0;
        this.qtdCaminhoPercorrido = 0.0;
        this.qtdHorasDormidas = 0;
    }

    // Getters if needed
    public String getNome() { return nome; }
    public String getTipoAnimal() { return tipoAnimal; }
    public int getIdade() { return idade; }
    public String getHabitat() { return habitat; }
    public int getQtdComidaIngerida() { return qtdComidaIngerida; }
    public double getQtdCaminhoPercorrido() { return qtdCaminhoPercorrido; }
    public int getQtdHorasDormidas() { return qtdHorasDormidas; }
    public double getAltura() { return altura; }
    public double getPeso() { return peso; }

    public abstract void comer();

    public abstract void moverSe();

    public abstract void dormir();

}
