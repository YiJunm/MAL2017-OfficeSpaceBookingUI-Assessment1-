package com.example.officespacebookingui;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import java.util.Calendar;
import java.util.Locale;

public class AvailableRoomsActivity extends AppCompatActivity {

    private String selectedRoom = "Meeting Room 1";
    private int currentYear = 2026;
    private int currentMonth = 11; // 0-based: 11 = December
    private int currentDay = 5;
    private int currentHour = 10;
    private int currentMinute = 0;

    private LinearLayout cardRoom1;
    private LinearLayout cardRoom2;
    private TextView tvRoom1Status;
    private TextView tvRoom2Status;
    private Button btnFilterAll;
    private Button btnFilterMeeting;
    private Button btnFilterSeminar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_available_rooms);

        cardRoom1 = findViewById(R.id.cardRoom1);
        cardRoom2 = findViewById(R.id.cardRoom2);
        tvRoom1Status = findViewById(R.id.tvRoom1Status);
        tvRoom2Status = findViewById(R.id.tvRoom2Status);

        btnFilterAll = findViewById(R.id.btnFilterAll);
        btnFilterMeeting = findViewById(R.id.btnFilterMeeting);
        btnFilterSeminar = findViewById(R.id.btnFilterSeminar);

        TextView tvSelectedDate = findViewById(R.id.tvSelectedDate);
        TextView tvSelectedTime = findViewById(R.id.tvSelectedTime);
        Button btnPickDate = findViewById(R.id.btnPickDate);
        Button btnPickTime = findViewById(R.id.btnPickTime);

        Button btnMyBookings = findViewById(R.id.btnMyBookings);
        Button btnConfirmRequest = findViewById(R.id.btnConfirmRequest);

        updateRoomSelection("Meeting Room 1");

        btnPickDate.setOnClickListener(v -> {
            Calendar cal = Calendar.getInstance();
            DatePickerDialog dateDialog = new DatePickerDialog(
                    this,
                    (view, year, month, dayOfMonth) -> {
                        currentYear = year;
                        currentMonth = month;
                        currentDay = dayOfMonth;
                        String formattedDate = String.format(Locale.US, "%04d-%02d-%02d", year, month + 1, dayOfMonth);
                        tvSelectedDate.setText(formattedDate);
                    },
                    currentYear,
                    currentMonth,
                    currentDay
            );
            dateDialog.show();
        });

        btnPickTime.setOnClickListener(v -> {
            TimePickerDialog timeDialog = new TimePickerDialog(
                    this,
                    (view, hourOfDay, minute) -> {
                        currentHour = hourOfDay;
                        currentMinute = minute;
                        int endHour = (hourOfDay + 1) % 24;
                        String formattedSlot = String.format(Locale.US, "%02d:%02d - %02d:%02d",
                                hourOfDay, minute, endHour, minute);
                        tvSelectedTime.setText(formattedSlot);
                    },
                    currentHour,
                    currentMinute,
                    true
            );
            timeDialog.show();
        });

        cardRoom1.setOnClickListener(v -> updateRoomSelection("Meeting Room 1"));
        cardRoom2.setOnClickListener(v -> updateRoomSelection("Seminar Room A"));

        btnFilterAll.setOnClickListener(v -> {
            setActiveFilter(btnFilterAll, btnFilterMeeting, btnFilterSeminar);
            cardRoom1.setVisibility(View.VISIBLE);
            cardRoom2.setVisibility(View.VISIBLE);
        });

        btnFilterMeeting.setOnClickListener(v -> {
            setActiveFilter(btnFilterMeeting, btnFilterAll, btnFilterSeminar);
            cardRoom1.setVisibility(View.VISIBLE);
            cardRoom2.setVisibility(View.GONE);
        });

        btnFilterSeminar.setOnClickListener(v -> {
            setActiveFilter(btnFilterSeminar, btnFilterAll, btnFilterMeeting);
            cardRoom1.setVisibility(View.GONE);
            cardRoom2.setVisibility(View.VISIBLE);
        });

        btnConfirmRequest.setOnClickListener(v ->
                Toast.makeText(
                        this,
                        "Request sent: " + selectedRoom + " (" + tvSelectedDate.getText() + ", " + tvSelectedTime.getText() + ")",
                        Toast.LENGTH_SHORT
                ).show()
        );

        btnMyBookings.setOnClickListener(v -> {
            Intent intent = new Intent(AvailableRoomsActivity.this, MyBookingsActivity.class);
            startActivity(intent);
        });
    }

    private void updateRoomSelection(String roomName) {
        selectedRoom = roomName;
        boolean isRoom1 = "Meeting Room 1".equals(roomName);

        cardRoom1.setBackgroundColor(ContextCompat.getColor(this,
                isRoom1 ? R.color.brand_light : R.color.card_bg));
        tvRoom1Status.setText(isRoom1 ? "Selected · Available" : "Available");
        tvRoom1Status.setTextColor(ContextCompat.getColor(this,
                isRoom1 ? R.color.brand_primary : R.color.text_secondary));

        cardRoom2.setBackgroundColor(ContextCompat.getColor(this,
                !isRoom1 ? R.color.brand_light : R.color.card_bg));
        tvRoom2Status.setText(!isRoom1 ? "Selected · Available" : "Available");
        tvRoom2Status.setTextColor(ContextCompat.getColor(this,
                !isRoom1 ? R.color.brand_primary : R.color.text_secondary));
    }

    private void setActiveFilter(Button active, Button inactive1, Button inactive2) {
        active.setBackgroundTintList(ContextCompat.getColorStateList(this, R.color.brand_primary));
        active.setTextColor(ContextCompat.getColor(this, R.color.card_bg));

        inactive1.setBackgroundTintList(ContextCompat.getColorStateList(this, R.color.card_bg));
        inactive1.setTextColor(ContextCompat.getColor(this, R.color.text_primary));

        inactive2.setBackgroundTintList(ContextCompat.getColorStateList(this, R.color.card_bg));
        inactive2.setTextColor(ContextCompat.getColor(this, R.color.text_primary));
    }
}