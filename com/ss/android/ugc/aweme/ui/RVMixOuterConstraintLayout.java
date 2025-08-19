package com.ss.android.ugc.aweme.ui;

import X.C042X;
import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class RVMixOuterConstraintLayout extends ConstraintLayout {
    public float a;
    public float b;

    public RVMixOuterConstraintLayout() {
        throw null;
    }

    public final C042X getOnHorizontalMoveListener() {
        return null;
    }

    public final void setOnHorizontalMoveListener(C042X c042x) {
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ui.RVMixOuterConstraintLayout", "com_ss_android_ugc_aweme_ui_RVMixOuterConstraintLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003e  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean dispatchTouchEvent(android.view.MotionEvent r6) {
        /*
            r5 = this;
            if (r6 != 0) goto L7
            boolean r0 = super.onTouchEvent(r6)
            return r0
        L7:
            int r1 = r6.getActionMasked()
            if (r1 == 0) goto L42
            r4 = 0
            r3 = 1
            if (r1 == r3) goto L3e
            r0 = 2
            if (r1 == r0) goto L1c
            r0 = 3
            if (r1 == r0) goto L3e
        L17:
            boolean r0 = super.dispatchTouchEvent(r6)
            return r0
        L1c:
            float r1 = r6.getRawX()
            float r0 = r5.a
            float r1 = r1 - r0
            float r2 = java.lang.Math.abs(r1)
            float r1 = r6.getRawY()
            float r0 = r5.b
            float r1 = r1 - r0
            float r0 = java.lang.Math.abs(r1)
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 < 0) goto L3a
            r5.requestDisallowInterceptTouchEvent(r3)
            goto L17
        L3a:
            r5.requestDisallowInterceptTouchEvent(r4)
            goto L17
        L3e:
            r5.requestDisallowInterceptTouchEvent(r4)
            goto L17
        L42:
            float r0 = r6.getRawX()
            r5.a = r0
            float r0 = r6.getRawY()
            r5.b = r0
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ui.RVMixOuterConstraintLayout.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RVMixOuterConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
