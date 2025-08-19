package com.ss.android.ugc.aweme.shortvideo.scan.qrcode.view;

import X.C0XNL;
import X.C1106704Ek;
import Y.AUListenerS189S0100000_1;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ScanLineView extends AppCompatImageView implements ByteXGenericLifecycleObserver {
    public LifecycleOwner a;
    public long b;
    public float c;
    public float d;
    public final C1106704Ek e;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        LIZJ();
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        AnimatorSet animatorSet;
        C1106704Ek c1106704Ek = this.e;
        if (c1106704Ek != null && (animatorSet = c1106704Ek.LIZ) != null) {
            animatorSet.cancel();
        }
    }

    public final void LIZJ() {
        AnimatorSet animatorSet = this.e.LIZ;
        if (animatorSet == null || !animatorSet.isRunning()) {
            C1106704Ek c1106704Ek = this.e;
            long j = this.b;
            float f = this.c;
            float f2 = this.d;
            if (c1106704Ek.LIZ == null) {
                AnimatorSet animatorSet2 = new AnimatorSet();
                c1106704Ek.LIZ = animatorSet2;
                TypeEvaluator<Float> typeEvaluator = new TypeEvaluator<Float>() { // from class: X.04Ej
                    @Override // android.animation.TypeEvaluator
                    public final Float evaluate(float f3, Float f4, Float f5) {
                        if (f3 <= 0.15f && 0.0f <= f3) {
                            return Float.valueOf(f3 / 0.15f);
                        }
                        if (f3 <= 1.0f && 0.85f <= f3) {
                            return Float.valueOf((1 - f3) / 0.15f);
                        }
                        return Float.valueOf(1.0f);
                    }
                };
                Float fValueOf = Float.valueOf(0.0f);
                ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(typeEvaluator, fValueOf, fValueOf);
                Intrinsics.checkNotNullExpressionValue(valueAnimatorOfObject, "ofObject(...)");
                valueAnimatorOfObject.addUpdateListener(new AUListenerS189S0100000_1((View) this, 368));
                valueAnimatorOfObject.setDuration(j);
                valueAnimatorOfObject.setRepeatCount(-1);
                valueAnimatorOfObject.setRepeatMode(1);
                AnimatorSet.Builder builderPlay = animatorSet2.play(valueAnimatorOfObject);
                if (builderPlay != null) {
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "translationY", f, f2);
                    Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(...)");
                    objectAnimatorOfFloat.setDuration(j);
                    objectAnimatorOfFloat.setRepeatCount(-1);
                    objectAnimatorOfFloat.setRepeatMode(1);
                    builderPlay.with(objectAnimatorOfFloat);
                }
            }
            AnimatorSet animatorSet3 = c1106704Ek.LIZ;
            if (animatorSet3 != null) {
                animatorSet3.start();
            }
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.sca.qr.v.ScanLineView", "com_ss_android_ugc_aweme_shortvideo_scan_qrcode_view_ScanLineView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ScanLineView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScanLineView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = 2000L;
        this.e = new C1106704Ek();
    }
}
