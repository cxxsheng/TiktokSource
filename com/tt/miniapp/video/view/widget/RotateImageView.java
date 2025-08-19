package com.tt.miniapp.video.view.widget;

import X.C0XNL;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import defpackage.v2;

/* loaded from: classes12.dex */
public class RotateImageView extends ImageView {
    public ObjectAnimator animator;
    public long mDuration;

    public void com_tt_miniapp_video_view_widget_RotateImageView__onDetachedFromWindow$___twin___() {
        super.onDetachedFromWindow();
    }

    public boolean com_tt_miniapp_video_view_widget_RotateImageView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        com_tt_miniapp_video_view_widget_RotateImageView_com_ss_android_ugc_aweme_lancet_ImageStopLossLanect_imageViewOnDetachedFromWindow(this);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_video_view_widget_RotateImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public void stopAnimation() {
        this.animator.cancel();
    }

    public void startAnimation() {
        if (this.animator.isStarted()) {
            return;
        }
        this.animator.setRepeatCount(-1);
        this.animator.setDuration(this.mDuration);
        this.animator.setRepeatMode(1);
        this.animator.setInterpolator(new LinearInterpolator());
        this.animator.start();
    }

    public void setDuration(long j) {
        this.mDuration = j;
    }

    public static void com_tt_miniapp_video_view_widget_RotateImageView_com_ss_android_ugc_aweme_lancet_ImageStopLossLanect_imageViewOnDetachedFromWindow(RotateImageView rotateImageView) {
        rotateImageView.com_tt_miniapp_video_view_widget_RotateImageView__onDetachedFromWindow$___twin___();
        ImageStopLossLanect.clearImage(rotateImageView);
    }

    public RotateImageView(Context context) {
        super(context);
        this.mDuration = 1000L;
        this.animator = ObjectAnimator.ofFloat(this, "rotation", 0.0f, 360.0f);
    }

    public RotateImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mDuration = 1000L;
        this.animator = ObjectAnimator.ofFloat(this, "rotation", 0.0f, 360.0f);
    }

    public static boolean com_tt_miniapp_video_view_widget_RotateImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(RotateImageView rotateImageView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(rotateImageView.com_tt_miniapp_video_view_widget_RotateImageView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, rotateImageView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.vi.v.w.RotateImageView", "com_tt_miniapp_video_view_widget_RotateImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
