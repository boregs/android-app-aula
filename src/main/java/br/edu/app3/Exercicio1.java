package br.edu.app3;


import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Exercicio1 extends AppCompatActivity {

    private EditText edtNum1, edtNum2;
    private Button btnSomar, btnSubtrair, btnMultiplicar, btnDividir;

    private TextView txtResultado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_exercicio1);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        btnSomar = findViewById(R.id.btnSomar);
        btnSubtrair = findViewById(R.id.btnSubtrair);
        btnMultiplicar = findViewById(R.id.btnMultiplicar);
        btnDividir = findViewById(R.id.btnDividir);
        edtNum1 = findViewById(R.id.edtNum1);
        edtNum2 = findViewById(R.id.edtNum2);
        txtResultado = findViewById(R.id.txtResultado);
    }

    public void somar(View view){

        String num1 = edtNum1.getText().toString();
        String num2 = edtNum2.getText().toString();

        double val1 = Double.parseDouble(num1);
        double val2 = Double.parseDouble(num2);

        double result = val1 + val2;

        txtResultado.setText(String.valueOf(result));
    }
    public void subtrair(View view){

        String num1 = edtNum1.getText().toString();
        String num2 = edtNum2.getText().toString();

        double val1 = Double.parseDouble(num1);
        double val2 = Double.parseDouble(num2);

        double result = val1 - val2;

        txtResultado.setText(String.valueOf(result));
    }
    public void multiplicar(View view){

        String num1 = edtNum1.getText().toString();
        String num2 = edtNum2.getText().toString();

        double val1 = Double.parseDouble(num1);
        double val2 = Double.parseDouble(num2);

        double result = val1 * val2;

        txtResultado.setText(String.valueOf(result));
    }
    public void dividir(View view){

        String num1 = edtNum1.getText().toString();
        String num2 = edtNum2.getText().toString();

        double val1 = Double.parseDouble(num1);
        double val2 = Double.parseDouble(num2);

        double result = val1 / val2;

        txtResultado.setText(String.valueOf(result));
    }


}