package com.ss.android.ugc.aweme.widget.span.pager;

import X.InterfaceC2290511EeM;
import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.AFLambdaS347S0000000_49;
import kotlin.jvm.internal.ALambdaS51S0010000_49;
import kotlin.jvm.internal.ALambdaS521S0200000_49;
import kotlin.jvm.internal.ALambdaS59S0001000_49;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes46.dex */
public final class PagerSnapAlignHelper extends PagerSnapHelper {
    public int LIZ;
    public int LIZIZ;
    public RecyclerView LIZJ;
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(184));
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(185));
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(758));

    public final void LIZIZ(boolean z) {
        LIZ(new ALambdaS51S0010000_49(z, 3));
    }

    public final void LIZJ(int i) {
        this.LIZIZ = i;
        LIZ(new ALambdaS59S0001000_49(i, 1));
    }

    @Override // androidx.recyclerview.widget.SnapHelper
    public final void attachToRecyclerView(RecyclerView recyclerView) {
        super.attachToRecyclerView(recyclerView);
        this.LIZJ = recyclerView;
        LIZ(new ALambdaS933S0100000_49(recyclerView, 284));
    }

    @Override // androidx.recyclerview.widget.PagerSnapHelper, androidx.recyclerview.widget.SnapHelper
    public final LinearSmoothScroller createSnapScroller(final RecyclerView.LayoutManager layoutManager) {
        RecyclerView recyclerView;
        final Context context = null;
        if (!(layoutManager instanceof RecyclerView.SmoothScroller.ScrollVectorProvider) || (recyclerView = this.LIZJ) == null || recyclerView.getContext() == null) {
            return null;
        }
        RecyclerView recyclerView2 = this.LIZJ;
        if (recyclerView2 != null) {
            context = recyclerView2.getContext();
        }
        return new LinearSmoothScroller(context) { // from class: X.0O0o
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
        return (View) LIZ(new ALambdaS933S0100000_49(layoutManager, 285));
    }

    public final <T> T LIZ(Function1<? super InterfaceC2290511EeM, ? extends T> function1) {
        int i = this.LIZ;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return null;
                }
                return function1.invoke(this.LJ.getValue());
            }
            return function1.invoke(this.LJFF.getValue());
        }
        return function1.invoke(this.LIZLLL.getValue());
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(int r3) {
        /*
            r2 = this;
            int r1 = r2.LIZ
            r0 = 3
            if (r1 == r0) goto L1a
            if (r3 != r0) goto L18
            r0 = 0
            r2.attachToRecyclerView(r0)
        Lb:
            r2.LIZ = r3
            kotlin.jvm.internal.ALambdaS933S0100000_49 r1 = new kotlin.jvm.internal.ALambdaS933S0100000_49
            r0 = 283(0x11b, float:3.97E-43)
            r1.<init>(r2, r0)
            r2.LIZ(r1)
            return
        L18:
            if (r1 != r0) goto Lb
        L1a:
            if (r3 == r0) goto Lb
            androidx.recyclerview.widget.RecyclerView r0 = r2.LIZJ
            r2.attachToRecyclerView(r0)
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.widget.span.pager.PagerSnapAlignHelper.LIZLLL(int):void");
    }

    @Override // androidx.recyclerview.widget.PagerSnapHelper, androidx.recyclerview.widget.SnapHelper
    public final int[] calculateDistanceToFinalSnap(RecyclerView.LayoutManager layoutManager, View targetView) {
        Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        return (int[]) LIZ(new ALambdaS521S0200000_49(layoutManager, targetView, 50));
    }
}
