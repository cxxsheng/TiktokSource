package com.bytedance.ies.ugc.aha.util.recyclerview;

import android.view.ViewGroup;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public abstract class SimpleItemViewBinder<M, VH extends RecyclerView.ViewHolder> extends DiffUtil.ItemCallback<M> {
    public final Class<? extends M> LIZ;

    public abstract void bindViewHolder(M m2, VH vh);

    public void bindViewHolder(M m2, VH viewHolder, List<Object> payloads) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
    }

    public abstract RecyclerView.ViewHolder createViewHolder(ViewGroup viewGroup);

    public void onViewAttachedToWindow(VH viewHolder) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
    }

    public void onViewDetachedFromWindow(VH viewHolder) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
    }

    public void onViewRecycled(VH viewHolder) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
    }

    public final Class<? extends M> getModelClass() {
        return this.LIZ;
    }

    public SimpleItemViewBinder(Class<? extends M> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        this.LIZ = modelClass;
    }
}
