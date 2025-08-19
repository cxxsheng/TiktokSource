package com.ss.android.ugc.jingxuan.preview.video;

import X.C0XNL;
import Y.AUListenerS190S0100000_2;
import Y.AUListenerS192S0100000_4;
import Y.AUListenerS213S0100000_29;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes24.dex */
public final class ExpandableButtonView extends FrameLayout {
    public final LinearLayout a;
    public final FrameLayout b;
    public Button c;
    public final ImageView d;
    public final Button[] e;
    public boolean f;
    public int g;

    public final void setExpanded(boolean z) {
    }

    public final Button getButtonCollapsed() {
        return this.c;
    }

    public final Button[] getButtons() {
        return this.e;
    }

    public final int getSelectedIndex() {
        return this.g;
    }

    public final void LIZ() {
        for (Button button : this.e) {
            button.getLayoutParams().width = UtilityKotlinExtentionsKt.getDpInt(44);
            button.setBackground(ContextCompat.getDrawable(button.getContext(), R.drawable.__res_0x7f080d7f));
            button.setTextColor(-1);
        }
    }

    public final void LIZJ() {
        int i = this.g;
        if (i != -1) {
            Button button = this.e[i];
            button.getLayoutParams().width = UtilityKotlinExtentionsKt.getDpInt(46);
            button.setBackground(ContextCompat.getDrawable(button.getContext(), R.drawable.__res_0x7f080d7e));
            button.setTextColor(ViewCompat.MEASURED_STATE_MASK);
            this.c.setText(this.e[this.g].getText());
        }
    }

    public final void LIZIZ() {
        final ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(getWidth(), UtilityKotlinExtentionsKt.getDpInt(68));
        valueAnimatorOfInt.addUpdateListener(new AUListenerS192S0100000_4(this, 201));
        valueAnimatorOfInt.setDuration(200L);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(150L);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS213S0100000_29(this, 120));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0lSh
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.getButtonCollapsed().setClickable(true);
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.getButtonCollapsed().setClickable(false);
                this.a.getButtonCollapsed().setAlpha(0.0f);
                this.a.getButtonCollapsed().setVisibility(0);
            }
        });
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat2.setDuration(150L);
        for (final Button button : this.e) {
            button.setAlpha(0.0f);
            valueAnimatorOfFloat2.addUpdateListener(new AUListenerS190S0100000_2(button, 44));
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat2, new Animator.AnimatorListener() { // from class: X.0lSf
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    button.setVisibility(8);
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    button.setClickable(false);
                    Handler handler = this.getHandler();
                    final ValueAnimator valueAnimator = valueAnimatorOfInt;
                    handler.postDelayed(new Runnable() { // from class: X.0lJK
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            valueAnimator.start();
                        }
                    }, 100L);
                }
            });
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(valueAnimatorOfFloat2, valueAnimatorOfFloat);
        animatorSet.start();
    }

    public final void setFirstTimeExpand(boolean z) {
        this.f = z;
    }

    public final void setSelectedIndex(int i) {
        this.g = i;
    }

    public final void setButtonCollapsed(Button button) {
        Intrinsics.checkNotNullParameter(button, "<set-?>");
        this.c = button;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.jin1.pre2.vi.ExpandableButtonView", "com_ss_android_ugc_jingxuan_preview_video_ExpandableButtonView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExpandableButtonView(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Button[] buttonArr = new Button[5];
        int i = 0;
        do {
            buttonArr[i] = new Button(context);
            i++;
        } while (i < 5);
        this.e = buttonArr;
        this.f = true;
        this.g = -1;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2103, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.bpb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ct__res_0x7f0a16c0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ct_);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.c = (Button) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ey4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.d = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        String[] strArr = {"0.75x", "1.0x", "1.5x", "2.0x", "3.0x"};
        int i2 = 0;
        do {
            Button button = this.e[i2];
            button.setVisibility(8);
            button.setTag(Integer.valueOf(i2));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(button, new FrameLayout.LayoutParams(UtilityKotlinExtentionsKt.getDpInt(44), UtilityKotlinExtentionsKt.getDpInt(28)));
            button.setTextSize(1, 13.0f);
            button.setPadding(0, 0, 0, 0);
            button.setBackground(ContextCompat.getDrawable(context, R.drawable.__res_0x7f080d7f));
            this.a.addView(button);
            button.setAllCaps(false);
            this.e[i2].setText(strArr[i2]);
            i2++;
        } while (i2 < 5);
        LIZ();
    }
}
