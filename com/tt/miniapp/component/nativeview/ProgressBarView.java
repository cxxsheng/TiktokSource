package com.tt.miniapp.component.nativeview;

import X.C0XNL;
import android.R;
import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.widget.ProgressBar;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* loaded from: classes12.dex */
public class ProgressBarView extends ProgressBar {
    public boolean com_tt_miniapp_component_nativeview_ProgressBarView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_component_nativeview_ProgressBarView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public void hide() {
        setVisibility(8);
    }

    public void show() {
        setVisibility(0);
    }

    @Override // android.view.View
    public boolean isShown() {
        if (super.isShown() && getVisibility() == 0) {
            return true;
        }
        return false;
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    public void setInternalProgress(int i) {
        setProgress(i);
    }

    public ProgressBarView(Context context) {
        super(context, null, R.attr.progressBarStyleHorizontal);
    }

    public static boolean com_tt_miniapp_component_nativeview_ProgressBarView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(ProgressBarView progressBarView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(progressBarView.com_tt_miniapp_component_nativeview_ProgressBarView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, progressBarView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.ProgressBarView", "com_tt_miniapp_component_nativeview_ProgressBarView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
