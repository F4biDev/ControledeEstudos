package br.com.etecia.myapp;


import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ResumoActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.layout_resumo);

        TextView txtDisciplina = findViewById(R.id.Disciplina);
        TextView txtAtividade = findViewById(R.id.Atividade);
        TextView txtHoras = findViewById(R.id.HorasEstudadas);
        Button btnNovoCadastro = findViewById(R.id.btnNovoCadastro);
        Button btnVoltarMenu = findViewById(R.id.btnVoltarMenu);

        Intent recebido = getIntent();
        txtDisciplina.setText(recebido.getStringExtra("disciplina"));
        txtAtividade.setText(recebido.getStringExtra("atividade"));
        txtHoras.setText(recebido.getStringExtra("horas"));

        btnNovoCadastro.setOnClickListener(v -> {
            startActivity(new Intent(this, CadastroActivity.class));
            finish();
        });

        btnVoltarMenu.setOnClickListener(v -> {
            Intent intent = new Intent(this, MenuPrincipalActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intent);
            finish();
        });
    }
}