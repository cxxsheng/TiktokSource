package com.ss.android.ugc.aweme.ad_xplayer_impl.views;

import X.C0XNL;
import X.InterfaceC1065103zK;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class AdXPlayerFullScreenLayout extends FrameLayout {
    public InterfaceC1065103zK a;

    public final void setOnLayoutTouchListener(InterfaceC1065103zK listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = listener;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad_.vie3.AdXPlayerFullScreenLayout", "com_ss_android_ugc_aweme_ad_xplayer_impl_views_AdXPlayerFullScreenLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0028  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            if (r7 == 0) goto L28
            int r0 = r7.getActionMasked()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            if (r0 == 0) goto L28
            int r0 = r0.intValue()
            if (r0 != 0) goto L28
            X.03zK r0 = r6.a
            r1 = 1
            if (r0 == 0) goto L28
            boolean r0 = r0.onInterceptTouchEvent(r7)
            if (r0 != r1) goto L28
        L1d:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            if (r0 == 0) goto L4c
            boolean r5 = r0.booleanValue()
            goto L2d
        L28:
            boolean r1 = super.onInterceptTouchEvent(r7)
            goto L1d
        L2d:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L3f
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L3f
            if (r0 == 0) goto L4b
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L3f
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L3f
            if (r0 == 0) goto L4b
            defpackage.v2.LIZIZ(r5, r7, r6)     // Catch: java.lang.Exception -> L3f
            return r5
        L3f:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.ad_.vie3.AdXPlayerFullScreenLayout"
            java.lang.String r0 = "com_ss_android_ugc_aweme_ad_xplayer_impl_views_AdXPlayerFullScreenLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L4b:
            return r5
        L4c:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ad_xplayer_impl.views.AdXPlayerFullScreenLayout.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdXPlayerFullScreenLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
