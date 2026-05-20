package br.ulbra.prova1;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText edtPassos;
    RadioButton rbCurto, rbMedio, rbLongo;
    CheckBox checkCorrida;
    Button btnCalcular, btnLimpar;
    TextView txtResultado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtPassos = findViewById(R.id.edtPassos);
        rbCurto = findViewById(R.id.rbCurto);
        rbMedio = findViewById(R.id.rbMedio);
        rbLongo = findViewById(R.id.rbLongo);
        checkCorrida = findViewById(R.id.checkCorrida);
        btnCalcular = findViewById(R.id.btnCalcular);
        btnLimpar = findViewById(R.id.btnLimpar);
        txtResultado = findViewById(R.id.txtResultado);

        btnCalcular.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String passosTexto = edtPassos.getText().toString();

                if (passosTexto.isEmpty()) {
                    txtResultado.setText("Digite a quantidade de passos!");
                    return;
                }

                int passos = Integer.parseInt(passosTexto);

                // Define o tamanho do passo
                double tamanhoPasso = 0.7;

                if (rbCurto.isChecked()) {
                    tamanhoPasso = 0.5;
                } else if (rbMedio.isChecked()) {
                    tamanhoPasso = 0.7;
                } else if (rbLongo.isChecked()) {
                    tamanhoPasso = 1.0;
                }

                // Calcula a distância base
                double distancia = passos * tamanhoPasso;

                // Tipo da atividade
                String tipo = "Caminhada";

                // Se for corrida, aumenta 10% na distância
                if (checkCorrida.isChecked()) {
                    tipo = "Corrida";
                    distancia = distancia * 1.10; // aumenta 10%
                }

                // Exibe o resultado
                txtResultado.setText(
                        tipo + "\n\n" +
                                "Distância percorrida:\n" +
                                String.format("%.2f", distancia) + " metros"
                );
            }
        });

        btnLimpar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                edtPassos.setText("");
                rbMedio.setChecked(true);
                checkCorrida.setChecked(false);

                txtResultado.setText("Quantidade de passos:");
            }
        });
    }
}