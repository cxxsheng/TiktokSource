package com.ss.android.ugc.aweme.im.business.awemereplypage.view;

import X.C1743950vNG;
import X.InterfaceC1064250dgy;
import android.content.Context;
import android.util.AttributeSet;
import com.huawei.updatesdk.service.appmgr.bean.a;
import com.ss.android.ugc.aweme.views.mention.MentionEditText;

/* loaded from: classes18.dex */
public final class PasteCareMentionEditText extends MentionEditText {
    public final void setOnPasteListener(InterfaceC1064250dgy interfaceC1064250dgy) {
    }

    @Override // com.bytedance.ies.dmt.ui.widget.DmtEditText, androidx.appcompat.widget.AppCompatEditText, android.widget.EditText, android.widget.TextView
    public final boolean onTextContextMenuItem(int i) {
        return super.onTextContextMenuItem(i);
    }

    @Override // android.widget.TextView
    public void setImeOptions(int i) {
        super.setImeOptions(i | a.PARSE_IS_REMOVABLE_PREINSTALLED_APK);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0049  */
    @Override // com.ss.android.ugc.aweme.views.mention.MentionEditText, com.bytedance.ies.dmt.ui.widget.DmtEditText, androidx.appcompat.widget.AppCompatEditText, android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            java.lang.String r5 = "c.s.a.u.aw.i.bu.awemereplypage.v.pas6"
            java.lang.String r4 = "1"
            java.lang.String r2 = "com_ss_android_ugc_aweme_im_business_awemereplypage_view_PasteCareMentionEditText__onTouchEvent$___twin___"
            boolean r0 = super.onTouchEvent(r7)     // Catch: java.lang.IndexOutOfBoundsException -> Lb java.lang.IllegalArgumentException -> L15
            goto L1f
        Lb:
            r1 = move-exception
            java.lang.String r0 = "java/lang/IndexOutOfBoundsException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r5, r2, r0, r4)
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.catchException(r1)
            goto L1e
        L15:
            r1 = move-exception
            java.lang.String r0 = "java/lang/IllegalArgumentException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r5, r2, r0, r4)
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.catchException(r1)
        L1e:
            r0 = 0
        L1f:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            if (r0 == 0) goto L49
            boolean r3 = r0.booleanValue()
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L40
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L40
            if (r0 == 0) goto L48
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L40
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L40
            if (r0 == 0) goto L48
            java.lang.String r0 = "This.get()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r0)     // Catch: java.lang.Exception -> L40
            defpackage.v2.LIZJ(r3, r7, r6)     // Catch: java.lang.Exception -> L40
            return r3
        L40:
            r2 = move-exception
            java.lang.String r1 = "com_ss_android_ugc_aweme_im_business_awemereplypage_view_PasteCareMentionEditText_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent"
            java.lang.String r0 = "java/lang/Exception"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r5, r1, r0, r4)
        L48:
            return r3
        L49:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.awemereplypage.view.PasteCareMentionEditText.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public PasteCareMentionEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C1743950vNG.LIZ(this);
    }
}
