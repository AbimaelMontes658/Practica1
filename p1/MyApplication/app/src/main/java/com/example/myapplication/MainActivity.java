package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
EditText Calificacion;
TextView Resultado;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        Calificacion=findViewById(R.id.edtCalificacion);
        Resultado=findViewById(R.id.txtAprov);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
    public void Aprov (View view){
        double cal=Double.parseDouble(Calificacion.getText().toString());
        String resultado;
        if (cal <8){
            resultado="NA. (No Aprobatorio)";
        }
        else if ((cal < 9) && (cal >= 8)){
            resultado="SA. (Satisfactorio)";
        }
        else if ((cal<9.4) && (cal>=9)){
            resultado="DE. (Destacado)";
        }
        else if ((cal<=10) && (cal >=9.5) ){
            resultado="AU. (Autonomo)";
        }
        else {
            resultado="Ingrese una calificación válida ( 0 - 10)";
        }
            Resultado.setText("Nivel de aprovechamiento:"+ resultado);

    }
}