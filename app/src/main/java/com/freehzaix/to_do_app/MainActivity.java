
package com.freehzaix.to_do_app;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    // القائمة الرئيسية التي تخزن كل المهام (static لسهولة الوصول إليها من الصفحات الأخرى)
    public static ArrayList<Task> taskList = new ArrayList<>();

    private RecyclerView recyclerView;
    private TaskAdapter adapter;
    private Button btnViewArchive;
    private FloatingActionButton btnAdd;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 1. ربط العناصر بالواجهة (XML)
        recyclerView = findViewById(R.id.recyclerView);
        btnAdd = findViewById(R.id.btn_Add);
        btnViewArchive = findViewById(R.id.btn_view_archive); // تأكد أن هذا الـ ID مطابق للـ XML

        // 2. إعداد الـ RecyclerView
        // نمرر قائمة فارغة في البداية، وسيتم تحديثها في دالة onResume
        adapter = new TaskAdapter(new ArrayList<>());
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        // 3. برمجة زر إضافة مهمة جديدة
        btnAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, AddTaskActivity.class);
                startActivity(intent);
            }
        });

        // 4. برمجة زر عرض الأرشيف
        btnViewArchive.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, ArchiveActivity.class);
                startActivity(intent);
            }
        });
    }

    /**
     * دالة onResume تستدعى في كل مرة نعود فيها لهذه الصفحة.
     * نستخدمها هنا لتحديث القائمة وإخفاء المهام التي تمت أرشفتها.
     */
    @Override
    protected void onResume() {
        super.onResume();
        refreshTaskList();
    }

    private void refreshTaskList() {
        ArrayList<Task> activeTasks = new ArrayList<>();

        // تصفية المهام: نأخذ فقط المهام التي isArchived فيها تساوي false
        for (Task task : taskList) {
            if (!task.isArchived) {
                activeTasks.add(task);
            }
        }

        // تحديث الأدايبتر بالقائمة الجديدة (المهام النشطة فقط)
        adapter.updateList(activeTasks);
    }
}