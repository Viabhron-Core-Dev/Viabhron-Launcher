package fr.neamar.kiss.ui;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.io.File;

import fr.neamar.kiss.R;
import fr.neamar.kiss.adapter.DashboardAdapter;

/**
 * Fragment for displaying system resource usage and cache management.
 */
public class DashboardFragment extends Fragment {

    private DashboardAdapter adapter;
    private RecyclerView recyclerView;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_dashboard, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        recyclerView = view.findViewById(R.id.dashboard_recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        adapter = new DashboardAdapter(getContext());
        recyclerView.setAdapter(adapter);

        updateRAMUsage();
        updateCacheSize();

        Button clearCacheButton = view.findViewById(R.id.clear_cache_button);
        clearCacheButton.setOnClickListener(v -> clearCache());
    }

    private void updateRAMUsage() {
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ActivityManager activityManager = (ActivityManager) requireContext().getSystemService(Context.ACTIVITY_SERVICE);
        activityManager.getMemoryInfo(memoryInfo);

        long usedMemory = memoryInfo.totalMem - memoryInfo.availMem;
        adapter.updateRAMUsage(usedMemory);
    }

    private void updateCacheSize() {
        long cacheSize = 0;
        File cacheDir = requireContext().getCacheDir();
        if (cacheDir.exists()) {
            cacheSize = getDirSize(cacheDir);
        }
        adapter.updateCacheSize(cacheSize);
    }

    private long getDirSize(File dir) {
        if (dir == null || !dir.exists()) {
            return 0;
        }
        long size = 0;
        File[] files = dir.listFiles();
        if (files != null) {
            for (File file : files) {
                if (file.isFile()) {
                    size += file.length();
                } else if (file.isDirectory()) {
                    size += getDirSize(file);
                }
            }
        }
        return size;
    }

    private void clearCache() {
        File cacheDir = requireContext().getCacheDir();
        if (cacheDir.exists()) {
            deleteDir(cacheDir);
            adapter.updateCacheSize(0);
            // Optionally, show a toast or notification
        }
    }

    private boolean deleteDir(File dir) {
        if (dir != null && dir.isDirectory()) {
            String[] children = dir.list();
            if (children != null) {
                for (String child : children) {
                    boolean success = deleteDir(new File(dir, child));
                    if (!success) {
                        return false;
                    }
                }
            }
        }
        return dir != null && dir.delete();
    }
}