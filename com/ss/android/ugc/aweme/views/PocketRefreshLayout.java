package com.ss.android.ugc.aweme.views;

import X.AbstractC2139608Jr;
import X.C0XNL;
import X.InterfaceC564930Lyy;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class PocketRefreshLayout extends SmartRefreshLayout {
    public AbstractC2139608Jr b4;
    public boolean k4;
    public RecyclerView l4;
    public final int[] m4;

    public final int[] getPos() {
        return this.m4;
    }

    public final void setCanTouch(boolean z) {
        this.k4 = z;
    }

    public final void setRecyclerView(RecyclerView recyclerView) {
        this.l4 = recyclerView;
    }

    public final void setViewPager(AbstractC2139608Jr viewPager) {
        Intrinsics.checkNotNullParameter(viewPager, "viewPager");
        this.b4 = viewPager;
    }

    @Override // com.scwang.smartrefresh.layout.SmartRefreshLayout, com.scwang.smartrefresh.layout.api.RefreshLayout
    public final RefreshLayout LIZ(InterfaceC564930Lyy header) {
        Intrinsics.checkNotNullParameter(header, "header");
        setEnableRefresh(true);
        super.LIZ(header);
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.SmartRefreshLayout, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        return super.dispatchTouchEvent(ev);
    }

    public final void setRefreshing(boolean z) {
        if (!z) {
            finishRefresh();
        } else {
            LJIIJ();
        }
    }

    @Override // com.scwang.smartrefresh.layout.SmartRefreshLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent ev) {
        boolean z;
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (this.k4 && super.onTouchEvent(ev)) {
            z = true;
        } else {
            z = false;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, ev, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vie3.PocketRefreshLayout", "com_ss_android_ugc_aweme_views_PocketRefreshLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x004f  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            java.lang.String r0 = "ev"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            boolean r0 = r6.k4
            r2 = 0
            if (r0 == 0) goto L56
            X.08Jr r0 = r6.b4
            if (r0 == 0) goto L31
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            androidx.viewpager.widget.PagerAdapter r0 = r0.getAdapter()
            if (r0 == 0) goto L31
            X.08Jr r0 = r6.b4
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            androidx.viewpager.widget.PagerAdapter r0 = r0.getAdapter()
            int r0 = r0.getCount()
            if (r0 == 0) goto L31
            X.08Jr r0 = r6.b4
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r0 = r0.getCurrentItem()
            if (r0 != 0) goto L56
        L31:
            androidx.recyclerview.widget.RecyclerView r0 = r6.l4
            if (r0 == 0) goto L4f
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            androidx.recyclerview.widget.RecyclerView$LayoutManager r1 = r0.getLayoutManager()
            boolean r0 = r1 instanceof androidx.recyclerview.widget.StaggeredGridLayoutManager
            if (r0 == 0) goto L49
            androidx.recyclerview.widget.StaggeredGridLayoutManager r1 = (androidx.recyclerview.widget.StaggeredGridLayoutManager) r1
            if (r1 == 0) goto L49
            int[] r0 = r6.m4
            r1.findFirstVisibleItemPositions(r0)
        L49:
            int[] r0 = r6.m4
            r0 = r0[r2]
            if (r0 != 0) goto L56
        L4f:
            boolean r0 = super.onInterceptTouchEvent(r7)
            if (r0 == 0) goto L56
            r2 = 1
        L56:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            if (r0 == 0) goto L7f
            boolean r5 = r0.booleanValue()
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L72
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L72
            if (r0 == 0) goto L7e
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L72
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L72
            if (r0 == 0) goto L7e
            defpackage.v2.LIZIZ(r5, r7, r6)     // Catch: java.lang.Exception -> L72
            return r5
        L72:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.vie3.PocketRefreshLayout"
            java.lang.String r0 = "com_ss_android_ugc_aweme_views_PocketRefreshLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L7e:
            return r5
        L7f:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.views.PocketRefreshLayout.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PocketRefreshLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        setEnableRefresh(false);
        this.k4 = true;
        this.m4 = new int[2];
    }
}
