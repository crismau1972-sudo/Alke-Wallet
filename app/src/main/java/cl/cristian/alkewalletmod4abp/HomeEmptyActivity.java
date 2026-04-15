package cl.cristian.alkewalletmod4abp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class HomeEmptyActivity extends AppCompatActivity {

    private Button btnEnviarDineroEmpty;
    private Button btnIngresarDineroEmpty;
    private TextView tvPerfilIconoEmpty;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home_empty);

        btnEnviarDineroEmpty = findViewById(R.id.btnEnviarDineroEmpty);
        btnIngresarDineroEmpty = findViewById(R.id.btnIngresarDineroEmpty);
        tvPerfilIconoEmpty = findViewById(R.id.tvPerfilIconoEmpty);

        btnEnviarDineroEmpty.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(HomeEmptyActivity.this, SendMoneyActivity.class);
                startActivity(intent);
            }
        });

        btnIngresarDineroEmpty.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(HomeEmptyActivity.this, RequestMoneyActivity.class);
                startActivity(intent);
            }
        });

        tvPerfilIconoEmpty.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(HomeEmptyActivity.this, ProfileActivity.class);
                startActivity(intent);
            }
        });
    }
}