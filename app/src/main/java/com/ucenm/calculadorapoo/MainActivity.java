package com.ucenm.calculadorapoo;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        EditText n1 = findViewById(R.id.etNum1);
        EditText n2 = findViewById(R.id.etNum2);

        Button btnS = findViewById(R.id.btnSuma);
        Button btnR = findViewById(R.id.btnResta);
        Button btnM = findViewById(R.id.btnMultiplicacion);
        Button btnD = findViewById(R.id.btnDivicion);

        // SUMA
        btnS.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String s1 = n1.getText().toString();
                String s2 = n2.getText().toString();

                if (!s1.isEmpty() && !s2.isEmpty()) {
                    double num1 = Double.parseDouble(s1);
                    double num2 = Double.parseDouble(s2);
                    double res = Operaciones.sumar(num1, num2);

                    Intent intent = new Intent(MainActivity.this, ResultadoActivity.class);
                    intent.putExtra("R", res);
                    startActivity(intent);
                }
            }
        });

        // RESTA
        btnR.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String s1 = n1.getText().toString();
                String s2 = n2.getText().toString();

                if (!s1.isEmpty() && !s2.isEmpty()) {
                    double num1 = Double.parseDouble(s1);
                    double num2 = Double.parseDouble(s2);
                    double res = Operaciones.restar(num1, num2);

                    Intent intent = new Intent(MainActivity.this, ResultadoActivity.class);
                    intent.putExtra("R", res);
                    startActivity(intent);
                }
            }
        });

        // MULTIPLICACIÓN
        btnM.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String s1 = n1.getText().toString();
                String s2 = n2.getText().toString();

                if (!s1.isEmpty() && !s2.isEmpty()) {
                    double num1 = Double.parseDouble(s1);
                    double num2 = Double.parseDouble(s2);
                    double res = Operaciones.multiplicar(num1, num2);

                    Intent intent = new Intent(MainActivity.this, ResultadoActivity.class);
                    intent.putExtra("R", res);
                    startActivity(intent);
                }
            }
        });

        // DIVISIÓN
        btnD.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String s1 = n1.getText().toString();
                String s2 = n2.getText().toString();

                if (!s1.isEmpty() && !s2.isEmpty()) {
                    double num1 = Double.parseDouble(s1);
                    double num2 = Double.parseDouble(s2);
                    double res = Operaciones.dividir(num1, num2);

                    Intent intent = new Intent(MainActivity.this, ResultadoActivity.class);
                    intent.putExtra("R", res);
                    startActivity(intent);
                }
            }
        });
    }
}


