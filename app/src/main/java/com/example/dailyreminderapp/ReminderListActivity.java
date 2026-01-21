package com.example.dailyreminderapp;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class ReminderListActivity extends AppCompatActivity {

    ArrayAdapter<String> adapter;
    ArrayList<Integer> indexMap = new ArrayList<>();
    ArrayList<String> displayList = new ArrayList<>();
    int filterMode = 0; // 0=semua, 1=selesai, 2=belum

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reminder_list);

        ListView listView = findViewById(R.id.listView);

        findViewById(R.id.btnAll).setOnClickListener(v -> {
            filterMode = 0;
            refresh();
        });

        findViewById(R.id.btnDone).setOnClickListener(v -> {
            filterMode = 1;
            refresh();
        });

        findViewById(R.id.btnUndone).setOnClickListener(v -> {
            filterMode = 2;
            refresh();
        });

        adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1,
                displayList);

        listView.setAdapter(adapter);
        refresh();

        listView.setOnItemClickListener((p, v, pos, id) -> {
            int realIndex = indexMap.get(pos);
            String[] options = {"Edit", "Tandai Selesai", "Hapus"};

            new AlertDialog.Builder(this)
                    .setTitle("Pilih Aksi")
                    .setItems(options, (d, w) -> {
                        if (w == 0) edit(realIndex);
                        if (w == 1) done(realIndex);
                        if (w == 2) delete(realIndex);
                    })
                    .show();
        });
    }

    void edit(int i) {
        EditText input = new EditText(this);
        input.setText(ReminderData.reminders.get(i));

        new AlertDialog.Builder(this)
                .setTitle("Edit Reminder")
                .setView(input)
                .setPositiveButton("Simpan", (d, w) -> {
                    ReminderData.reminders.set(i, input.getText().toString());
                    Toast.makeText(this, "Reminder diubah", Toast.LENGTH_SHORT).show();
                    refresh();
                })
                .setNegativeButton("Batal", null)
                .show();
    }

    void done(int i) {
        ReminderData.done.set(i, true);
        Toast.makeText(this, "Ditandai selesai", Toast.LENGTH_SHORT).show();
        refresh();
    }

    void delete(int i) {
        ReminderData.reminders.remove(i);
        ReminderData.done.remove(i);
        ReminderData.priority.remove(i);
        Toast.makeText(this, "Reminder dihapus", Toast.LENGTH_SHORT).show();
        refresh();
    }

    void refresh() {
        displayList.clear();
        indexMap.clear();

        if (ReminderData.reminders.isEmpty()) {
            displayList.add("Belum ada reminder 💕\nYuk tambah reminder pertamamu!");
            adapter.notifyDataSetChanged();
            return;
        }

        for (int i = 0; i < ReminderData.reminders.size(); i++) {
            boolean isDone = ReminderData.done.get(i);

            if (filterMode == 1 && !isDone) continue;
            if (filterMode == 2 && isDone) continue;

            String text = ReminderData.reminders.get(i);
            String pr = ReminderData.priority.get(i);
            String mark = isDone ? " ✓" : "";

            displayList.add("[" + pr + "] " + text + mark);
            indexMap.add(i);
        }

        if (displayList.isEmpty()) {
            displayList.add("Tidak ada reminder sesuai filter 💕");
        }

        adapter.notifyDataSetChanged();
    }
}
