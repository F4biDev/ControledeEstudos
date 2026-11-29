package br.com.etecia.myapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ConsultaActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.layout_consulta);

        EditText editDisciplina = findViewById(R.id.Disciplina);
        Button btnPesquisar = findViewById(R.id.btnPesquisar);
        TextView txtMateria = findViewById(R.id.Materia);
        TextView txtAssunto = findViewById(R.id.txtAssunto);
        TextView txtHoras = findViewById(R.id.txtHoras);
        Button btnVoltarMenu = findViewById(R.id.btnVoltarMenu);

        btnPesquisar.setOnClickListener(v -> {
            String busca = editDisciplina.getText().toString().trim();

            if (busca.isEmpty()) {
                Toast.makeText(this, "Digite uma disciplina", Toast.LENGTH_SHORT).show();
                return;
            }

            SharedPreferences prefs = getSharedPreferences("estudos", MODE_PRIVATE);
            String disciplina = prefs.getString("disciplina", "");
            String atividade = prefs.getString("atividade", "");
            String horas = prefs.getString("horas", "");

            if (!disciplina.isEmpty() && disciplina.equalsIgnoreCase(busca)) {
                txtMateria.setText(disciplina);
                txtAssunto.setText(atividade);
                txtHoras.setText("Horas: " + horas);
            } else {
                txtMateria.setText("");
                txtAssunto.setText("");
                txtHoras.setText("");
                Toast.makeText(this, "Disciplina não encontrada", Toast.LENGTH_SHORT).show();
            }
        });

        btnVoltarMenu.setOnClickListener(v -> {
            Intent intent = new Intent(this, MenuPrincipalActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intent);
            finish();
        });
    }
}
