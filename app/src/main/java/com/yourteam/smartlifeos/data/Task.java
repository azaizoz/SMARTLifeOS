package com.yourteam.smartlifeos.data;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

@Entity(tableName = "tasks")
public class Task {
    @PrimaryKey(autoGenerate = true)
    public int id;
    public String title;
    public int priority;   // 0 = Low, 1 = Medium, 2 = High
    public long dueDate;   // millis, 0 = no due date
    public boolean done;

    public Task copy() {
        Task t = new Task();
        t.id = id;
        t.title = title;
        t.priority = priority;
        t.dueDate = dueDate;
        t.done = done;
        return t;
    }

    public String priorityLabel() {
        return priority == 2 ? "High" : priority == 1 ? "Medium" : "Low";
    }

    public static String formatDate(long ms) {
        return new SimpleDateFormat("dd MMM yyyy", Locale.getDefault()).format(new Date(ms));
    }
}
