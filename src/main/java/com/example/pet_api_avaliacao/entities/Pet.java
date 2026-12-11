package com.example.pet_api_avaliacao.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class Pet {
    @Id
    @GeneratedValue

    private int id;
    private int idade;
    private String nome;
    private String raca;

    public Pet(int idade, String nome, String raca) {
        this.idade = idade;
        this.nome = nome;
        this.raca = raca;
    }

    public Pet(int id, int idade, String nome, String raca) {
        this.id = id;
        this.idade = idade;
        this.nome = nome;
        this.raca = raca;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setRaca(String raca) {
        this.raca = raca;
    }

    public int getId() {
        return id;
    }

    public int getIdade() {
        return idade;
    }

    public String getNome() {
        return nome;
    }

    public String getRaca() {
        return raca;
    }

    public Pet() {
    }
}
