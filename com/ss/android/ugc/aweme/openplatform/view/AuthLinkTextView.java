package com.ss.android.ugc.aweme.openplatform.view;

import android.content.Context;
import android.util.AttributeSet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class AuthLinkTextView extends DmtTextView {
    public AuthLinkTextView() {
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0088  */
    @Override // com.bytedance.ies.dmt.ui.widget.DmtTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            java.lang.CharSequence r0 = r6.getText()
            boolean r0 = r0 instanceof android.text.SpannedString
            if (r0 != 0) goto L17
            boolean r0 = super.onTouchEvent(r7)
        Lc:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            if (r0 == 0) goto Lac
            boolean r5 = r0.booleanValue()
            goto L8d
        L17:
            if (r7 == 0) goto L88
            int r0 = r7.getAction()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
            r3 = 1
            if (r5 == 0) goto L88
            int r0 = r5.intValue()
            if (r0 == r3) goto L30
            int r0 = r5.intValue()
            if (r0 != 0) goto L88
        L30:
            float r2 = r7.getX()
            float r4 = r7.getY()
            int r0 = r6.getTotalPaddingLeft()
            float r0 = (float) r0
            float r2 = r2 - r0
            int r0 = r6.getTotalPaddingTop()
            float r0 = (float) r0
            float r4 = r4 - r0
            int r0 = r6.getScrollX()
            float r0 = (float) r0
            float r2 = r2 + r0
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(r6)
            float r0 = (float) r0
            float r4 = r4 + r0
            android.text.Layout r1 = r6.getLayout()
            int r0 = (int) r4
            int r1 = r1.getLineForVertical(r0)
            android.text.Layout r0 = r6.getLayout()
            int r2 = r0.getOffsetForHorizontal(r1, r2)
            java.lang.CharSequence r1 = r6.getText()
            java.lang.String r0 = "null cannot be cast to non-null type android.text.SpannedString"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            android.text.SpannedString r1 = (android.text.SpannedString) r1
            java.lang.Class<android.text.style.ClickableSpan> r0 = android.text.style.ClickableSpan.class
            java.lang.Object[] r2 = r1.getSpans(r2, r2, r0)
            android.text.style.ClickableSpan[] r2 = (android.text.style.ClickableSpan[]) r2
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            int r1 = r2.length
            r0 = 0
            if (r1 == 0) goto L88
            r1 = r2[r0]
            int r0 = r5.intValue()
            if (r0 != r3) goto L86
            r1.onClick(r6)
        L86:
            r0 = 1
            goto Lc
        L88:
            boolean r0 = super.onTouchEvent(r7)
            goto Lc
        L8d:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L9f
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L9f
            if (r0 == 0) goto Lab
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L9f
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L9f
            if (r0 == 0) goto Lab
            defpackage.v2.LIZJ(r5, r7, r6)     // Catch: java.lang.Exception -> L9f
            return r5
        L9f:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.o.v.AuthLinkTextView"
            java.lang.String r0 = "com_ss_android_ugc_aweme_openplatform_view_AuthLinkTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        Lab:
            return r5
        Lac:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.openplatform.view.AuthLinkTextView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthLinkTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
