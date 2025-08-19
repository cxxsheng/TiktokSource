package com.bytedance.android.livesdk.utils.animate.frame;

import X.AbstractC1635360sY7;
import X.C1635380sY9;
import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.os.Build;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class ValueFrameAnimator extends ValueAnimator {
    public static final /* synthetic */ int q = 0;
    public final float[] a;
    public final Function1<Float, Object> b;
    public final ArrayList<C1635380sY9> c;
    public FractionFrameAnimator d;
    public String e;
    public long f;
    public long g;
    public Object h;
    public TimeInterpolator i;
    public TypeEvaluator<Object> j;
    public final ArrayList<ValueAnimator.AnimatorUpdateListener> k;
    public final Function1<Float, Unit> l;

    /* renamed from: m, reason: collision with root package name */
    public final Function0<Unit> f6916m;
    public final Function0<Unit> n;
    public final Function0<Unit> o;
    public final Function0<Unit> p;

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final void pause() {
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final void resume() {
    }

    @Override // android.animation.ValueAnimator
    public final void reverse() {
    }

    @Override // android.animation.ValueAnimator
    public final Object getAnimatedValue() {
        return this.h;
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final long getDuration() {
        return this.g;
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final TimeInterpolator getInterpolator() {
        return this.i;
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final long getStartDelay() {
        return this.f;
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final void cancel() {
        FractionFrameAnimator fractionFrameAnimator = this.d;
        if (fractionFrameAnimator != null) {
            fractionFrameAnimator.cancel();
        }
    }

    @Override // android.animation.ValueAnimator
    public final void removeAllUpdateListeners() {
        this.k.clear();
    }

    @Override // android.animation.ValueAnimator
    public final float getAnimatedFraction() {
        FractionFrameAnimator fractionFrameAnimator = this.d;
        if (fractionFrameAnimator != null) {
            return fractionFrameAnimator.LJIJI;
        }
        return 0.0f;
    }

    @Override // android.animation.Animator
    public final boolean isPaused() {
        FractionFrameAnimator fractionFrameAnimator = this.d;
        if (fractionFrameAnimator != null) {
            return fractionFrameAnimator.LJIILIIL;
        }
        return false;
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final boolean isRunning() {
        FractionFrameAnimator fractionFrameAnimator = this.d;
        if (fractionFrameAnimator == null || fractionFrameAnimator.LJII == null) {
            return false;
        }
        return true;
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final void start() {
        boolean z;
        int i = (int) ((this.g / 1000) * 60);
        int repeatCount = getRepeatCount();
        if (repeatCount <= 0 && repeatCount != -1) {
            z = false;
        } else {
            z = true;
        }
        FractionFrameAnimator fractionFrameAnimator = new FractionFrameAnimator(this.e, i, this.g, z, repeatCount, this.f, new ALambdaS916S0100000_32(this, 970), this.f6916m, this.n, this.o, this.p);
        this.d = fractionFrameAnimator;
        fractionFrameAnimator.start();
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final Animator setDuration(long j) {
        this.g = j;
        return this;
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final void setInterpolator(TimeInterpolator timeInterpolator) {
        this.i = timeInterpolator;
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final void setStartDelay(long j) {
        this.f = j;
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final ValueAnimator setDuration(long j) {
        this.g = j;
        return this;
    }

    @Override // android.animation.ValueAnimator
    public final void setEvaluator(TypeEvaluator<?> typeEvaluator) {
        if (typeEvaluator == null) {
            return;
        }
        this.j = typeEvaluator;
    }

    @Override // android.animation.ValueAnimator
    public final void addUpdateListener(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        if (animatorUpdateListener == null) {
            return;
        }
        this.k.add(animatorUpdateListener);
    }

    @Override // android.animation.ValueAnimator
    public final Object getAnimatedValue(String str) {
        Object animatedValue = super.getAnimatedValue(str);
        Intrinsics.checkNotNullExpressionValue(animatedValue, "getAnimatedValue(...)");
        return animatedValue;
    }

    @Override // android.animation.ValueAnimator
    public final void removeUpdateListener(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        if (animatorUpdateListener == null) {
            return;
        }
        this.k.remove(animatorUpdateListener);
    }

    /* loaded from: classes.dex */
    public static final class Companion {
        @JvmStatic
        public static ValueFrameAnimator LIZ(float... values) {
            Intrinsics.checkNotNullParameter(values, "values");
            return new ValueFrameAnimator(values, (AnonymousClass1) new Function1<Float, Float>() { // from class: com.bytedance.android.livesdk.utils.animate.frame.ValueFrameAnimator.1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Float invoke(Float f) {
                    return Float.valueOf(f.floatValue());
                }
            });
        }

        @JvmStatic
        public static ValueFrameAnimator LIZIZ(int... values) {
            Intrinsics.checkNotNullParameter(values, "values");
            int length = values.length;
            float[] fArr = new float[length];
            for (int i = 0; i < length; i++) {
                fArr[i] = values[i];
            }
            return new ValueFrameAnimator(fArr, (ValueFrameAnimator$Companion$ofInt$1) new Function1<Float, Object>() { // from class: com.bytedance.android.livesdk.utils.animate.frame.ValueFrameAnimator$Companion$ofInt$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Float f) {
                    return Integer.valueOf((int) f.floatValue());
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ValueFrameAnimator(float[] fArr, Function1<? super Float, ? extends Object> function1) {
        this.a = fArr;
        this.b = function1;
        this.c = new ArrayList<>(fArr.length);
        int length = fArr.length - 1;
        float f = 1.0f / length;
        int i = 0;
        while (i < length) {
            float[] fArr2 = this.a;
            int i2 = i + 1;
            this.c.add(new C1635380sY9(this, fArr2[i], fArr2[i2], i * f, i2 * f));
            i = i2;
        }
        this.e = "ValueFrameAnimator";
        this.g = 1000L;
        this.k = new ArrayList<>();
        this.l = new ALambdaS916S0100000_32(this, 971);
        this.f6916m = new Function0<Unit>() { // from class: com.bytedance.android.livesdk.utils.animate.frame.ValueFrameAnimator$onAnimateStartListener$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                ArrayList<Animator.AnimatorListener> listeners = this.this$0.getListeners();
                if (listeners != null) {
                    ValueFrameAnimator valueFrameAnimator = this.this$0;
                    Iterator<Animator.AnimatorListener> it = listeners.iterator();
                    while (it.hasNext()) {
                        Animator.AnimatorListener next = it.next();
                        if (Build.VERSION.SDK_INT >= 26) {
                            valueFrameAnimator.getClass();
                            next.onAnimationStart(valueFrameAnimator, false);
                        } else {
                            next.onAnimationStart(valueFrameAnimator);
                        }
                    }
                }
                return Unit.INSTANCE;
            }
        };
        this.n = new Function0<Unit>() { // from class: com.bytedance.android.livesdk.utils.animate.frame.ValueFrameAnimator$onAnimateEndListener$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                ArrayList<Animator.AnimatorListener> listeners = this.this$0.getListeners();
                if (listeners != null) {
                    ValueFrameAnimator valueFrameAnimator = this.this$0;
                    Iterator<Animator.AnimatorListener> it = listeners.iterator();
                    while (it.hasNext()) {
                        Animator.AnimatorListener next = it.next();
                        if (Build.VERSION.SDK_INT >= 26) {
                            valueFrameAnimator.getClass();
                            next.onAnimationEnd(valueFrameAnimator, false);
                        } else {
                            next.onAnimationEnd(valueFrameAnimator);
                        }
                    }
                }
                return Unit.INSTANCE;
            }
        };
        this.o = new ALambdaS863S0100000_32(this, 376);
        this.p = new ALambdaS863S0100000_32(this, 375);
    }

    public static final class FractionFrameAnimator extends AbstractC1635360sY7 {
        public final Function1<Float, Unit> LJIILJJIL;
        public final Function0<Unit> LJIILL;
        public final Function0<Unit> LJIILLIIL;
        public final Function0<Unit> LJIIZILJ;
        public final Function0<Unit> LJIJ;
        public float LJIJI;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public FractionFrameAnimator(String name, int i, long j, boolean z, int i2, long j2, Function1<? super Float, Unit> onAnimateFractionUpdatedListener, Function0<Unit> onAnimateStartListener, Function0<Unit> onAnimateEndListener, Function0<Unit> function0, Function0<Unit> function02) {
            super(name, i, j, j2, z, i2);
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(onAnimateFractionUpdatedListener, "onAnimateFractionUpdatedListener");
            Intrinsics.checkNotNullParameter(onAnimateStartListener, "onAnimateStartListener");
            Intrinsics.checkNotNullParameter(onAnimateEndListener, "onAnimateEndListener");
            this.LJIILJJIL = onAnimateFractionUpdatedListener;
            this.LJIILL = onAnimateStartListener;
            this.LJIILLIIL = onAnimateEndListener;
            this.LJIIZILJ = function0;
            this.LJIJ = function02;
        }
    }
}
