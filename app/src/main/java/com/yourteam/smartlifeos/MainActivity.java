package com.yourteam.smartlifeos;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.yourteam.smartlifeos.ui.FocusFragment;
import com.yourteam.smartlifeos.ui.HomeFragment;
import com.yourteam.smartlifeos.ui.StatsFragment;
import com.yourteam.smartlifeos.ui.TasksFragment;

public class MainActivity extends AppCompatActivity {

    private BottomNavigationView nav;
    private Fragment home, tasks, focus, stats;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        FragmentManager fm = getSupportFragmentManager();
        if (savedInstanceState == null) {
            home = new HomeFragment();
            tasks = new TasksFragment();
            focus = new FocusFragment();
            stats = new StatsFragment();
            fm.beginTransaction()
                    .add(R.id.fragment_container, home, "home")
                    .add(R.id.fragment_container, tasks, "tasks").hide(tasks)
                    .add(R.id.fragment_container, focus, "focus").hide(focus)
                    .add(R.id.fragment_container, stats, "stats").hide(stats)
                    .commit();
        } else {
            home = fm.findFragmentByTag("home");
            tasks = fm.findFragmentByTag("tasks");
            focus = fm.findFragmentByTag("focus");
            stats = fm.findFragmentByTag("stats");
        }

        nav = findViewById(R.id.bottom_nav);
        nav.setOnItemSelectedListener(item -> {
            show(item.getItemId());
            return true;
        });
    }

    private void show(int id) {
        Fragment target = id == R.id.nav_tasks ? tasks
                : id == R.id.nav_focus ? focus
                : id == R.id.nav_stats ? stats : home;
        FragmentTransaction ft = getSupportFragmentManager().beginTransaction();
        for (Fragment f : new Fragment[]{home, tasks, focus, stats}) {
            if (f == target) ft.show(f); else ft.hide(f);
        }
        ft.commit();
    }

    /** Called by fragments to switch tab (e.g. Quick Action "Focus Timer"). */
    public void navigateTo(int menuItemId) {
        nav.setSelectedItemId(menuItemId);
    }
}
