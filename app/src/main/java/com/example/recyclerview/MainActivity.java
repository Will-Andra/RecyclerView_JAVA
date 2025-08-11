package com.example.recyclerview;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private MsgAdapter msgAdapter;
    private List<Mensagem> listaMsg;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        // Forma 1 de fazer
        recyclerView = findViewById(R.id.recycler);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        //lista
        listaMsg = new ArrayList<>();
        listaMsg.add(new Mensagem("João", "Olá, tudo bem?", "08:30"));
        listaMsg.add(new Mensagem("Maria", "Tudo sim e você?", "08:32"));
        listaMsg.add(new Mensagem("Pedro", "Bora treinar hoje?", "09:00"));
        listaMsg.add(new Mensagem("Ana", "Claro, combinado!", "09:02"));

        //adapter
        msgAdapter = new MsgAdapter( listaMsg );

        //Recyclerview
        recyclerView.setAdapter( msgAdapter );

    }
}