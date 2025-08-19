package com.ss.android.ugc.aweme.modules.videoInfo.meta.vh;

import X.C2316508vg;
import android.content.Context;
import android.util.DisplayMetrics;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class SmoothScrollToCenterLayoutManager extends LinearLayoutManager {
    public C2316508vg a;

    public SmoothScrollToCenterLayoutManager() {
        throw null;
    }

    public SmoothScrollToCenterLayoutManager(Context context) {
        super(context, 1, false);
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.08vg] */
    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        final Context context = recyclerView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        if (this.a == null) {
            this.a = new LinearSmoothScroller(context) { // from class: X.08vg
                @Override // androidx.recyclerview.widget.LinearSmoothScroller
                public final float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
                    Intrinsics.checkNotNullParameter(displayMetrics, "displayMetrics");
                    return 30.0f / displayMetrics.densityDpi;
                }

                @Override // androidx.recyclerview.widget.LinearSmoothScroller
                public final int calculateDtToFit(int i2, int i3, int i4, int i5, int i6) {
                    return (i4 + ((i5 - i4) / 2)) - (i2 + ((i3 - i2) / 2));
                }
            };
        }
        C2316508vg c2316508vg = this.a;
        if (c2316508vg != null) {
            c2316508vg.setTargetPosition(i);
            startSmoothScroll(c2316508vg);
        }
    }
}
