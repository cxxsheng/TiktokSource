package com.ss.android.ugc.aweme.shortvideo.ui.common.floatmanager.floatgroup;

import X.AbstractC2347721GoR;
import X.C046T;
import X.C2335081GLv;
import X.C2347731GoS;
import X.C759140TjR;
import X.InterfaceC2347751GoU;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.shortvideo.ui.common.floatmanager.child.FloatableChild;
import com.ss.android.ugc.aweme.shortvideo.ui.common.floatmanager.floatgroup.FloatableFloatGroup;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS576S0200000_51;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes48.dex */
public final class FloatableFloatGroup extends AbstractC2347721GoR {
    public final FloatableChild LIZIZ;
    public final C2347731GoS LIZJ;
    public final InterfaceC2347751GoU LIZLLL;
    public View LJ;
    public final int[] LJFF;
    public Animator LJI;

    public final void LIZLLL() {
        LIZIZ(new ALambdaS882S0100000_51(this, 322));
    }

    public final void LJFF(C2335081GLv floatArea) {
        Intrinsics.checkNotNullParameter(floatArea, "floatArea");
        LIZIZ(new ALambdaS576S0200000_51(this, floatArea, 68));
    }

    public final void LJI(C2335081GLv floatArea) {
        Intrinsics.checkNotNullParameter(floatArea, "floatArea");
        LIZIZ(new ALambdaS576S0200000_51(this, floatArea, 69));
    }

    public static void LJ(View view, int[] iArr) {
        iArr[0] = view.getWidth();
        int height = view.getHeight();
        iArr[1] = height;
        if (iArr[0] <= 0 || height <= 0) {
            view.measure(-1, -1);
            iArr[0] = view.getMeasuredWidth();
            iArr[1] = view.getMeasuredHeight();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatableFloatGroup(FloatableChild floatableChild, C046T floatableContainer, C2347731GoS config, C759140TjR c759140TjR) {
        super(floatableContainer);
        Intrinsics.checkNotNullParameter(floatableChild, "floatableChild");
        Intrinsics.checkNotNullParameter(floatableContainer, "floatableContainer");
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZIZ = floatableChild;
        this.LIZJ = config;
        this.LIZLLL = c759140TjR;
        this.LJFF = new int[2];
    }

    public final void LIZJ(final View view, C2335081GLv c2335081GLv, long j, TimeInterpolator timeInterpolator, final Function0<Unit> function0) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        final ViewGroup.MarginLayoutParams marginLayoutParams2;
        Animator animator = this.LJI;
        if (animator != null) {
            animator.cancel();
        }
        final C2335081GLv c2335081GLvLIZ = LIZ(c2335081GLv);
        if (j > 0) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                final int i = marginLayoutParams2.width;
                final int i2 = marginLayoutParams2.height;
                final int i3 = marginLayoutParams2.leftMargin;
                final int i4 = marginLayoutParams2.topMargin;
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.1GoP
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        Object animatedValue = it.getAnimatedValue();
                        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                        float fFloatValue = ((Float) animatedValue).floatValue();
                        ViewGroup.MarginLayoutParams marginLayoutParams3 = marginLayoutParams2;
                        FloatableFloatGroup floatableFloatGroup = this;
                        int i5 = i;
                        int i6 = c2335081GLvLIZ.LIZJ;
                        floatableFloatGroup.getClass();
                        marginLayoutParams3.width = (int) (((i6 - i5) * fFloatValue) + i5);
                        ViewGroup.MarginLayoutParams marginLayoutParams4 = marginLayoutParams2;
                        FloatableFloatGroup floatableFloatGroup2 = this;
                        int i7 = i2;
                        int i8 = c2335081GLvLIZ.LIZLLL;
                        floatableFloatGroup2.getClass();
                        marginLayoutParams4.height = (int) (((i8 - i7) * fFloatValue) + i7);
                        ViewGroup.MarginLayoutParams marginLayoutParams5 = marginLayoutParams2;
                        FloatableFloatGroup floatableFloatGroup3 = this;
                        int i9 = i3;
                        int i10 = c2335081GLvLIZ.LIZ;
                        floatableFloatGroup3.getClass();
                        marginLayoutParams5.leftMargin = (int) (((i10 - i9) * fFloatValue) + i9);
                        ViewGroup.MarginLayoutParams marginLayoutParams6 = marginLayoutParams2;
                        FloatableFloatGroup floatableFloatGroup4 = this;
                        int i11 = i4;
                        int i12 = c2335081GLvLIZ.LIZIZ;
                        floatableFloatGroup4.getClass();
                        marginLayoutParams6.topMargin = (int) (((i12 - i11) * fFloatValue) + i11);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams2);
                    }
                });
                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.1GoQ
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        this.a.LJI = null;
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        this.a.LJI = null;
                        Function0<Unit> function02 = function0;
                        if (function02 != null) {
                            function02.invoke();
                        }
                    }
                });
                valueAnimatorOfFloat.setDuration(j);
                valueAnimatorOfFloat.setInterpolator(timeInterpolator);
                valueAnimatorOfFloat.start();
                this.LJI = valueAnimatorOfFloat;
                return;
            }
            return;
        }
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
            marginLayoutParams.width = c2335081GLvLIZ.LIZJ;
            marginLayoutParams.height = c2335081GLvLIZ.LIZLLL;
            marginLayoutParams.leftMargin = c2335081GLvLIZ.LIZ;
            marginLayoutParams.topMargin = c2335081GLvLIZ.LIZIZ;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
            if (function0 == null) {
                return;
            }
            function0.invoke();
        }
    }
}
