package br.ulbra.fotos;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    ImageView imgmikey;
    TextView txtinformacao;
    Button btfoto1, btfoto2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Ligando os componentes da tela
        imgmikey = findViewById(R.id.imgmikey);
        txtinformacao = findViewById(R.id.txtinformacao);
        btfoto1 = findViewById(R.id.btfoto1);
        btfoto2 = findViewById(R.id.btfoto2);

        // Botão Foto 1
        btfoto1.setOnClickListener(v -> {
            imgmikey.setImageResource(R.drawable.mikey);
            txtinformacao.setText("Foto 1");
        });

        // Botão Foto 2
        btfoto2.setOnClickListener(v -> {
            imgmikey.setImageResource(R.drawable.pluto);
            txtinformacao.setText("Foto 2");
        });
    }
}