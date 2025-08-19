package com.ss.android.ugc.aweme.widgetcompat;

import X.C0XNL;
import Y.AUListenerS208S0100000_23;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.widgetcompat.LineProgressBar;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import t.TimonTransmit;

/* loaded from: classes17.dex */
public class LineProgressBar extends FrameLayout {
    public View a;
    public View b;
    public View c;
    public ValueAnimator d;
    public ObjectAnimator e;
    public ObjectAnimator f;
    public AUListenerS208S0100000_23 g;

    public final void LIZIZ() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "alpha", 1.0f, 0.0f);
        this.f = objectAnimatorOfFloat;
        objectAnimatorOfFloat.setDuration(300L);
        TimonTransmit.android_animation_Animator_addListener(this.f, new AnimatorListenerAdapter() { // from class: X.0cTj
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                ValueAnimator valueAnimator = this.a.d;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                this.a.setAlpha(1.0f);
                this.a.setVisibility(4);
            }
        });
        this.f.start();
    }

    public final void LIZ() {
        if (getVisibility() != 0) {
            setVisibility(0);
        }
        if (this.d == null) {
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, CameraPositionSearchWaitTime.DEFAULT);
            this.d = valueAnimatorOfInt;
            valueAnimatorOfInt.setDuration(600L);
            this.d.setRepeatCount(-1);
            this.d.addUpdateListener(this.g);
        }
        if (this.e == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.b, "alpha", 0.0f, 1.0f);
            this.e = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(300L);
            if (CollectionUtils.isEmpty(this.e.getListeners())) {
                TimonTransmit.android_animation_Animator_addListener(this.e, new AnimatorListenerAdapter() { // from class: X.0cTi
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        if (CollectionUtils.isEmpty(this.a.d.getListeners())) {
                            LineProgressBar lineProgressBar = this.a;
                            lineProgressBar.d.addUpdateListener(lineProgressBar.g);
                        }
                        this.a.d.start();
                    }
                });
            }
        }
        ObjectAnimator objectAnimator = this.f;
        if (objectAnimator != null && objectAnimator.isRunning()) {
            this.f.cancel();
            if (CollectionUtils.isEmpty(this.e.getListeners())) {
                TimonTransmit.android_animation_Animator_addListener(this.e, new AnimatorListenerAdapter() { // from class: X.0cTi
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        if (CollectionUtils.isEmpty(this.a.d.getListeners())) {
                            LineProgressBar lineProgressBar = this.a;
                            lineProgressBar.d.addUpdateListener(lineProgressBar.g);
                        }
                        this.a.d.start();
                    }
                });
            }
            this.e.start();
            return;
        }
        if (this.e.isRunning() || this.d.isRunning()) {
            return;
        }
        if (CollectionUtils.isEmpty(this.e.getListeners())) {
            TimonTransmit.android_animation_Animator_addListener(this.e, new AnimatorListenerAdapter() { // from class: X.0cTi
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    if (CollectionUtils.isEmpty(this.a.d.getListeners())) {
                        LineProgressBar lineProgressBar = this.a;
                        lineProgressBar.d.addUpdateListener(lineProgressBar.g);
                    }
                    this.a.d.start();
                }
            });
        }
        this.e.start();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.wid2.LineProgressBar", "com_ss_android_ugc_aweme_widgetcompat_LineProgressBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public LineProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d0350, this);
        this.c = viewInflate;
        this.a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ot__res_0x7f0a62f4);
        this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c, R.id.otb);
        this.a.setAlpha(0.0f);
        this.b.setAlpha(0.0f);
        UIUtils.getScreenWidth(getContext());
        UIUtils.dip2Px(getContext(), 30.0f);
        this.g = new AUListenerS208S0100000_23(this, 17);
    }
}
