package com.bytedance.android.shopping.anchorv4.helper;

import X.C357840Dtj;
import Y.AUListenerS208S0200000_1;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Point;
import android.graphics.PointF;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.imagex.ImageExtensionsKt;
import com.bytedance.android.ec.core.utils.AnimatorUtilsKt;
import com.bytedance.android.ec.core.utils.DimensUtilKt;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class PdpAddCartAnimationV2 extends BasePdpAddCartAnimation {
    public static final float LJFF = DimensUtilKt.getDpFloat(12);
    public static final int LJI = C357840Dtj.LIZ(104);

    @Override // com.bytedance.android.shopping.anchorv4.helper.BasePdpAddCartAnimation
    public final ECDraweeView LIZ() {
        ECDraweeView eCDraweeView = new ECDraweeView(this.LIZ, null, 0);
        int i = LJI;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(eCDraweeView, new ViewGroup.LayoutParams(i, i));
        eCDraweeView.setCornerRadius(LJFF);
        eCDraweeView.setBorderWidth(DimensUtilKt.getDpFloat(2));
        eCDraweeView.setBorderColor(-52412);
        String str = this.LIZLLL;
        if (str != null) {
            ImageExtensionsKt.LJIIZILJ(eCDraweeView, str, null, null, null, null, null, null, null, true, null, null, null);
        }
        return eCDraweeView;
    }

    @Override // com.bytedance.android.shopping.anchorv4.helper.BasePdpAddCartAnimation
    public final WindowManager.LayoutParams LIZIZ() {
        Point point = this.LIZIZ;
        int i = point.x;
        int i2 = LJI;
        int i3 = i2 / 2;
        int i4 = point.y - i3;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.flags = 664;
        layoutParams.format = -3;
        layoutParams.type = 99;
        layoutParams.gravity = 8388659;
        layoutParams.x = i - i3;
        layoutParams.y = i4;
        layoutParams.width = i2;
        layoutParams.height = i2;
        return layoutParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PdpAddCartAnimationV2(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.android.shopping.anchorv4.helper.BasePdpAddCartAnimation
    public final void LIZLLL(final View view, Function0<Unit> function0) {
        float f;
        Intrinsics.checkNotNullParameter(view, "view");
        Point point = this.LIZIZ;
        int i = point.x;
        int i2 = LJI / 2;
        final int i3 = i - i2;
        final int i4 = point.y - i2;
        view.setScaleX(0.96f);
        view.setScaleY(0.96f);
        view.setAlpha(0.0f);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(200L);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS208S0200000_1(view, valueAnimatorOfFloat, 7));
        final ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat2.setDuration(550L);
        Point point2 = this.LIZJ;
        final int i5 = point2.x - i2;
        final int i6 = point2.y - i2;
        PointF pointF = new PointF(i3, i4);
        PointF pointF2 = new PointF(i5, i6);
        float f2 = (pointF.x + pointF2.x) / 2.0f;
        float fAbs = Math.abs(pointF2.y - pointF.y);
        float f3 = pointF.y;
        float f4 = pointF2.y;
        float f5 = fAbs * 0.3f;
        if (f3 > f4) {
            f = f4 + f5;
        } else {
            f = f3 - f5;
        }
        final PointF pointF3 = new PointF(f2, f);
        valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0D1Q
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator it) {
                Intrinsics.checkNotNullParameter(it, "it");
                try {
                    Object animatedValue = valueAnimatorOfFloat2.getAnimatedValue();
                    Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                    float fFloatValue = ((Float) animatedValue).floatValue();
                    float f6 = i3;
                    float f7 = i5;
                    PointF pointF4 = pointF3;
                    float f8 = 1 - fFloatValue;
                    float f9 = f8 * f8;
                    float f10 = 2 * fFloatValue * f8;
                    float f11 = fFloatValue * fFloatValue;
                    this.LJ((int) ((f6 * f9) + (pointF4.x * f10) + (f7 * f11)), (int) ((f9 * i4) + (f10 * pointF4.y) + (f11 * i6)), view);
                    float f12 = ((-0.8f) * fFloatValue) + 1.0f;
                    view.setScaleX(f12);
                    view.setScaleY(f12);
                    if (fFloatValue > 0.91f) {
                        view.setAlpha((((fFloatValue - 0.91f) / 0.09f) * (-1.0f)) + 1.0f);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.h.PdpAddCartAnimationV2$startAnimationImpl$throwAnimator$1$1", "onAnimationUpdate", "java/lang/Exception", ProfileManager.VERSION);
                    view.setVisibility(4);
                }
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(valueAnimatorOfFloat, valueAnimatorOfFloat2);
        AnimatorUtilsKt.doOnEnd(animatorSet, new ALambdaS888S0100000_4(function0, (Function0<Unit>) 71));
        animatorSet.start();
    }
}
