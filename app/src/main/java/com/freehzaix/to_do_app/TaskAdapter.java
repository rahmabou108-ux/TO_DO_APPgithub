package com.freehzaix.to_do_app;

import android.content.Intent;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class TaskAdapter extends RecyclerView.Adapter<TaskAdapter.TaskViewHolder> {
    private List<Task> tasks;

    public TaskAdapter(List<Task> tasks) { this.tasks = tasks; }

    public void updateList(List<Task> newList) {
        this.tasks = newList;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public TaskViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_task, parent, false);
        return new TaskViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TaskViewHolder holder, int position) {
        Task task = tasks.get(position);
        holder.tvTitle.setText(task.title);
        holder.tvDesc.setText(task.description);

        // 1. تلوين الأولوية
        String prio = (task.priority != null) ? task.priority : "Low";
        holder.tvPriority.setText(prio);
        if (prio.equalsIgnoreCase("High")) holder.tvPriority.setTextColor(Color.RED);
        else if (prio.equalsIgnoreCase("Medium")) holder.tvPriority.setTextColor(Color.parseColor("#FFA500"));
        else holder.tvPriority.setTextColor(Color.GREEN);

        // 2. حالة الـ CheckBox والتنسيق
        holder.cbStatus.setOnCheckedChangeListener(null);
        holder.cbStatus.setChecked(task.isDone);
        applyStyle(holder, task.isDone);

        holder.cbStatus.setOnCheckedChangeListener((v, isChecked) -> {
            task.isDone = isChecked;
            applyStyle(holder, isChecked);
        });

        // 3. زر التعديل
        holder.imgEdit.setOnClickListener(v -> {
            Intent intent = new Intent(v.getContext(), AddTaskActivity.class);
            intent.putExtra("edit_mode", true);
            intent.putExtra("task_to_edit", task);
            intent.putExtra("position", MainActivity.taskList.indexOf(task));
            v.getContext().startActivity(intent);
        });

        // 4. * زر الأرشفة - تم التعديل ليستخدم أيقونة الصندوق الجديدة *
        // نستخدم التسمية الصحيحة الموجودة في مجلد drawable لديكِ
        holder.imgArchive.setImageResource(task.isArchived ?
                android.R.drawable.ic_menu_revert : R.drawable.outline_archive_24);

        holder.imgArchive.setOnClickListener(v -> {
            int currentPos = holder.getAdapterPosition();
            if (currentPos != RecyclerView.NO_POSITION) {
                task.isArchived = !task.isArchived;
                tasks.remove(currentPos);
                notifyItemRemoved(currentPos);
                notifyItemRangeChanged(currentPos, tasks.size());
                Toast.makeText(v.getContext(), task.isArchived ? "Archived" : "Restored", Toast.LENGTH_SHORT).show();
            }
        });

        // 5. زر الحذف
        holder.imgDelete.setOnClickListener(v -> {
            int currentPos = holder.getAdapterPosition();
            if (currentPos != RecyclerView.NO_POSITION) {
                MainActivity.taskList.remove(task);
                tasks.remove(currentPos);
                notifyItemRemoved(currentPos);
                notifyItemRangeChanged(currentPos, tasks.size());
            }
        });

        // 6. الانتقال لصفحة التفاصيل
        holder.itemView.setOnClickListener(v -> {
            int currentPos = holder.getAdapterPosition();
            if (currentPos != RecyclerView.NO_POSITION) {
                Intent intent = new Intent(v.getContext(), TaskDetailsActivity.class);
                intent.putExtra("task_position", currentPos);
                v.getContext().startActivity(intent);
            }
        });
    }
    private void applyStyle(TaskViewHolder holder, boolean isDone) {
        if (isDone) {
            holder.tvTitle.setPaintFlags(holder.tvTitle.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
            holder.itemView.setAlpha(0.6f);
        } else {
            holder.tvTitle.setPaintFlags(holder.tvTitle.getPaintFlags() & (~Paint.STRIKE_THRU_TEXT_FLAG));
            holder.itemView.setAlpha(1.0f);
        }
    }

    @Override
    public int getItemCount() { return tasks.size(); }

    class TaskViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitle, tvDesc, tvPriority;
        CheckBox cbStatus;
        ImageView imgDelete, imgEdit, imgArchive;

        public TaskViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tv_task_title);
            tvDesc = itemView.findViewById(R.id.tv_task_desc);
            tvPriority = itemView.findViewById(R.id.tv_priority_display);
            cbStatus = itemView.findViewById(R.id.cb_status);
            imgDelete = itemView.findViewById(R.id.imageView);
            imgEdit = itemView.findViewById(R.id.imageView2);
            imgArchive = itemView.findViewById(R.id.imageView3);
        }
    }
}
