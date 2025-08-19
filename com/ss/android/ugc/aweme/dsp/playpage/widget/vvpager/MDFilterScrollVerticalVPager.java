package com.ss.android.ugc.aweme.dsp.playpage.widget.vvpager;

import X.InterfaceC2199871AwY;
import android.content.Context;
import android.util.AttributeSet;

/* loaded from: classes42.dex */
public final class MDFilterScrollVerticalVPager extends MDVerticalViewPager {
    public final int H0;
    public InterfaceC2199871AwY L0;
    public final int P0;

    public final void setFilterScrollInterceptor(InterfaceC2199871AwY interfaceC2199871AwY) {
        this.L0 = interfaceC2199871AwY;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0041  */
    @Override // com.ss.android.ugc.aweme.dsp.playpage.widget.vvpager.MDVerticalViewPager, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            java.lang.String r5 = "java/lang/Exception"
            java.lang.String r4 = "c.s.a.u.aw.ds.pla9.w.vvp.mdf"
            java.lang.String r3 = "1"
            java.lang.String r2 = "com_ss_android_ugc_aweme_dsp_playpage_widget_vvpager_MDFilterScrollVerticalVPager__onInterceptTouchEvent$___twin___"
            boolean r0 = super.onInterceptTouchEvent(r7)     // Catch: java.lang.Exception -> Ld java.lang.IllegalArgumentException -> L12
            goto L19
        Ld:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r2, r5, r3)
            goto L18
        L12:
            r1 = move-exception
            java.lang.String r0 = "java/lang/IllegalArgumentException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r4, r2, r0, r3)
        L18:
            r0 = 0
        L19:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            if (r0 == 0) goto L41
            boolean r2 = r0.booleanValue()
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L3a
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L3a
            if (r0 == 0) goto L40
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L3a
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L3a
            if (r0 == 0) goto L40
            java.lang.String r0 = "This.get()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r0)     // Catch: java.lang.Exception -> L3a
            defpackage.v2.LIZIZ(r2, r7, r6)     // Catch: java.lang.Exception -> L3a
            return r2
        L3a:
            r1 = move-exception
            java.lang.String r0 = "com_ss_android_ugc_aweme_dsp_playpage_widget_vvpager_MDFilterScrollVerticalVPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r4, r0, r5, r3)
        L40:
            return r2
        L41:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.dsp.playpage.widget.vvpager.MDFilterScrollVerticalVPager.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x005f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.ss.android.ugc.aweme.dsp.playpage.widget.vvpager.MDVerticalViewPager, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r10) throws android.content.res.Resources.NotFoundException {
        /*
            r9 = this;
            java.lang.String r5 = "com_ss_android_ugc_aweme_dsp_playpage_widget_vvpager_MDFilterScrollVerticalVPager__onTouchEvent$___twin___"
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(r9)
            r8 = 1
            r6 = 0
            if (r0 <= 0) goto L73
            r7 = 1
        L10:
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(r9)
            int r1 = java.lang.Math.abs(r0)
            int r0 = r9.H0
            if (r1 < r0) goto L71
            r0 = 1
        L1d:
            java.lang.String r4 = "java/lang/Exception"
            java.lang.String r3 = "c.s.a.u.aw.ds.pla9.w.vvp.mdf"
            java.lang.String r2 = "1"
            if (r0 == 0) goto L5f
            if (r7 == 0) goto L48
            X.1AwY r0 = r9.L0
            if (r0 == 0) goto L5f
            boolean r0 = r0.LIZLLL()
            if (r0 != 0) goto L5f
            int r0 = r9.P0
            r9.LJIJJLI(r6, r0)
            X.1AwY r0 = r9.L0
            if (r0 == 0) goto L3d
            r0.LIZIZ()
        L3d:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r8)
            if (r0 == 0) goto L8e
            boolean r5 = r0.booleanValue()
            goto L75
        L48:
            X.1AwY r0 = r9.L0
            if (r0 == 0) goto L5f
            boolean r0 = r0.LIZ()
            if (r0 != 0) goto L5f
            int r0 = r9.P0
            r9.LJIJJLI(r6, r0)
            X.1AwY r0 = r9.L0
            if (r0 == 0) goto L3d
            r0.LIZJ()
            goto L3d
        L5f:
            boolean r8 = super.onTouchEvent(r10)     // Catch: java.lang.Exception -> L64 java.lang.IllegalArgumentException -> L69
            goto L3d
        L64:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r5, r4, r2)
            goto L6f
        L69:
            r1 = move-exception
            java.lang.String r0 = "java/lang/IllegalArgumentException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r3, r5, r0, r2)
        L6f:
            r8 = 0
            goto L3d
        L71:
            r0 = 0
            goto L1d
        L73:
            r7 = 0
            goto L10
        L75:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L87
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L87
            if (r0 == 0) goto L8d
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L87
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L87
            if (r0 == 0) goto L8d
            defpackage.v2.LIZJ(r5, r10, r9)     // Catch: java.lang.Exception -> L87
            return r5
        L87:
            r1 = move-exception
            java.lang.String r0 = "com_ss_android_ugc_aweme_dsp_playpage_widget_vvpager_MDFilterScrollVerticalVPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r3, r0, r4, r2)
        L8d:
            return r5
        L8e:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.dsp.playpage.widget.vvpager.MDFilterScrollVerticalVPager.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public MDFilterScrollVerticalVPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.H0 = 1;
        this.P0 = 3;
    }
}
