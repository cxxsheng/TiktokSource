package com.ss.android.ugc.aweme.views;

import X.C0M4D;
import android.content.Context;
import android.graphics.PointF;
import android.util.AttributeSet;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;

/* loaded from: classes24.dex */
public class WrapGridLayoutManager extends GridLayoutManager implements C0M4D {
    public RecyclerView.Adapter a;
    public float b;

    public WrapGridLayoutManager(Context context, int i) {
        super(context, i);
        this.b = 3.0f;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onAdapterChanged(RecyclerView.Adapter adapter, RecyclerView.Adapter adapter2) {
        super.onAdapterChanged(adapter, adapter2);
        this.a = adapter2;
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            super.onLayoutChildren(recycler, state);
        } catch (IndexOutOfBoundsException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vie3.wra2", "olaychi", "java/lang/IndexOutOfBoundsException", ProfileManager.VERSION);
        } catch (NullPointerException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.vie3.wra2", "olaychi", "java/lang/NullPointerException", ProfileManager.VERSION);
            if (this.a != null) {
                CrashlyticsWrapper.catchException(this.a.getClass().getName(), e2);
                WrapLinearLayoutManager.LJIIZILJ(this.a);
            }
        }
    }

    public WrapGridLayoutManager(Context context, int i, int i2) {
        super(context, i, 1, false);
        this.b = 3.0f;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i) {
        final Context context = recyclerView.getContext();
        LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(context) { // from class: X.0m5z
            @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller
            public final PointF computeScrollVectorForPosition(int i2) {
                return this.LIZ.computeScrollVectorForPosition(i2);
            }

            @Override // androidx.recyclerview.widget.LinearSmoothScroller
            public final int calculateTimeForScrolling(int i2) {
                return (int) (super.calculateTimeForScrolling(i2) * this.LIZ.b);
            }
        };
        linearSmoothScroller.setTargetPosition(i);
        startSmoothScroll(linearSmoothScroller);
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int scrollVerticallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            return LJIILLIIL(i, recycler, state);
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vie3.wra2", "com_ss_android_ugc_aweme_views_WrapGridLayoutManager_com_ss_android_ugc_aweme_lancet_RecyclerViewLancet_scrollVerticallyBy", "java/lang/NullPointerException", ProfileManager.VERSION);
            return 0;
        }
    }

    public final int LJIILLIIL(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            return super.scrollVerticallyBy(i, recycler, state);
        } catch (IndexOutOfBoundsException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vie3.wra2", "com_ss_android_ugc_aweme_views_WrapGridLayoutManager__scrollVerticallyBy$___twin___", "java/lang/IndexOutOfBoundsException", ProfileManager.VERSION);
            return 0;
        } catch (NullPointerException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.vie3.wra2", "com_ss_android_ugc_aweme_views_WrapGridLayoutManager__scrollVerticallyBy$___twin___", "java/lang/NullPointerException", ProfileManager.VERSION);
            if (this.a != null) {
                CrashlyticsWrapper.catchException(this.a.getClass().getName(), e2);
                WrapLinearLayoutManager.LJIIZILJ(this.a);
            }
            return 0;
        }
    }

    public WrapGridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.b = 3.0f;
    }
}
