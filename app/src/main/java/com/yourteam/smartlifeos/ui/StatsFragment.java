package com.yourteam.smartlifeos.ui;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.google.android.material.progressindicator.LinearProgressIndicator;
import com.yourteam.smartlifeos.R;
import com.yourteam.smartlifeos.data.Task;
import com.yourteam.smartlifeos.viewmodel.TaskViewModel;

public class StatsFragment extends Fragment {

    public StatsFragment() {
        super(R.layout.fragment_stats);
    }

    @Override
    public void onViewCreated(@NonNull View v, @Nullable Bundle savedInstanceState) {
        TaskViewModel vm = new ViewModelProvider(requireActivity()).get(TaskViewModel.class);

        TextView tvTotal = v.findViewById(R.id.tvTotal);
        TextView tvDone = v.findViewById(R.id.tvDone);
        TextView tvPending = v.findViewById(R.id.tvPending);
        TextView tvHigh = v.findViewById(R.id.tvHigh);
        LinearProgressIndicator bar = v.findViewById(R.id.progressBar);

        vm.getTasks().observe(getViewLifecycleOwner(), list -> {
            int total = list.size(), done = 0, high = 0;
            for (Task t : list) {
                if (t.done) done++;
                else if (t.priority == 2) high++;
            }
            tvTotal.setText("Total tasks: " + total);
            tvDone.setText("Completed: " + done);
            tvPending.setText("Pending: " + (total - done));
            tvHigh.setText("High priority pending: " + high);
            bar.setProgress(total == 0 ? 0 : done * 100 / total);
        });
    }
}
