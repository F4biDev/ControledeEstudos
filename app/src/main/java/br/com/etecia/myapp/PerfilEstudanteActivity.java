package br.com.etecia.myapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class PerfilEstudanteActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.layout_perfilestudante);

        EditText editNome = findViewById(R.id.nNome);
        EditText editCurso = findViewById(R.id.nCurso);
        EditText editTurma = findViewById(R.id.nTurma);
        Button btnSalvarPerfil = findViewById(R.id.btnSalvar);
        Button btnVoltarMenu = findViewById(R.id.btnVoltarMenu);

        // Ao abrir a tela, preenche com o perfil que já foi salvo (se existir)
        SharedPreferences prefs = getSharedPreferences("perfil", MODE_PRIVATE);
        editNome.setText(prefs.getString("nome", ""));
        editCurso.setText(prefs.getString("curso", ""));
        editTurma.setText(prefs.getString("turma", ""));

        btnSalvarPerfil.setOnClickListener(v -> {
            String nome = editNome.getText().toString().trim();
            String curso = editCurso.getText().toString().trim();
            String turma = editTurma.getText().toString().trim();

            if (nome.isEmpty() || curso.isEmpty() || turma.isEmpty()) {
                Toast.makeText(this, "Preencha todos os campos", Toast.LENGTH_SHORT).show();
                return;
            }

            prefs.edit()
                    .putString("nome", nome)
                    .putString("curso", curso)
                    .putString("turma", turma)
                    .apply();

            Toast.makeText(this, "Perfil salvo!", Toast.LENGTH_SHORT).show();
        });

        btnVoltarMenu.setOnClickListener(v -> {
            Intent intent = new Intent(this, MenuPrincipalActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intent);
            finish();
        });
    }
}