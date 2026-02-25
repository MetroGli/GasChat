package co.edu.unipiloto.gaschat;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

public class EmpleadoActivity extends AppCompatActivity {

    TextView txtChat;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_empleado);

        txtChat = findViewById(R.id.txtChatEmpleado);
        txtChat.setText(ChatStorage.obtenerHistorial());
    }

    public void responder(View view){

        EditText edit = findViewById(R.id.editRespuesta);
        String mensaje = edit.getText().toString();

        ChatStorage.agregarMensaje("Empleado: " + mensaje);

        Intent intent = new Intent(this, MainActivity.class);
        startActivity(intent);
    }
}