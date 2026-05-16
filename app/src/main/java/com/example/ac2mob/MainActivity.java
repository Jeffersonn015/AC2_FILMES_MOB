package com.example.ac2mob;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.ac2mob.R;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    EditText EditTextNome;
    Spinner spinnerTipo;
    Spinner spinnerGenero;
    EditText editTextNumber2;
    EditText editTextNumber3;
    Switch switchPergunta;

    ListView listaFilmes;
    ArrayList<String> listaDados = new ArrayList<>();

    ArrayAdapter<String> adapter;

    FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        EditTextNome = findViewById(R.id.EditTextNome);
        spinnerTipo = findViewById(R.id.spinnerTipo);
        spinnerGenero = findViewById(R.id.spinnerGenero);
        editTextNumber2 = findViewById(R.id.editTextNumber2);
        editTextNumber3 = findViewById(R.id.editTextNumber3);
        switchPergunta = findViewById(R.id.switchPergunta);

        db = FirebaseFirestore.getInstance();

        ArrayAdapter<CharSequence> adapterTipo =
                ArrayAdapter.createFromResource(this,
                        R.array.tipos,
                        android.R.layout.simple_spinner_item);

        adapterTipo.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item);

        spinnerTipo.setAdapter(adapterTipo);


        ArrayAdapter<CharSequence> adapterGenero =
                ArrayAdapter.createFromResource(this,
                        R.array.generos,
                        android.R.layout.simple_spinner_item);

        adapterGenero.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item);

        spinnerGenero.setAdapter(adapterGenero);

        listaFilmes = findViewById(R.id.listaFilmes);

        adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                listaDados
        );

        listaFilmes.setAdapter(adapter);

        listarFilmes();

    }

    public void cadastrarFilme(View view){

        String nome = EditTextNome.getText().toString();
        String tipo = spinnerTipo.getSelectedItem().toString();
        String genero = spinnerGenero.getSelectedItem().toString();
        String ano = editTextNumber2.getText().toString();
        String nota = editTextNumber3.getText().toString();
        boolean assistido = switchPergunta.isChecked();

        if(nome.isEmpty()){
            Toast.makeText(this,
                    "Preencha o nomeeeee",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        if(tipo.isEmpty()){
            Toast.makeText(this,
                    "Preencha o tipo purfavor",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        if(genero.isEmpty()){
            Toast.makeText(this,
                    "Preencha o gênere",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        if(ano.isEmpty()){
            Toast.makeText(this,
                    "Preencha o ano",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        if(nota.isEmpty()){
            Toast.makeText(this,
                    "Preencha a nota",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        Filme filme = new Filme(
                nome,
                tipo,
                genero,
                ano,
                nota,
                assistido
        );

        db.collection("filmes")
                .add(filme)
                .addOnSuccessListener(documentReference -> {

                    Toast.makeText(this,
                            "Filme salvo!",
                            Toast.LENGTH_SHORT).show();

                    EditTextNome.setText("");
                    editTextNumber2.setText("");
                    editTextNumber3.setText("");

                })
                .addOnFailureListener(e -> {

                    Toast.makeText(this,
                            e.getMessage(),
                            Toast.LENGTH_LONG).show();

                });
    }

    public void listarFilmes() {

        db.collection("filmes")
                .get()
                .addOnSuccessListener(resultado -> {

                    listaDados.clear();

                    for (int i = 0; i < resultado.size(); i++) {

                        Filme filme = resultado.getDocuments()
                                .get(i)
                                .toObject(Filme.class);

                        String texto =
                                "Nome: " + filme.getNome() +
                                        "\nTipo: " + filme.getTipo() +
                                        "\nGenero: " + filme.getGenero() +
                                        "\nAno: " + filme.getAno() +
                                        "\nNota: " + filme.getNota();

                        listaDados.add(texto);
                    }

                    adapter.notifyDataSetChanged();

                });
    }

    public void atualizarLista(View view){
        listarFilmes();

        adapter.notifyDataSetChanged();
    }
}