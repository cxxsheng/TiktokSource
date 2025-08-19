package com.ss.android.ugc.aweme.profile.ui;

import X.C0XNL;
import X.C1CRQ;
import X.C1CRR;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewPropertyAnimator;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* loaded from: classes43.dex */
public class StateDmtTextView extends DmtTextView {
    public C1CRR a;

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        float f;
        super.drawableStateChanged();
        C1CRR c1crr = this.a;
        if (c1crr != null) {
            C1CRQ c1crq = (C1CRQ) c1crr;
            boolean zIsPressed = c1crq.LIZJ.n.isPressed();
            if (c1crq.LIZIZ != zIsPressed) {
                c1crq.LIZIZ = zIsPressed;
                ViewPropertyAnimator viewPropertyAnimator = c1crq.LIZ;
                if (viewPropertyAnimator != null) {
                    viewPropertyAnimator.cancel();
                    c1crq.LIZ = null;
                }
                ViewPropertyAnimator viewPropertyAnimatorAnimate = c1crq.LIZJ.n.animate();
                if (zIsPressed) {
                    f = 0.75f;
                } else {
                    f = 1.0f;
                }
                ViewPropertyAnimator duration = viewPropertyAnimatorAnimate.alpha(f).setDuration(150L);
                c1crq.LIZ = duration;
                duration.start();
            }
        }
    }

    public void setOnStateChangedListener(C1CRR c1crr) {
        this.a = c1crr;
    }

    @Override // com.bytedance.ies.dmt.ui.widget.DmtTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.StateDmtTextView", "com_ss_android_ugc_aweme_profile_ui_StateDmtTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public StateDmtTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
