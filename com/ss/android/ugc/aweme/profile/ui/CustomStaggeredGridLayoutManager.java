package com.ss.android.ugc.aweme.profile.ui;

import X.C0M4D;
import X.C10RI;
import android.content.Context;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public class CustomStaggeredGridLayoutManager extends StaggeredGridLayoutManager implements C0M4D {
    public CustomStaggeredGridLayoutManager(int i) {
        super(i, 1);
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(recycler, "recycler");
        Intrinsics.checkNotNullParameter(state, "state");
        try {
            super.onLayoutChildren(recycler, state);
        } catch (IndexOutOfBoundsException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.cus16", "olaychi", "java/lang/IndexOutOfBoundsException", ProfileManager.VERSION);
            ALog.e("CustomStaggeredGridLayoutManager", "meet a IndexOutOfBoundsException in RecyclerView");
        } catch (NullPointerException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pr.ui.cus16", "olaychi", "java/lang/NullPointerException", ProfileManager.VERSION);
            ALog.e("CustomStaggeredGridLayoutManager", "meet a NullPointerException in RecyclerView");
            C10RI.LIZIZ(e2);
        }
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void smoothScrollToPosition(final RecyclerView recyclerView, RecyclerView.State state, final int i) {
        final Context context;
        if (recyclerView != null) {
            context = recyclerView.getContext();
        } else {
            context = null;
        }
        LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(context) { // from class: X.0OHd
            @Override // androidx.recyclerview.widget.LinearSmoothScroller
            public final int getVerticalSnapPreference() {
                return 1;
            }

            @Override // androidx.recyclerview.widget.LinearSmoothScroller
            public final float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
                Intrinsics.checkNotNullParameter(displayMetrics, "displayMetrics");
                if (i > 40) {
                    return 5.0f / displayMetrics.densityDpi;
                }
                return super.calculateSpeedPerPixel(displayMetrics);
            }

            @Override // androidx.recyclerview.widget.LinearSmoothScroller, androidx.recyclerview.widget.RecyclerView.SmoothScroller
            public final void onTargetFound(View targetView, RecyclerView.State state2, RecyclerView.SmoothScroller.Action action) {
                int measuredHeight;
                int i2;
                Intrinsics.checkNotNullParameter(targetView, "targetView");
                Intrinsics.checkNotNullParameter(state2, "state");
                Intrinsics.checkNotNullParameter(action, "action");
                int iCalculateDxToMakeVisible = calculateDxToMakeVisible(targetView, getHorizontalSnapPreference());
                int iCalculateDyToMakeVisible = calculateDyToMakeVisible(targetView, 1);
                int iCalculateTimeForDeceleration = calculateTimeForDeceleration((int) Math.sqrt((iCalculateDxToMakeVisible * iCalculateDxToMakeVisible) + (iCalculateDyToMakeVisible * iCalculateDyToMakeVisible)));
                RecyclerView recyclerView2 = recyclerView;
                if (recyclerView2 != null) {
                    measuredHeight = recyclerView2.getMeasuredHeight();
                } else {
                    measuredHeight = 0;
                }
                int i3 = measuredHeight / 2;
                if (iCalculateTimeForDeceleration > 0) {
                    if (i3 > 0) {
                        i2 = (-iCalculateDyToMakeVisible) + i3;
                    } else {
                        i2 = -iCalculateDyToMakeVisible;
                    }
                    action.update(-iCalculateDxToMakeVisible, i2, iCalculateTimeForDeceleration, this.mDecelerateInterpolator);
                }
            }
        };
        linearSmoothScroller.setTargetPosition(i);
        startSmoothScroll(linearSmoothScroller);
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onItemsAdded(RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        try {
            super.onItemsAdded(recyclerView, i, i2);
        } catch (IndexOutOfBoundsException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.cus16", "oiteadd4", "java/lang/IndexOutOfBoundsException", ProfileManager.VERSION);
            ALog.e("CustomStaggeredGridLayoutManager", "onItemsAdded() error, positionStart: " + i + ", itemCount: " + i2);
        }
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int scrollVerticallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        int iScrollVerticallyBy = 0;
        try {
            Intrinsics.checkNotNullParameter(recycler, "recycler");
            Intrinsics.checkNotNullParameter(state, "state");
            try {
                iScrollVerticallyBy = super.scrollVerticallyBy(i, recycler, state);
                return iScrollVerticallyBy;
            } catch (IndexOutOfBoundsException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.cus16", "com_ss_android_ugc_aweme_profile_ui_CustomStaggeredGridLayoutManager__scrollVerticallyBy$___twin___", "java/lang/IndexOutOfBoundsException", ProfileManager.VERSION);
                return iScrollVerticallyBy;
            }
        } catch (NullPointerException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pr.ui.cus16", "com_ss_android_ugc_aweme_profile_ui_CustomStaggeredGridLayoutManager_com_ss_android_ugc_aweme_lancet_RecyclerViewLancet_scrollVerticallyBy", "java/lang/NullPointerException", ProfileManager.VERSION);
            return iScrollVerticallyBy;
        }
    }

    public CustomStaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onItemsUpdated(RecyclerView recyclerView, int i, int i2, Object obj) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i == -1) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onItemsUpdated() error, positionStart: ");
            sb.append(i);
            sb.append(", itemCount: ");
            sb.append(i2);
            ALog.e("CustomStaggeredGridLayoutManager", StringBuilderCache.release(sb));
            return;
        }
        super.onItemsUpdated(recyclerView, i, i2, obj);
    }
}
