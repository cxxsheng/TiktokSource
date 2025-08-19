package com.ss.android.ad.splash.core.ui.compliance.button.normal;

import X.C0X7D;
import X.C0XNL;
import X.C21346118Yu;
import X.C21348218Zp;
import X.C21351818aP;
import Y.AUListenerS192S0100000_4;
import Y.AUListenerS205S0100000_20;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.MotionEvent;
import android.view.animation.Interpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.sdk.model.AdImageParams;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public final class BounceAdButton extends AbsBlingAdButton {
    public final int n;
    public boolean o;

    @Override // com.ss.android.ad.splash.core.ui.button.normal.NormalAdButton
    public int getHorizontalSpace() {
        return this.n;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        LJLJJI();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        LIZ(0L);
    }

    @Override // com.ss.android.ad.splash.core.ui.compliance.button.normal.AbsBlingAdButton
    public final Animator LJII() {
        float f;
        long j;
        Interpolator interpolatorCreate;
        Interpolator interpolatorCreate2;
        if (this.o) {
            f = 1.1f;
        } else {
            f = 1.05f;
        }
        Interpolator interpolatorCreate3 = PathInterpolatorCompat.create(0.4f, 0.0f, 0.2f, 1.0f);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        if (this.o) {
            j = 330;
        } else {
            j = 500;
        }
        valueAnimatorOfFloat.setDuration(j);
        if (this.o) {
            interpolatorCreate = interpolatorCreate3;
        } else {
            interpolatorCreate = PathInterpolatorCompat.create(0.0f, 0.0f, 0.4f, 1.0f);
        }
        valueAnimatorOfFloat.setInterpolator(interpolatorCreate);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS192S0100000_4(this, 46));
        ALambdaS888S0100000_4 aLambdaS888S0100000_4 = new ALambdaS888S0100000_4(this, 115);
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, f);
        valueAnimatorOfFloat2.setDuration(200L);
        if (this.o) {
            interpolatorCreate2 = interpolatorCreate3;
        } else {
            interpolatorCreate2 = PathInterpolatorCompat.create(0.0f, 0.0f, 0.4f, 1.0f);
        }
        valueAnimatorOfFloat2.setInterpolator(interpolatorCreate2);
        valueAnimatorOfFloat2.addUpdateListener(new AUListenerS205S0100000_20(aLambdaS888S0100000_4, 31));
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(f, 1.0f);
        valueAnimatorOfFloat3.setDuration(300L);
        if (!this.o) {
            interpolatorCreate3 = PathInterpolatorCompat.create(0.3f, 0.0f, 0.4f, 1.0f);
        }
        valueAnimatorOfFloat3.setInterpolator(interpolatorCreate3);
        valueAnimatorOfFloat3.addUpdateListener(new AUListenerS205S0100000_20(aLambdaS888S0100000_4, 32));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(valueAnimatorOfFloat2).before(valueAnimatorOfFloat3).with(valueAnimatorOfFloat);
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0X6Y
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                this.a.getBlingDrawable().start();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                super.onAnimationStart(animator);
                this.a.setAlpha(0.0f);
                this.a.setScaleX(0.0f);
                this.a.setScaleY(0.0f);
                this.a.setVisibility(0);
            }
        });
        return animatorSet;
    }

    public BounceAdButton(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        new LinkedHashMap();
        super(context);
        this.n = C0X7D.LIZLLL(30, this);
    }

    @Override // com.ss.android.ad.splash.core.ui.compliance.button.normal.AbsBlingAdButton, com.ss.android.ad.splash.core.ui.button.normal.NormalAdButton
    public final void LIZIZ(C21351818aP clickArea) {
        Intrinsics.checkNotNullParameter(clickArea, "clickArea");
        super.LIZIZ(clickArea);
        this.o = clickArea.LIZIZ();
        Space space = new Space(getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(space, new LinearLayout.LayoutParams(C0X7D.LIZLLL(6, space), 0));
        addView(space, 0);
        setVisibility(4);
    }

    @Override // com.ss.android.ad.splash.core.ui.compliance.button.normal.AbsBlingAdButton, com.ss.android.ad.splash.core.ui.button.normal.NormalAdButton, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.co.ui.com6.but.nor.BounceAdButton", "com_ss_android_ad_splash_core_ui_compliance_button_normal_BounceAdButton_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.ss.android.ad.splash.core.ui.button.normal.NormalAdButton
    public final void LJ(C21351818aP clickArea) {
        int iLIZIZ;
        Intrinsics.checkNotNullParameter(clickArea, "clickArea");
        if (clickArea.LJIIL >= 20) {
            iLIZIZ = C0X7D.LIZLLL(13, this);
        } else {
            iLIZIZ = (int) C0X7D.LIZIZ(12.6f, this);
        }
        ImageView iconIv = getIconIv();
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams((int) (iLIZIZ * 3.2619047619047623d), iLIZIZ);
        layoutParams.leftMargin = C0X7D.LIZLLL(4, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(iconIv, layoutParams);
        AdImageParams adImageParams = new AdImageParams();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        adImageParams.LIZIZ = C21346118Yu.LJ(R.drawable.__res_0x7f08343d, context);
        adImageParams.LJI = 0;
        C21348218Zp mIconTvAdImageLoader = getMIconTvAdImageLoader();
        if (mIconTvAdImageLoader != null) {
            mIconTvAdImageLoader.LIZIZ(null, adImageParams);
        }
        addView(getIconIv());
    }
}
