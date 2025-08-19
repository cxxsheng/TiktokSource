package com.ss.android.videoshop.layer.progressbar;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.videoshop.layer.widget.SSSeekBar;
import defpackage.v2;

/* loaded from: classes14.dex */
public class SSProgressBar extends SSSeekBar {
    public void setBufferProgress(float f) {
        setSecondaryProgress(f);
    }

    public void setPlayProgress(float f) {
        setProgress(f);
    }

    @Override // com.ss.android.videoshop.layer.widget.SSSeekBar, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.videoshop.lay1.pro35.SSProgressBar", "com_ss_android_videoshop_layer_progressbar_SSProgressBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public SSProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setClickable(false);
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.f14114m = getWidth();
    }
}
