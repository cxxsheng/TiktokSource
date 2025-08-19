package com.ss.android.ugc.aweme.feedliveshare.screen.widget;

import X.C0XNL;
import Y.AUListenerS193S0100000_6;
import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import t.TimonTransmit;

/* loaded from: classes52.dex */
public class FlsProfileTabView extends RelativeLayout {
    public TextView a;
    public TextView b;
    public ImageView c;
    public ImageView d;
    public int e;
    public int f;
    public ValueAnimator g;
    public ValueAnimator h;
    public boolean i;

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.a = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.text1);
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, com.ss.android.ugc.aweme.R.id.ehv);
        this.c = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, com.ss.android.ugc.aweme.R.id.my__res_0x7f0a5729);
        this.d = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, com.ss.android.ugc.aweme.R.id.my__res_0x7f0a5728);
    }

    public void setAnimationEnabled(boolean z) {
        this.i = z;
    }

    public void setDescription(String str) {
        TextView textView = this.b;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public void setText(String str) {
        this.a.setText(str);
    }

    public void setTextColor(int i) {
        this.a.setTextColor(i);
    }

    public void setDrawableLeft(Drawable drawable) {
        this.a.setCompoundDrawables(drawable, null, null, null);
        this.a.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, (Drawable) null, (Drawable) null, (Drawable) null);
        this.a.setCompoundDrawablePadding((int) UIUtils.dip2Px(getContext(), 3.5f));
    }

    public void setDrawableRight(Drawable drawable) {
        this.a.setCompoundDrawables(null, null, drawable, null);
        this.a.setCompoundDrawablesRelativeWithIntrinsicBounds((Drawable) null, (Drawable) null, drawable, (Drawable) null);
        this.a.setCompoundDrawablePadding((int) UIUtils.dip2Px(getContext(), 3.5f));
    }

    public final void LIZ(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        float f = fFloatValue - 1.0f;
        this.a.setTranslationY(this.e * f);
        float f2 = 1.0f - fFloatValue;
        float f3 = 1.0f - (0.13f * f2);
        this.a.setScaleX(f3);
        this.a.setScaleY(f3);
        TextView textView = this.b;
        if (textView != null) {
            textView.setTranslationY(f * (this.e - this.f));
            this.b.setAlpha(f2);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fee4.scr1.w.FlsProfileTabView", "com_ss_android_ugc_aweme_feedliveshare_screen_widget_FlsProfileTabView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public void setSelected(boolean z) {
        super.setSelected(z);
        this.g.cancel();
        this.h.cancel();
        if (z) {
            if (this.i) {
                TextView textView = this.b;
                if (textView != null) {
                    textView.setVisibility(0);
                }
                this.g.start();
                return;
            }
            return;
        }
        if (!this.i) {
            return;
        }
        this.h.start();
    }

    public FlsProfileTabView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        float f = getContext().getResources().getDisplayMetrics().density;
        this.e = (int) (8.0f * f);
        this.f = (int) (f * 3.0f);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.g = valueAnimatorOfFloat;
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS193S0100000_6(this, 9));
        this.g.setDuration(300L);
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.h = valueAnimatorOfFloat2;
        valueAnimatorOfFloat2.addUpdateListener(new AUListenerS193S0100000_6(this, 10));
        TimonTransmit.android_animation_Animator_addListener(this.h, new AnimatorListenerAdapter() { // from class: X.0BPp
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                TextView textView = this.a.b;
                if (textView != null) {
                    textView.setVisibility(8);
                }
            }
        });
        this.h.setDuration(300L);
    }
}
