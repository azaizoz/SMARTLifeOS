package com.yourteam.smartlifeos.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.yourteam.smartlifeos.data.AppDatabase;
import com.yourteam.smartlifeos.data.Task;
import com.yourteam.smartlifeos.data.TaskDao;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class TaskViewModel extends AndroidViewModel {

    private final TaskDao dao;
    private final LiveData<List<Task>> tasks;
    private final ExecutorService io = Executors.newSingleThreadExecutor();

    public TaskViewModel(@NonNull Application app) {
        super(app);
        dao = AppDatabase.getInstance(app).taskDao();
        tasks = dao.getAll();
    }

    public LiveData<List<Task>> getTasks() { return tasks; }

    public void insert(Task t) { io.execute(() -> dao.insert(t)); }

    public void update(Task t) { io.execute(() -> dao.update(t)); }

    public void delete(Task t) { io.execute(() -> dao.delete(t)); }
}
