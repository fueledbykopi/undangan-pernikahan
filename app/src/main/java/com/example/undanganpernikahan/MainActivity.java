package com.example.undanganpernikahan;

import android.app.Activity;
import android.app.AlertDialog;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setGravity(Gravity.CENTER);

        Button btn = new Button(this);
        btn.setText("Buka Undangan");
        btn.setOnClickListener(v -> new AlertDialog.Builder(this)
                .setTitle("Peringatan")
                .setMessage("Anda sudah di hack!")
                .setPositiveButton("OK", null)
                .show());

        layout.addView(btn);
        setContentView(layout);
    }
}
