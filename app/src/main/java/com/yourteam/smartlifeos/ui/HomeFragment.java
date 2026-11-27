package com.yourteam.smartlifeos.ui;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.google.android.material.progressindicator.CircularProgressIndicator;
import com.yourteam.smartlifeos.MainActivity;
import com.yourteam.smartlifeos.R;
import com.yourteam.smartlifeos.data.Task;
import com.yourteam.smartlifeos.viewmodel.TaskViewModel;

public class HomeFragment extends Fragment {

    private static final String USER_NAME = "Ahmed"; // TODO: load from settings later

    public HomeFragment() {
        super(R.layout.fragment_home);
    }

    @Override
    public void onViewCreated(@NonNull View v, @Nullable Bundle savedInstanceState) {
        TaskViewModel vm = new ViewModelProvider(requireActivity()).get(TaskViewModel.class);

        TextView tvGreeting = v.findViewById(R.id.tvGreeting);
        TextView tvPercent = v.findViewById(R.id.tvPercent);
        TextView tvCount = v.findViewById(R.id.tvTasksCount);
        TextView tvUpcoming = v.findViewById(R.id.tvUpcoming);
        CircularProgressIndicator progress = v.findViewById(R.id.progressCircle);

        tvGreeting.setText("Hello, " + USER_NAME + "! \uD83D\uDC4B");

        vm.getTasks().observe(getViewLifecycleOwner(), list -> {
            int done = 0;
            Task next = null;
            for (Task t : list) {
                if (t.done) { done++; continue; }
                if (next == null) next = t;
                else if (t.dueDate != 0 && (next.dueDate == 0 || t.dueDate < next.dueDate)) next = t;
            }
            int total = list.size();
            int percent = total == 0 ? 0 : done * 100 / total;

            progress.setProgress(percent);
            tvPercent.setText(percent + "%");
            tvCount.setText(done + " / " + total + " tasks done");

            if (next == null) {
                tvUpcoming.setText("No pending tasks \uD83C\uDF89");
            } else {
                String due = next.dueDate != 0 ? "\nDue " + Task.formatDate(next.dueDate) : "";
                tvUpcoming.setText(next.title + due);
            }
        });

        v.findViewById(R.id.btnAddTask).setOnClickListener(x -> AddTaskDialog.show(requireContext(), vm));
        v.findViewById(R.id.btnFocus).setOnClickListener(x ->
                ((MainActivity) requireActivity()).navigateTo(R.id.nav_focus));
    }
}
