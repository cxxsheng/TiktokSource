package com.ss.android.ugc.aweme.feed.ui;

import X.C0XNL;
import X.C2234581CRh;
import X.InterfaceC923303cS;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.MeasureOnceOpt;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class DisallowInterceptRelativeLayout2 extends C2234581CRh implements InterfaceC923303cS {
    public boolean u;
    public View.OnTouchListener v;

    public final View.OnTouchListener getOnPinchFlingInterceptor() {
        return this.v;
    }

    @Override // android.view.View, X.InterfaceC923303cS
    public void setClickable(boolean z) {
        super.setClickable(z);
    }

    @Override // android.view.ViewGroup, X.InterfaceC923303cS
    public void setClipChildren(boolean z) {
        super.setClipChildren(z);
    }

    @Override // X.InterfaceC923303cS
    public void setDisallowInterceptTouchEvent(boolean z) {
        this.u = z;
    }

    public final void setOnPinchFlingInterceptor(View.OnTouchListener onTouchListener) {
        this.v = onTouchListener;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        View.OnTouchListener onTouchListener = this.v;
        if (onTouchListener != null && onTouchListener.onTouch(this, ev)) {
            MotionEvent motionEventObtain = MotionEvent.obtain(ev);
            motionEventObtain.setAction(3);
            super.dispatchTouchEvent(motionEventObtain);
            return true;
        }
        boolean zDispatchTouchEvent = super.dispatchTouchEvent(ev);
        if (this.u && ev.getActionMasked() == 0) {
            requestDisallowInterceptTouchEvent(true);
        }
        return zDispatchTouchEvent;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onInterceptTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.DisallowInterceptRelativeLayout2", "com_ss_android_ugc_aweme_feed_ui_DisallowInterceptRelativeLayout2_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.C2234581CRh, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.DisallowInterceptRelativeLayout2", "com_ss_android_ugc_aweme_feed_ui_DisallowInterceptRelativeLayout2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public DisallowInterceptRelativeLayout2(Context context, AttributeSet attributeSet) {
        boolean z;
        super(context, attributeSet);
        if (MeasureOnceOpt.LIZ() == 2) {
            z = true;
        } else {
            z = false;
        }
        setEnableOptimize(z);
    }
}
