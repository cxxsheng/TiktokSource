package com.ss.android.ugc.aweme.dsp.playpage.queuedialog;

import X.C0XNL;
import android.content.Context;
import android.content.res.Configuration;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DeviceUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.dsp.playpage.queuedialog.MDQueueDialogContainer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes12.dex */
public final class MDQueueDialogContainer extends LinearLayout {
    public final int a;
    public Integer b;
    public int c;

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        if (configuration != null && Integer.valueOf(configuration.orientation) != null) {
            int i = this.c;
            int i2 = configuration.orientation;
            if (i != i2) {
                this.c = i2;
                this.b = null;
            }
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.pla9.queuedialog.MDQueueDialogContainer", "com_ss_android_ugc_aweme_dsp_playpage_queuedialog_MDQueueDialogContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MDQueueDialogContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = (int) (DeviceUtils.getScreenHeight(context) * 0.7f);
        this.c = context.getResources().getConfiguration().orientation;
        setMinimumHeight((int) (DeviceUtils.getScreenHeight(context) * 0.5f));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        Integer num = this.b;
        if (num != null) {
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(num.intValue(), 1073741824));
            return;
        }
        super.onMeasure(i, i2);
        int measuredHeight = getMeasuredHeight();
        int i3 = this.a;
        if (measuredHeight > i3) {
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i3, 1073741824));
        }
        TimonTransmit.android_view_View_postDelayed(this, new Runnable() { // from class: X.04FA
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                MDQueueDialogContainer mDQueueDialogContainer = this.a;
                mDQueueDialogContainer.b = Integer.valueOf(mDQueueDialogContainer.getHeight());
            }
        }, 500L);
    }
}
