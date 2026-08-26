package co.edu.unipiloto.chatestudiantedocente;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private TextView txtHistorial;
    private EditText edtMensaje;
    private Button btnEnviar;

    private String historial = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        txtHistorial = findViewById(R.id.txtHistorial);
        edtMensaje = findViewById(R.id.edtMensaje);
        btnEnviar = findViewById(R.id.btnEnviar);

        // Recuperar historial si viene desde DocenteActivity
        Intent intentRecibido = getIntent();

        if (intentRecibido != null && intentRecibido.hasExtra("historial")) {
            historial = intentRecibido.getStringExtra("historial");
            txtHistorial.setText(historial);
        }

        btnEnviar.setOnClickListener(v -> {

            String mensaje = edtMensaje.getText().toString().trim();

            if (!mensaje.isEmpty()) {

                if (!historial.isEmpty()) {
                    historial += "\n\n";
                }

                historial += "Estudiante: " + mensaje;

                Intent intent = new Intent(
                        MainActivity.this,
                        DocenteActivity.class
                );

                intent.putExtra("historial", historial);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);

                startActivity(intent);
            }
        });
    }
}