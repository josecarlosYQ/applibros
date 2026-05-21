package com.ejemplo.applibros;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class MainActivity extends AppCompatActivity {

    EditText txtTitulo, txtAutor, txtPaginas;
    Button btnGuardar;

    DatabaseReference referencia;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        txtTitulo = findViewById(R.id.txtTitulo);
        txtAutor = findViewById(R.id.txtAutor);
        txtPaginas = findViewById(R.id.txtPaginas);
        btnGuardar = findViewById(R.id.btnGuardar);

        referencia = FirebaseDatabase.getInstance().getReference("Libros");

        btnGuardar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                String titulo = txtTitulo.getText().toString();
                String autor = txtAutor.getText().toString();
                int paginas = Integer.parseInt(txtPaginas.getText().toString());

                Libro libro = new Libro(titulo, autor, paginas);

                referencia.push().setValue(libro);

                Toast.makeText(MainActivity.this,
                        "Libro guardado",
                        Toast.LENGTH_SHORT).show();

                txtTitulo.setText("");
                txtAutor.setText("");
                txtPaginas.setText("");
            }
        });
    }
}