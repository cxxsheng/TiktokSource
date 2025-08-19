package com.ss.android.ugc.aweme.bizmodule.ugcfeed.widget.numindicator;

import X.AbstractC934800aKB;
import X.C934710aK2;
import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewParent;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class NearbyUgcDetailNumIndicatorLayoutManager extends LinearLayoutManager {
    public final AbstractC934800aKB a;

    public final void LJIILLIIL() {
        if (this.a == null) {
            return;
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            AbstractC934800aKB abstractC934800aKB = this.a;
            Intrinsics.checkNotNull(childAt);
            ViewParent parent = childAt.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type com.ss.android.ugc.aweme.bizmodule.ugcfeed.widget.numindicator.NearbyUgcDetailNumIndicatorRecyclerView");
            abstractC934800aKB.LIZ(childAt, (NearbyUgcDetailNumIndicatorRecyclerView) parent);
        }
    }

    public NearbyUgcDetailNumIndicatorLayoutManager(Context context, C934710aK2 c934710aK2) {
        super(context, 1, false);
        this.a = c934710aK2;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(recycler, "recycler");
        Intrinsics.checkNotNullParameter(state, "state");
        super.onLayoutChildren(recycler, state);
        if (getChildCount() == 0) {
            return;
        }
        LJIILLIIL();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int scrollVerticallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            Intrinsics.checkNotNullParameter(recycler, "recycler");
            Intrinsics.checkNotNullParameter(state, "state");
            int iScrollVerticallyBy = super.scrollVerticallyBy(i, recycler, state);
            LJIILLIIL();
            return iScrollVerticallyBy;
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.ugcfeed.w.numindicator.NearbyUgcDetailNumIndicatorLayoutManager", "com_ss_android_ugc_aweme_bizmodule_ugcfeed_widget_numindicator_NearbyUgcDetailNumIndicatorLayoutManager_com_ss_android_ugc_aweme_lancet_RecyclerViewLancet_scrollVerticallyBy", "java/lang/NullPointerException", ProfileManager.VERSION);
            return 0;
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(state, "state");
        final Context context = recyclerView.getContext();
        LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(context) { // from class: X.0aKA
            @Override // androidx.recyclerview.widget.LinearSmoothScroller
            public final float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
                Intrinsics.checkNotNullParameter(displayMetrics, "displayMetrics");
                return 3.0f;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller
            public final PointF computeScrollVectorForPosition(int i2) {
                return this.LIZ.computeScrollVectorForPosition(i2);
            }
        };
        linearSmoothScroller.setTargetPosition(i);
        startSmoothScroll(linearSmoothScroller);
    }
}
