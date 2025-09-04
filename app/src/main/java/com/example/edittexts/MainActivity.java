package com.example.edittexts;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.annotation.Nullable;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);

        EditText nota1 = findViewById(R.id.editTextNota1);
        EditText nota2 = findViewById(R.id.editTextNota2);
        Button calcular = findViewById(R.id.buttonCalcularNota);
        TextView notaFinal = findViewById(R.id.textViewExibirNota);

        calcular.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String nota1Str = nota1.getText().toString();
                String nota2Str = nota2.getText().toString();

                float nota1Float = Float.parseFloat(nota1Str);
                float nota2Float = Float.parseFloat(nota2Str);
                float notaFinalFloat = (nota1Float + nota2Float)/2;

                notaFinal.setText("A nota final do aluno foi: " + notaFinalFloat);
                //float mediaPonderada = (nota1 *3) + (nota2*3) + (nota3*4) / 10; --como calcular média com pesos
            }
        });
    }
}
