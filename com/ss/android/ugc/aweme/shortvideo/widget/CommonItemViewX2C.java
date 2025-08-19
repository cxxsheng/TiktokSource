package com.ss.android.ugc.aweme.shortvideo.widget;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* loaded from: classes11.dex */
public final class CommonItemViewX2C extends CommonItemView {
    public CommonItemViewX2C(Context context) {
        super(context, null);
    }

    @Override // com.bytedance.ies.dmt.ui.common.views.CommonItemView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.w.CommonItemViewX2C", "com_ss_android_ugc_aweme_shortvideo_widget_CommonItemViewX2C_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public CommonItemViewX2C(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x002e  */
    @Override // com.bytedance.ies.dmt.ui.common.views.CommonItemView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(android.content.Context r5, android.util.AttributeSet r6) throws java.lang.Throwable {
        /*
            r4 = this;
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.property.PublishLayoutImprove.LIZ
            boolean r0 = com.ss.android.ugc.aweme.property.PublishLayoutImprove.LIZIZ
            r3 = 1
            r2 = 2131575809(0x7f0d4401, float:1.8777424E38)
            if (r0 == 0) goto L2e
            boolean r0 = r5 instanceof X.C0QLV
            if (r0 == 0) goto L2e
            r1 = r5
            X.0QLV r1 = (X.C0QLV) r1
            X.0cU2 r0 = r1.getInflater()
            boolean r0 = r0 instanceof X.C1180380giH
            if (r0 == 0) goto L2e
            X.0cU2 r1 = r1.getInflater()
            java.lang.String r0 = "null cannot be cast to non-null type com.ss.android.ugc.aweme.ainflate.X2CAsyncInflater"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            X.0giH r1 = (X.C1180380giH) r1
            r1.getView(r2, r4, r3)
        L27:
            r4.LJII(r5, r6)
            r4.LJIIIIZZ()
            return
        L2e:
            android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r5)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(r0, r2, r4, r3)
            goto L27
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.widget.CommonItemViewX2C.LJI(android.content.Context, android.util.AttributeSet):void");
    }
}
