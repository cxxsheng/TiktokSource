package com.bytedance.android.xr.business.floatwindow;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public class ScaleGestureFrameLayout extends FrameLayout {
    public ScaleGestureDetector a;
    public VideoWindowLayout b;

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        VideoWindowLayout videoWindowLayout;
        boolean z = true;
        if (this.a == null || motionEvent == null || motionEvent.getAction() != 2 || motionEvent.getPointerCount() <= 1 || ((videoWindowLayout = this.b) != null && videoWindowLayout.getCurrentTouchX() == 0)) {
            z = false;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.x.bu.fl.ScaleGestureFrameLayout", "com_bytedance_android_xr_business_floatwindow_ScaleGestureFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent;
        VideoWindowLayout videoWindowLayout;
        ScaleGestureDetector scaleGestureDetector = this.a;
        if (scaleGestureDetector != null) {
            if (motionEvent != null) {
                if (motionEvent.getAction() == 2 && motionEvent.getPointerCount() > 1) {
                    Intrinsics.checkNotNull(motionEvent);
                    zOnTouchEvent = scaleGestureDetector.onTouchEvent(motionEvent);
                }
                if ((motionEvent.getAction() != 1 || motionEvent.getAction() == 3) && (videoWindowLayout = this.b) != null) {
                    videoWindowLayout.LJ();
                }
                zOnTouchEvent = super.onTouchEvent(motionEvent);
            } else {
                zOnTouchEvent = super.onTouchEvent(motionEvent);
            }
        } else {
            if (motionEvent != null) {
                if (motionEvent.getAction() != 1) {
                    videoWindowLayout.LJ();
                } else {
                    videoWindowLayout.LJ();
                }
            }
            zOnTouchEvent = super.onTouchEvent(motionEvent);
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
                CatcherTrace.reportThrowable(e, "c.b.a.x.bu.fl.ScaleGestureFrameLayout", "com_bytedance_android_xr_business_floatwindow_ScaleGestureFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScaleGestureFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
