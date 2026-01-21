package com.example.dailyreminderapp;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class AddReminderActivity extends AppCompatActivity {

    EditText etReminder;
    RadioGroup rgPriority;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_reminder);

        etReminder = findViewById(R.id.etReminder);
        rgPriority = findViewById(R.id.rgPriority);

        findViewById(R.id.btnSave).setOnClickListener(v -> {
            String text = etReminder.getText().toString().trim();

            if (text.isEmpty()) {
                Toast.makeText(this, "Reminder tidak boleh kosong", Toast.LENGTH_SHORT).show();
                return;
            }

            int checkedId = rgPriority.getCheckedRadioButtonId();
            RadioButton rb = findViewById(checkedId);
            String pr = rb.getText().toString();

            ReminderData.reminders.add(text);
            ReminderData.done.add(false);
            ReminderData.priority.add(pr);

            Toast.makeText(this, "Reminder ditambahkan", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}
