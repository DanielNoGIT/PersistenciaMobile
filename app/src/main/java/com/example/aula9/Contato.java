package com.example.aula9;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "CONTATOS")
public class Contato {

    // atributos de classe
    @PrimaryKey(autoGenerate = true)
    private int id;
    @ColumnInfo
    private String nome;
    @ColumnInfo
    private String telefone;

    // construtor
    public Contato(int id, String nome, String telefone) {
        this.id = id;
        this.nome = nome;
        this.telefone = telefone;
    }

    @NonNull
    @Override
    public String toString() {
        return nome + " - " + telefone;
    }

    // getters e setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }
}
