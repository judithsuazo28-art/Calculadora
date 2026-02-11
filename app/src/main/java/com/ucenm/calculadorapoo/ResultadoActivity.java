package com.ucenm.calculadorapoo;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ResultadoActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        double dato = getIntent().getDoubleExtra("R", 0);

        Operaciones op = new Operaciones(dato);

        TextView tv = new TextView(this);
        tv.setTextSize(45);
        tv.setPadding(60, 100, 60, 0);
        tv.setText("Resultado:\n" + op.getResultado());

        setContentView(tv);
    }
}