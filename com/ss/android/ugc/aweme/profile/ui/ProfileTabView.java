package com.ss.android.ugc.aweme.profile.ui;

import X.C0XNL;
import X.C10SN;
import X.C564520LyJ;
import X.C853980XVh;
import Y.AUListenerS205S0100000_20;
import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public class ProfileTabView extends RelativeLayout implements C10SN {
    public TextView a;
    public TextView b;
    public ImageView c;
    public ImageView d;
    public ImageView e;
    public int f;
    public int g;
    public boolean h;
    public boolean i;
    public ValueAnimator j;
    public ValueAnimator k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f11902m;

    @Override // X.C10SN
    public ImageView getQuickToTopView() {
        return this.d;
    }

    @Override // X.C10SN
    public ImageView getSortIcon() {
        return this.e;
    }

    @Override // X.C10SN
    public final void P0() {
        this.e.setVisibility(8);
    }

    @Override // X.C10SN
    public final void W0() {
        this.e.setVisibility(0);
    }

    @Override // X.C10SN
    public final boolean E() {
        if (this.d.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    @Override // X.C10SN
    public final void LJLJJLL() {
        if (this.f11902m) {
            this.c.setVisibility(8);
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.e, "rotation", 180.0f, 0.0f);
            objectAnimatorOfFloat.setDuration(200L);
            objectAnimatorOfFloat.start();
            this.f11902m = false;
        }
    }

    @Override // X.C10SN
    public final void LLJJLIIIJLLLLLLLZ() {
        if (!this.f11902m) {
            this.c.setVisibility(8);
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.e, "rotation", 0.0f, 180.0f);
            objectAnimatorOfFloat.setDuration(200L);
            objectAnimatorOfFloat.start();
            this.f11902m = true;
        }
    }

    public final void LIZ() {
        float f = getContext().getResources().getDisplayMetrics().density;
        this.f = (int) (8.0f * f);
        this.g = (int) (f * 3.0f);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.j = valueAnimatorOfFloat;
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS205S0100000_20(this, 76));
        this.j.setDuration(300L);
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.k = valueAnimatorOfFloat2;
        valueAnimatorOfFloat2.addUpdateListener(new AUListenerS205S0100000_20(this, 77));
        TimonTransmit.android_animation_Animator_addListener(this.k, new AnimatorListenerAdapter() { // from class: X.0XVi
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
        this.k.setDuration(300L);
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.text1);
        this.a = textView;
        C564520LyJ.LIZ(textView);
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, com.ss.android.ugc.aweme.R.id.ehv);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, com.ss.android.ugc.aweme.R.id.nc9);
        this.e = imageView;
        imageView.setPadding(PandaViewUtils.LJIIL(-5.0f), 0, PandaViewUtils.LJIIL(-5.0f), 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, com.ss.android.ugc.aweme.R.id.my__res_0x7f0a5729);
        this.c = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, com.ss.android.ugc.aweme.R.id.my__res_0x7f0a5728);
        this.d = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, com.ss.android.ugc.aweme.R.id.neq);
        this.c.setImageDrawable(C853980XVh.LIZ.LIZ(getContext()));
    }

    public void setAnimationEnabled(boolean z) {
        this.l = z;
    }

    public void setMyProfile(boolean z) {
        this.i = z;
    }

    public void setDescription(String str) {
        this.b.setText(str);
    }

    @Override // X.C10SN
    public void setText(String str) {
        this.a.setText(str);
    }

    public void setTextColor(int i) {
        this.a.setTextColor(i);
    }

    public ProfileTabView(Context context) {
        super(context);
        LIZ();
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

    private void setTitleLockStatusForAccessibility(TextView textView) {
        if (this.c.getVisibility() == 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append((Object) textView.getText());
            sb.append("，仅自己可见");
            textView.setContentDescription(StringBuilderCache.release(sb));
            return;
        }
        textView.setContentDescription(textView.getText());
    }

    public final void LIZIZ(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        float f = fFloatValue - 1.0f;
        this.a.setTranslationY(this.f * f);
        float f2 = 1.0f - fFloatValue;
        float f3 = 1.0f - (0.13f * f2);
        this.a.setScaleX(f3);
        this.a.setScaleY(f3);
        this.b.setTranslationY(f * (this.f - this.g));
        this.b.setAlpha(f2);
    }

    @Override // X.C10SN
    public final void Y0(boolean z) {
        int i;
        if (this.c != null) {
            this.h = z;
            if (isSelected() || !this.i) {
                ImageView imageView = this.c;
                if (z) {
                    i = 0;
                } else {
                    i = 8;
                }
                imageView.setVisibility(i);
            }
        }
        setTitleLockStatusForAccessibility(this.a);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.ProfileTabView", "com_ss_android_ugc_aweme_profile_ui_ProfileTabView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.C10SN
    public final boolean y8(boolean z) {
        if (E()) {
            return false;
        }
        this.d.clearAnimation();
        if (z) {
            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
            alphaAnimation.setDuration(300L);
            this.d.startAnimation(alphaAnimation);
        }
        this.d.setVisibility(0);
        return true;
    }

    @Override // X.C10SN
    public final void z8(boolean z) {
        if (!E()) {
            return;
        }
        this.d.clearAnimation();
        if (z) {
            AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
            alphaAnimation.setDuration(300L);
            alphaAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: X.0XVj
                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationRepeat(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationStart(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationEnd(Animation animation) {
                    ImageView imageView = this.a.d;
                    if (imageView != null) {
                        imageView.setVisibility(8);
                    }
                }
            });
            ImageView imageView = this.d;
            if (imageView != null) {
                imageView.startAnimation(alphaAnimation);
                return;
            }
            return;
        }
        ImageView imageView2 = this.d;
        if (imageView2 == null) {
            return;
        }
        imageView2.setVisibility(8);
    }

    @Override // android.view.View
    public void setSelected(boolean z) {
        ImageView imageView;
        ImageView imageView2;
        super.setSelected(z);
        this.j.cancel();
        this.k.cancel();
        int i = 8;
        if (z) {
            if (this.i && (imageView2 = this.c) != null) {
                if (this.h) {
                    i = 0;
                }
                imageView2.setVisibility(i);
                setTitleLockStatusForAccessibility(this.a);
            }
            if (this.l) {
                this.b.setVisibility(0);
                this.j.start();
                return;
            }
            return;
        }
        if (this.i && (imageView = this.c) != null) {
            imageView.setVisibility(8);
            setTitleLockStatusForAccessibility(this.a);
        }
        if (!this.l) {
            return;
        }
        this.k.start();
    }

    public ProfileTabView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        LIZ();
    }
}
