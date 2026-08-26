package co.edu.unipiloto.chatestudiantedocente;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class DocenteActivity extends AppCompatActivity {

    private TextView txtHistorialDocente;
    private EditText edtMensajeDocente;
    private Button btnEnviarEstudiante;

    private String historial = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_docente);

        txtHistorialDocente = findViewById(R.id.txtHistorialDocente);
        edtMensajeDocente = findViewById(R.id.edtMensajeDocente);
        btnEnviarEstudiante = findViewById(R.id.btnEnviarEstudiante);

        // Recibir historial enviado por MainActivity
        Intent intentRecibido = getIntent();

        if (intentRecibido != null && intentRecibido.hasExtra("historial")) {
            historial = intentRecibido.getStringExtra("historial");
            txtHistorialDocente.setText(historial);
        }

        btnEnviarEstudiante.setOnClickListener(v -> {

            String mensaje = edtMensajeDocente.getText().toString().trim();

            if (!mensaje.isEmpty()) {

                if (!historial.isEmpty()) {
                    historial += "\n\n";
                }

                historial += "Docente: " + mensaje;

                Intent intent = new Intent(
                        DocenteActivity.this,
                        MainActivity.class
                );

                intent.putExtra("historial", historial);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);
            }
        });
    }
}