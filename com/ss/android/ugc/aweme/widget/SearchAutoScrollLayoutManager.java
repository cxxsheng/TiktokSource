package com.ss.android.ugc.aweme.widget;

import X.C621030OHi;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public class SearchAutoScrollLayoutManager extends LinearLayoutManager {
    public C621030OHi a;

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0OHi] */
    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (this.a == null) {
            this.a = new LinearSmoothScroller() { // from class: X.0OHi
                {
                    super(null);
                }

                @Override // androidx.recyclerview.widget.LinearSmoothScroller
                public final float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
                    Intrinsics.checkNotNullParameter(displayMetrics, "displayMetrics");
                    this.LIZ.getClass();
                    throw null;
                }

                @Override // androidx.recyclerview.widget.LinearSmoothScroller, androidx.recyclerview.widget.RecyclerView.SmoothScroller
                public final void onTargetFound(View targetView, RecyclerView.State state2, RecyclerView.SmoothScroller.Action action) {
                    Intrinsics.checkNotNullParameter(targetView, "targetView");
                    Intrinsics.checkNotNullParameter(state2, "state");
                    Intrinsics.checkNotNullParameter(action, "action");
                    int iCalculateDxToMakeVisible = calculateDxToMakeVisible(targetView, getHorizontalSnapPreference());
                    int iCalculateDyToMakeVisible = calculateDyToMakeVisible(targetView, getVerticalSnapPreference());
                    int iCalculateTimeForDeceleration = calculateTimeForDeceleration((int) Math.sqrt((iCalculateDxToMakeVisible * iCalculateDxToMakeVisible) + (iCalculateDyToMakeVisible * iCalculateDyToMakeVisible)));
                    if (iCalculateTimeForDeceleration > 0) {
                        action.update(-iCalculateDxToMakeVisible, -iCalculateDyToMakeVisible, iCalculateTimeForDeceleration, this.mLinearInterpolator);
                    }
                }
            };
        }
        C621030OHi c621030OHi = this.a;
        if (c621030OHi != null) {
            c621030OHi.setTargetPosition(i);
        }
        startSmoothScroll(this.a);
    }
}
