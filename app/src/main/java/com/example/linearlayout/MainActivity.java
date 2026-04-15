package com.example.linearlayout;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText etNama, etEmail;
    private Button btnSubmit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etNama = findViewById(R.id.etNama);
        etEmail = findViewById(R.id.etEmail);
        btnSubmit = findViewById(R.id.btnSubmit);

        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                prosesPendaftaran();
            }
        });
    }

    private void prosesPendaftaran() {
        String nama = etNama.getText().toString().trim();
        String email = etEmail.getText().toString().trim();

        if (nama.isEmpty()) {
            etNama.setError("Nama tidak boleh kosong");
            return;
        }

        if (email.isEmpty()) {
            etEmail.setError("Email tidak boleh kosong");
            return;
        }

        String pesan = "Pendaftaran Berhasil!\nNama: " + nama + "\nEmail: " + email;
        Toast.makeText(MainActivity.this, pesan, Toast.LENGTH_LONG).show();
    }
}