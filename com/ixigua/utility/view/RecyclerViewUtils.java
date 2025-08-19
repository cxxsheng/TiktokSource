package com.ixigua.utility.view;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes14.dex */
public class RecyclerViewUtils {
    public static RecyclerView.ViewHolder getChildViewHolder(RecyclerView recyclerView, View view) {
        RecyclerView.ViewHolder childViewHolder = null;
        if (recyclerView != null && view != null) {
            try {
                childViewHolder = recyclerView.getChildViewHolder(view);
                return childViewHolder;
            } catch (Throwable unused) {
            }
        }
        return childViewHolder;
    }
}
