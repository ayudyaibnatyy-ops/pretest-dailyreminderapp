package com.example.dailyreminderapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    TextView tvTotal, tvDone, tvUndone;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvTotal = findViewById(R.id.tvTotal);
        tvDone = findViewById(R.id.tvDone);
        tvUndone = findViewById(R.id.tvUndone);

        findViewById(R.id.btnAdd).setOnClickListener(v ->
                startActivity(new Intent(this, AddReminderActivity.class)));

        findViewById(R.id.btnList).setOnClickListener(v ->
                startActivity(new Intent(this, ReminderListActivity.class)));
    }

    @Override
    protected void onResume() {
        super.onResume();
        updateStats();
    }

    void updateStats() {
        int total = ReminderData.reminders.size();
        int done = 0;

        for (boolean b : ReminderData.done) {
            if (b) done++;
        }

        int undone = total - done;

        tvTotal.setText("Total : " + total);
        tvDone.setText("Selesai : " + done);
        tvUndone.setText("Belum : " + undone);
    }
}
