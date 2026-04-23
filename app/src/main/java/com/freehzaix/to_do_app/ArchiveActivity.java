package com.freehzaix.to_do_app;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public class ArchiveActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        findViewById(R.id.btn_Add).setVisibility(View.GONE);
        Button btnBack = findViewById(R.id.btn_view_archive);
        btnBack.setText("Back");
        btnBack.setOnClickListener(v -> finish());

        RecyclerView rv = findViewById(R.id.recyclerView);
        ArrayList<Task> archived = new ArrayList<>();
        for (Task t : MainActivity.taskList) if (t.isArchived) archived.add(t);

        rv.setLayoutManager(new LinearLayoutManager(this));
        rv.setAdapter(new TaskAdapter(archived));
    }
}