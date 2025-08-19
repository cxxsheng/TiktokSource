package com.ss.android.ugc.aweme.sticker.slideslip.rv;

import android.content.Context;
import android.util.DisplayMetrics;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes24.dex */
public final class ScreenCenterLayoutManager extends BaseCenterLayoutManager {
    public final Context b;

    public ScreenCenterLayoutManager(Context context) {
        super(context, 0, false);
        this.b = context;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i) {
        final Context context = this.b;
        LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(context) { // from class: X.0lQp
            @Override // androidx.recyclerview.widget.LinearSmoothScroller
            public final float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
                if (displayMetrics == null) {
                    return super.calculateSpeedPerPixel(displayMetrics);
                }
                return 100.0f / displayMetrics.densityDpi;
            }

            @Override // androidx.recyclerview.widget.LinearSmoothScroller
            public final int calculateDtToFit(int i2, int i3, int i4, int i5, int i6) {
                return (C706770RhA.LJIIIZ(this.LIZ.b) / 2) - (i2 + ((i3 - i2) / 2));
            }
        };
        linearSmoothScroller.setTargetPosition(i);
        startSmoothScroll(linearSmoothScroller);
    }
}
