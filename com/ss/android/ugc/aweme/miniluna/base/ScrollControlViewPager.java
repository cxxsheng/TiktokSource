package com.ss.android.ugc.aweme.miniluna.base;

import android.content.Context;
import android.util.AttributeSet;
import androidx.viewpager.widget.ViewPager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ScrollControlViewPager extends ViewPager {
    public boolean a;

    public final boolean getEnableScroll() {
        return this.a;
    }

    public final void setEnableScroll(boolean z) {
        this.a = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0012  */
    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            int r0 = r6.getCurrentItem()
            java.lang.String r5 = "c.s.a.u.aw.min4.ba.ScrollControlViewPager"
            java.lang.String r4 = "1"
            java.lang.String r3 = "java/lang/Exception"
            if (r0 != 0) goto L1e
            int r0 = r6.getChildCount()
            if (r0 != 0) goto L1e
        L12:
            r0 = 0
        L13:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            if (r0 == 0) goto L4a
            boolean r2 = r0.booleanValue()
            goto L31
        L1e:
            boolean r0 = r6.a     // Catch: java.lang.Exception -> L2a
            if (r0 == 0) goto L12
            boolean r0 = super.onInterceptTouchEvent(r7)     // Catch: java.lang.Exception -> L2a
            if (r0 == 0) goto L12
            r0 = 1
            goto L13
        L2a:
            r1 = move-exception
            java.lang.String r0 = "com_ss_android_ugc_aweme_miniluna_base_ScrollControlViewPager__onInterceptTouchEvent$___twin___"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r5, r0, r3, r4)
            goto L12
        L31:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L43
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L43
            if (r0 == 0) goto L49
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L43
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L43
            if (r0 == 0) goto L49
            defpackage.v2.LIZIZ(r2, r7, r6)     // Catch: java.lang.Exception -> L43
            return r2
        L43:
            r1 = move-exception
            java.lang.String r0 = "com_ss_android_ugc_aweme_miniluna_base_ScrollControlViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r5, r0, r3, r4)
        L49:
            return r2
        L4a:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.miniluna.base.ScrollControlViewPager.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0017  */
    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            int r0 = r6.getCurrentItem()
            java.lang.String r5 = "c.s.a.u.aw.min4.ba.ScrollControlViewPager"
            java.lang.String r4 = "1"
            java.lang.String r3 = "java/lang/Exception"
            if (r0 != 0) goto L23
            int r0 = r6.getChildCount()
            if (r0 != 0) goto L23
        L17:
            r0 = 0
        L18:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            if (r0 == 0) goto L4f
            boolean r2 = r0.booleanValue()
            goto L36
        L23:
            boolean r0 = r6.a     // Catch: java.lang.Exception -> L2f
            if (r0 == 0) goto L17
            boolean r0 = super.onTouchEvent(r7)     // Catch: java.lang.Exception -> L2f
            if (r0 == 0) goto L17
            r0 = 1
            goto L18
        L2f:
            r1 = move-exception
            java.lang.String r0 = "com_ss_android_ugc_aweme_miniluna_base_ScrollControlViewPager__onTouchEvent$___twin___"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r5, r0, r3, r4)
            goto L17
        L36:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L48
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L48
            if (r0 == 0) goto L4e
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L48
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L48
            if (r0 == 0) goto L4e
            defpackage.v2.LIZJ(r2, r7, r6)     // Catch: java.lang.Exception -> L48
            return r2
        L48:
            r1 = move-exception
            java.lang.String r0 = "com_ss_android_ugc_aweme_miniluna_base_ScrollControlViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r5, r0, r3, r4)
        L4e:
            return r2
        L4f:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.miniluna.base.ScrollControlViewPager.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScrollControlViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = true;
    }
}
