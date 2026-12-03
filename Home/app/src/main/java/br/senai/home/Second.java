package br.senai.home;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        TextView txtSaudacao = findViewById(R.id.txtSaudacao);
        EditText edtCidade = findViewById(R.id.edtCidade);
        Button btnEnviarCidade = findViewById(R.id.btnEnviarCidade);

        String nome = getIntent().getStringExtra("nome");
        txtSaudacao.setText("Olá, " + nome + "!");

        btnEnviarCidade.setOnClickListener(v -> {
            String cidade = edtCidade.getText().toString().trim();

            if (cidade.isEmpty()) {
                edtCidade.setError("Digite uma cidade");
                return;
            }

            Intent intent = new Intent(this, MainActivity.class);
            intent.putExtra("cidade", cidade);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intent);
        });
    }
}