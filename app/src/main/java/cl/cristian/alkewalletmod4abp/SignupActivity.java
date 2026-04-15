package cl.cristian.alkewalletmod4abp;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class SignupActivity extends AppCompatActivity {

    private EditText etNombreCompleto;
    private EditText etCorreoSignup;
    private EditText etTelefono;
    private EditText etPasswordSignup;
    private EditText etConfirmarPassword;
    private Button btnRegistrar;
    private Button btnVolverLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signup);

        // Aqui tomo los controles del registro
        etNombreCompleto = findViewById(R.id.etNombreCompleto);
        etCorreoSignup = findViewById(R.id.etCorreoSignup);
        etTelefono = findViewById(R.id.etTelefono);
        etPasswordSignup = findViewById(R.id.etPasswordSignup);
        etConfirmarPassword = findViewById(R.id.etConfirmarPassword);
        btnRegistrar = findViewById(R.id.btnRegistrar);
        btnVolverLogin = findViewById(R.id.btnVolverLogin);

        // Aqui valido los datos antes de registrar
        btnRegistrar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String nombre = etNombreCompleto.getText().toString().trim();
                String correo = etCorreoSignup.getText().toString().trim();
                String telefono = etTelefono.getText().toString().trim();
                String password = etPasswordSignup.getText().toString().trim();
                String confirmar = etConfirmarPassword.getText().toString().trim();

                // Aqui reviso si falta el nombre
                if (TextUtils.isEmpty(nombre)) {
                    etNombreCompleto.setError("Ingresa tu nombre");
                    etNombreCompleto.requestFocus();
                    return;
                }

                // Aqui reviso si falta el correo
                if (TextUtils.isEmpty(correo)) {
                    etCorreoSignup.setError("Ingresa tu email");
                    etCorreoSignup.requestFocus();
                    return;
                }

                // Aqui reviso si el correo no es valido
                if (!Patterns.EMAIL_ADDRESS.matcher(correo).matches()) {
                    etCorreoSignup.setError("Ingresa un email valido");
                    etCorreoSignup.requestFocus();
                    return;
                }

                // Aqui reviso si falta el telefono
                if (TextUtils.isEmpty(telefono)) {
                    etTelefono.setError("Ingresa tu telefono");
                    etTelefono.requestFocus();
                    return;
                }

                // Aqui reviso si el telefono es muy corto
                if (telefono.length() < 8) {
                    etTelefono.setError("Ingresa un telefono valido");
                    etTelefono.requestFocus();
                    return;
                }

                // Aqui reviso si falta la contraseña
                if (TextUtils.isEmpty(password)) {
                    etPasswordSignup.setError("Crea una contraseña");
                    etPasswordSignup.requestFocus();
                    return;
                }

                // Aqui reviso si la contraseña es muy corta
                if (password.length() < 4) {
                    etPasswordSignup.setError("La contraseña es muy corta");
                    etPasswordSignup.requestFocus();
                    return;
                }

                // Aqui reviso si falta confirmar la contraseña
                if (TextUtils.isEmpty(confirmar)) {
                    etConfirmarPassword.setError("Confirma tu contraseña");
                    etConfirmarPassword.requestFocus();
                    return;
                }

                // Aqui reviso si las contraseñas no coinciden
                if (!password.equals(confirmar)) {
                    etConfirmarPassword.setError("Las contraseñas no coinciden");
                    etConfirmarPassword.requestFocus();
                    return;
                }

                // Aqui simulo el registro correcto
                Toast.makeText(SignupActivity.this, "Cuenta creada con exito", Toast.LENGTH_SHORT).show();

                // Aqui envio al usuario al login
                Intent intent = new Intent(SignupActivity.this, LoginActivity.class);
                startActivity(intent);
                finish();
            }
        });

        // Aqui vuelvo al login sin registrar
        btnVolverLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(SignupActivity.this, LoginActivity.class);
                startActivity(intent);
                finish();
            }
        });
    }
}