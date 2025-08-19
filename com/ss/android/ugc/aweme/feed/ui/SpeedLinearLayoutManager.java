package com.ss.android.ugc.aweme.feed.ui;

import X.C1220560hl5;
import android.content.Context;
import android.graphics.PointF;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes20.dex */
public class SpeedLinearLayoutManager extends LinearLayoutManager {
    public C1220560hl5 a;

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0hl5] */
    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i) {
        if (i < 0) {
            i = 0;
        }
        if (this.a == null) {
            final Context context = recyclerView.getContext();
            this.a = new LinearSmoothScroller(context) { // from class: X.0hl5
                @Override // androidx.recyclerview.widget.LinearSmoothScroller
                public final float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
                    return 300.0f / displayMetrics.densityDpi;
                }

                @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller
                public final PointF computeScrollVectorForPosition(int i2) {
                    return this.LIZ.computeScrollVectorForPosition(i2);
                }
            };
        }
        setTargetPosition(i);
        startSmoothScroll(this.a);
    }

    public SpeedLinearLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }
}
