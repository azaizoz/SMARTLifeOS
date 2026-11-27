package com.yourteam.smartlifeos.ui;

import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;

import com.yourteam.smartlifeos.R;
import com.yourteam.smartlifeos.data.Task;

import java.util.Objects;

public class TaskAdapter extends ListAdapter<Task, TaskAdapter.VH> {

    public interface Listener {
        void onToggle(Task task, boolean done);
        void onDelete(Task task);
    }

    private static final DiffUtil.ItemCallback<Task> DIFF = new DiffUtil.ItemCallback<Task>() {
        @Override
        public boolean areItemsTheSame(@NonNull Task a, @NonNull Task b) {
            return a.id == b.id;
        }

        @Override
        public boolean areContentsTheSame(@NonNull Task a, @NonNull Task b) {
            return a.done == b.done && a.priority == b.priority
                    && a.dueDate == b.dueDate && Objects.equals(a.title, b.title);
        }
    };

    private final Listener listener;

    public TaskAdapter(Listener listener) {
        super(DIFF);
        this.listener = listener;
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_task, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH h, int position) {
        Task t = getItem(position);
        h.title.setText(t.title);

        int flags = h.title.getPaintFlags();
        h.title.setPaintFlags(t.done ? flags | Paint.STRIKE_THRU_TEXT_FLAG
                                     : flags & ~Paint.STRIKE_THRU_TEXT_FLAG);

        h.check.setOnCheckedChangeListener(null);
        h.check.setChecked(t.done);
        h.check.setOnCheckedChangeListener((b, checked) -> listener.onToggle(t, checked));

        String meta = t.priorityLabel() + (t.dueDate != 0 ? "  ·  Due " + Task.formatDate(t.dueDate) : "");
        h.meta.setText(meta);
        int color = t.priority == 2 ? R.color.sl_red : t.priority == 1 ? R.color.sl_orange : R.color.sl_green;
        h.meta.setTextColor(ContextCompat.getColor(h.itemView.getContext(), color));

        h.delete.setOnClickListener(v -> listener.onDelete(t));
    }

    static class VH extends RecyclerView.ViewHolder {
        final CheckBox check;
        final TextView title, meta;
        final ImageButton delete;

        VH(@NonNull View v) {
            super(v);
            check = v.findViewById(R.id.cbDone);
            title = v.findViewById(R.id.tvTitle);
            meta = v.findViewById(R.id.tvMeta);
            delete = v.findViewById(R.id.btnDelete);
        }
    }
}
