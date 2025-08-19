package com.ss.android.ugc.aweme.im.business.chat.feature.announcement;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "server支持官方群浮条新框架后删除")
/* loaded from: classes12.dex */
public final class BottomLitterBarContainer extends FrameLayout {
    public Function0<Unit> a;
    public float b;
    public float c;
    public long d;
    public float e;
    public boolean f;

    public final void setCallback(Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.a = callback;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.ann3.BottomLitterBarContainer", "com_ss_android_ugc_aweme_im_business_chat_feature_announcement_BottomLitterBarContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0069  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean dispatchTouchEvent(android.view.MotionEvent r8) {
        /*
            r7 = this;
            java.lang.String r0 = "ev"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            int r2 = r8.getAction()
            r1 = 0
            r3 = 1
            if (r2 == 0) goto L92
            if (r2 == r3) goto L69
            r5 = 2
            if (r2 == r5) goto L1a
            r0 = 3
            if (r2 == r0) goto L69
        L15:
            boolean r0 = super.dispatchTouchEvent(r8)
            return r0
        L1a:
            boolean r0 = r7.f
            if (r0 != 0) goto L15
            float r4 = r8.getX()
            float r0 = r7.b
            float r4 = r4 - r0
            float r6 = r8.getY()
            float r0 = r7.c
            float r6 = r6 - r0
            int r0 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r0 >= 0) goto L4c
            float r2 = java.lang.Math.abs(r6)
            android.content.Context r1 = X.C1740710vI2.LIZJ()
            r0 = 1097859072(0x41700000, float:15.0)
            float r0 = com.bytedance.common.utility.UIUtils.dip2Px(r1, r0)
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 <= 0) goto L4c
            r7.f = r3
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r7.a
            if (r0 == 0) goto L4b
            r0.invoke()
        L4b:
            return r3
        L4c:
            double r0 = (double) r4
            double r4 = (double) r5
            double r0 = java.lang.Math.pow(r0, r4)
            float r3 = (float) r0
            double r0 = (double) r6
            double r1 = java.lang.Math.pow(r0, r4)
            float r0 = (float) r1
            float r3 = r3 + r0
            double r0 = (double) r3
            double r2 = java.lang.Math.sqrt(r0)
            float r1 = (float) r2
            float r0 = r7.e
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 <= 0) goto L15
            r7.e = r1
            goto L15
        L69:
            boolean r0 = r7.f
            if (r0 != 0) goto L15
            long r4 = java.lang.System.currentTimeMillis()
            long r0 = r7.d
            long r4 = r4 - r0
            r1 = 250(0xfa, double:1.235E-321)
            int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r0 > 0) goto L15
            float r2 = r7.e
            android.content.Context r1 = X.C1740710vI2.LIZJ()
            r0 = 1090519040(0x41000000, float:8.0)
            float r0 = com.bytedance.common.utility.UIUtils.dip2Px(r1, r0)
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 >= 0) goto L15
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r7.a
            if (r0 == 0) goto L91
            r0.invoke()
        L91:
            return r3
        L92:
            r7.e = r1
            long r0 = java.lang.System.currentTimeMillis()
            r7.d = r0
            r0 = 0
            r7.f = r0
            float r0 = r8.getX()
            r7.b = r0
            float r0 = r8.getY()
            r7.c = r0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.announcement.BottomLitterBarContainer.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BottomLitterBarContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
