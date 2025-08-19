package com.ss.android.ugc.aweme.measure.keyboard;

import X.C0BT0;
import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* loaded from: classes52.dex */
public class MeasureLinearLayout extends LinearLayout {
    public C0BT0 a;

    public C0BT0 getKeyBoardObservable() {
        return this.a;
    }

    public void setKeyBoardObservable(C0BT0 c0bt0) {
        this.a = c0bt0;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.measure.ke.MeasureLinearLayout", "com_ss_android_ugc_aweme_measure_keyboard_MeasureLinearLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public MeasureLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.a = new C0BT0();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003b  */
    @Override // android.widget.LinearLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMeasure(int r7, int r8) {
        /*
            r6 = this;
            X.0BT0 r3 = r6.a
            android.content.Context r5 = r6.getContext()
            r3.getClass()
            int r2 = android.view.View.MeasureSpec.getSize(r8)
            boolean r0 = android.ss.com.vboost.e.a()
            if (r0 == 0) goto L31
            java.lang.String r0 = "window"
            java.lang.Object r0 = r5.getSystemService(r0)
            android.view.WindowManager r0 = (android.view.WindowManager) r0
            android.graphics.Point r1 = new android.graphics.Point
            r1.<init>()
            android.view.Display r0 = r0.getDefaultDisplay()
            r0.getSize(r1)
            int r1 = r1.y
            if (r2 > r1) goto L37
            int r0 = r3.LIZ
            if (r0 != 0) goto L53
            r3.LIZ = r1
        L31:
            int r4 = r3.LIZIZ
            if (r4 != 0) goto L3b
            r3.LIZIZ = r2
        L37:
            super.onMeasure(r7, r8)
            return
        L3b:
            if (r4 == r2) goto L37
            int r4 = r4 - r2
            int r0 = java.lang.Math.abs(r4)
            float r1 = (float) r0
            r0 = 1117782016(0x42a00000, float:80.0)
            float r0 = com.bytedance.common.utility.UIUtils.dip2Px(r5, r0)
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 < 0) goto L37
            java.lang.Math.abs(r4)
            r3.LIZIZ = r2
            goto L37
        L53:
            if (r0 == r1) goto L31
            goto L37
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.measure.keyboard.MeasureLinearLayout.onMeasure(int, int):void");
    }
}
