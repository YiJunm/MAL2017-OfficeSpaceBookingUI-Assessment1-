package com.example.officespacebookingui;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class MyBookingsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_bookings);

        Button btnBackRooms = findViewById(R.id.btnBackRooms);
        LinearLayout cardBooking1 = findViewById(R.id.cardBooking1);
        LinearLayout cardBooking2 = findViewById(R.id.cardBooking2);
        Button btnCancelBooking1 = findViewById(R.id.btnCancelBooking1);
        Button btnCancelBooking2 = findViewById(R.id.btnCancelBooking2);

        btnBackRooms.setOnClickListener(v -> finish());

        btnCancelBooking1.setOnClickListener(v ->
                showCancelDialog("Meeting Room 1", cardBooking1));

        btnCancelBooking2.setOnClickListener(v ->
                showCancelDialog("Seminar Room A", cardBooking2));
    }

    private void showCancelDialog(String roomName, LinearLayout cardView) {
        new AlertDialog.Builder(this)
                .setTitle("Confirm Cancellation?")
                .setMessage("Cancel " + roomName + "?")
                .setPositiveButton("Yes, Cancel", (dialog, which) -> {
                    cardView.setVisibility(View.GONE);
                    Toast.makeText(this, roomName + " booking cancelled", Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("Keep", (dialog, which) -> dialog.dismiss())
                .show();
    }
}