package com.example.aula9;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface ContatoDAO {
    @Insert
    void salvarContato(Contato contato);
    @Query("SELECT * FROM CONTATOS")
    List <Contato> buscaTodosContatos();





    // @Delete
    // void deletarContato (Contato contato);
    // @Update
    // void atualizaContato (Contato contato);
}
