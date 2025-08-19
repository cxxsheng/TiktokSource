package com.ss.android.ugc.aweme.dsp.playpage.playerview.common.lyrics.widget;

import X.C19813712Xk;
import android.content.Context;
import android.util.DisplayMetrics;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes24.dex */
public class SmoothScrollLayoutManager extends LinearLayoutManager {
    public SmoothScrollLayoutManager(Context context) {
        super(context);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            super.onLayoutChildren(recycler, state);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.pla9.pla140.com.lyr1.w.SmoothScrollLayoutManager", "olaychi", "java/lang/Exception", ProfileManager.VERSION);
            C19813712Xk.LIZIZ.LIZIZ("SmoothScrollLayoutManager#onLayoutChildren", null, e);
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i) {
        final Context context;
        if (recyclerView != null) {
            context = recyclerView.getContext();
        } else {
            context = null;
        }
        LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(context) { // from class: X.0lQf
            @Override // androidx.recyclerview.widget.LinearSmoothScroller
            public final float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
                if (displayMetrics != null) {
                    return 350.0f / displayMetrics.densityDpi;
                }
                return super.calculateSpeedPerPixel(displayMetrics);
            }
        };
        linearSmoothScroller.setTargetPosition(i);
        startSmoothScroll(linearSmoothScroller);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int scrollHorizontallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            return super.scrollHorizontallyBy(i, recycler, state);
        } catch (Exception e) {
            try {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.pla9.pla140.com.lyr1.w.SmoothScrollLayoutManager", "com_ss_android_ugc_aweme_dsp_playpage_playerview_common_lyrics_widget_SmoothScrollLayoutManager__scrollHorizontallyBy$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                C19813712Xk.LIZIZ.LIZIZ("SmoothScrollLayoutManager#scrollHorizontallyBy", null, e);
                return 0;
            } catch (NullPointerException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ds.pla9.pla140.com.lyr1.w.SmoothScrollLayoutManager", "com_ss_android_ugc_aweme_dsp_playpage_playerview_common_lyrics_widget_SmoothScrollLayoutManager_com_ss_android_ugc_aweme_lancet_RecyclerViewLancet_scrollHorizontallyBy", "java/lang/NullPointerException", ProfileManager.VERSION);
                return 0;
            }
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int scrollVerticallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            return super.scrollVerticallyBy(i, recycler, state);
        } catch (Exception e) {
            try {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.pla9.pla140.com.lyr1.w.SmoothScrollLayoutManager", "com_ss_android_ugc_aweme_dsp_playpage_playerview_common_lyrics_widget_SmoothScrollLayoutManager__scrollVerticallyBy$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                C19813712Xk.LIZIZ.LIZIZ("SmoothScrollLayoutManager#scrollVerticallyBy", null, e);
                return 0;
            } catch (NullPointerException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ds.pla9.pla140.com.lyr1.w.SmoothScrollLayoutManager", "com_ss_android_ugc_aweme_dsp_playpage_playerview_common_lyrics_widget_SmoothScrollLayoutManager_com_ss_android_ugc_aweme_lancet_RecyclerViewLancet_scrollVerticallyBy", "java/lang/NullPointerException", ProfileManager.VERSION);
                return 0;
            }
        }
    }
}
