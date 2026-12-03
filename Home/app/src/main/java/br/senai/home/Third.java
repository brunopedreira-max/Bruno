package br.senai.home;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ThirdActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_third);

        TextView txtSaudacao = findViewById(R.id.txtSaudacao);
        EditText edtCor = findViewById(R.id.edtCor);
        Button btnDevolverCor = findViewById(R.id.btnDevolverCor);

        String nome = getIntent().getStringExtra("nome");
        txtSaudacao.setText("Olá, " + nome + "!");

        btnDevolverCor.setOnClickListener(v -> {
            String cor = edtCor.getText().toString().trim();

            if (cor.isEmpty()) {
                edtCor.setError("Digite uma cor");
                return;
            }

            Intent retorno = new Intent();
            retorno.putExtra("cor", cor);
            setResult(RESULT_OK, retorno);
            finish();
        });
    }
}