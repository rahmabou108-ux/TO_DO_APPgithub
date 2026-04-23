package com.freehzaix.to_do_app;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class TaskDetailsActivity extends AppCompatActivity {

    private Task currentTask;
    private ArrayAdapter<String> subTaskAdapter;
    private int taskPosition;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_task_details);

        // 1. ربط العناصر من الواجهة
        TextView tvTitle = findViewById(R.id.tv_details_title);
        TextView tvDesc = findViewById(R.id.tv_details_desc);
        ListView lvSubTasks = findViewById(R.id.lv_subtasks);
        EditText etSubTask = findViewById(R.id.et_subtask_input);
        Button btnAddSub = findViewById(R.id.btn_add_subtask);
        Button btnSave = findViewById(R.id.btn_back_main); // سنستخدم هذا الزر للحفظ والعودة

        // تغيير نص الزر إلى "Save & Back"
        btnSave.setText("Save & Back");

        // 2. استقبال موقع المهمة
        taskPosition = getIntent().getIntExtra("task_position", -1);

        if (taskPosition != -1 && MainActivity.taskList != null) {
            // الوصول للمهمة الأصلية من القائمة الرئيسية لضمان الحفظ
            currentTask = MainActivity.taskList.get(taskPosition);

            tvTitle.setText(currentTask.title);
            tvDesc.setText(currentTask.description);

            // التأكد من وجود قائمة للمهام الفرعية
            if (currentTask.subTasks == null) {
                currentTask.subTasks = new ArrayList<>();
            }

            // إعداد المحول (Adapter) للقائمة
            subTaskAdapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, currentTask.subTasks);
            lvSubTasks.setAdapter(subTaskAdapter);

            // 3. إضافة مهمة فرعية (تعديل مباشر في القائمة)
            btnAddSub.setOnClickListener(v -> {
                String subText = etSubTask.getText().toString().trim();
                if (!subText.isEmpty()) {
                    currentTask.subTasks.add(subText);
                    subTaskAdapter.notifyDataSetChanged();
                    etSubTask.setText("");
                } else {
                    Toast.makeText(this, "Please enter a sub-task", Toast.LENGTH_SHORT).show();
                }
            });

            // 4. زر الحفظ والعودة
            btnSave.setOnClickListener(v -> {
                // بما أننا نعدل على currentTask المستخرجة من MainActivity.taskList
                // فالبيانات محفوظة بالفعل في الذاكرة.
                // سنقوم بإغلاق الصفحة والعودة للرئيسية.
                Toast.makeText(this, "Progress Saved", Toast.LENGTH_SHORT).show();
                finish();
            });

            // حذف مهمة فرعية بضغط مطول
            lvSubTasks.setOnItemLongClickListener((parent, view, position, id) -> {
                currentTask.subTasks.remove(position);
                subTaskAdapter.notifyDataSetChanged();
                return true;
            });

        } else {
            Toast.makeText(this, "Error: Task not found", Toast.LENGTH_SHORT).show();
            finish();
        }
    }
}
