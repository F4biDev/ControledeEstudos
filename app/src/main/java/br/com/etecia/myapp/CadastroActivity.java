package br.com.etecia.myapp;


import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class CadastroActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.layout_cadastro);

        EditText editDisciplina = findViewById(R.id.Disciplina);
        EditText editAtividade = findViewById(R.id.Atividade);
        EditText editHoras = findViewById(R.id.HorasEstudadas);
        Button btnSalvar = findViewById(R.id.btnSalvar);
        Button btnLimpar = findViewById(R.id.btnLimpar);
        TextView txtVoltarMenu = findViewById(R.id.btnVoltarMenu);

        // SALVAR
        btnSalvar.setOnClickListener(v -> {
            String disciplina = editDisciplina.getText().toString().trim();
            String atividade = editAtividade.getText().toString().trim();
            String horas = editHoras.getText().toString().trim();

            if (disciplina.isEmpty() || atividade.isEmpty() || horas.isEmpty()) {
                Toast.makeText(this, "Preencha todos os campos", Toast.LENGTH_SHORT).show();
                return;
            }

            SharedPreferences prefs = getSharedPreferences("estudos", MODE_PRIVATE);
            prefs.edit()
                    .putString("disciplina", disciplina)
                    .putString("atividade", atividade)
                    .putString("horas", horas)
                    .apply();


            Intent intent = new Intent(this, ResumoActivity.class);
            intent.putExtra("disciplina", disciplina);
            intent.putExtra("atividade", atividade);
            intent.putExtra("horas", horas);
            startActivity(intent);
            finish();
        });


        btnLimpar.setOnClickListener(v -> {
            editDisciplina.setText("");
            editAtividade.setText("");
            editHoras.setText("");
        });


        txtVoltarMenu.setOnClickListener(v -> voltarAoMenu());
    }

    private void voltarAoMenu() {
        Intent intent = new Intent(this, MenuPrincipalActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
        startActivity(intent);
        finish();
    }
}