package cl.cristian.alkewalletmod4abp;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Aqui mando a llamar la pantalla login al iniciar
        Intent intent = new Intent(MainActivity.this, LoginActivity.class);
        startActivity(intent);

        // Aqui cierro esta pantalla para que no quede atras
        finish();
    }
}