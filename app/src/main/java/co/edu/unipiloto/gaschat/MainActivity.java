package co.edu.unipiloto.gaschat;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    TextView txtChat;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        txtChat = findViewById(R.id.txtChat);
    }

    @Override
    protected void onResume() {
        super.onResume();
        txtChat.setText(ChatStorage.obtenerHistorial());
    }

    public void enviarMensaje(View view){

        EditText edit = findViewById(R.id.editMensaje);
        String mensaje = edit.getText().toString();

        ChatStorage.agregarMensaje("Cliente: " + mensaje);

        Intent intent = new Intent(this, EmpleadoActivity.class);
        startActivity(intent);
    }
}