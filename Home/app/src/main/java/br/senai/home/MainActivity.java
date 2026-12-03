package br.senai.home;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText edtNome;
    private TextView txtRespostaSecond;
    private TextView txtRespostaThird;

    // Launcher da Third, declarado como campo da classe
    private final ActivityResultLauncher<Intent> thirdLauncher =
            registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), result -> {
                if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                    String cor = result.getData().getStringExtra("cor");
                    txtRespostaThird.setText("Resposta da Third: " + cor);
                } else if (result.getResultCode() == RESULT_CANCELED) {
                    txtRespostaThird.setText("Nenhuma cor escolhida");
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtNome = findViewById(R.id.edtNome);
        txtRespostaSecond = findViewById(R.id.txtRespostaSecond);
        txtRespostaThird = findViewById(R.id.txtRespostaThird);
        Button btnSecond = findViewById(R.id.btnSecond);
        Button btnThird = findViewById(R.id.btnThird);

        btnSecond.setOnClickListener(v -> {
            Intent intent = criarIntent(SecondActivity.class);
            if (intent != null) startActivity(intent);
        });

        btnThird.setOnClickListener(v -> {
            Intent intent = criarIntent(ThirdActivity.class);
            if (intent != null) thirdLauncher.launch(intent);
        });

        mostrarCidade(getIntent());
    }

    // Chamado quando a Second reabre a Home
    @Override
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        mostrarCidade(intent);
    }

    private void mostrarCidade(Intent intent) {
        String cidade = intent.getStringExtra("cidade");
        if (cidade != null) {
            txtRespostaSecond.setText("Resposta da Second: " + cidade);
        }
    }

    private Intent criarIntent(Class<?> tela) {
        String nome = edtNome.getText().toString().trim();

        if (nome.isEmpty()) {
            edtNome.setError("Digite um nome");
            return null;
        }

        Intent intent = new Intent(this, tela);
        intent.putExtra("nome", nome);
        return intent;
    }
}