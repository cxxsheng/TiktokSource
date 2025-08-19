package com.ss.android.ugc.aweme.o.oplayer.client.gesture.detector;

import X.C0XNL;
import X.C2363361HWp;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public class DVideoGestureContainer extends ConstraintLayout {
    public C2363361HWp a;
    public boolean b;
    public boolean c;
    public boolean d;

    public final C2363361HWp getDetector() {
        return this.a;
    }

    public final boolean getDisallowContainerInterceptEvent() {
        return this.d;
    }

    public final boolean getEnableDetectChildTouch() {
        return this.b;
    }

    public final boolean getOnlyDetectChildTouch() {
        return this.c;
    }

    public final void setDetector(C2363361HWp c2363361HWp) {
        this.a = c2363361HWp;
    }

    public final void setDisallowContainerInterceptEvent(boolean z) {
        this.d = z;
    }

    public final void setEnableDetectChildTouch(boolean z) {
        this.b = z;
    }

    public final void setOnlyDetectChildTouch(boolean z) {
        this.c = z;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        C2363361HWp c2363361HWp = this.a;
        boolean zOnInterceptTouchEvent = true;
        if (c2363361HWp == null || !c2363361HWp.LJIIJ) {
            zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnInterceptTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.opl.cli.ges.det19.DVideoGestureContainer", "com_ss_android_ugc_aweme_o_oplayer_client_gesture_detector_DVideoGestureContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent ev) {
        C2363361HWp c2363361HWp;
        C2363361HWp c2363361HWp2;
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (ev.getActionMasked() == 0) {
            C2363361HWp c2363361HWp3 = this.a;
            if (c2363361HWp3 != null) {
                c2363361HWp3.LJIIJ = false;
            }
            this.d = false;
        }
        if (this.d) {
            return false;
        }
        boolean zDispatchTouchEvent = super.dispatchTouchEvent(ev);
        if (this.b) {
            if (this.c) {
                if (zDispatchTouchEvent && (c2363361HWp2 = this.a) != null) {
                    c2363361HWp2.LIZ(ev);
                }
            } else {
                C2363361HWp c2363361HWp4 = this.a;
                if (c2363361HWp4 != null) {
                    c2363361HWp4.LIZ(ev);
                }
            }
        }
        if ((ev.getActionMasked() == 1 || ev.getActionMasked() == 3) && (c2363361HWp = this.a) != null) {
            c2363361HWp.LJIIJ = false;
        }
        return zDispatchTouchEvent;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent;
        C2363361HWp c2363361HWp = this.a;
        if (c2363361HWp == null) {
            zOnTouchEvent = super.onTouchEvent(motionEvent);
        } else {
            if (!this.b) {
                c2363361HWp.LIZ(motionEvent);
            } else if (this.c) {
                zOnTouchEvent = c2363361HWp.LJIIJ;
            }
            zOnTouchEvent = true;
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.opl.cli.ges.det19.DVideoGestureContainer", "com_ss_android_ugc_aweme_o_oplayer_client_gesture_detector_DVideoGestureContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DVideoGestureContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
