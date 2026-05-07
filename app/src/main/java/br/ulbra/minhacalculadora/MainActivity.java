package br.ulbra.minhacalculadora;

import static br.ulbra.minhacalculadora.R.id.btnMultiplicar;

import android.annotation.SuppressLint;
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
    EditText edN1, edN2;
    TextView txtRes;
    Button btnSomar, btnDiminuir,btnMultiplicar, btnDividir;
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        edN1 = findViewById(R.id.edtN1);
        edN2 = findViewById(R.id.edtN2);
        txtRes = findViewById(R.id.txtRes);
        btnSomar = findViewById(R.id.btnSomar);
        btnDiminuir = findViewById(R.id.btnDiminuir);
        btnDividir = findViewById(R.id.btnDividir);
        btnMultiplicar = findViewById(R.id.btnMultiplicar);
        btnSomar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                double n1, n2, res;
                n1 = Double.parseDouble(edN1.getText().toString());
                n2 = Double.parseDouble(edN2.getText().toString());
                res = n1 + n2;
                txtRes.setText(String.valueOf(res));

            }


        });

      btnDiminuir.setOnClickListener(new View.OnClickListener() {
          @Override
          public void onClick(View v) {
              double n1,n2,res;
              n1 = Double.parseDouble(edN1.getText().toString());
              n2 = Double.parseDouble(edN2.getText().toString());
              res = n1 - n2;
              txtRes.setText(String.valueOf(res));

          }
      });
      btnMultiplicar.setOnClickListener(new View.OnClickListener() {
          @Override
          public void onClick(View v) {
              double n1,n2,res;
              n1 = Double.parseDouble(edN1.getText().toString());
              n2 = Double.parseDouble(edN2.getText().toString());
              res = n1 * n2;
              txtRes.setText(String.valueOf(res));
          }
      });
      btnDividir.setOnClickListener(new View.OnClickListener() {
          @Override
          public void onClick(View v) {
              double n1,n2,res;
              n1 = Double.parseDouble(edN1.getText().toString());
              n2 = Double.parseDouble(edN2.getText().toString());
              res = n1 / n2;
              txtRes.setText(String.valueOf(res));
          }
      });
    }
}