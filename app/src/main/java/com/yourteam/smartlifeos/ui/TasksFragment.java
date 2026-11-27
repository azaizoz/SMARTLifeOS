package com.yourteam.smartlifeos.ui;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.yourteam.smartlifeos.R;
import com.yourteam.smartlifeos.data.Task;
import com.yourteam.smartlifeos.viewmodel.TaskViewModel;

public class TasksFragment extends Fragment {

    public TasksFragment() {
        super(R.layout.fragment_tasks);
    }

    @Override
    public void onViewCreated(@NonNull View v, @Nullable Bundle savedInstanceState) {
        TaskViewModel vm = new ViewModelProvider(requireActivity()).get(TaskViewModel.class);

        RecyclerView rv = v.findViewById(R.id.rvTasks);
        TextView empty = v.findViewById(R.id.tvEmpty);

        TaskAdapter adapter = new TaskAdapter(new TaskAdapter.Listener() {
            @Override
            public void onToggle(Task task, boolean done) {
                Task copy = task.copy();
                copy.done = done;
                vm.update(copy);
            }

            @Override
            public void onDelete(Task task) {
                vm.delete(task);
            }
        });

        rv.setLayoutManager(new LinearLayoutManager(requireContext()));
        rv.setAdapter(adapter);

        vm.getTasks().observe(getViewLifecycleOwner(), list -> {
            adapter.submitList(list);
            empty.setVisibility(list.isEmpty() ? View.VISIBLE : View.GONE);
        });

        v.findViewById(R.id.fabAdd).setOnClickListener(x -> AddTaskDialog.show(requireContext(), vm));
    }
}
