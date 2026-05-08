package com.example.aula9;

import androidx.room.Dao;
import androidx.room.Insert;

@Dao
public interface ContatoDAO {
    @Insert
    void salvarContato(Contato contato);
}
