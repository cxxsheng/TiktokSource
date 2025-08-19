package com.bytedance.creativex.mediaimport.widget.gesture;

import X.C0QYP;
import X.C0QYW;
import X.C1FWL;
import Y.AUListenerS232S0100000_50;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.Matrix;
import android.graphics.Rect;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes47.dex */
public final class ScaleGestureLayout$animateAppear$1 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ ScaleGestureLayout a;
    public final /* synthetic */ Rect b;
    public final /* synthetic */ Rect c;
    public final /* synthetic */ C0QYW d;
    public final /* synthetic */ C0QYP e;
    public final /* synthetic */ float f = 0.0f;
    public final /* synthetic */ int[] g = null;

    public ScaleGestureLayout$animateAppear$1(ScaleGestureLayout scaleGestureLayout, Rect rect, Rect rect2, C0QYW c0qyw, C0QYP c0qyp) {
        this.a = scaleGestureLayout;
        this.b = rect;
        this.c = rect2;
        this.d = c0qyw;
        this.e = c0qyp;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zIsEmpty;
        boolean zIsEmpty2;
        boolean zIsEmpty3;
        Rect rect;
        Rect rect2 = this.a.o;
        if (rect2 != null) {
            zIsEmpty = rect2.isEmpty();
        } else {
            zIsEmpty = true;
        }
        Rect rect3 = this.b;
        if (rect3 != null) {
            zIsEmpty2 = rect3.isEmpty();
        } else {
            zIsEmpty2 = true;
        }
        Rect rect4 = this.c;
        if (rect4 != null) {
            zIsEmpty3 = rect4.isEmpty();
        } else {
            zIsEmpty3 = true;
        }
        if (!zIsEmpty && !zIsEmpty2 && !zIsEmpty3) {
            Rect rect5 = this.b;
            if (rect5 == null || (rect = this.c) == null) {
                return;
            }
            int[] iArr = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this.a, iArr);
            rect5.offset(-iArr[0], -iArr[1]);
            rect.offset(-iArr[0], -iArr[1]);
            Matrix matrix = new Matrix(C1FWL.LIZ(this.b, this.a.getWidth(), this.a.getHeight(), this.a.o, this.d));
            Matrix matrix2 = new Matrix();
            ScaleGestureLayout scaleGestureLayout = this.a;
            AnimatorSet animatorSetLIZIZ = C1FWL.LIZIZ(matrix, matrix2, scaleGestureLayout.o, this.e, new ALambdaS934S0100000_50(scaleGestureLayout, 66));
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            C0QYP c0qyp = this.e;
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS232S0100000_50(this.a, 2));
            valueAnimatorOfFloat.setDuration(c0qyp.LJII);
            valueAnimatorOfFloat.setInterpolator(c0qyp.LIZLLL);
            Rect rect6 = new Rect(this.b);
            int[] iArr2 = this.g;
            if (iArr2 != null) {
                if (iArr2.length == 4) {
                    rect6.left += iArr2[0];
                    rect6.top += iArr2[1];
                    rect6.right -= iArr2[2];
                    rect6.bottom -= iArr2[3];
                } else {
                    "maskInsetPixel length must equal 4".toString();
                    throw new IllegalArgumentException("maskInsetPixel length must equal 4");
                }
            }
            Animator animatorLIZIZ = this.a.LIZIZ(rect6, this.c, this.f, false);
            C0QYP c0qyp2 = this.e;
            animatorLIZIZ.setDuration(c0qyp2.LJI);
            animatorLIZIZ.setInterpolator(c0qyp2.LIZJ);
            this.a.v = new AnimatorSet();
            final ScaleGestureLayout scaleGestureLayout2 = this.a;
            AnimatorSet animatorSet = scaleGestureLayout2.v;
            if (animatorSet != null) {
                TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.1FW9
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        super.onAnimationEnd(animation);
                        scaleGestureLayout2.LJIIJJI();
                        scaleGestureLayout2.f7479m.reset();
                        ViewCompat.postInvalidateOnAnimation(scaleGestureLayout2);
                        scaleGestureLayout2.v = null;
                    }
                });
                animatorSet.playTogether(animatorSetLIZIZ, animatorLIZIZ, valueAnimatorOfFloat);
                animatorSet.setInterpolator(scaleGestureLayout2.B);
                animatorSet.setDuration(200L);
                animatorSet.start();
                return;
            }
            return;
        }
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat2.addUpdateListener(new AUListenerS232S0100000_50(this.a, 3));
        this.a.v = new AnimatorSet();
        final ScaleGestureLayout scaleGestureLayout3 = this.a;
        AnimatorSet animatorSet2 = scaleGestureLayout3.v;
        if (animatorSet2 != null) {
            TimonTransmit.android_animation_Animator_addListener(animatorSet2, new AnimatorListenerAdapter() { // from class: X.1FW8
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                    scaleGestureLayout3.v = null;
                }
            });
            animatorSet2.playTogether(valueAnimatorOfFloat2);
            animatorSet2.setInterpolator(scaleGestureLayout3.B);
            animatorSet2.setDuration(200L);
            animatorSet2.start();
        }
    }
}
