package com.example.atividade4;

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

        EditText numero1 = findViewById(R.id.numero1);
        EditText numero2 = findViewById(R.id.numero2);
        Button calcular = findViewById(R.id.calcularB);
        TextView mensagem = findViewById(R.id.mensagem);



        controller obj = new controller(this);



         calcular.setOnClickListener(v ->{

             String n1 = numero1.getText().toString();
             String n2 = numero2.getText().toString();

             if (n1.isEmpty() || n2.isEmpty()) {
                 mensagem.setText(R.string.vazio );
                 return;
             }

             int num1 = Integer.parseInt(n1);
             int num2 = Integer.parseInt(n2);

             if(num1 >50){
                 String msg = getString(R.string.erroMaior);
                 mensagem.setText(msg);
                 numero1.setText("");
                 numero2.setText("");
                 return;
             }
             if (num2 >50){
                 String msg = getString(R.string.erroMaior);
                 mensagem.setText(msg);
                 numero2.setText("");
                 numero1.setText("");
                 return;
             }



                 String msg = obj.verifica(num1, num2);
                 mensagem.setText(msg);



         });

    }
}