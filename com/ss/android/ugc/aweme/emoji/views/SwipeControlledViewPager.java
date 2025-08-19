package com.ss.android.ugc.aweme.emoji.views;

import X.C1062703yw;
import android.content.Context;
import android.util.AttributeSet;

/* loaded from: classes12.dex */
public class SwipeControlledViewPager extends C1062703yw {
    public boolean a;
    public float b;
    public boolean c;
    public boolean d;

    public void setCanGoRight(boolean z) {
        this.d = z;
    }

    public void setSwipeEnabled(boolean z) {
        this.a = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0041  */
    @Override // X.C1062703yw, androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            boolean r0 = r6.a
            r4 = 0
            if (r0 == 0) goto Ld
            boolean r0 = r6.d
            if (r0 == 0) goto L18
            boolean r4 = super.onInterceptTouchEvent(r7)
        Ld:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r4)
            if (r0 == 0) goto L6e
            boolean r5 = r0.booleanValue()
            goto L4f
        L18:
            int r1 = r7.getAction()
            r3 = 1
            if (r1 == 0) goto L46
            r2 = 0
            if (r1 == r3) goto L41
            r0 = 2
            if (r1 == r0) goto L34
            r0 = 3
            if (r1 == r0) goto L41
        L28:
            r1 = 0
        L29:
            boolean r0 = r6.c
            if (r0 != 0) goto L2f
            if (r1 == r3) goto Ld
        L2f:
            boolean r4 = super.onInterceptTouchEvent(r7)
            goto Ld
        L34:
            float r1 = r7.getX()
            float r0 = r6.b
            float r1 = r1 - r0
            int r0 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r0 <= 0) goto L28
            r1 = 1
            goto L29
        L41:
            r6.c = r3
            r6.b = r2
            goto L28
        L46:
            r6.c = r4
            float r0 = r7.getX()
            r6.b = r0
            goto L28
        L4f:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L61
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L61
            if (r0 == 0) goto L6d
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L61
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L61
            if (r0 == 0) goto L6d
            defpackage.v2.LIZIZ(r5, r7, r6)     // Catch: java.lang.Exception -> L61
            return r5
        L61:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.em.vie3.SwipeControlledViewPager"
            java.lang.String r0 = "com_ss_android_ugc_aweme_emoji_views_SwipeControlledViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L6d:
            return r5
        L6e:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.emoji.views.SwipeControlledViewPager.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x003d  */
    @Override // X.C1062703yw, androidx.viewpager.widget.ViewPager, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            boolean r0 = r6.a
            r4 = 0
            if (r0 == 0) goto Ld
            boolean r0 = r6.d
            if (r0 == 0) goto L18
            boolean r4 = super.onTouchEvent(r7)
        Ld:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r4)
            if (r0 == 0) goto L6f
            boolean r5 = r0.booleanValue()
            goto L50
        L18:
            int r1 = r7.getAction()
            r3 = 1
            if (r1 == 0) goto L42
            r2 = 0
            if (r1 == r3) goto L3d
            r0 = 2
            if (r1 == r0) goto L30
            r0 = 3
            if (r1 == r0) goto L3d
        L28:
            boolean r0 = r6.c
            if (r0 != 0) goto L4b
            if (r4 != r3) goto L4b
            r4 = 1
            goto Ld
        L30:
            float r1 = r7.getX()
            float r0 = r6.b
            float r1 = r1 - r0
            int r0 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r0 <= 0) goto L28
            r4 = 1
            goto L28
        L3d:
            r6.c = r3
            r6.b = r2
            goto L28
        L42:
            r6.c = r4
            float r0 = r7.getX()
            r6.b = r0
            goto L28
        L4b:
            boolean r4 = super.onTouchEvent(r7)
            goto Ld
        L50:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L62
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L62
            if (r0 == 0) goto L6e
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L62
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L62
            if (r0 == 0) goto L6e
            defpackage.v2.LIZJ(r5, r7, r6)     // Catch: java.lang.Exception -> L62
            return r5
        L62:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.em.vie3.SwipeControlledViewPager"
            java.lang.String r0 = "com_ss_android_ugc_aweme_emoji_views_SwipeControlledViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L6e:
            return r5
        L6f:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.emoji.views.SwipeControlledViewPager.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public SwipeControlledViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = true;
        this.d = true;
    }
}
