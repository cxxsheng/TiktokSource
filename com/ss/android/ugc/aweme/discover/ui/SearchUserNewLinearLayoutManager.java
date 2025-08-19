package com.ss.android.ugc.aweme.discover.ui;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes16.dex */
public final class SearchUserNewLinearLayoutManager extends LinearLayoutManager {
    public static long a = -1;

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(recycler, "recycler");
        Intrinsics.checkNotNullParameter(state, "state");
        long jCurrentTimeMillis = System.currentTimeMillis();
        super.onLayoutChildren(recycler, state);
        a = RangesKt___RangesKt.coerceAtLeast(System.currentTimeMillis() - jCurrentTimeMillis, a);
    }
}
