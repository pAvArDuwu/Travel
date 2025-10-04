package com.example.travel;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.textfield.TextInputEditText;

public class registroConductor extends AppCompatActivity {

    // 1. Declarar los componentes del layout que vamos a usar
    TextInputEditText txtLicencia, txtNombre, txtApellido, txtTelefono, txtCorreo, txtContrasena;
    Button btnGuardarConductor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registro_conductor);

        // 2. Enlazar nuestras variables Java con los componentes del XML usando sus IDs
        // Esta es la parte que falta en tu código y es fundamental
        txtLicencia = findViewById(R.id.txtLicencia);
        txtNombre = findViewById(R.id.txtNombre);
        txtApellido = findViewById(R.id.txtApellido);
        txtTelefono = findViewById(R.id.txtTelefono);
        txtCorreo = findViewById(R.id.txtCorreo);
        txtContrasena = findViewById(R.id.txtContrasena);
        btnGuardarConductor = findViewById(R.id.btnGuardarConductor);

        // 3. Añadir la funcionalidad al botón de "Registrar Conductor"
        btnGuardarConductor.setOnClickListener(v -> {
            // Obtenemos el texto de los campos
            String licencia = txtLicencia.getText().toString().trim();
            String nombre = txtNombre.getText().toString().trim();

            // Validación simple
            if (licencia.isEmpty() || nombre.isEmpty()) {
                Toast.makeText(registroConductor.this, "Por favor, complete todos los campos", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(registroConductor.this, "Conductor " + nombre + " registrado", Toast.LENGTH_SHORT).show();
                finish(); // Cierra esta pantalla y vuelve a la anterior
            }
        });
    }
}
