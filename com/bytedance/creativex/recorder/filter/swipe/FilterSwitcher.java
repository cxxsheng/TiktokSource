package com.bytedance.creativex.recorder.filter.swipe;

import X.C0R26;
import X.InterfaceC689130Qto;
import Y.AUListenerS201S0100000_16;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.animation.DecelerateInterpolator;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS28S0100001_16;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes9.dex */
public final class FilterSwitcher implements InterfaceC689130Qto {
    public ValueAnimator LIZ;
    public C0R26 LIZIZ;
    public boolean LIZJ;

    @Override // X.InterfaceC689130Qto
    public final void destroy() {
        ValueAnimator valueAnimator = this.LIZ;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.LIZ = null;
    }

    @Override // X.InterfaceC689130Qto
    public final void LIZ(C0R26 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZIZ = callback;
    }

    @Override // X.InterfaceC689130Qto
    public final void LIZIZ(float f) {
        ALambdaS28S0100001_16 aLambdaS28S0100001_16 = new ALambdaS28S0100001_16(this, f, 0);
        if (!this.LIZJ) {
            aLambdaS28S0100001_16.invoke();
        }
    }

    @Override // X.InterfaceC689130Qto
    public final void LIZJ(final float f, final float f2, final int i) {
        Function0<Unit> function0 = new Function0<Unit>() { // from class: com.bytedance.creativex.recorder.filter.swipe.FilterSwitcher$switch$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                boolean z;
                float f3;
                ValueAnimator valueAnimatorOfFloat;
                final SwitchType switchType;
                float fAbs;
                final FilterSwitcher filterSwitcher = this.this$0;
                float f4 = f;
                float f5 = f2;
                int i2 = i;
                filterSwitcher.getClass();
                if (Math.signum(f5) == Math.signum(f4)) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    valueAnimatorOfFloat = ValueAnimator.ofFloat(f5, 0.0f);
                    Intrinsics.checkNotNull(valueAnimatorOfFloat);
                    switchType = SwitchType.NONE;
                    fAbs = i2 * Math.abs(f5);
                } else {
                    float[] fArr = new float[2];
                    fArr[0] = f5;
                    if (f4 >= 1.0E-5f) {
                        f3 = -1.0f;
                    } else {
                        f3 = 1.0f;
                    }
                    fArr[1] = f3;
                    valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
                    Intrinsics.checkNotNull(valueAnimatorOfFloat);
                    if (f4 >= 1.0E-5f) {
                        switchType = SwitchType.LEFT;
                    } else {
                        switchType = SwitchType.RIGHT;
                    }
                    fAbs = i2 * (1 - Math.abs(f5));
                }
                long jMin = Math.min((long) (((long) fAbs) / ((Math.abs(f4) / 1000) / 2)), 400L);
                valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
                valueAnimatorOfFloat.setDuration(jMin);
                valueAnimatorOfFloat.addUpdateListener(new AUListenerS201S0100000_16(filterSwitcher, 5));
                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0R25
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        filterSwitcher.LIZJ = true;
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        C0R26 c0r26 = filterSwitcher.LIZIZ;
                        if (c0r26 != null) {
                            c0r26.LIZIZ(switchType);
                        }
                        filterSwitcher.LIZJ = false;
                    }
                });
                valueAnimatorOfFloat.start();
                filterSwitcher.LIZ = valueAnimatorOfFloat;
                return Unit.INSTANCE;
            }
        };
        if (!this.LIZJ) {
            function0.invoke();
        }
    }
}
