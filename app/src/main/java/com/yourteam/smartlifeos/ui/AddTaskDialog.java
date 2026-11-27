package com.yourteam.smartlifeos.ui;

import android.app.DatePickerDialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;

import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.yourteam.smartlifeos.R;
import com.yourteam.smartlifeos.data.Task;
import com.yourteam.smartlifeos.viewmodel.TaskViewModel;

import java.util.Calendar;

public class AddTaskDialog {

    public static void show(Context ctx, TaskViewModel vm) {
        View view = LayoutInflater.from(ctx).inflate(R.layout.dialog_add_task, null);
        EditText etTitle = view.findViewById(R.id.etTitle);
        RadioGroup rg = view.findViewById(R.id.rgPriority);
        Button btnDate = view.findViewById(R.id.btnDate);
        final long[] due = {0};

        btnDate.setOnClickListener(x -> {
            Calendar c = Calendar.getInstance();
            new DatePickerDialog(ctx, (picker, y, m, d) -> {
                Calendar sel = Calendar.getInstance();
                sel.set(y, m, d, 23, 59, 0);
                due[0] = sel.getTimeInMillis();
                btnDate.setText(Task.formatDate(due[0]));
            }, c.get(Calendar.YEAR), c.get(Calendar.MONTH), c.get(Calendar.DAY_OF_MONTH)).show();
        });

        new MaterialAlertDialogBuilder(ctx)
                .setTitle("New task")
                .setView(view)
                .setPositiveButton("Add", (dialog, which) -> {
                    String title = etTitle.getText().toString().trim();
                    if (title.isEmpty()) return;
                    Task t = new Task();
                    t.title = title;
                    int checked = rg.getCheckedRadioButtonId();
                    t.priority = checked == R.id.rbHigh ? 2 : checked == R.id.rbLow ? 0 : 1;
                    t.dueDate = due[0];
                    vm.insert(t);
                })
                .setNegativeButton("Cancel", null)
                .show();
    }
}
