package cl.cristian.alkewalletmod4abp;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

public class RequestMoneyActivity extends AppCompatActivity {

    private TextView tvBackRequestMoney;
    private Button btnConfirmarRequestMoney;
    private EditText etCantidadRequestMoney;

    private int saldoActual = 245000;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_request_money);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Ingresar dinero");
        }

        tvBackRequestMoney = findViewById(R.id.tvBackRequestMoney);
        btnConfirmarRequestMoney = findViewById(R.id.btnConfirmarRequestMoney);
        etCantidadRequestMoney = findViewById(R.id.etCantidadRequestMoney);

        Intent intentRecibido = getIntent();
        if (intentRecibido != null && intentRecibido.hasExtra("saldoActual")) {
            saldoActual = intentRecibido.getIntExtra("saldoActual", 245000);
        }

        tvBackRequestMoney.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                setResult(RESULT_CANCELED);
                finish();
            }
        });

        btnConfirmarRequestMoney.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String cantidadTexto = etCantidadRequestMoney.getText().toString().trim();

                if (cantidadTexto.isEmpty()) {
                    etCantidadRequestMoney.setError("Ingresa un monto");
                    etCantidadRequestMoney.requestFocus();
                    return;
                }

                int montoIngresar = Integer.parseInt(cantidadTexto);

                if (montoIngresar <= 0) {
                    etCantidadRequestMoney.setError("Ingresa un monto válido");
                    etCantidadRequestMoney.requestFocus();
                    return;
                }

                int nuevoSaldo = saldoActual + montoIngresar;

                Toast.makeText(RequestMoneyActivity.this, "Ingreso simulado con éxito", Toast.LENGTH_SHORT).show();

                Intent intentResultado = new Intent();
                intentResultado.putExtra("nuevoSaldo", nuevoSaldo);
                setResult(RESULT_OK, intentResultado);
                finish();
            }
        });
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            setResult(RESULT_CANCELED);
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}