package cl.cristian.alkewalletmod4abp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

import java.text.NumberFormat;
import java.util.Locale;

public class HomeActivity extends AppCompatActivity {

    private Button btnEnviarDineroHome;
    private Button btnIngresarDineroHome;
    private TextView tvPerfilIconoHome;
    private TextView tvBalanceMontoHome;

    private int saldoActual = 245000;

    private ActivityResultLauncher<Intent> sendMoneyLauncher;
    private ActivityResultLauncher<Intent> requestMoneyLauncher;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        btnEnviarDineroHome = findViewById(R.id.btnEnviarDineroHome);
        btnIngresarDineroHome = findViewById(R.id.btnIngresarDineroHome);
        tvPerfilIconoHome = findViewById(R.id.tvPerfilIconoHome);
        tvBalanceMontoHome = findViewById(R.id.tvBalanceMontoHome);

        sendMoneyLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                new ActivityResultCallback<ActivityResult>() {
                    @Override
                    public void onActivityResult(ActivityResult result) {
                        if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                            saldoActual = result.getData().getIntExtra("nuevoSaldo", saldoActual);
                            actualizarBalance();
                        }
                    }
                }
        );

        requestMoneyLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                new ActivityResultCallback<ActivityResult>() {
                    @Override
                    public void onActivityResult(ActivityResult result) {
                        if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                            saldoActual = result.getData().getIntExtra("nuevoSaldo", saldoActual);
                            actualizarBalance();
                        }
                    }
                }
        );

        actualizarBalance();

        btnEnviarDineroHome.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(HomeActivity.this, SendMoneyActivity.class);
                intent.putExtra("saldoActual", saldoActual);
                sendMoneyLauncher.launch(intent);
            }
        });

        btnIngresarDineroHome.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(HomeActivity.this, RequestMoneyActivity.class);
                intent.putExtra("saldoActual", saldoActual);
                requestMoneyLauncher.launch(intent);
            }
        });

        tvPerfilIconoHome.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(HomeActivity.this, ProfileActivity.class);
                startActivity(intent);
            }
        });
    }

    private void actualizarBalance() {
        NumberFormat numberFormat = NumberFormat.getInstance(new Locale("es", "CL"));
        String saldoFormateado = "$ " + numberFormat.format(saldoActual);
        tvBalanceMontoHome.setText(saldoFormateado);
    }
}