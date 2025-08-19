package com.ss.android.ugc.aweme.ug.guide;

import X.C0XNL;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ug.guide.PlayView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import t.TimonTransmit;

/* loaded from: classes12.dex */
public class GuideView extends FrameLayout {
    public AnimatorSet a;
    public AnimatorSet b;
    public PlayView c;
    public float d;

    public final void LIZ() {
        this.a.removeAllListeners();
        this.b.removeAllListeners();
        this.a.end();
        this.b.end();
        PlayView playView = this.c;
        playView.f13664m.removeAllUpdateListeners();
        playView.f13664m.end();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ug.gu.GuideView", "com_ss_android_ugc_aweme_ug_guide_GuideView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public GuideView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public GuideView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, 0);
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d08f3, (ViewGroup) null);
        this.c = (PlayView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.iv_play);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.m48);
        addView(viewInflate, new FrameLayout.LayoutParams(-1, -1));
        this.d = (int) TypedValue.applyDimension(1, 1.0f, context.getResources().getDisplayMetrics());
        this.a = new AnimatorSet();
        this.b = new AnimatorSet();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "rotation", 0.0f, 60.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "translationY", 0.0f, this.d * (-60.0f));
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "rotation", 60.0f, 0.0f);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "translationY", this.d * (-60.0f), 0.0f);
        this.a.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2);
        this.b.play(objectAnimatorOfFloat3).with(objectAnimatorOfFloat4);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setPivotX((int) TypedValue.applyDimension(1, 114.0f, context.getResources().getDisplayMetrics()));
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setPivotY((int) TypedValue.applyDimension(1, 60.0f, context.getResources().getDisplayMetrics()));
        objectAnimatorOfFloat.setDuration(1000L);
        objectAnimatorOfFloat.setInterpolator(new DecelerateInterpolator(4.0f));
        objectAnimatorOfFloat2.setDuration(1000L);
        objectAnimatorOfFloat2.setInterpolator(new DecelerateInterpolator(4.0f));
        objectAnimatorOfFloat3.setDuration(1000L);
        objectAnimatorOfFloat3.setInterpolator(new DecelerateInterpolator(2.0f));
        objectAnimatorOfFloat4.setDuration(1000L);
        objectAnimatorOfFloat4.setInterpolator(new DecelerateInterpolator(2.0f));
        TimonTransmit.android_animation_Animator_addListener(this.a, new AnimatorListenerAdapter() { // from class: X.04Aa
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                AnimatorSet animatorSet = this.a.b;
                if (animatorSet != null) {
                    animatorSet.start();
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                super.onAnimationStart(animator);
                PlayView playView = this.a.c;
                if (playView != null) {
                    playView.f13664m.start();
                }
            }
        });
        TimonTransmit.android_animation_Animator_addListener(this.b, new AnimatorListenerAdapter() { // from class: X.04Ab
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                AnimatorSet animatorSet = this.a.a;
                if (animatorSet != null) {
                    animatorSet.start();
                }
            }
        });
    }
}
