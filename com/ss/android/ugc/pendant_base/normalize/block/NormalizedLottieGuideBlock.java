package com.ss.android.ugc.pendant_base.normalize.block;

import X.AbstractC1130440fPj;
import X.C1133210fUC;
import X.C1133220fUD;
import X.InterfaceC1136760fZv;
import Y.AUListenerS210S0100000_25;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ug_common.lottie.RemoteLottieView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.ALambdaS17S0410000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes19.dex */
public final class NormalizedLottieGuideBlock extends AbstractC1130440fPj {
    public View c;
    public RemoteLottieView d;
    public DuxImageView e;
    public String f;
    public Animator g;
    public Animator h;
    public float i;

    public final void LJJJZ() {
        ViewGroup.LayoutParams layoutParams;
        View view = this.c;
        if (view != null && (layoutParams = view.getLayoutParams()) != null) {
            layoutParams.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, MathKt__MathJVMKt.roundToInt(this.i * 48.0d), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            layoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, MathKt__MathJVMKt.roundToInt(this.i * 48.0d), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            View view2 = this.c;
            if (view2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams);
            }
        }
    }

    public final void LJJIJL(Integer num) {
        int iIntValue;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = R.drawable.__res_0x7f084e2c;
        }
        DuxImageView duxImageView = this.e;
        if (duxImageView != null) {
            duxImageView.setImageResource(iIntValue);
        }
        DuxImageView duxImageView2 = this.e;
        if (duxImageView2 != null) {
            duxImageView2.setVisibility(0);
        }
        RemoteLottieView remoteLottieView = this.d;
        if (remoteLottieView != null) {
            remoteLottieView.setVisibility(8);
        }
    }

    @Override // X.AbstractC1130440fPj
    public final View LIZLLL(ViewGroup parentView) throws Throwable {
        RemoteLottieView remoteLottieView;
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parentView.getContext()), R.layout.__res_0x7f0d2796, parentView, false);
        this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        DuxImageView duxImageView = null;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            remoteLottieView = (RemoteLottieView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.sam);
        } else {
            remoteLottieView = null;
        }
        this.d = remoteLottieView;
        View view = this.c;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.p9p);
        }
        View view2 = this.c;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.p8w);
        }
        View view3 = this.c;
        if (view3 != null) {
            duxImageView = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.sal);
        }
        this.e = duxImageView;
        LJJJZ();
        return this.c;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NormalizedLottieGuideBlock(ViewGroup pendant, InterfaceC1136760fZv bContext) {
        super(pendant, bContext);
        Intrinsics.checkNotNullParameter(pendant, "pendant");
        Intrinsics.checkNotNullParameter(bContext, "bContext");
        this.i = 1.0f;
    }

    public final void LLLLLLLZIL(C1133220fUD c1133220fUD, boolean z, boolean z2) {
        C1133210fUC c1133210fUC;
        Integer num;
        if (c1133220fUD != null) {
            c1133210fUC = c1133220fUD.LIZ;
        } else {
            c1133210fUC = null;
        }
        RemoteLottieView remoteLottieView = this.d;
        if (c1133210fUC != null && c1133210fUC.LIZ()) {
            if (!Intrinsics.areEqual(this.f, c1133210fUC.LIZIZ())) {
                this.f = c1133210fUC.LIZIZ();
                if (remoteLottieView != null) {
                    RemoteLottieView.LIZJ(remoteLottieView, "normalized_guide_lottie", c1133210fUC, new ALambdaS17S0410000_25(this, c1133210fUC, z, remoteLottieView, c1133220fUD, 1));
                } else {
                    this.f = null;
                    LJJIJL(c1133220fUD.LIZIZ);
                }
            }
        } else {
            if (c1133220fUD != null) {
                num = c1133220fUD.LIZIZ;
            } else {
                num = null;
            }
            LJJIJL(num);
        }
        View view = this.c;
        if (view != null && view.getVisibility() == 0) {
            return;
        }
        if (z && z2) {
            Animator animator = this.g;
            if (animator != null) {
                animator.cancel();
            }
            Animator animator2 = this.h;
            if (animator2 != null) {
                animator2.cancel();
            }
            this.g = null;
            this.h = null;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS210S0100000_25(this, 27));
            valueAnimatorOfFloat.setDuration(167L);
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.01f);
            valueAnimatorOfFloat2.addUpdateListener(new AUListenerS210S0100000_25(this, 28));
            valueAnimatorOfFloat2.setDuration(167L);
            valueAnimatorOfFloat2.setInterpolator(PathInterpolatorCompat.create(0.17f, 0.17f, 0.2f, 1.0f));
            ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(1.01f, 1.0f);
            valueAnimatorOfFloat3.addUpdateListener(new AUListenerS210S0100000_25(this, 29));
            valueAnimatorOfFloat3.setDuration(167L);
            valueAnimatorOfFloat3.setInterpolator(PathInterpolatorCompat.create(0.8f, 0.0f, 0.67f, 1.0f));
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playSequentially(valueAnimatorOfFloat2, valueAnimatorOfFloat3);
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSet2.playTogether(valueAnimatorOfFloat, animatorSet);
            TimonTransmit.android_animation_Animator_addListener(animatorSet2, new AnimatorListenerAdapter() { // from class: X.0fXa
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    View view2 = this.a.c;
                    if (view2 != null) {
                        view2.setVisibility(0);
                    }
                }
            });
            animatorSet2.start();
            this.g = animatorSet2;
            return;
        }
        View view2 = this.c;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        View view3 = this.c;
        if (view3 != null) {
            view3.setAlpha(1.0f);
        }
        View view4 = this.c;
        if (view4 != null) {
            view4.setScaleX(1.0f);
        }
        View view5 = this.c;
        if (view5 == null) {
            return;
        }
        view5.setScaleY(1.0f);
    }
}
