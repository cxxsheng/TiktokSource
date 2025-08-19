package com.ss.android.ugc.aweme.im.sdk.view.autoscrollviewpager;

import android.content.Context;
import android.util.AttributeSet;
import androidx.viewpager.widget.ViewPager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class AutoScrollViewPager extends ViewPager {
    public float a;

    /* JADX WARN: Removed duplicated region for block: B:17:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0086  */
    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            java.lang.String r0 = "ev"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            int r1 = r7.getAction()
            r3 = 0
            r4 = 1
            if (r1 == 0) goto L49
            r0 = 2
            if (r1 != r0) goto L62
            androidx.viewpager.widget.PagerAdapter r1 = r6.getAdapter()
            boolean r0 = r1 instanceof X.C1753540vcj
            if (r0 == 0) goto L47
            X.0vcj r1 = (X.C1753540vcj) r1
            if (r1 == 0) goto L47
            int r2 = r1.LJJ()
        L20:
            float r1 = r7.getX()
            float r0 = r6.a
            float r1 = r1 - r0
            r0 = 0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 >= 0) goto L3f
            int r0 = r6.getCurrentItem()
            int r0 = r0 % r2
            int r2 = r2 - r4
            if (r0 != r2) goto L62
        L34:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r3)
            if (r0 == 0) goto L86
            boolean r5 = r0.booleanValue()
            goto L67
        L3f:
            int r0 = r6.getCurrentItem()
            int r0 = r0 % r2
            if (r0 != 0) goto L62
            goto L34
        L47:
            r2 = 1
            goto L20
        L49:
            androidx.viewpager.widget.PagerAdapter r1 = r6.getAdapter()
            boolean r0 = r1 instanceof X.C1753540vcj
            if (r0 == 0) goto L5c
            X.0vcj r1 = (X.C1753540vcj) r1
            if (r1 == 0) goto L5c
            X.0vcn r0 = r1.a
            if (r0 == 0) goto L5c
            X.C1753580vcn.LIZJ(r0, r3, r4)
        L5c:
            float r0 = r7.getX()
            r6.a = r0
        L62:
            boolean r3 = super.onInterceptTouchEvent(r7)
            goto L34
        L67:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L79
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L79
            if (r0 == 0) goto L85
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L79
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L79
            if (r0 == 0) goto L85
            defpackage.v2.LIZIZ(r5, r7, r6)     // Catch: java.lang.Exception -> L79
            return r5
        L79:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.i.sd.v.aut42.AutoScrollViewPager"
            java.lang.String r0 = "com_ss_android_ugc_aweme_im_sdk_view_autoscrollviewpager_AutoScrollViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L85:
            return r5
        L86:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.view.autoscrollviewpager.AutoScrollViewPager.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0080  */
    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            java.lang.String r0 = "ev"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            int r1 = r7.getAction()
            r3 = 0
            r4 = 1
            if (r1 == 0) goto L49
            r0 = 2
            if (r1 != r0) goto L5c
            androidx.viewpager.widget.PagerAdapter r1 = r6.getAdapter()
            boolean r0 = r1 instanceof X.C1753540vcj
            if (r0 == 0) goto L47
            X.0vcj r1 = (X.C1753540vcj) r1
            if (r1 == 0) goto L47
            int r2 = r1.LJJ()
        L20:
            float r1 = r7.getX()
            float r0 = r6.a
            float r1 = r1 - r0
            r0 = 0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 >= 0) goto L3f
            int r0 = r6.getCurrentItem()
            int r0 = r0 % r2
            int r2 = r2 - r4
            if (r0 != r2) goto L5c
        L34:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r3)
            if (r0 == 0) goto L80
            boolean r5 = r0.booleanValue()
            goto L61
        L3f:
            int r0 = r6.getCurrentItem()
            int r0 = r0 % r2
            if (r0 != 0) goto L5c
            goto L34
        L47:
            r2 = 1
            goto L20
        L49:
            androidx.viewpager.widget.PagerAdapter r1 = r6.getAdapter()
            boolean r0 = r1 instanceof X.C1753540vcj
            if (r0 == 0) goto L5c
            X.0vcj r1 = (X.C1753540vcj) r1
            if (r1 == 0) goto L5c
            X.0vcn r0 = r1.a
            if (r0 == 0) goto L5c
            X.C1753580vcn.LIZJ(r0, r3, r4)
        L5c:
            boolean r3 = super.onTouchEvent(r7)
            goto L34
        L61:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L73
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L73
            if (r0 == 0) goto L7f
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L73
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L73
            if (r0 == 0) goto L7f
            defpackage.v2.LIZJ(r5, r7, r6)     // Catch: java.lang.Exception -> L73
            return r5
        L73:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.i.sd.v.aut42.AutoScrollViewPager"
            java.lang.String r0 = "com_ss_android_ugc_aweme_im_sdk_view_autoscrollviewpager_AutoScrollViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L7f:
            return r5
        L80:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.view.autoscrollviewpager.AutoScrollViewPager.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AutoScrollViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
