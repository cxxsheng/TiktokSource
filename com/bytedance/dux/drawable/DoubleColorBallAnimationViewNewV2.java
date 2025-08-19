package com.bytedance.dux.drawable;

import X.C0XNL;
import X.C1138820fdF;
import android.content.Context;
import android.view.MotionEvent;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.drawable.doubleballV2.DoubleV2Scene;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import defpackage.v2;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class DoubleColorBallAnimationViewNewV2 extends LottieAnimationView implements IDoubleColorBall {
    public final String a;
    public final DoubleV2Scene b;
    public boolean c;

    @Override // com.bytedance.dux.drawable.IDoubleColorBall
    public final void LIZIZ() {
    }

    @Override // com.airbnb.lottie.LottieAnimationView, com.bytedance.dux.drawable.IDoubleColorBall
    public void setProgress(float f) {
    }

    @Override // com.bytedance.dux.drawable.IDoubleColorBall
    public void setProgressBarInfo(int i) {
    }

    public final String getScene() {
        return this.a;
    }

    @Override // com.airbnb.lottie.LottieAnimationView, android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        stopAnimate();
        ImageStopLossLanect.clearImage(this);
    }

    @Override // com.bytedance.dux.drawable.IDoubleColorBall
    public final void startAnimate() {
        if (!this.c && !isAnimating() && getVisibility() == 0) {
            this.c = true;
            playAnimation();
        }
    }

    @Override // com.bytedance.dux.drawable.IDoubleColorBall
    public final void stopAnimate() {
        try {
            cancelAnimation();
            this.c = false;
            Objects.toString(this.b);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.du.dra12.dou52", "stoani4", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.airbnb.lottie.LottieAnimationView, androidx.appcompat.widget.AppCompatImageView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.du.dra12.dou52", "com_bytedance_dux_drawable_DoubleColorBallAnimationViewNewV2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DoubleColorBallAnimationViewNewV2(Context context, String scene) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.a = scene;
        this.b = DoubleV2Scene.defaultscene;
        setAnimation(C1138820fdF.LIZ);
        setRepeatMode(2);
        setRepeatCount(-1);
    }
}
