package com.yourteam.smartlifeos.ui;

import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.yourteam.smartlifeos.R;

import java.util.Locale;

public class FocusFragment extends Fragment {

    private static final long DURATION = 25 * 60 * 1000L; // 25 minutes

    private long remaining = DURATION;
    private boolean running = false;
    private CountDownTimer timer;
    private TextView tvTime;
    private Button btnStart;

    public FocusFragment() {
        super(R.layout.fragment_focus);
    }

    @Override
    public void onViewCreated(@NonNull View v, @Nullable Bundle savedInstanceState) {
        tvTime = v.findViewById(R.id.tvTime);
        btnStart = v.findViewById(R.id.btnStart);
        Button btnReset = v.findViewById(R.id.btnReset);

        updateText();
        btnStart.setText(running ? "Pause" : "Start");

        btnStart.setOnClickListener(x -> {
            if (running) pause(); else start();
        });
        btnReset.setOnClickListener(x -> reset());
    }

    private void start() {
        if (remaining <= 0) remaining = DURATION;
        timer = new CountDownTimer(remaining, 1000) {
            @Override
            public void onTick(long ms) {
                remaining = ms;
                updateText();
            }

            @Override
            public void onFinish() {
                remaining = 0;
                running = false;
                updateText();
                btnStart.setText("Start");
                Toast.makeText(requireContext(), "Focus session complete! \uD83C\uDF89", Toast.LENGTH_LONG).show();
            }
        }.start();
        running = true;
        btnStart.setText("Pause");
    }

    private void pause() {
        if (timer != null) timer.cancel();
        running = false;
        btnStart.setText("Resume");
    }

    private void reset() {
        if (timer != null) timer.cancel();
        running = false;
        remaining = DURATION;
        btnStart.setText("Start");
        updateText();
    }

    private void updateText() {
        long totalSec = remaining / 1000;
        tvTime.setText(String.format(Locale.getDefault(), "%02d:%02d", totalSec / 60, totalSec % 60));
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if (timer != null) timer.cancel();
        running = false;
    }
}
