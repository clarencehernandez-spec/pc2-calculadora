package com.example.appcalc;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText et1;
    private EditText et2;
    private TextView tv1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        et1 = findViewById(R.id.et1);
        et2 = findViewById(R.id.et2);
        tv1 = findViewById(R.id.tv1);
    }

    // Operaciones matemáticas
    public void sumar(View view) {
        if (validarCampos()) {
            int nro1 = Integer.parseInt(et1.getText().toString());
            int nro2 = Integer.parseInt(et2.getText().toString());
            int suma = nro1 + nro2;
            tv1.setText(String.valueOf(suma));
        }
    }

    public void restar(View view) {
        if (validarCampos()) {
            int nro1 = Integer.parseInt(et1.getText().toString());
            int nro2 = Integer.parseInt(et2.getText().toString());
            int resta = nro1 - nro2;
            tv1.setText(String.valueOf(resta));
        }
    }

    public void multiplicar(View view) {
        if (validarCampos()) {
            int nro1 = Integer.parseInt(et1.getText().toString());
            int nro2 = Integer.parseInt(et2.getText().toString());
            int multi = nro1 * nro2;
            tv1.setText(String.valueOf(multi));
        }
    }

    public void dividir(View view) {
        if (validarCampos()) {
            int nro1 = Integer.parseInt(et1.getText().toString());
            int nro2 = Integer.parseInt(et2.getText().toString());

            if (nro2 == 0) {
                tv1.setText("Error: Div / 0");
            } else {
                int divi = nro1 / nro2;
                tv1.setText(String.valueOf(divi));
            }
        }
    }

    // Acciones auxiliares
    public void limpiar(View view) {
        et1.setText("");
        et2.setText("");
        tv1.setText("Resultado");
    }

    public void salir(View view) {
        finish(); // Forma recomendada para cerrar actividades en Android
    }

    // Método auxiliar para evitar que la app falle si los campos están vacíos
    private boolean validarCampos() {
        String valor1 = et1.getText().toString().trim();
        String valor2 = et2.getText().toString().trim();

        if (valor1.isEmpty() || valor2.isEmpty()) {
            tv1.setText("Ingrese ambos valores");
            return false;
        }
        return true;
    }
}
