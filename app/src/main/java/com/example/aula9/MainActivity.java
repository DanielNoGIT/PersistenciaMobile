package com.example.aula9;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.room.Room;

public class MainActivity extends AppCompatActivity {


    private EditText nome;
    private EditText telefone;
    private Button salvar;
    private Database db;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        nome = findViewById(R.id.editTextNome);
        telefone = findViewById(R.id.editTextTelefone);
        salvar = findViewById(R.id.buttonSalvar);
        db = Room.databaseBuilder(getApplicationContext(), Database.class, "contatod.db").build();

        salvar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // criar um metodo para salvar
                salvarContato();
            }
        });
    }

    private void salvarContato() {
        String nomeContato = nome.getText().toString();
        String telefoneContato = telefone.getText().toString();
        Contato contato = new Contato(0, nomeContato, telefoneContato);
        db.contatoDAO().salvarContato(contato);
        new Thread(new Runnable() {
            @Override
            public void run() {
                db.contatoDAO().salvarContato(contato);
            }
        }).start();

    }

}