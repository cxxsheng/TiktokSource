package com.ss.android.ugc.aweme.face2face.v2;

import X.C0XNL;
import X.InterfaceC1382030lxW;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class F2FUserViewHolderFollowButton extends LottieAnimationView implements InterfaceC1382030lxW {
    public boolean a;
    public int b;

    @Override // com.airbnb.lottie.LottieAnimationView, android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    @Override // X.InterfaceC1382030lxW
    public LifecycleOwner getLifeCycleOwner() {
        Object context = getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        return (LifecycleOwner) context;
    }

    @Override // X.InterfaceC1382030lxW
    public void setFollowStatus(int i) {
        LJIIIZ(i, 0);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fac1.v2.F2FUserViewHolderFollowButton", "com_ss_android_ugc_aweme_face2face_v2_F2FUserViewHolderFollowButton_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public F2FUserViewHolderFollowButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.InterfaceC1382030lxW
    public final void LJIIIZ(int i, int i2) {
        Lifecycle.State currentState;
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        if (this.b == i) {
            return;
        }
        if (i == 0) {
            cancelAnimation();
            setProgress(0.0f);
            setVisibility(0);
        } else {
            Object context = getContext();
            if (!(context instanceof LifecycleOwner) || (lifecycleOwner = (LifecycleOwner) context) == null || (lifecycle = lifecycleOwner.getLifecycle()) == null || (currentState = lifecycle.getCurrentState()) == null) {
                currentState = Lifecycle.State.DESTROYED;
            }
            if (currentState.compareTo(Lifecycle.State.RESUMED) >= 0 && this.a) {
                if (!isAnimating()) {
                    setVisibility(0);
                    setProgress(0.0f);
                    playAnimation();
                }
            } else {
                setProgress(1.0f);
                setVisibility(8);
            }
        }
        this.b = i;
        this.a = true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F2FUserViewHolderFollowButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = -1;
    }
}
