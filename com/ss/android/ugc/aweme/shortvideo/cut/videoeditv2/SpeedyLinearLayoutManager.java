package com.ss.android.ugc.aweme.shortvideo.cut.videoeditv2;

import X.C0OHX;
import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class SpeedyLinearLayoutManager extends LinearLayoutManager {
    public C0OHX a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SpeedyLinearLayoutManager(FragmentActivity context) {
        super(context, 0, false);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0OHX] */
    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (this.a == null) {
            final Context context = recyclerView.getContext();
            this.a = new LinearSmoothScroller(context) { // from class: X.0OHX
                @Override // androidx.recyclerview.widget.LinearSmoothScroller
                public final int getHorizontalSnapPreference() {
                    return -1;
                }

                @Override // androidx.recyclerview.widget.LinearSmoothScroller
                public final float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
                    Intrinsics.checkNotNullParameter(displayMetrics, "displayMetrics");
                    return 440.0f / displayMetrics.densityDpi;
                }

                @Override // androidx.recyclerview.widget.LinearSmoothScroller, androidx.recyclerview.widget.RecyclerView.SmoothScroller
                public final void onTargetFound(View targetView, RecyclerView.State state2, RecyclerView.SmoothScroller.Action action) {
                    Intrinsics.checkNotNullParameter(targetView, "targetView");
                    Intrinsics.checkNotNullParameter(state2, "state");
                    Intrinsics.checkNotNullParameter(action, "action");
                    int iCalculateDxToMakeVisible = calculateDxToMakeVisible(targetView, -1);
                    int iCalculateTimeForScrolling = calculateTimeForScrolling(iCalculateDxToMakeVisible);
                    if (iCalculateTimeForScrolling > 0) {
                        action.update(-iCalculateDxToMakeVisible, 0, iCalculateTimeForScrolling, this.mLinearInterpolator);
                    }
                }
            };
        }
        C0OHX c0ohx = this.a;
        Intrinsics.checkNotNull(c0ohx);
        c0ohx.setTargetPosition(i);
        startSmoothScroll(this.a);
    }
}
