package com.freehzaix.to_do_app;

import java.io.Serializable;
import java.util.ArrayList;

/**
 * كلاس المهمة الأساسي
 * يطبق Serializable ليسمح بنقل بيانات المهمة بين الأنشطة (Activities)
 */
public class Task implements Serializable {
    public String title;
    public String description;
    public String priority;
    public boolean isDone;
    public boolean isArchived;

    // قائمة لتخزين المهام الفرعية (حل مشكلة خطأ صفحة التفاصيل)
    public ArrayList<String> subTasks;

    // الباني (Constructor) الذي يتم استدعاؤه عند إضافة مهمة جديدة
    public Task(String title, String description, String priority) {
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.isDone = false;
        this.isArchived = false;

        // تهيئة القائمة لتجنب خطأ NullPointerException عند محاولة الإضافة إليها
        this.subTasks = new ArrayList<>();
    }
}