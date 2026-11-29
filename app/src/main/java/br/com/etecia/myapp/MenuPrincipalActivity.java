package br.com.etecia.myapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class MenuPrincipalActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.layout_menu_principal);

        Button btnCadastrar = findViewById(R.id.btnCadastrar);
        Button btnConsultar = findViewById(R.id.btnConsultar);
        Button btnPerfil = findViewById(R.id.btnPerfil);
        Button btnEstatisticas = findViewById(R.id.btnEstatisticas);
        Button btnAjuda = findViewById(R.id.btnAjuda);
        Button btnSobre = findViewById(R.id.btnSobre);
        Button btnSair = findViewById(R.id.btnSair);

        // Os 3 primeiros abrem outras telas
        btnCadastrar.setOnClickListener(v ->
                startActivity(new Intent(this, CadastroActivity.class)));

        btnConsultar.setOnClickListener(v ->
                startActivity(new Intent(this, ConsultaActivity.class)));

        btnPerfil.setOnClickListener(v ->
                startActivity(new Intent(this, PerfilEstudanteActivity.class)));

        // Telas que ainda não existem: só mostram uma mensagem
        btnEstatisticas.setOnClickListener(v ->
                Toast.makeText(this, "Em breve!", Toast.LENGTH_SHORT).show());

        btnAjuda.setOnClickListener(v ->
                Toast.makeText(this, "Em breve!", Toast.LENGTH_SHORT).show());

        // Sobre: mostra uma janelinha (diálogo)
        btnSobre.setOnClickListener(v ->
                new AlertDialog.Builder(this)
                        .setTitle("Sobre")
                        .setMessage("Controle de Estudos\nDesenvolvido por: Nome do Aluno")
                        .setPositiveButton("OK", null)
                        .show());

        // Sair: fecha o app inteiro
        btnSair.setOnClickListener(v -> finishAffinity());
    }
}