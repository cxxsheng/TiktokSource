package com.ss.android.ugc.aweme.filter.widget;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* loaded from: classes14.dex */
public final class BeautyProgressBar extends FilterBeautySeekBar {
    public int p;
    public int q;
    public boolean r;

    public final int getMaxValue() {
        return this.q;
    }

    public final int getMinValue() {
        return this.p;
    }

    @Override // com.ss.android.ugc.aweme.filter.widget.FilterBeautySeekBar, android.widget.ProgressBar
    public int getProgress() {
        String strValueOf;
        int progress = super.getProgress();
        if (this.r) {
            float f = progress;
            if (f >= getMax() / 2.0f) {
                strValueOf = String.valueOf((int) (((this.q / (getMax() / 2.0f)) * f) - this.q));
            } else {
                strValueOf = String.valueOf((int) ((((-this.p) / (getMax() / 2.0f)) * f) + this.p));
            }
        } else {
            strValueOf = String.valueOf((int) ((((this.q - this.p) / getMax()) * progress) + this.p));
        }
        this.b = strValueOf;
        return progress;
    }

    public final void setDoubleDirection(boolean z) {
        this.r = z;
    }

    public final void setMaxValue(int i) {
        this.q = i;
    }

    public final void setMinValue(int i) {
        this.p = i;
    }

    @Override // android.widget.ProgressBar
    public synchronized void setProgress(int i) {
        int progress = super.getProgress();
        super.setProgress(i);
        if (progress == super.getProgress()) {
            invalidate();
        }
    }

    @Override // com.ss.android.ugc.aweme.filter.widget.FilterBeautySeekBar, androidx.appcompat.widget.AppCompatSeekBar, android.widget.AbsSeekBar, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fi.w.BeautyProgressBar", "com_ss_android_ugc_aweme_filter_widget_BeautyProgressBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public BeautyProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        if (context != null) {
            this.c.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f061b67));
            this.c.setFakeBoldText(true);
        }
    }
}
