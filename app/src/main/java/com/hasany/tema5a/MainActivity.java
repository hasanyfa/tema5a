package com.hasany.tema5a;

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

public class MainActivity extends AppCompatActivity {
    EditText c1, c2;
    TextView VerTexto;
    Button boton1;
    EditText editTextTextEmailAddress2, editTextPhone,editTextText2;
    Button button2;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        c1 = findViewById(R.id.txt1);
        c2 = findViewById(R.id.txt2);
        VerTexto = findViewById(R.id.verTexto);
        boton1 = findViewById(R.id.boton1);
        boton1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                onClickMethod(c1, c2, VerTexto);
            }
        });

        editTextTextEmailAddress2 = findViewById(R.id.editTextTextEmailAddress2);
        editTextPhone = findViewById(R.id.editTextPhone);
        editTextText2 = findViewById(R.id.editTextText2);
        button2 = findViewById(R.id.button2);
        button2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                verToast(editTextTextEmailAddress2,editTextPhone,editTextText2);
            }
        });
    }

    public void onClickMethod(EditText c1, EditText c2, TextView verTexto) {
        String valor1 = c1.getText().toString();
        String valor2 = c2.getText().toString();
        verTexto.setText("->" + valor1 + " " + valor2);
        verTexto.setTextColor(getResources().getColor(com.google.android.material.R.color.design_default_color_secondary));
    }

    public void verToast(EditText txt1, EditText txt2, EditText txt3) {
        String valor1 = txt1.getText().toString();
        String valor2 = txt2.getText().toString();
        String valor3 = txt3.getText().toString();
        String mensaje = "Email: " + valor1 + "\nTeléfono: " + valor2 + "\nWebSite: " + valor3;
        android.widget.Toast.makeText(this, mensaje, android.widget.Toast.LENGTH_LONG).show();
    }

}