package com.example.travel;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.splashscreen.SplashScreen;

public class MainActivity extends AppCompatActivity {

    // --- Variables para la lógica del Splash Screen ---
    private boolean isAppReady = false;

    // --- Variables para los controles del Layout de Login ---
    TextView tvRegister;
    EditText edtEmail, edtPassword;
    Button btnLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        // --- CÓDIGO DEL SPLASH SCREEN (Se mantiene) ---
        SplashScreen splashScreen = SplashScreen.installSplashScreen(this);

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // --- INICIO DE LA LÓGICA DE LOGIN Y REGISTRO ---

        // 1. Enlazar las vistas del layout con las variables Java
        tvRegister = findViewById(R.id.tvRegister);
        edtEmail = findViewById(R.id.edtEmail);
        edtPassword = findViewById(R.id.edtPassword);


        // 2. Listener para el texto "Regístrate aquí"
        tvRegister.setOnClickListener(v -> {
            // Crea un Intent para ir a la pantalla de registro de conductor
            Intent intent = new Intent(MainActivity.this, registroConductor.class);
            startActivity(intent);
        });

        // 3. Listener para el botón "Iniciar Sesión"


        // --- LÓGICA PARA LA DURACIÓN DEL SPLASH SCREEN (Se mantiene) ---

        // Simula la carga de datos. Esto es solo para que el splash dure más.
        // En una app real, aquí podrías cargar configuraciones o verificar si hay una sesión activa.
        new Handler(Looper.getMainLooper()).postDelayed(() -> isAppReady = true, 1500); // Reducido a 1.5 segundos

        // Establece la condición para mantener el Splash Screen en pantalla.
        // Se mantendrá visible hasta que 'isAppReady' se convierta en 'true'.
        splashScreen.setKeepOnScreenCondition(() -> !isAppReady);
    }
}

