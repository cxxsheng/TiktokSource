package com.ss.android.ugc.aweme.teen.search.general.ui.widget.snappager;

import X.C0OKJ;
import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.ALambdaS29S0001000_14;
import kotlin.jvm.internal.ALambdaS487S0200000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes7.dex */
public final class PagerSnapAlignHelper extends PagerSnapHelper {
    public int LIZ;
    public RecyclerView LIZIZ;
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(615));

    public final void LIZIZ(int i) {
        LIZ(new ALambdaS29S0001000_14(8, 23));
    }

    @Override // androidx.recyclerview.widget.SnapHelper
    public final void attachToRecyclerView(RecyclerView recyclerView) {
        super.attachToRecyclerView(recyclerView);
        this.LIZIZ = recyclerView;
        LIZ(new ALambdaS898S0100000_14(recyclerView, 581));
    }

    public final <T> T LIZ(Function1<? super C0OKJ, ? extends T> function1) {
        if (this.LIZ == 0) {
            return function1.invoke(this.LIZJ.getValue());
        }
        return null;
    }

    public final void LIZJ(int i) {
        if (this.LIZ == 3) {
            attachToRecyclerView(this.LIZIZ);
        }
        this.LIZ = 0;
        LIZ(new ALambdaS898S0100000_14(this, 580));
    }

    @Override // androidx.recyclerview.widget.PagerSnapHelper, androidx.recyclerview.widget.SnapHelper
    public final LinearSmoothScroller createSnapScroller(final RecyclerView.LayoutManager layoutManager) {
        RecyclerView recyclerView;
        final Context context = null;
        if (!(layoutManager instanceof RecyclerView.SmoothScroller.ScrollVectorProvider) || (recyclerView = this.LIZIZ) == null || recyclerView.getContext() == null) {
            return null;
        }
        RecyclerView recyclerView2 = this.LIZIZ;
        if (recyclerView2 != null) {
            context = recyclerView2.getContext();
        }
        return new LinearSmoothScroller(context) { // from class: X.0O0n
            @Override // androidx.recyclerview.widget.LinearSmoothScroller
            public final float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
                Intrinsics.checkNotNullParameter(displayMetrics, "displayMetrics");
                return 100.0f / displayMetrics.densityDpi;
            }

            @Override // androidx.recyclerview.widget.LinearSmoothScroller
            public final int calculateTimeForScrolling(int i) {
                return RangesKt___RangesKt.coerceAtMost(100, super.calculateTimeForScrolling(i));
            }

            @Override // androidx.recyclerview.widget.LinearSmoothScroller, androidx.recyclerview.widget.RecyclerView.SmoothScroller
            public final void onTargetFound(View targetView, RecyclerView.State state, RecyclerView.SmoothScroller.Action action) {
                Intrinsics.checkNotNullParameter(targetView, "targetView");
                Intrinsics.checkNotNullParameter(state, "state");
                Intrinsics.checkNotNullParameter(action, "action");
                int[] iArrCalculateDistanceToFinalSnap = this.LIZ.calculateDistanceToFinalSnap(layoutManager, targetView);
                if (iArrCalculateDistanceToFinalSnap == null) {
                    return;
                }
                int i = iArrCalculateDistanceToFinalSnap[0];
                int i2 = iArrCalculateDistanceToFinalSnap[1];
                action.update(i, i2, RangesKt___RangesKt.coerceAtLeast(calculateTimeForDeceleration(RangesKt___RangesKt.coerceAtLeast(Math.abs(i), Math.abs(i2))), 1), this.mDecelerateInterpolator);
            }
        };
    }

    @Override // androidx.recyclerview.widget.PagerSnapHelper, androidx.recyclerview.widget.SnapHelper
    public final View findSnapView(RecyclerView.LayoutManager layoutManager) {
        Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
        return (View) LIZ(new ALambdaS898S0100000_14(layoutManager, 582));
    }

    @Override // androidx.recyclerview.widget.PagerSnapHelper, androidx.recyclerview.widget.SnapHelper
    public final int[] calculateDistanceToFinalSnap(RecyclerView.LayoutManager layoutManager, View targetView) {
        Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        return (int[]) LIZ(new ALambdaS487S0200000_14(layoutManager, targetView, 98));
    }
}
