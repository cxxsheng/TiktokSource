package com.ss.android.ugc.aweme.hotspot.lynx.horizontallist;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class ScaleCenterItemLayoutManager extends LinearLayoutManager {
    public final Float a;

    public final void LJIILLIIL() {
        float fFloatValue;
        float width = getWidth() / 2.0f;
        int childCount = getChildCount();
        if (childCount >= 0) {
            int i = 0;
            while (true) {
                View childAt = getChildAt(i);
                if (childAt != null) {
                    float f = 0.5f * width;
                    float fMin = 1.0f - ((Math.min(f, Math.abs(width - ((childAt.getLeft() + childAt.getRight()) / 2.0f))) * 0.15f) / f);
                    Float f2 = this.a;
                    if (f2 != null) {
                        fFloatValue = f2.floatValue();
                    } else {
                        fFloatValue = 0.85f;
                    }
                    float fMax = Math.max(fMin, fFloatValue);
                    float width2 = childAt.getWidth() / 2.0f;
                    if (childAt.getLeft() >= 0 && childAt.getRight() <= getWidth()) {
                        childAt.setPivotX(width2);
                    } else if (childAt.getLeft() >= 0) {
                        childAt.setPivotX(width2 - Math.min(((childAt.getRight() - getWidth()) * 1.0f) % childAt.getWidth(), width2));
                    } else {
                        childAt.setPivotX(width2 + Math.min(((0.0f - childAt.getLeft()) * 1.0f) % childAt.getWidth(), width2));
                    }
                    childAt.setPivotY(childAt.getHeight());
                    childAt.setScaleX(fMax);
                    childAt.setScaleY(fMax);
                }
                if (i != childCount) {
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onLayoutCompleted(RecyclerView.State state) {
        super.onLayoutCompleted(state);
        LJIILLIIL();
    }

    public ScaleCenterItemLayoutManager(Context context, Float f) {
        super(context, 0, false);
        this.a = Float.valueOf(0.85f);
        this.a = f;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int scrollHorizontallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            int iScrollHorizontallyBy = super.scrollHorizontallyBy(i, recycler, state);
            if (getOrientation() != 0) {
                return 0;
            }
            LJIILLIIL();
            return iScrollHorizontallyBy;
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hot.ly.horizontallist.ScaleCenterItemLayoutManager", "com_ss_android_ugc_aweme_hotspot_lynx_horizontallist_ScaleCenterItemLayoutManager_com_ss_android_ugc_aweme_lancet_RecyclerViewLancet_scrollHorizontallyBy", "java/lang/NullPointerException", ProfileManager.VERSION);
            return 0;
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(state, "state");
        final Context context = recyclerView.getContext();
        LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(context) { // from class: X.0BQo
            @Override // androidx.recyclerview.widget.LinearSmoothScroller
            public final float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
                Intrinsics.checkNotNullParameter(displayMetrics, "displayMetrics");
                return 100.0f / displayMetrics.densityDpi;
            }

            @Override // androidx.recyclerview.widget.LinearSmoothScroller
            public final int calculateDtToFit(int i2, int i3, int i4, int i5, int i6) {
                return (i4 + ((i5 - i4) / 2)) - (i2 + ((i3 - i2) / 2));
            }
        };
        linearSmoothScroller.setTargetPosition(i);
        startSmoothScroll(linearSmoothScroller);
    }
}
