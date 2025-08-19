package com.tt.miniapp.video.plugin.feature.gesture;

import X.C0XNL;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class VideoGestureScreenIndicator extends FrameLayout {
    public Integer imageResource;
    public final ImageView imageView;
    public float progress;
    public final ProgressBar progressBar;
    public final int progressMaxValue;
    public final ObjectAnimator toastHideAnimator;
    public final ObjectAnimator toastShowAnimator;

    public boolean com_tt_miniapp_video_plugin_feature_gesture_VideoGestureScreenIndicator__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_video_plugin_feature_gesture_VideoGestureScreenIndicator_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public final Integer getImageResource() {
        return this.imageResource;
    }

    public final float getProgress() {
        return this.progress;
    }

    private final void startToast() {
        if (getAlpha() < 1.0f && !this.toastShowAnimator.isRunning()) {
            this.toastHideAnimator.cancel();
            this.toastShowAnimator.setFloatValues(getAlpha(), 1.0f);
            this.toastShowAnimator.start();
        }
    }

    public final void setProgress(float f) {
        this.progress = f;
        this.progressBar.setProgress((int) (f * this.progressMaxValue));
        startToast();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VideoGestureScreenIndicator(Context context) {
        this(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void setImageResource(Integer num) {
        this.imageResource = num;
        if (num == null) {
            this.imageView.setImageDrawable(null);
        } else {
            this.imageView.setImageResource(num.intValue());
        }
        startToast();
    }

    public final void hideToast(boolean z) {
        long j;
        if (z || !this.toastHideAnimator.isStarted()) {
            this.toastHideAnimator.setFloatValues(getAlpha(), 0.0f);
            this.toastHideAnimator.cancel();
            ObjectAnimator objectAnimator = this.toastHideAnimator;
            if (z) {
                j = 0;
            } else {
                j = 1000;
            }
            objectAnimator.setStartDelay(j);
            this.toastHideAnimator.start();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VideoGestureScreenIndicator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static boolean com_tt_miniapp_video_plugin_feature_gesture_VideoGestureScreenIndicator_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(VideoGestureScreenIndicator videoGestureScreenIndicator, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(videoGestureScreenIndicator.com_tt_miniapp_video_plugin_feature_gesture_VideoGestureScreenIndicator__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, videoGestureScreenIndicator);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.vi.plu.fea.ges.VideoGestureScreenIndicator", "com_tt_miniapp_video_plugin_feature_gesture_VideoGestureScreenIndicator_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoGestureScreenIndicator(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.progressMaxValue = 1000;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "alpha", 1.0f, 0.0f);
        this.toastHideAnimator = objectAnimatorOfFloat;
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, "alpha", 0.0f, 1.0f);
        this.toastShowAnimator = objectAnimatorOfFloat2;
        addView(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2527, this, false));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.nrw);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(R.id.microapp_m_video_gesture_iv)");
        this.imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.nrx);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(R.id.microapp_m_video_gesture_pb)");
        ProgressBar progressBar = (ProgressBar) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.progressBar = progressBar;
        progressBar.setMax(1000);
        progressBar.setIndeterminate(false);
        objectAnimatorOfFloat.setDuration(200L);
        objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        objectAnimatorOfFloat2.setDuration(200L);
        objectAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
        setAlpha(0.0f);
    }
}
