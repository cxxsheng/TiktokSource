package com.ss.android.ugc.aweme.toolbar;

import X.C05EL;
import android.content.Context;
import android.util.AttributeSet;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class TouchSensitiveConstraintLayout extends ConstraintLayout {
    public C05EL a;

    public TouchSensitiveConstraintLayout() {
        throw null;
    }

    public final void setOnTouchOutSideListener(C05EL listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = listener;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0023  */
    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            r1 = 1
            if (r7 == 0) goto L25
            int r0 = r7.getAction()
            if (r0 != 0) goto L25
            X.05EL r0 = r6.a
            if (r0 == 0) goto L23
            r0.LIZ()
            boolean r0 = super.onTouchEvent(r7)
            r0 = r0 | 1
            if (r0 != 0) goto L23
        L18:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            if (r0 == 0) goto L49
            boolean r5 = r0.booleanValue()
            goto L2a
        L23:
            r1 = 0
            goto L18
        L25:
            boolean r1 = super.onTouchEvent(r7)
            goto L18
        L2a:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L3c
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L3c
            if (r0 == 0) goto L48
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L3c
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L3c
            if (r0 == 0) goto L48
            defpackage.v2.LIZJ(r5, r7, r6)     // Catch: java.lang.Exception -> L3c
            return r5
        L3c:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.to.TouchSensitiveConstraintLayout"
            java.lang.String r0 = "com_ss_android_ugc_aweme_toolbar_TouchSensitiveConstraintLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L48:
            return r5
        L49:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.toolbar.TouchSensitiveConstraintLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TouchSensitiveConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
