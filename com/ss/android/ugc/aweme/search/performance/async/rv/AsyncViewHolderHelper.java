package com.ss.android.ugc.aweme.search.performance.async.rv;

import androidx.recyclerview.widget.RecyclerView;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class AsyncViewHolderHelper {
    public static final AsyncViewHolderHelper INSTANCE = new AsyncViewHolderHelper();
    public static final Set<Integer> viewIdSet = new LinkedHashSet();
    public static final Set<Integer> markViewIdSet = new LinkedHashSet();

    public final void bindAsync(int i) {
        viewIdSet.add(Integer.valueOf(i));
    }

    @JvmStatic
    public static final boolean isAsync(RecyclerView.ViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        return markViewIdSet.contains(Integer.valueOf(viewHolder.itemView.hashCode()));
    }

    @JvmStatic
    public static final boolean useAsync(int i) {
        Set<Integer> set = viewIdSet;
        if (set.contains(Integer.valueOf(i))) {
            set.remove(Integer.valueOf(i));
            return true;
        }
        return false;
    }

    public final void markAsync(RecyclerView.ViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        markViewIdSet.add(Integer.valueOf(viewHolder.itemView.hashCode()));
    }

    public final void unmarkAsync(RecyclerView.ViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        markViewIdSet.remove(Integer.valueOf(viewHolder.itemView.hashCode()));
    }
}
