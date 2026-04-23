package com.freehzaix.to_do_app;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.app.TimePickerDialog;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Calendar;

public class AddTaskActivity extends AppCompatActivity {

    private Calendar reminderTime;
    private boolean isEditMode = false;
    private int taskPos = -1;

    private EditText etTitle, etDesc;
    private Spinner spPrio;
    private Button btnSave, btnRemind;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_task);

        etTitle = findViewById(R.id.et_title);
        etDesc = findViewById(R.id.et_desc);
        spPrio = findViewById(R.id.sp_priority);
        btnSave = findViewById(R.id.btn_save);
        btnRemind = findViewById(R.id.btn_set_reminder);

        isEditMode = getIntent().getBooleanExtra("edit_mode", false);
        if (isEditMode) {
            Task taskToEdit = (Task) getIntent().getSerializableExtra("task_to_edit");
            taskPos = getIntent().getIntExtra("position", -1);
            if (taskToEdit != null) {
                etTitle.setText(taskToEdit.title);
                etDesc.setText(taskToEdit.description);
            }
        }

        btnRemind.setOnClickListener(v -> {
            Calendar now = Calendar.getInstance();
            new TimePickerDialog(this, (view, hour, minute) -> {
                reminderTime = Calendar.getInstance();
                reminderTime.set(Calendar.HOUR_OF_DAY, hour);
                reminderTime.set(Calendar.MINUTE, minute);
                reminderTime.set(Calendar.SECOND, 0);
                Toast.makeText(this, "تم ضبط التذكير!", Toast.LENGTH_SHORT).show();
            }, now.get(Calendar.HOUR_OF_DAY), now.get(Calendar.MINUTE), true).show();
        });

        btnSave.setOnClickListener(v -> {
            String title = etTitle.getText().toString().trim();
            String desc = etDesc.getText().toString().trim();
            String priority = spPrio.getSelectedItem().toString();

            if (title.isEmpty()) {
                etTitle.setError("العنوان مطلوب");
                return;
            }

            if (isEditMode && taskPos != -1) {
                Task t = MainActivity.taskList.get(taskPos);
                t.title = title;
                t.description = desc;
                t.priority = priority;
            } else {
                // تأكد أن كلاس Task لديه Constructor يستقبل 3 نصوص كما في الملف أعلاه
                MainActivity.taskList.add(new Task(title, desc, priority));
            }

            if (reminderTime != null) {
                scheduleNotification(title);
            }
            finish();
        });
    }

    private void scheduleNotification(String taskTitle) {
        Intent intent = new Intent(this, ReminderReceiver.class);
        intent.putExtra("title", taskTitle);

        int flags = PendingIntent.FLAG_UPDATE_CURRENT;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            flags |= PendingIntent.FLAG_IMMUTABLE;
        }

        PendingIntent pi = PendingIntent.getBroadcast(this, (int)System.currentTimeMillis(), intent, flags);
        AlarmManager am = (AlarmManager) getSystemService(Context.ALARM_SERVICE);

        if (am != null && reminderTime != null) {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                if (am.canScheduleExactAlarms()) {
                    am.setExact(AlarmManager.RTC_WAKEUP, reminderTime.getTimeInMillis(), pi);
                } else {
                    am.set(AlarmManager.RTC_WAKEUP, reminderTime.getTimeInMillis(), pi);
                }
            } else {
                am.setExact(AlarmManager.RTC_WAKEUP, reminderTime.getTimeInMillis(), pi);
            }
        }
    }
}