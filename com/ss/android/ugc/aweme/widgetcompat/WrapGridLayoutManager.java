package com.ss.android.ugc.aweme.widgetcompat;

import X.C1G59;
import X.C530450KkS;
import Y.AObjectS508S0100000_29;
import android.content.Context;
import android.graphics.PointF;
import android.util.AttributeSet;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes24.dex */
public class WrapGridLayoutManager extends GridLayoutManager {
    public RecyclerView.Adapter a;

    public WrapGridLayoutManager(FragmentActivity fragmentActivity, int i) {
        super(fragmentActivity, i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onAdapterChanged(RecyclerView.Adapter adapter, RecyclerView.Adapter adapter2) {
        super.onAdapterChanged(adapter, adapter2);
        this.a = adapter2;
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            super.onLayoutChildren(recycler, state);
        } catch (IndexOutOfBoundsException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.wid2.wra2", "olaychi", "java/lang/IndexOutOfBoundsException", ProfileManager.VERSION);
        } catch (NullPointerException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.wid2.wra2", "olaychi", "java/lang/NullPointerException", ProfileManager.VERSION);
            if (this.a != null) {
                C1G59.LJIIIIZZ(C530450KkS.LIZIZ, this.a.getClass().getName(), e2);
                WrapLinearLayoutManager.LJIIZILJ(this.a);
            }
            new AObjectS508S0100000_29(e2, 13);
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i) {
        final Context context = recyclerView.getContext();
        LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(context) { // from class: X.0m5r
            @Override // androidx.recyclerview.widget.LinearSmoothScroller
            public final int calculateTimeForScrolling(int i2) {
                return super.calculateTimeForScrolling(i2) * 3;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller
            public final PointF computeScrollVectorForPosition(int i2) {
                return this.LIZ.computeScrollVectorForPosition(i2);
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.wid2.wra2", "com_ss_android_ugc_aweme_widgetcompat_WrapGridLayoutManager_com_ss_android_ugc_aweme_lancet_RecyclerViewLancet_scrollVerticallyBy", "java/lang/NullPointerException", ProfileManager.VERSION);
            return 0;
        }
    }

    public final int LJIILLIIL(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            return super.scrollVerticallyBy(i, recycler, state);
        } catch (IndexOutOfBoundsException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.wid2.wra2", "com_ss_android_ugc_aweme_widgetcompat_WrapGridLayoutManager__scrollVerticallyBy$___twin___", "java/lang/IndexOutOfBoundsException", ProfileManager.VERSION);
            return 0;
        } catch (NullPointerException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.wid2.wra2", "com_ss_android_ugc_aweme_widgetcompat_WrapGridLayoutManager__scrollVerticallyBy$___twin___", "java/lang/NullPointerException", ProfileManager.VERSION);
            if (this.a != null) {
                C1G59.LJIIIIZZ(C530450KkS.LIZIZ, this.a.getClass().getName(), e2);
                WrapLinearLayoutManager.LJIIZILJ(this.a);
            }
            new AObjectS508S0100000_29(e2, 14);
            return 0;
        }
    }

    public WrapGridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }
}
