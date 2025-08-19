package com.ss.android.ugc.aweme.utils.viewpager;

import X.C0WUX;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.ss.android.ugc.aweme.base.ui.ScrollableViewPager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class SearchFragmentViewPager extends ScrollableViewPager {
    public C0WUX F4;

    public final void setPagingEnableProvider(C0WUX provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.F4 = provider;
    }

    @Override // com.ss.android.ugc.aweme.base.ui.ScrollableViewPager, dmt.viewpager.DmtViewPager, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (ev.getAction() == 0) {
            ev.getRawX();
            ev.getRawY();
        }
        return super.dispatchTouchEvent(ev);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    @Override // com.ss.android.ugc.aweme.base.ui.ScrollableViewPager, dmt.viewpager.DmtRtlViewPager, dmt.viewpager.DmtViewPager, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r8) {
        /*
            r7 = this;
            java.lang.String r1 = "onInterceptTouchEvent"
            java.lang.String r0 = "view"
            boolean r6 = com.bytedance.timon.scenecontext.SceneContextTracker.push(r7, r1, r0)
            if (r8 == 0) goto L38
            X.0WUX r3 = r7.F4
            r4 = 1
            if (r3 == 0) goto L27
            int r2 = r7.getCurrentItem()
            float r1 = r8.getRawX()
            float r0 = r8.getRawY()
            r8.getX()
            r8.getY()
            boolean r0 = r3.LIZ(r1, r0, r2)
            if (r0 == 0) goto L38
        L27:
            boolean r0 = super.onInterceptTouchEvent(r8)
            if (r0 == 0) goto L38
        L2d:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r4)
            if (r0 == 0) goto L61
            boolean r5 = r0.booleanValue()
            goto L3a
        L38:
            r4 = 0
            goto L2d
        L3a:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L51
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L51
            if (r0 == 0) goto L5d
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L51
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L51
            if (r0 == 0) goto L5d
            java.lang.String r0 = "This.get()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r0)     // Catch: java.lang.Exception -> L51
            defpackage.v2.LIZIZ(r5, r8, r7)     // Catch: java.lang.Exception -> L51
            goto L5d
        L51:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.ut.vie4.SearchFragmentViewPager"
            java.lang.String r2 = "com_ss_android_ugc_aweme_utils_viewpager_SearchFragmentViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L5d:
            com.bytedance.timon.scenecontext.SceneContextTracker.pop(r6)
            return r5
        L61:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.utils.viewpager.SearchFragmentViewPager.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001f  */
    @Override // com.ss.android.ugc.aweme.base.ui.ScrollableViewPager, dmt.viewpager.DmtRtlViewPager, dmt.viewpager.DmtViewPager, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            if (r7 == 0) goto L30
            X.0WUX r3 = r6.F4
            r4 = 1
            if (r3 == 0) goto L1f
            int r2 = r6.getCurrentItem()
            float r1 = r7.getRawX()
            float r0 = r7.getRawY()
            r7.getX()
            r7.getY()
            boolean r0 = r3.LIZ(r1, r0, r2)
            if (r0 == 0) goto L30
        L1f:
            boolean r0 = super.onTouchEvent(r7)
            if (r0 == 0) goto L30
        L25:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r4)
            if (r0 == 0) goto L56
            boolean r5 = r0.booleanValue()
            goto L32
        L30:
            r4 = 0
            goto L25
        L32:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L49
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L49
            if (r0 == 0) goto L55
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L49
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L49
            if (r0 == 0) goto L55
            java.lang.String r0 = "This.get()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r0)     // Catch: java.lang.Exception -> L49
            defpackage.v2.LIZJ(r5, r7, r6)     // Catch: java.lang.Exception -> L49
            return r5
        L49:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.ut.vie4.SearchFragmentViewPager"
            java.lang.String r0 = "com_ss_android_ugc_aweme_utils_viewpager_SearchFragmentViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L55:
            return r5
        L56:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.utils.viewpager.SearchFragmentViewPager.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchFragmentViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
