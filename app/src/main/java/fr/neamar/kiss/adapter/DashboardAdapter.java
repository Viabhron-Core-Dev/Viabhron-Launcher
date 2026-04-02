package fr.neamar.kiss.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import fr.neamar.kiss.R;

/**
 * Adapter for displaying RAM usage and cache stats in the Dashboards view.
 */
public class DashboardAdapter extends RecyclerView.Adapter<DashboardAdapter.DashboardViewHolder> {

    private final Context context;
    private long ramUsage; // in bytes
    private long cacheSize; // in bytes

    public DashboardAdapter(Context context) {
        this.context = context;
    }

    public void updateRAMUsage(long ramUsage) {
        this.ramUsage = ramUsage;
        notifyDataSetChanged();
    }

    public void updateCacheSize(long cacheSize) {
        this.cacheSize = cacheSize;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public DashboardViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_dashboard, parent, false);
        return new DashboardViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull DashboardViewHolder holder, int position) {
        if (position == 0) {
            holder.title.setText("RAM Usage");
            holder.value.setText(formatBytes(ramUsage));
        } else if (position == 1) {
            holder.title.setText("Cache Size");
            holder.value.setText(formatBytes(cacheSize));
        }
    }

    @Override
    public int getItemCount() {
        return 2; // RAM and Cache
    }

    private String formatBytes(long bytes) {
        if (bytes < 1024) return bytes + " B";
        if (bytes < 1024 * 1024) return String.format("%.2f KB", bytes / 1024.0);
        return String.format("%.2f MB", bytes / (1024.0 * 1024.0));
    }

    /**
     * ViewHolder for DashboardAdapter.
     */
    public static class DashboardViewHolder extends RecyclerView.ViewHolder {
        TextView title;
        TextView value;

        public DashboardViewHolder(@NonNull View itemView) {
            super(itemView);
            title = itemView.findViewById(R.id.dashboard_title);
            value = itemView.findViewById(R.id.dashboard_value);
        }
    }
}