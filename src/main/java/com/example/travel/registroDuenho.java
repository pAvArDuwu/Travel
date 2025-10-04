package com.example.travel;

import android.os.Bundle;
import android.view.MenuItem;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.appcompat.widget.Toolbar;
public class registroDuenho extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_registro_duenho);
        // 1. Encontrar la Toolbar por su ID
        Toolbar toolbar = findViewById(R.id.toolbar);

        // 2. Establecerla como la barra de acción de la actividad
        setSupportActionBar(toolbar);

        // 3. Habilitar el botón de "Atrás" (Up button)
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setDisplayShowHomeEnabled(true);
        }

        // --- FIN DEL CÓDIGO DE LA TOOLBAR ---

        // Aquí va el resto de tu código para inicializar los EditText, botones, etc.
    }
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        // El ID `android.R.id.home` corresponde al botón de "Atrás"
        if (item.getItemId() == android.R.id.home) {
            onBackPressed(); // O finish(); Cierran la actividad actual
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
    // 4. Manejar e
}
