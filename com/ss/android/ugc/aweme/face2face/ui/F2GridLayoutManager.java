package com.ss.android.ugc.aweme.face2face.ui;

import android.content.Context;
import android.util.DisplayMetrics;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public class F2GridLayoutManager extends GridLayoutManager {
    public F2GridLayoutManager(Context context) {
        super(context, 6);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void smoothScrollToPosition(RecyclerView recyclerView, final RecyclerView.State state, int i) {
        if (recyclerView == null) {
            return;
        }
        final Context context = recyclerView.getContext();
        LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(context) { // from class: X.0lQW
            @Override // androidx.recyclerview.widget.LinearSmoothScroller
            public final float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
                float fCalculateSpeedPerPixel;
                Intrinsics.checkNotNullParameter(displayMetrics, "displayMetrics");
                this.LIZ.setUsingSpansToEstimateScrollbarDimensions(true);
                if (state != null) {
                    fCalculateSpeedPerPixel = 200.0f / this.LIZ.computeVerticalScrollOffset(r1);
                } else {
                    fCalculateSpeedPerPixel = super.calculateSpeedPerPixel(displayMetrics);
                }
                this.LIZ.setUsingSpansToEstimateScrollbarDimensions(false);
                return fCalculateSpeedPerPixel;
            }
        };
        linearSmoothScroller.setTargetPosition(i);
        startSmoothScroll(linearSmoothScroller);
    }
}
