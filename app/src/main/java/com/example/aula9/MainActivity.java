package com.example.aula9;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.room.Room;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {


    private EditText nome;
    private EditText telefone;
    private Button salvar;
    private Database db;
    private ListView listViewContatos;
    private List<Contato> todosContatos;
    private ArrayAdapter<Contato> adapter;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        nome = findViewById(R.id.editTextNome);
        telefone = findViewById(R.id.editTextTelefone);
        salvar = findViewById(R.id.buttonSalvar);
        listViewContatos = findViewById(R.id.listViewContatos);
        todosContatos = new ArrayList<>();
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, todosContatos);
        listViewContatos.setAdapter(adapter);
        db = Room.databaseBuilder(getApplicationContext(), Database.class, "contatos.db").build();

        salvar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // criar um metodo para salvar
                salvarContato();
                // metodo para buscar
                buscarContatos();
            }
        });
    }

    private void buscarContatos() {
        new Thread(new Runnable() {
            @Override
            public void run() {
                List<Contato> resultado = db.contatoDAO().buscaTodosContatos();
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        todosContatos.clear();
                        todosContatos.addAll(resultado);
                        adapter.notifyDataSetChanged();
                    }
                });
            }
        }).start();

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