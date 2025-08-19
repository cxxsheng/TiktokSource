package com.ss.android.ugc.aweme.im.business.chat.feature.input.old.bar;

import X.C0XNL;
import X.C1707880uR5;
import Y.AUListenerS0S0100002_1;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.bar.InputSendBtnView;
import com.ss.android.ugc.aweme.im.sdk.widget.AutoRTLImageView;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes12.dex */
public final class InputSendBtnView extends AutoRTLImageView {
    public static final /* synthetic */ int i = 0;
    public View a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final ValueAnimator f;
    public final ValueAnimator g;
    public float h;

    public final void setInputPanelParams(InputPanelParams inputPanelParams) {
        Intrinsics.checkNotNullParameter(inputPanelParams, "inputPanelParams");
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    public final void setPlaceHolder(View view) {
        this.a = view;
    }

    @Override // android.widget.ImageView, android.view.View
    public void setVisibility(int i2) {
        super.setVisibility(i2);
        View view = this.a;
        if (view != null) {
            view.setVisibility(i2);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.widget.AutoRTLImageView, androidx.appcompat.widget.AppCompatImageView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.inp.old3.bar6.InputSendBtnView", "com_ss_android_ugc_aweme_im_business_chat_feature_input_old_bar_InputSendBtnView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InputSendBtnView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void LJ(final Function0 afterAnimation, boolean z) {
        float f;
        float f2;
        Intrinsics.checkNotNullParameter(afterAnimation, "afterAnimation");
        if (this.f.isRunning()) {
            this.f.end();
        }
        if (!this.g.isRunning() && getVisibility() != 8) {
            if (z) {
                f = this.b;
                f2 = this.c;
            } else {
                f = this.d;
                f2 = this.e;
            }
            getAlpha();
            ValueAnimator valueAnimator = this.g;
            valueAnimator.setDuration(100L);
            valueAnimator.addUpdateListener(new AUListenerS0S0100002_1(f2, f, this, 2));
            Intrinsics.checkNotNull(valueAnimator);
            TimonTransmit.android_animation_Animator_addListener(valueAnimator, new Animator.AnimatorListener() { // from class: X.04Eh
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                    C1707880uR5.LIZLLL(this.a);
                    afterAnimation.invoke();
                }
            });
            this.g.start();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InputSendBtnView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = UIUtils.dip2Px(context, 48.0f);
        this.c = UIUtils.dip2Px(context, 66.0f);
        this.d = UIUtils.dip2Px(context, 44.0f);
        this.e = UIUtils.dip2Px(context, 62.0f);
        UIUtils.dip2Px(context, 104.0f);
        this.f = ObjectAnimator.ofFloat(0.0f, 1.0f);
        this.g = ObjectAnimator.ofFloat(0.0f, 1.0f);
        this.h = 1.0f;
    }

    public final void LIZJ(boolean z, boolean z2, boolean z3) {
        float f;
        float f2;
        float f3;
        int i2;
        if (this.g.isRunning()) {
            this.g.end();
        }
        if (z) {
            f = this.b;
            f2 = this.c;
        } else {
            f = this.d;
            f2 = this.e;
        }
        if (z2) {
            f3 = 1.0f;
        } else {
            f3 = 0.5f;
        }
        this.h = f3;
        if (!this.f.isRunning()) {
            if (getVisibility() == 0) {
                ViewGroup.LayoutParams layoutParams = getLayoutParams();
                if (layoutParams != null) {
                    i2 = layoutParams.width;
                } else {
                    i2 = 0;
                }
                if (i2 == ((int) f2)) {
                    return;
                }
            }
            C1707880uR5.LJFF(this);
            if (!z3) {
                getLayoutParams().width = (int) f2;
                return;
            }
            ValueAnimator valueAnimator = this.f;
            valueAnimator.setDuration(150L);
            valueAnimator.addUpdateListener(new AUListenerS0S0100002_1(f, f2, this, 1));
            Intrinsics.checkNotNull(valueAnimator);
            TimonTransmit.android_animation_Animator_addListener(valueAnimator, new Animator.AnimatorListener() { // from class: X.04Eg
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                    InputSendBtnView inputSendBtnView = this.a;
                    if (inputSendBtnView.h == 1.0f) {
                        inputSendBtnView.setEnabled(true);
                    }
                }
            });
            this.f.start();
        }
    }
}
