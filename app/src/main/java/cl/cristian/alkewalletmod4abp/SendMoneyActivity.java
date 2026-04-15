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

public class SendMoneyActivity extends AppCompatActivity {

    private TextView tvBackSendMoney;
    private Button btnConfirmarSendMoney;
    private EditText etCantidadSendMoney;

    private int saldoActual = 245000;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_send_money);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Enviar dinero");
        }

        tvBackSendMoney = findViewById(R.id.tvBackSendMoney);
        btnConfirmarSendMoney = findViewById(R.id.btnConfirmarSendMoney);
        etCantidadSendMoney = findViewById(R.id.etCantidadSendMoney);

        Intent intentRecibido = getIntent();
        if (intentRecibido != null && intentRecibido.hasExtra("saldoActual")) {
            saldoActual = intentRecibido.getIntExtra("saldoActual", 245000);
        }

        tvBackSendMoney.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                setResult(RESULT_CANCELED);
                finish();
            }
        });

        btnConfirmarSendMoney.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String cantidadTexto = etCantidadSendMoney.getText().toString().trim();

                if (cantidadTexto.isEmpty()) {
                    etCantidadSendMoney.setError("Ingresa un monto");
                    etCantidadSendMoney.requestFocus();
                    return;
                }

                int montoEnviar = Integer.parseInt(cantidadTexto);

                if (montoEnviar <= 0) {
                    etCantidadSendMoney.setError("Ingresa un monto válido");
                    etCantidadSendMoney.requestFocus();
                    return;
                }

                if (montoEnviar > saldoActual) {
                    etCantidadSendMoney.setError("Saldo insuficiente");
                    etCantidadSendMoney.requestFocus();
                    return;
                }

                int nuevoSaldo = saldoActual - montoEnviar;

                Toast.makeText(SendMoneyActivity.this, "Transferencia simulada con éxito", Toast.LENGTH_SHORT).show();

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