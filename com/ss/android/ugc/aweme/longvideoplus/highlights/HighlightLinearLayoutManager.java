package com.ss.android.ugc.aweme.longvideoplus.highlights;

import X.C0N4Y;
import android.content.Context;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class HighlightLinearLayoutManager extends LinearLayoutManager {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HighlightLinearLayoutManager(Context context) {
        super(context, 0, false);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i) {
        if (recyclerView != null) {
            C0N4Y c0n4y = new C0N4Y(recyclerView.getContext());
            c0n4y.LIZIZ = recyclerView.getWidth() / 2;
            c0n4y.setTargetPosition(i);
            startSmoothScroll(c0n4y);
        }
    }
}
