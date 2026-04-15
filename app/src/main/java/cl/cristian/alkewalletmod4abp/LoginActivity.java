package cl.cristian.alkewalletmod4abp;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    private EditText etEmail;
    private EditText etPassword;
    private Button btnLogin;
    private Button btnCrearCuenta;
    private TextView tvOlvidoPassword;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        // Aqui tomo los controles del login
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
        btnCrearCuenta = findViewById(R.id.btnCrearCuenta);
        tvOlvidoPassword = findViewById(R.id.tvOlvidoPassword);

        // Aqui valido los datos y entro al home
        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String email = etEmail.getText().toString().trim();
                String password = etPassword.getText().toString().trim();

                // Aqui reviso si falta el email
                if (TextUtils.isEmpty(email)) {
                    etEmail.setError("Ingresa tu email");
                    etEmail.requestFocus();
                    return;
                }

                // Aqui reviso si el email no tiene formato correcto
                if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                    etEmail.setError("Ingresa un email valido");
                    etEmail.requestFocus();
                    return;
                }

                // Aqui reviso si falta la contraseña
                if (TextUtils.isEmpty(password)) {
                    etPassword.setError("Ingresa tu contraseña");
                    etPassword.requestFocus();
                    return;
                }

                // Aqui reviso si la contraseña es muy corta
                if (password.length() < 4) {
                    etPassword.setError("La contraseña es muy corta");
                    etPassword.requestFocus();
                    return;
                }

                // Aqui simulo un login correcto y abro el home
                Intent intent = new Intent(LoginActivity.this, HomeActivity.class);
                startActivity(intent);
            }
        });

        // Aqui mando al usuario a crear una cuenta
        btnCrearCuenta.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(LoginActivity.this, SignupActivity.class);
                startActivity(intent);
            }
        });

        // Aqui dejo una ayuda simple si olvido la contraseña
        tvOlvidoPassword.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(LoginActivity.this, "Aqui recuperare mi contraseña", Toast.LENGTH_SHORT).show();
            }
        });
    }
}