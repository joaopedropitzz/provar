package com.example.prova;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    Button button;
    EditText ednumero;
    TextView textView;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ednumero = findViewById(R.id.ednumero);
        button =findViewById(R.id.button);
        textView = findViewById(R.id.textView);
        button.setOnClickListener(v->{
            int numero;
            numero = Integer.parseInt(ednumero.getText().toString());

            textView.setText(Integer.toString(numero, numero*2));
                }

                );


    }
}