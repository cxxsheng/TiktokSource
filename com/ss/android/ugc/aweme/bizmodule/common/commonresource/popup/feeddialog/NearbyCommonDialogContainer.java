package com.ss.android.ugc.aweme.bizmodule.common.commonresource.popup.feeddialog;

import X.InterfaceC281510Atu;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class NearbyCommonDialogContainer extends FrameLayout {
    public InterfaceC281510Atu a;
    public boolean b;

    public final InterfaceC281510Atu getInterceptAction() {
        return this.a;
    }

    public final boolean getTouchOn() {
        return this.b;
    }

    public final void setInterceptAction(InterfaceC281510Atu interfaceC281510Atu) {
        this.a = interfaceC281510Atu;
    }

    public final void setTouchOn(boolean z) {
        this.b = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x005f  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            X.0Atu r1 = r6.a
            r0 = 0
            if (r1 == 0) goto Ld
            boolean r0 = r1.needIntercept()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
        Ld:
            r5 = 0
            boolean r4 = X.C547560LSt.LIZLLL(r0, r5)
            if (r7 == 0) goto L5f
            int r0 = r7.getAction()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            r2 = 1
            if (r3 == 0) goto L5f
            int r0 = r3.intValue()
            if (r0 != 0) goto L34
            r6.b = r2
            if (r4 == 0) goto L5f
        L29:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            if (r0 == 0) goto L83
            boolean r5 = r0.booleanValue()
            goto L64
        L34:
            int r1 = r3.intValue()
            r0 = 2
            if (r1 != r0) goto L42
            boolean r0 = r6.b
            if (r0 == 0) goto L5f
            if (r4 == 0) goto L5f
            goto L29
        L42:
            int r0 = r3.intValue()
            if (r0 == r2) goto L4f
            int r1 = r3.intValue()
            r0 = 3
            if (r1 != r0) goto L5f
        L4f:
            boolean r0 = r6.b
            r6.b = r5
            if (r0 == 0) goto L5f
            if (r4 == 0) goto L5f
            X.0Atu r0 = r6.a
            if (r0 == 0) goto L29
            r0.onIntercept()
            goto L29
        L5f:
            boolean r2 = super.onTouchEvent(r7)
            goto L29
        L64:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L76
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L76
            if (r0 == 0) goto L82
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L76
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L76
            if (r0 == 0) goto L82
            defpackage.v2.LIZJ(r5, r7, r6)     // Catch: java.lang.Exception -> L76
            return r5
        L76:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.bi.com.com16.po.fee17.NearbyCommonDialogContainer"
            java.lang.String r0 = "com_ss_android_ugc_aweme_bizmodule_common_commonresource_popup_feeddialog_NearbyCommonDialogContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L82:
            return r5
        L83:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bizmodule.common.commonresource.popup.feeddialog.NearbyCommonDialogContainer.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyCommonDialogContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
