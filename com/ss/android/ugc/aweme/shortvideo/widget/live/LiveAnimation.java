package com.ss.android.ugc.aweme.shortvideo.widget.live;

import X.C1758600vkt;
import X.C2301661EwL;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.TypedValue;
import android.view.animation.LinearInterpolator;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.property.RecordLivePhotoShootButtonStyleA;
import com.ss.android.ugc.aweme.shortvideo.widget.live.LiveAnimation;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.AFLambdaS350S0000000_52;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes49.dex */
public final class LiveAnimation {
    public Function0<Unit> LIZ = AFLambdaS350S0000000_52.get$arr$(402);
    public Function0<Unit> LIZIZ = AFLambdaS350S0000000_52.get$arr$(401);
    public Function0<Unit> LIZJ = AFLambdaS350S0000000_52.get$arr$(400);
    public Function0<Unit> LIZLLL = AFLambdaS350S0000000_52.get$arr$(399);
    public final float[] LJ = new float[64];
    public final RectF LJFF = new RectF();
    public final AnimState$ChildProperty LJI = AnimState$ChildProperty.LiveRecordingV1;
    public final AnimState$ChildProperty LJII = AnimState$ChildProperty.LiveRecordingV2;
    public final AnimState$ChildProperty LJIIIIZZ = AnimState$ChildProperty.Other;
    public final AnimState$ChildProperty LJIIIZ = AnimState$ChildProperty.Live;
    public C2301661EwL LJIIJ = new C2301661EwL(0.0f, 0.0f, 0.0f, 31);
    public final C2301661EwL LJIIJJI = new C2301661EwL(0.0f, 0.0f, 0.0f, 31);
    public final Lazy LJIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(245));
    public final Lazy LJIILIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(863));
    public final Lazy LJIILJJIL = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(924));
    public final Lazy LJIILL = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(923));
    public final Lazy LJIILLIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 978));
    public final Lazy LJIIZILJ = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 271));

    public final Paint LJII() {
        return (Paint) this.LJIILIIL.getValue();
    }

    public final Paint LJIIIIZZ() {
        return (Paint) this.LJIILL.getValue();
    }

    public final Paint LJIIIZ() {
        return (Paint) this.LJIILJJIL.getValue();
    }

    public final AnimState$ChildProperty LJIIJ() {
        if (RecordLivePhotoShootButtonStyleA.LIZ()) {
            return this.LJI;
        }
        return this.LJII;
    }

    public LiveAnimation() {
        float fApplyDimension;
        float fApplyDimension2;
        Paint paintLJIIIZ = LJIIIZ();
        if (RecordLivePhotoShootButtonStyleA.LIZ()) {
            fApplyDimension = TypedValue.applyDimension(1, 4.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        } else {
            fApplyDimension = TypedValue.applyDimension(1, 2.5f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        }
        paintLJIIIZ.setStrokeWidth(fApplyDimension);
        Paint paintLJIIIIZZ = LJIIIIZZ();
        if (RecordLivePhotoShootButtonStyleA.LIZ()) {
            fApplyDimension2 = TypedValue.applyDimension(1, 4.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        } else {
            fApplyDimension2 = TypedValue.applyDimension(1, 2.5f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        }
        paintLJIIIIZZ.setStrokeWidth(fApplyDimension2);
    }

    public static void LJIILIIL(LiveAnimation liveAnimation, Function0 onAnimUpdate) {
        AFLambdaS350S0000000_52 onAnimEnd = AFLambdaS350S0000000_52.get$arr$(404);
        liveAnimation.getClass();
        Intrinsics.checkNotNullParameter(onAnimUpdate, "onAnimUpdate");
        Intrinsics.checkNotNullParameter(onAnimEnd, "onAnimEnd");
        liveAnimation.LIZ = onAnimUpdate;
        liveAnimation.LIZIZ = onAnimEnd;
        ((ValueAnimator) liveAnimation.LJIILLIIL.getValue()).start();
    }

    public final void LIZIZ(float f, float f2) {
        AnimState$ChildProperty animState$ChildProperty = this.LJI;
        C1758600vkt filledCircleProperty = animState$ChildProperty.getFilledCircleProperty();
        float f3 = 2;
        filledCircleProperty.LIZJ = (LJIIIIZZ().getStrokeWidth() / f3) + f;
        filledCircleProperty.LIZ = -1;
        filledCircleProperty.LIZIZ = 0.2f;
        C1758600vkt innerProgressBgRing = animState$ChildProperty.getInnerProgressBgRing();
        innerProgressBgRing.LIZJ = f;
        innerProgressBgRing.LIZLLL = LJIIIIZZ().getStrokeWidth();
        innerProgressBgRing.LIZ = -1;
        innerProgressBgRing.LIZIZ = 0.3f;
        C1758600vkt innerProgressRing = animState$ChildProperty.getInnerProgressRing();
        innerProgressRing.LIZJ = f;
        innerProgressRing.LIZLLL = LJIIIZ().getStrokeWidth();
        innerProgressRing.LIZ = -1;
        innerProgressRing.LIZIZ = 1.0f;
        AnimState$ChildProperty animState$ChildProperty2 = this.LJII;
        C1758600vkt circlePointsProperty = animState$ChildProperty2.getCirclePointsProperty();
        circlePointsProperty.LIZJ = f;
        circlePointsProperty.LIZIZ = 0.6f;
        circlePointsProperty.LIZLLL = LJII().getStrokeWidth();
        circlePointsProperty.LIZ = -1;
        C1758600vkt filledCircleProperty2 = animState$ChildProperty2.getFilledCircleProperty();
        filledCircleProperty2.LIZJ = f2;
        filledCircleProperty2.LIZ = -1;
        filledCircleProperty2.LIZIZ = 0.2f;
        C1758600vkt innerProgressBgRing2 = animState$ChildProperty2.getInnerProgressBgRing();
        innerProgressBgRing2.LIZJ = f2 - (LJIIIIZZ().getStrokeWidth() / f3);
        innerProgressBgRing2.LIZLLL = LJIIIIZZ().getStrokeWidth();
        innerProgressBgRing2.LIZ = -1;
        innerProgressBgRing2.LIZIZ = 0.3f;
        C1758600vkt innerProgressRing2 = animState$ChildProperty2.getInnerProgressRing();
        innerProgressRing2.LIZJ = f2 - (LJIIIZ().getStrokeWidth() / f3);
        innerProgressRing2.LIZLLL = LJIIIZ().getStrokeWidth();
        innerProgressRing2.LIZ = -1;
        innerProgressRing2.LIZIZ = 1.0f;
    }

    public final void LIZ(float f, float f2, float f3) {
        AnimState$ChildProperty animState$ChildProperty = this.LJIIIZ;
        C1758600vkt borderProperty = animState$ChildProperty.getBorderProperty();
        borderProperty.LIZJ = f2 - (f3 / 2);
        borderProperty.LIZLLL = f3;
        C1758600vkt circlePointsProperty = animState$ChildProperty.getCirclePointsProperty();
        circlePointsProperty.LIZJ = f;
        circlePointsProperty.LIZIZ = 1.0f;
        circlePointsProperty.LIZLLL = LJII().getStrokeWidth();
        circlePointsProperty.LIZ = -1;
        C1758600vkt filledCircleProperty = animState$ChildProperty.getFilledCircleProperty();
        filledCircleProperty.LIZJ = f2;
        filledCircleProperty.LIZ = -1;
        filledCircleProperty.LIZIZ = 1.0f;
    }

    public final void LIZJ(float f, float f2, float f3) {
        AnimState$ChildProperty animState$ChildProperty = this.LJIIIIZZ;
        C1758600vkt borderProperty = animState$ChildProperty.getBorderProperty();
        borderProperty.LIZJ = f;
        borderProperty.LIZLLL = f3;
        C1758600vkt circlePointsProperty = animState$ChildProperty.getCirclePointsProperty();
        circlePointsProperty.LIZJ = f2 - (LJII().getStrokeWidth() / 2);
        circlePointsProperty.LIZIZ = 0.0f;
        circlePointsProperty.LIZLLL = LJII().getStrokeWidth();
        circlePointsProperty.LIZ = -1;
        animState$ChildProperty.getFilledCircleProperty().LIZJ = f2;
    }

    public final void LJIIJJI(Function0 onAnimUpdate, int i, Function0 onAnimEnd) {
        Intrinsics.checkNotNullParameter(onAnimUpdate, "onAnimUpdate");
        Intrinsics.checkNotNullParameter(onAnimEnd, "onAnimEnd");
        this.LIZJ = onAnimUpdate;
        this.LIZLLL = onAnimEnd;
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = 1000;
        if (i > 0) {
            intRef.element = i;
        }
        final ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, intRef.element);
        valueAnimatorOfInt.setDuration(intRef.element);
        valueAnimatorOfInt.setInterpolator(new LinearInterpolator());
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.1FS2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                Intrinsics.checkNotNullParameter(valueAnimator, "<unused var>");
                Object animatedValue = valueAnimatorOfInt.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                int iIntValue = ((Integer) animatedValue).intValue();
                LiveAnimation liveAnimation = this;
                liveAnimation.LJIIJJI.LIZLLL = iIntValue / intRef.element;
                liveAnimation.LIZJ.invoke();
            }
        });
        valueAnimatorOfInt.start();
        ((ValueAnimator) this.LJIIZILJ.getValue()).start();
    }

    public final void LJ(Canvas canvas, float f, float f2, float f3, float f4, int i) {
        ((Paint) this.LJIIL.getValue()).setColor(i);
        ((Paint) this.LJIIL.getValue()).setAlpha((int) (f4 * 255));
        if (canvas != null) {
            canvas.drawCircle(f, f2, f3, (Paint) this.LJIIL.getValue());
        }
    }

    public final void LJFF(Canvas canvas, float f, float f2, float f3, float f4, int i) {
        LJIIIIZZ().setColor(i);
        LJIIIIZZ().setAlpha((int) (f4 * 255));
        LJIIIIZZ().setStrokeWidth(LJIIJ().getInnerProgressBgRing().LIZLLL);
        if (canvas != null) {
            canvas.drawCircle(f, f2, f3, LJIIIIZZ());
        }
    }

    public final void LJI(float f, float f2, float f3, float f4, float f5, int i, Canvas canvas) {
        this.LJFF.set(f - f4, f2 - f4, f + f4, f2 + f4);
        LJIIIZ().setColor(i);
        LJIIIZ().setAlpha((int) (f5 * 255));
        LJIIIZ().setStrokeWidth(LJIIJ().getInnerProgressRing().LIZLLL);
        if (canvas != null) {
            canvas.drawArc(this.LJFF, 270.0f, f3, false, LJIIIZ());
        }
    }

    public final void LIZLLL(float f, float f2, float f3, float f4, float f5, int i, Canvas canvas) {
        LJII().setColor(i);
        LJII().setAlpha((int) (255 * f5));
        if (canvas != null) {
            float[] fArr = this.LJ;
            for (int i2 = 0; i2 < 32; i2++) {
                double d = ((f3 + (i2 * (360.0d / 32))) * 3.141592653589793d) / 180;
                double d2 = f4;
                double dCos = Math.cos(d) * d2;
                double dSin = d2 * Math.sin(d);
                int i3 = i2 * 2;
                fArr[i3] = ((float) dCos) + f;
                fArr[i3 + 1] = ((float) dSin) + f2;
            }
            canvas.drawPoints(fArr, LJII());
        }
    }
}
